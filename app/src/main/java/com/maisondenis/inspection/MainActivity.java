/*
 * DENIS Container Loading Inspection — Android shell
 * © 2026 Maison Denis – All rights reserved.
 *
 * Shows the app (app/src/main/assets/index.html) in a WebView and gives it what a browser cannot:
 *  - window.AndroidBridge: save / share / open files, text reading (ML Kit, offline), GPS, NFC, voice dictation, open links
 *  - camera: in-app camera (getUserMedia) and the phone camera / gallery for <input type="file">
 * The page is served from https://appassets.androidplatform.net/assets/ (a secure origin: camera, storage and crypto work).
 * Native answers come back through window.__denisCb(id, json).
 */
package com.maisondenis.inspection;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.Uri;
import android.nfc.NdefMessage;
import android.nfc.NdefRecord;
import android.nfc.NfcAdapter;
import android.nfc.Tag;
import android.nfc.tech.Ndef;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.speech.RecognizerIntent;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.webkit.WebViewAssetLoader;

import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.latin.TextRecognizerOptions;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private static final String HOST = "appassets.androidplatform.net";
    private static final String START = "https://" + HOST + "/assets/index.html";

    private WebView web;
    private WebViewAssetLoader assets;
    private final Handler ui = new Handler(Looper.getMainLooper());

    /* pending requests waiting for the user (permission, camera, picker, dictation) */
    private ValueCallback<Uri[]> fileCb;
    private Uri camUri;
    private PermissionRequest webPerm;
    private Runnable afterCamPerm, afterLocPerm;
    private String dictId, nfcId;

    private ActivityResultLauncher<String> camPermLauncher;
    private ActivityResultLauncher<String[]> locPermLauncher;
    private ActivityResultLauncher<Uri> takePicture;
    private ActivityResultLauncher<Intent> pickFiles;
    private ActivityResultLauncher<Intent> dictate;

    private TextRecognizer ocr;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        camPermLauncher = registerForActivityResult(new ActivityResultContracts.RequestPermission(), ok -> {
            Runnable r = afterCamPerm; afterCamPerm = null;
            if (ok && r != null) r.run();
            else {
                if (webPerm != null) { webPerm.deny(); webPerm = null; }
                if (fileCb != null) { fileCb.onReceiveValue(null); fileCb = null; }
            }
        });
        locPermLauncher = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), res -> {
            Runnable r = afterLocPerm; afterLocPerm = null;
            if (r != null) r.run();
        });
        takePicture = registerForActivityResult(new ActivityResultContracts.TakePicture(), ok -> {
            if (fileCb == null) return;
            fileCb.onReceiveValue(ok && camUri != null ? new Uri[]{camUri} : null);
            fileCb = null;
        });
        pickFiles = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), this::onPicked);
        dictate = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), this::onDictated);

        assets = new WebViewAssetLoader.Builder()
                .setDomain(HOST)
                .addPathHandler("/assets/", new WebViewAssetLoader.AssetsPathHandler(this))
                .build();

        web = new WebView(this);
        setContentView(web);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false);   // live camera preview starts without a second tap
        s.setAllowFileAccess(false);
        s.setAllowContentAccess(true);
        s.setTextZoom(100);                              // layout is designed and checked at 100 %
        s.setCacheMode(WebSettings.LOAD_DEFAULT);

        web.setWebViewClient(new WebViewClient() {
            @Override
            public WebResourceResponse shouldInterceptRequest(WebView v, WebResourceRequest req) {
                return assets.shouldInterceptRequest(req.getUrl());
            }
            @Override
            public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest req) {
                Uri u = req.getUrl();
                if (HOST.equals(u.getHost())) return false;
                openExternal(u.toString());   // other links open in the browser
                return true;
            }
        });
        web.setWebChromeClient(new Chrome());
        web.addJavascriptInterface(new Bridge(), "AndroidBridge");

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                /* the page closes its top window (photo, loading mode, Setup…); if nothing is open, the app goes to the background (nothing is lost) */
                web.evaluateJavascript("(function(){try{return !!(window.__denisBack&&window.__denisBack());}catch(e){return false;}})()",
                        v -> { if (!"true".equals(v)) moveTaskToBack(true); });
            }
        });

        if (savedInstanceState != null) web.restoreState(savedInstanceState);
        else web.loadUrl(START);
    }

    @Override
    protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        if (web != null) web.saveState(out);
    }

    @Override
    protected void onPause() {
        super.onPause();
        stopNfc();
    }

    @Override
    protected void onDestroy() {
        if (ocr != null) ocr.close();
        if (web != null) web.destroy();
        super.onDestroy();
    }

    /* ---------- answers to the page ---------- */
    private void reply(String id, JSONObject o) {
        if (id == null) return;
        final String js = "window.__denisCb&&window.__denisCb(" + JSONObject.quote(id) + "," + JSONObject.quote(o.toString()) + ")";
        ui.post(() -> web.evaluateJavascript(js, null));
    }
    private void replyErr(String id, String err) {
        try { reply(id, new JSONObject().put("error", err)); } catch (Exception ignored) { }
    }

    private boolean has(String perm) {
        return ContextCompat.checkSelfPermission(this, perm) == PackageManager.PERMISSION_GRANTED;
    }
    private void withCamera(Runnable r) {
        if (has(Manifest.permission.CAMERA)) r.run();
        else { afterCamPerm = r; camPermLauncher.launch(Manifest.permission.CAMERA); }
    }

    /* ---------- WebView: camera for getUserMedia, file picker / phone camera for <input type=file> ---------- */
    private class Chrome extends WebChromeClient {
        @Override
        public void onPermissionRequest(PermissionRequest req) {
            ui.post(() -> {
                boolean video = false;
                for (String r : req.getResources()) if (PermissionRequest.RESOURCE_VIDEO_CAPTURE.equals(r)) video = true;
                if (!video) { req.deny(); return; }
                webPerm = req;
                withCamera(() -> {
                    if (webPerm != null) { webPerm.grant(new String[]{PermissionRequest.RESOURCE_VIDEO_CAPTURE}); webPerm = null; }
                });
            });
        }

        @Override
        public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> cb, FileChooserParams p) {
            if (fileCb != null) fileCb.onReceiveValue(null);
            fileCb = cb;
            boolean image = false;
            for (String a : p.getAcceptTypes()) if (a != null && a.startsWith("image")) image = true;
            if (p.isCaptureEnabled() && image) {
                withCamera(() -> {
                    try {
                        File dir = new File(getCacheDir(), "cam");
                        if (!dir.exists()) dir.mkdirs();
                        File f = new File(dir, "IMG_" + System.currentTimeMillis() + ".jpg");
                        camUri = FileProvider.getUriForFile(MainActivity.this, getPackageName() + ".files", f);
                        takePicture.launch(camUri);
                    } catch (Exception e) {
                        if (fileCb != null) { fileCb.onReceiveValue(null); fileCb = null; }
                        toast("Camera: " + e.getMessage());
                    }
                });
                return true;
            }
            try {
                Intent i = p.createIntent();
                if (p.getMode() == FileChooserParams.MODE_OPEN_MULTIPLE) i.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
                pickFiles.launch(i);
            } catch (ActivityNotFoundException e) {
                fileCb = null;
                return false;
            }
            return true;
        }
    }

    private void onPicked(ActivityResult r) {
        if (fileCb == null) return;
        Uri[] out = null;
        Intent d = r.getData();
        if (r.getResultCode() == RESULT_OK && d != null) {
            if (d.getClipData() != null) {
                int n = d.getClipData().getItemCount();
                out = new Uri[n];
                for (int i = 0; i < n; i++) out[i] = d.getClipData().getItemAt(i).getUri();
            } else if (d.getData() != null) out = new Uri[]{d.getData()};
        }
        fileCb.onReceiveValue(out);
        fileCb = null;
    }

    /* ---------- files ---------- */
    private File cacheFile(String sub, String name, byte[] data) throws Exception {
        File dir = new File(getCacheDir(), sub);
        if (!dir.exists()) dir.mkdirs();
        File f = new File(dir, safe(name));
        try (FileOutputStream o = new FileOutputStream(f)) { o.write(data); }
        return f;
    }
    private static String safe(String n) {
        String s = n == null ? "file" : n.replaceAll("[\\\\/:*?\"<>|]", "_").trim();
        return s.isEmpty() ? "file" : s;
    }
    private Uri uriOf(File f) {
        return FileProvider.getUriForFile(this, getPackageName() + ".files", f);
    }
    private void toast(String m) {
        ui.post(() -> Toast.makeText(this, m, Toast.LENGTH_LONG).show());
    }
    private void openExternal(String url) {
        ui.post(() -> {
            try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url))); }
            catch (Exception e) { toast(url); }
        });
    }

    /* ---------- location ---------- */
    private void locate(String id) {
        LocationManager lm = (LocationManager) getSystemService(LOCATION_SERVICE);
        if (lm == null) { replyErr(id, "none"); return; }
        if (!has(Manifest.permission.ACCESS_FINE_LOCATION) && !has(Manifest.permission.ACCESS_COARSE_LOCATION)) { replyErr(id, "denied"); return; }
        try {
            Location best = null;
            for (String prov : lm.getProviders(true)) {
                @SuppressLint("MissingPermission") Location l = lm.getLastKnownLocation(prov);
                if (l != null && (best == null || l.getTime() > best.getTime())) best = l;
            }
            if (best != null && System.currentTimeMillis() - best.getTime() < 120000) { sendLoc(id, best); return; }
            String prov = lm.isProviderEnabled(LocationManager.GPS_PROVIDER) ? LocationManager.GPS_PROVIDER
                    : lm.isProviderEnabled(LocationManager.NETWORK_PROVIDER) ? LocationManager.NETWORK_PROVIDER : null;
            if (prov == null) { if (best != null) sendLoc(id, best); else replyErr(id, "off"); return; }
            final Location fallback = best;
            final boolean[] done = {false};
            LocationListener ls = new LocationListener() {
                @Override public void onLocationChanged(Location l) {
                    if (done[0]) return; done[0] = true; lm.removeUpdates(this); sendLoc(id, l);
                }
                @Override public void onProviderDisabled(String p) { }
                @Override public void onProviderEnabled(String p) { }
                @Override public void onStatusChanged(String p, int s, Bundle b) { }
            };
            ui.post(() -> {
                try {
                    //noinspection MissingPermission
                    lm.requestLocationUpdates(prov, 0, 0, ls, Looper.getMainLooper());
                } catch (SecurityException e) { replyErr(id, "denied"); }
            });
            ui.postDelayed(() -> {
                if (done[0]) return; done[0] = true; lm.removeUpdates(ls);
                if (fallback != null) sendLoc(id, fallback); else replyErr(id, "timeout");
            }, 40000);
        } catch (SecurityException e) { replyErr(id, "denied"); }
    }
    private void sendLoc(String id, Location l) {
        try { reply(id, new JSONObject().put("lat", l.getLatitude()).put("lon", l.getLongitude()).put("acc", l.getAccuracy())); }
        catch (Exception ignored) { }
    }

    /* ---------- NFC (thermorecorder tags) ---------- */
    private void stopNfc() {
        NfcAdapter a = NfcAdapter.getDefaultAdapter(this);
        if (a != null) { try { a.disableReaderMode(this); } catch (Exception ignored) { } }
        if (nfcId != null) { replyErr(nfcId, "cancel"); nfcId = null; }
    }
    private void onTag(Tag tag) {
        String id = nfcId; nfcId = null;
        if (id == null) return;
        try {
            StringBuilder uid = new StringBuilder();
            for (byte b : tag.getId()) uid.append(String.format("%02X", b));
            JSONArray texts = new JSONArray();
            Ndef ndef = Ndef.get(tag);
            if (ndef != null) {
                NdefMessage msg = ndef.getCachedNdefMessage();
                if (msg == null) { try { ndef.connect(); msg = ndef.getNdefMessage(); } finally { try { ndef.close(); } catch (Exception ignored) { } } }
                if (msg != null) for (NdefRecord r : msg.getRecords()) { String t = recText(r); if (t != null && !t.trim().isEmpty()) texts.put(t); }
            }
            reply(id, new JSONObject().put("uid", uid.toString()).put("texts", texts));
        } catch (Exception e) { replyErr(id, "fail"); }
        ui.post(() -> { NfcAdapter a = NfcAdapter.getDefaultAdapter(this); if (a != null) try { a.disableReaderMode(this); } catch (Exception ignored) { } });
    }
    private static String recText(NdefRecord r) {
        byte[] p = r.getPayload();
        if (p == null || p.length == 0) return null;
        if (r.getTnf() == NdefRecord.TNF_WELL_KNOWN && java.util.Arrays.equals(r.getType(), NdefRecord.RTD_TEXT)) {
            boolean utf16 = (p[0] & 0x80) != 0;
            int langLen = p[0] & 0x3F;
            if (1 + langLen > p.length) return null;
            return new String(p, 1 + langLen, p.length - 1 - langLen, utf16 ? StandardCharsets.UTF_16 : StandardCharsets.UTF_8);
        }
        Uri u = r.toUri();
        if (u != null) return u.toString();
        return new String(p, StandardCharsets.UTF_8);
    }

    /* ---------- voice dictation ---------- */
    private void onDictated(ActivityResult r) {
        String id = dictId; dictId = null;
        if (id == null) return;
        try {
            if (r.getResultCode() == RESULT_OK && r.getData() != null) {
                ArrayList<String> m = r.getData().getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
                if (m != null && !m.isEmpty()) { reply(id, new JSONObject().put("text", m.get(0))); return; }
            }
            replyErr(id, "cancel");
        } catch (Exception e) { replyErr(id, "fail"); }
    }

    /* ---------- the bridge used by the page (window.AndroidBridge) ---------- */
    private class Bridge {
        /* save a file in Downloads/DENIS (Android 10+), else in the app's own Downloads folder */
        @JavascriptInterface
        public String saveFile(String b64, String name, String mime) {
            try {
                byte[] data = Base64.decode(b64, Base64.DEFAULT);
                String n = safe(name);
                if (Build.VERSION.SDK_INT >= 29) {
                    ContentValues cv = new ContentValues();
                    cv.put(MediaStore.MediaColumns.DISPLAY_NAME, n);
                    cv.put(MediaStore.MediaColumns.MIME_TYPE, mime == null || mime.isEmpty() ? "application/octet-stream" : mime);
                    cv.put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS + "/DENIS");
                    Uri u = getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, cv);
                    if (u == null) throw new Exception("no Downloads");
                    try (OutputStream o = getContentResolver().openOutputStream(u)) { if (o == null) throw new Exception("write"); o.write(data); }
                    return "Downloads/DENIS/" + n;
                }
                File dir = getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
                if (dir == null) dir = getFilesDir();
                File f = new File(dir, n);
                try (FileOutputStream o = new FileOutputStream(f)) { o.write(data); }
                return f.getAbsolutePath();
            } catch (Exception e) { return "Error: " + e.getMessage(); }
        }

        @JavascriptInterface
        public String shareFile(String b64, String name, String mime) {
            try {
                File f = cacheFile("share", name, Base64.decode(b64, Base64.DEFAULT));
                Intent i = new Intent(Intent.ACTION_SEND);
                i.setType(mime == null || mime.isEmpty() ? "*/*" : mime);
                i.putExtra(Intent.EXTRA_STREAM, uriOf(f));
                i.putExtra(Intent.EXTRA_SUBJECT, name);
                i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                ui.post(() -> startActivity(Intent.createChooser(i, name)));
                return "ok";
            } catch (Exception e) { return "Error: " + e.getMessage(); }
        }

        /* json: [{b: base64, n: name, m: mime}, …] */
        @JavascriptInterface
        public String shareFiles(String json) {
            try {
                JSONArray a = new JSONArray(json);
                ArrayList<Uri> uris = new ArrayList<>();
                List<String> types = new ArrayList<>();
                for (int k = 0; k < a.length(); k++) {
                    JSONObject o = a.getJSONObject(k);
                    File f = cacheFile("share", o.optString("n", "file"), Base64.decode(o.getString("b"), Base64.DEFAULT));
                    uris.add(uriOf(f));
                    types.add(o.optString("m", "*/*"));
                }
                if (uris.isEmpty()) return "Error: no file";
                Intent i;
                if (uris.size() == 1) {
                    i = new Intent(Intent.ACTION_SEND);
                    i.putExtra(Intent.EXTRA_STREAM, uris.get(0));
                    i.setType(types.get(0));
                } else {
                    i = new Intent(Intent.ACTION_SEND_MULTIPLE);
                    i.putParcelableArrayListExtra(Intent.EXTRA_STREAM, uris);
                    boolean same = true;
                    for (String t : types) if (!t.equals(types.get(0))) same = false;
                    i.setType(same ? types.get(0) : "*/*");
                }
                i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                ui.post(() -> startActivity(Intent.createChooser(i, null)));
                return "ok";
            } catch (Exception e) { return "Error: " + e.getMessage(); }
        }

        /* open a file (e.g. the Appendix E PDF) in the phone's viewer */
        @JavascriptInterface
        public void openFile(String b64, String name, String mime) {
            try {
                File f = cacheFile("open", name, Base64.decode(b64, Base64.DEFAULT));
                Intent i = new Intent(Intent.ACTION_VIEW);
                i.setDataAndType(uriOf(f), mime);
                i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                ui.post(() -> {
                    try { startActivity(i); }
                    catch (ActivityNotFoundException e) {
                        Intent s = new Intent(Intent.ACTION_SEND);
                        s.setType(mime);
                        s.putExtra(Intent.EXTRA_STREAM, i.getData());
                        s.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                        startActivity(Intent.createChooser(s, name));
                    }
                });
            } catch (Exception e) { toast("Error: " + e.getMessage()); }
        }

        @JavascriptInterface
        public void openUrl(String url) { openExternal(url); }

        /* text reading on the phone (container, seal, recorder numbers): lines with their boxes */
        @JavascriptInterface
        public void readText(String id, String b64) {
            try {
                byte[] d = Base64.decode(b64, Base64.DEFAULT);
                Bitmap bmp = BitmapFactory.decodeByteArray(d, 0, d.length);
                if (bmp == null) { replyErr(id, "decode"); return; }
                if (ocr == null) ocr = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS);
                ocr.process(InputImage.fromBitmap(bmp, 0))
                        .addOnSuccessListener(t -> {
                            try {
                                JSONArray lines = new JSONArray();
                                for (Text.TextBlock b : t.getTextBlocks())
                                    for (Text.Line l : b.getLines()) {
                                        Rect r = l.getBoundingBox();
                                        JSONObject o = new JSONObject().put("t", l.getText());
                                        if (r != null) o.put("x", r.left).put("y", r.top).put("w", r.width()).put("h", r.height());
                                        lines.put(o);
                                    }
                                reply(id, new JSONObject().put("lines", lines));
                            } catch (Exception e) { replyErr(id, "fail"); }
                        })
                        .addOnFailureListener(e -> replyErr(id, "fail"));
            } catch (Exception e) { replyErr(id, "fail"); }
        }

        /* GPS position for the photo stamp; asks for permission the first time */
        @JavascriptInterface
        public void location(String id) {
            ui.post(() -> {
                if (has(Manifest.permission.ACCESS_FINE_LOCATION) || has(Manifest.permission.ACCESS_COARSE_LOCATION)) { locate(id); return; }
                afterLocPerm = () -> locate(id);
                locPermLauncher.launch(new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION});
            });
        }

        @JavascriptInterface
        public String nfcState() {
            NfcAdapter a = NfcAdapter.getDefaultAdapter(MainActivity.this);
            if (a == null) return "none";
            return a.isEnabled() ? "on" : "off";
        }

        @JavascriptInterface
        public void nfcRead(String id) {
            ui.post(() -> {
                NfcAdapter a = NfcAdapter.getDefaultAdapter(MainActivity.this);
                if (a == null) { replyErr(id, "none"); return; }
                if (!a.isEnabled()) { replyErr(id, "off"); return; }
                if (nfcId != null) replyErr(nfcId, "cancel");
                nfcId = id;
                Bundle opt = new Bundle();
                opt.putInt(NfcAdapter.EXTRA_READER_PRESENCE_CHECK_DELAY, 250);
                a.enableReaderMode(MainActivity.this, MainActivity.this::onTag,
                        NfcAdapter.FLAG_READER_NFC_A | NfcAdapter.FLAG_READER_NFC_B | NfcAdapter.FLAG_READER_NFC_F | NfcAdapter.FLAG_READER_NFC_V, opt);
            });
        }

        @JavascriptInterface
        public void nfcCancel() {
            ui.post(() -> {
                String id = nfcId; nfcId = null;
                NfcAdapter a = NfcAdapter.getDefaultAdapter(MainActivity.this);
                if (a != null) try { a.disableReaderMode(MainActivity.this); } catch (Exception ignored) { }
                if (id != null) replyErr(id, "cancel");
            });
        }

        /* voice dictation with the phone's speech recogniser; lang e.g. "fr-FR" */
        @JavascriptInterface
        public void dictate(String id, String lang) {
            ui.post(() -> {
                Intent i = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
                i.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
                if (lang != null && !lang.isEmpty()) { i.putExtra(RecognizerIntent.EXTRA_LANGUAGE, lang); i.putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, lang); }
                if (i.resolveActivity(getPackageManager()) == null) { replyErr(id, "none"); return; }
                if (dictId != null) replyErr(dictId, "cancel");
                dictId = id;
                try { dictate.launch(i); } catch (ActivityNotFoundException e) { dictId = null; replyErr(id, "none"); }
            });
        }
    }
}
