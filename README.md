# DENIS Container Loading Inspection (Android + iPhone)

© 2026 Maison Denis – All rights reserved.

Step-by-step app for the **Container Inspection & Loading Checklist · Appendix C · Reefer container packing** of the Maison Denis shipping instructions. Current version: **v1.75** (see *Version history* at the end).
Works fully offline. At the end it creates the **PDF report** (checklist, loading plan, and problem pages only when needed) in `Downloads/DENIS/` and can share it (WhatsApp, email, Drive…).

## First launch
A welcome screen asks the user to choose a language, with the question written in all 10 languages, so no English is needed. The user then sees, in that language, **Before loading: good to know** (the 7 points of the Maison Denis shipping instructions, with the contact address and a button to open the full PDF) followed by a short "How the app works". A button at the top of step 1 reopens these instructions at any time. Both can be reopened from the language button at the top right.

## Steps in the app
The steps follow the order of the work at the loading place: shipment, then the container and the lots before loading, the loading itself, the temperatures after loading, and the sign-off.
1. **Shipment**: supplier, plant, carrier, loading place, container no. 📷 (the app checks the ISO 6346 check digit and warns about a typing mistake, without blocking), seal no. 📷 (can be read from a barcode with **Scan**), **booking / B/L no.** and **container k of n** (to group the containers of one shipment), packing list no., date, goods, **country of origin** (once for the whole container), packing and gross weight (total for the whole container, not per carton or bundle).
   **Description of goods** shows a faint example (e.g. *Frozen sardine WR*). **Country of origin** suggests a world country list as you type, and remembers what you typed before.
   **Product and packaging**: product form **BQF** (blocks) or **IQF** (individual); packaging **Carton**, **Polybag + carton**, **Polybag**, **Woven bag**, **Kit bag / Master bag**, **Tote** or **None (nude block)**; for BQF the **number of blocks per packaged unit** (not asked for nude blocks, where each block is one unit; nude with IQF gives a warning); optional packing details.
   **Stacking in the container**: **Bundles** (pallet / slip sheet / tote / kit bag, and pallet material) or **Loose**, each with a small illustration to help choose. Choosing Tote packaging selects tote bundles.
   Fields such as supplier, plant, place, species and names offer the values typed before on this phone.
   **Packing compliance (shipping instructions)**: only the questions that apply to the stacking chosen: ISPM 15 + stamp photo for wooden pallets, slip sheets per Appendix F, other wood ISPM 15, < 25 kg per unit, labels, CSC limit.
   Changing the stacking method after starting the plan asks for confirmation and clears the plan and core temperatures, so the report always matches one method
2. **Before loading · Container & pre-cooling**: button **Temperature requirements (frozen fish)** (the DENIS FCL loading rules, in the chosen language, with the corrective action and the 3+2 mirrored blast freezer stack); set point 📷 with the target −23 °C to −25 °C and approval by the Maison Denis representative when outside it; **after pre-cooling** 📷 (0 °C or colder, flagged red otherwise); sealed to a refrigerated dock? strip curtain?
   **Container photos (outside)**: the 📷 button under the left side, right side, front (doors) and back (reefer unit) drawings takes a photo of that side. The app finds the container in the photo (the large evenly coloured area around the middle; strongest edges as a fallback), places 4 round handles on its corners to check or drag, then straightens the photo (perspective) and fits it inside the drawing. Non-conformities are then marked on the real side. The fitted photo is also drawn in the PDF; the original photo (with its stamp) goes to the PDF photo pages and the record. Tap the 📷 again to adjust the fit, retake or remove.
   **Container condition & non-conformities**: pick a code (1–10) and tap the drawing where the non-conformity is (7 views; the interior view shows both doors opened on the sides, so their inner face can be marked). A window opens with 4 numbered parts: **1** type (code), **2** description and photos, **3** corrective action, ticking all that apply (no action needed / cleaned, dried, odour removed / repaired on site / damaged area protected / container replaced / other) plus a details box (required for "other"), **4** decision: **Accepted, no significant risk for the product** or **Rejected, risk too high for the product**. Under the drawings, a list shows every non-conformity with its decision (or "Decision needed"); tap a line or a marker to open it. Markers get a green ring when accepted and a black ring when rejected. Or tap **No non-conformity detected** (green). Interior photo 📷, 4 security checks, "Was the shipping company informed?" (informed / not significant + remark), general remark
3. **Before loading · Production lots** (one tab per lot, ＋ to add; the lot no. comes first, next to the label scan button): one entry per production lot (order no., lot no., species, form, size, production date, net weight per unit, plant), each with a number and colour
4. **Loading operation** (loading plan & core temperatures), row 1 at the reefer unit to the doors. The big green **Start loading now** button in loading mode records the stuffing start time; **Loading finished now** records the end time (**Day +1** is ticked by itself after midnight) and goes straight to step 5.
   - **number of rows**: starts at about **20 rows for loose stacking** and **12 for bundles**; **+ Add a row** / **− Remove last row** under the last row (1 to 40). Removing a row that already has data asks first, then clears that row.
   - **Bundles**: 2 per row; per bundle: bundle no., lot(s) by number/colour with units (several lots per bundle possible), **units and net weight of the bundle**, core temperature + photo
   - **Loose**: units per lot in each row, units and net weight per row, core temperature + photo per row
   - totals per lot and grand total, which fill the **quantity and net weight** shown under the plan totals (they can still be typed by hand, **Enter manually**, and the report says which)
   - **Fill several rows at once**: rows from–to, side, lot and units in one go
   - **Bundle numbers are automatic**: counted left to right and back to front (reefer end to doors), shown in the plan, in loading mode and on the PDF — nothing to type
   - **Loading mode**: a compact screen for use during loading, one row at a time, with both bundles of the row on screen without scrolling. Each bundle shows its **automatic number** (counted left to right and back to front, from the reefer end to the doors), the **lot** (tap its number / colour; *+ lot* for a mixed bundle, *Same as previous bundle*), the **units**, and the **core temperature** (big field with a +/− key) and its photo. Loose stacking shows the units of each lot in the row instead, with **Same as previous row** to copy the row before. *Loading starts now* / *Loading done now* set the stuffing times; on the last row the Next button becomes **+ Add a row**
   - **Temperature risk exposure** (set once in Setup, ask your Maison Denis representative): **A** minimum 3 core readings (back at the reefer end, middle, doors), **B** minimum 6, **C** a reading on every bundle, or on every row for loose stacking. It is kept for the next container of the same supplier, and the counter at the top of the page shows what is still missing.
   - **Temperature deviation and BY-PASS FIFO**: a core reading above −14 °C opens a corrective-action card (buyer's agent informed, blast freezer and re-check, or quarantine). Whenever there is a deviation the loading plan is stamped **BY-PASS FIFO** on the PDF, as required by the FCL loading temperature document.
   - **Add photos in sequence**: take all the core temperature photos with the phone camera in loading order, then pick them all at once; each is attached to the next bundle (or row) by the time it was taken
   - **Scan a label** (the camera-and-QR-code icon, on the lots in step 3, the container seal in step 1, and the thermorecorder serial in step 5): opens a **live camera** that frames the barcode with a green rectangle; tap **Capture** to read it. For a lot it saves both the data and the framed photo, then opens a **Scan result** window where you decide what each part of the label is — Lot no., production date, order no., species, product form, size, grade / quality, net weight per unit, production plant — and tap Apply. A standard GS1 barcode is mapped automatically (lot, date, weight); a custom label is split into parts (choose the separator) that you assign with a dropdown each. Where the live camera isn't available it falls back to taking a photo
   - temperature boxes have a **+/−** key: digits typed become negative automatically (frozen goods), tap it for a positive value
   - **core temperature rules** (DENIS temperature requirements): −18 °C or colder (green), tolerance down to −14 °C at stuffing (orange), above −14 °C = stop loading (red). The number and position of readings follow the **temperature risk level** set in Setup (A: back / middle / doors, B: 6 readings, C: every bundle or row); a live counter shows what is still missing (for A, the back, middle and door thirds of the container). Each reading needs a photo showing the thermometer **and the product label**.
   - **Temperature deviations**: every reading above −14 °C opens a corrective action record. −14 to −10 °C: loading stopped and buyer's agent informed, time in blast freezer (min. 3 h), stacked for airflow, re-check temperature + photo (loading resumes only at −18 °C or colder). Above −10 °C: buyer's agent informed, lot quarantined, buyer's agent decision.
5. **After loading · Temperature control**: container temperature **at door closing** 📷 (start of pull-down); **return air at truck release** 📷 (−15 °C or colder: until then the app says the truck must not leave); transport time and genset; thermorecorder (Appendix E help): photo in place, serial no. 📷, start time, type, clock sound (analog), rated −25 °C, recording time. If loading is not finished yet, the page says so and opens loading mode.
6. **Other photos**: non-standard photos with a caption
7. **Result & sign-off**
8. **Review**: lists what is missing (warnings such as a container check digit never block), then **Create PDF** (saved to Downloads/DENIS) and **Share PDF** (WhatsApp, email, Drive…). The PDF is the only file to send: it carries the complete record for the database inside it (see below). **Save photo grid** still saves all photos as one picture if wanted. If sharing fails, the app says why; in a browser that cannot share files, the file is saved instead and the app says so. If anything was changed after the PDF was made, Share makes it again first, so what is shared is always up to date.
   **Start a new inspection** offers three choices: *next container of this shipment* (keeps shipment data, lots, booking; container number + 1), *same supplier, new shipment*, or *empty form*. Every inspection gets its own **inspection ID**, used by the database to recognise a corrected version of the same report.

📷 = photo field, as marked with the camera icon on the paper form. Before each photo the app shows a pictogram of the scene expected in the frame, with a one-line caption in the chosen language (drawings in `web-src/pictos.js`). Every photo can be taken with the camera or picked from the gallery. Required photos show a red dot until taken.

## Data for the database: inside the PDF
Each PDF contains the complete record as a standard PDF attachment, `cilc-data.json` (visible in the paperclip panel of Adobe Acrobat Reader). Photos are not repeated: each one is stored once, as the image shown in the PDF; the record gives each photo's fingerprint.

**Photo size and PDF weight:** every photo is reduced to VGA size (640 px on its longest side, JPEG quality 78 %, about 40 KB) when it is taken or picked from the gallery; photos from older inspections are reduced the same way when the PDF is made. The PDF itself is compressed. A report without photos weighs about 60 KB; a full container with 50 photos about 2 MB. The size is set by `PH_MAX` in `web-src/app.html`. The **DENIS CILC import tool** (separate package) reads the PDFs from a folder and fills the database automatically, without AI and without reading the printed text. The record's structure is described in `DATA_FORMAT.md`.

## The PDF report
- **Page 1** is always the checklist; the non-conformities are listed with their code, location, status and description next to the drawings. The core temperature section follows the stacking: row by row with the left and right bundle of each row for bundles, one column row by row for loose stacking. Standard photos sit next to their fields, and the container views show the defect codes where they were tapped. The non-conformity section reads either "No non-conformity detected" or "N non-conformities recorded, detailed on page 2".
- **Page 2: Loading plan** (Appendix D): loading date, stuffing start-end and duration, container, seal, packing list no., origin; thermorecorder S/N, type and start time; set point, pre-cooling, door closing and return air temperatures; the temperature risk level; the lots table (all lot details, colour, units and net kg per lot, bundles per lot), the packing compliance answers, then the plan row by row from the reefer unit to the doors: bundles with their lot colours, units and core temperature, or loose rows with units per lot; units and net weight per row; totals at the bottom compared with page 1; then the comments and the two signatures (inspected by, verified by).
- Page 1 temperature control shows pre-cooling, door closing and return air at release with OK / NOT MET against the limits; core readings are coloured by the −18 / −14 °C rules.
- **Last page(s)** only when needed: each non-conformity with its code, location, description, corrective action, status and all its photos, then the temperature deviations with their corrective action (reading photo and re-check photo), then the other photos with captions.

- Tick boxes: a **green tick** marks an OK answer, a **red cross** a not-OK answer (e.g. "Weather tight: No", a rejected non-conformity, a corrective action not done), an amber tick a conditional one (conditionally accepted, shipping company not informed as not significant). Neutral choices (recorder type, genset used) keep a black cross.

### Languages
Labels are in English with the chosen language underneath: French, Spanish (Latin America), Arabic, Korean, Japanese, Chinese, Russian, Portuguese (Portugal) or Dutch. The Russian, Portuguese and Dutch texts are machine-assisted: have them checked by a native speaker. The PDF stays in English, the reference version of the checklist. Text typed in any language, Chinese or Arabic for example, prints correctly on the PDF.

Translations live in `web-src/lang/`, one file per language (`fr.js`, `nl.js`…, one line per text), so a native speaker can correct them easily. `web-src/lang/README.md` explains how to add a language.

The form, photos included, is saved on the phone as you go.

## Version and file names
Files are named **DENIS Container Loading Inspection vX.XX** (HTML app, APK, project zip). The version is set in three places, all to the same number:
`APP_VERSION` in `web-src/app.html` (shown in the PDF footer and stored in the report), `versionName` in `app/build.gradle` (increase `versionCode` by 1 too), and `VERSION` in `web/sw.js`. Add 0.01 for every change: 1.75 → 1.76.

## Build the APK

### Option A – Android Studio (about 5 minutes)
1. Open this folder in Android Studio (Koala or newer), let Gradle sync.
2. *Build → Build App Bundle(s) / APK(s) → Build APK(s)*.
3. The APK is at `app/build/outputs/apk/debug/DENIS Container Loading Inspection v1.75.apk` (the name follows `versionName`). Copy it to the phone and install (allow "install unknown apps" once).

### Option B – GitHub, no Android Studio
Push this folder to a GitHub repository. The included workflow (`.github/workflows/build-apk.yml`) builds the APK automatically; download it from the run's **Artifacts** section.

For distribution to inspectors, use the signed release through Google Play internal testing (below).

## Google Play internal testing (signed release)
Internal testing gives the app only to the Google accounts you invite, installs and updates it from the Play Store, and lets you retire old versions. Nobody else can find it.

**Once: create the upload key** (keep the file and passwords safe; without them you cannot publish updates):
```
keytool -genkeypair -v -keystore denis-upload.jks -alias denis -keyalg RSA -keysize 4096 -validity 10000
base64 -w0 denis-upload.jks > denis-upload.b64        # on Windows: certutil -encode denis-upload.jks denis-upload.b64
```
**Once: add four secrets to the GitHub repository** (*Settings → Secrets and variables → Actions → New repository secret*): `DENIS_KEYSTORE_BASE64` (the content of denis-upload.b64, one line), `DENIS_KEYSTORE_PASSWORD`, `DENIS_KEY_ALIAS` (`denis`), `DENIS_KEY_PASSWORD`.

**Each release:** raise `versionCode` and `versionName` in `app/build.gradle`, push, then *Actions → Release build → Run workflow*. Download **DENIS Container Loading Inspection vX.XX.aab** from the run's Artifacts.

**Once: in the Google Play Console** (developer account, one-time fee of USD 25): *Create app* → name "DENIS Inspection", free, app. Fill the required forms (privacy policy link, data safety: camera, photos, approximate and precise location for the photo stamp, all kept on the phone and only shared in the PDF the inspector sends; content rating; target audience: adults). Then *Testing → Internal testing → Create new release*, accept **Play App Signing**, upload the .aab, and under *Testers* add the inspectors' Google accounts (or a Google Group). Share the opt-in link with them: they open it once, then install from the Play Store. Later releases: upload the new .aab to the same track; phones update by themselves.

## Updates and old copies
The app checks once every few hours, when online, whether a newer version is published (the `version.json` written by the web-app workflow on GitHub Pages; the Android builds made by the GitHub workflows point to it automatically). If there is one, a yellow bar says so with a button to get it. A copy built more than 6 months ago shows a warning bar asking for the latest version; it keeps working (no hard stop). Standalone HTML files you send yourself don't know the GitHub Pages address, so they only show the age warning.

## Test: the web app over HTTPS on Android
The HTML file opened from the phone's storage cannot use the live camera view, NFC or GPS (browser security for local files). Opened from the GitHub Pages link it can. To test:
1. Publish the web app (see *iPhone* below) and open `https://<account>.github.io/<repository>/` in **Chrome** on the Android phone.
2. Chrome menu → **Add to Home screen** (or *Install app*). Open it from the new icon.
3. Check: the seal **Scan** shows the live camera with the green frame; a photo gets the stamp with GPS (allow location once); the thermorecorder sheet's **Tap the logger (NFC)** works with NFC switched on; the microphone on a remark field writes text.
4. Turn on airplane mode and reopen the app: it must still open and keep the inspection.
5. Create the PDF and share it: it should behave like in the APK.
If all of this works, the Android phones can use the link instead of the APK; keep the APK where NFC from older phones, text reading or Play updates are needed (text reading of numbers without a barcode is in the APK only).

## Editing the form
The app runs from `app/src/main/assets/index.html`, a single file with the PDF library bundled inside.
The readable sources are in `web-src/`: `app.html` (screens + PDF layout), `lang/*.js` (texts, one file per language) and `i18n.js` (the language list), `views.js` (container drawings), `logo_blue.png` / `logo_white.png` (the ĐENIS logo with its crossed D, embedded as fixed images in the app and the PDF; `logo.js` is the drawing used to produce them), Lora font files, `appendix_e.pdf` (thermorecorder procedure) and `shipping_instructions.pdf` (shipping instructions), both opened from the app; their in-app summaries are the `tr_…` and `si_…` lines in the `lang/` files. To update the procedure, replace that PDF and the summary texts (`tr_…` lines), then rebuild. After editing, rebuild `assets/index.html`:
```
cd web-src
npm install            # once: fetches terser (for the protection step)
python build.py        # builds the readable app into ../app/src/main/assets/index.html
python protect.py      # mangles it in place — this is what you ship (see "Protecting the app")
```
The two libraries it bundles are included: `jspdf.umd.min.js` (jsPDF 2.5.1, MIT) and `zxing.umd.min.js` (@zxing/library 0.21.3, Apache-2.0, barcode reading).

## Field tools
- **Photo check:** right after a photo is taken, the app checks sharpness and exposure; a blurry, very dark or washed-out photo gets a *Retake / Keep* prompt. Photos where a code was read are not questioned.
- **Photo stamp:** every photo carries a band with the field (e.g. SEAL NO.), the container number, date, time and time zone, and the GPS position when the phone gives one. Photos from the gallery say "(gallery file)" and carry the file's date. The same information is stored in the record (`photos[].taken_at`, `source`, `gps`).
- **Number reading without a barcode (APK only):** in the Android app, the container number, seal and recorder serial are read from the photo by Google ML Kit, on the phone and offline. The container number must pass its check digit. The value is written into the field with "Check it"; the read text is circled in green on the photo.
- **NFC loggers (APK and Chrome over HTTPS):** the thermorecorder sheet has *Tap the logger (NFC)*. It reads the serial number from the logger's NFC data, or only the chip ID (shown with a warning, as it is usually not the printed serial). Clear messages when the phone has no NFC, NFC is off, nothing is detected, or the version can't read NFC (standalone file, iPhone).
- **Voice remarks:** a microphone on each remark field writes what you say, in the second language chosen in the app (English if none). In the APK it uses the phone's speech recogniser; in browsers the built-in speech recognition (may need internet).
- **Sunlight and glove mode:** the sun button in the header switches to black on white, thicker edges and larger text and buttons; remembered on the phone.
- **Lots, fast entry (v1.43):** fish species (Sardine, Mackerel), product form (WR, HG, HGT), grade (P, A, B, C) and net weight per unit (10, 12, 12.5, 15, 20 kg) are buttons; *Other…* opens a field, and a value typed there becomes a button of its own on that phone for the next lots and inspections.
- **Loading mode, lot table (v1.43):** each bundle and each loose row shows one line per lot (colour, lot no., species · grade · kg/unit) with its units on the right, and the total units and kg at the bottom; the container total so far is shown under the tiles. Bundles no longer need a lot to be selected first: units typed on a lot's line put it in the bundle.
- **Labelled weight per bundle (v1.45):** the lot's weight is the *invoiced* net weight per unit. When a lot's bundles carry their own precise weight per unit on the label, tap *Other…* under the invoiced weight, type it, and tick *Each bundle has its own labelled weight per unit* (bundles only; the tick sits under Other…). Loading mode and the plan page then show a kg/unit box on that lot's line in every bundle; bundle, lot and container totals use the labelled weight, and the invoiced weight where none was entered (a warning lists those bundles). The PDF plan shows it as "#1 48 @10.35".
- **Stuffing times (v1.49):** the stuffing start and end times are on step 7, just before *Inspected by*. *Start loading now* (first button at the top of loading mode) and *Loading finished now* fill them; if loading mode was not used, type them there (required).
- **Blocks per packaged unit (v1.50):** buttons 1, 2 or 3 blocks per carton (per unit when the packaging has no carton) and *Other…* for any number.
- **Temperatures from photos (v1.50, HTML/web from v1.52):** a photo of a temperature display (set point, container temperatures, core temperatures, also in loading mode) is read; the value fills the field and is boxed in green on the photo. If the field already holds a different value it is kept and a message shows both; if nothing can be read, a message says so. The APK uses Google ML Kit on the phone. The HTML and web versions download the open-source Tesseract reader from jsDelivr the first time (about 6 MB, internet needed once), then keep it; without internet before that first download, a message asks to type the value. Seven-segment LCD digits are harder to read than printed text: check each value.
- **Quick buttons from earlier values (v1.54):** supplier, production plant, carrier, loading place, goods, country of origin, gross weight, recording time, inspected by, verified by, and on each lot the production plant, order no. and size show the last values entered as buttons under the field. A new value is remembered when you leave the field. Long-press a button, then tap *Remove*, to delete it (also for the remembered *Other…* values of species, form, grade and weight; the standard buttons stay).
- **Language display (v1.54):** on the language screen, *English + language* or *language only* (saves space). The PDF stays in English.
- **ĐENIS QR labels (v1.55):** scanning a lot label made by the ĐENIS QR label generator (ISO/IEC 15434 format 06) fills the lot directly: 1T → lot no., 16D → production date, K → order, 28P → species and form (WR/HG/HGT), 11Z → size, 10Z → quality grade (from Label Generator v1.46; "-" = no specific quality mark, chosen on purpose; no 10Z = quality not filled), 20Z (else 12Z) → production plant, 7Q → net weight per unit (bundle label: 7Q ÷ Q). Checks shown before *Apply*: errors for missing 28P/1T/16D/4L, invalid dates, expiry before production, expired product, unknown country code; warnings when 4L differs from the shipment origin, 14Z differs from this container, or another lot has the same lot no. + production date. A label that does not end with RS EOT gives a warning (possibly cut off). Other label data (expiry, scientific name, catch area, max. temperature, country as code + name, custom fields 23Z+…) is shown but not stored. Text forms `<RS>`, `{GS}`, `[EOT]`, `␞` and `|` as separator are accepted.
- **Setup (v1.58):** the ⚙ button in the header (also on the welcome screen) opens the setup page.
  - *Your usual entries*: for supplier, production plant, carrier, loading place, goods, country of origin, gross weight, set temperature, transport time, recording time, inspected by and verified by, enter the usual values once. Each field is set to **Always the same** (the ★ value is prefilled in every new inspection; tap another value to use it instead; in the inspection the field has no buttons, only a ▾ list to change it, or a new value can be typed) or **Change often / choose** (all values, up to 12, shown as buttons under the field; long-press to delete). The values are the same list as the quick buttons, so long-press still removes one in the inspection.
  - Every field and button group in Setup has its own explanation (what it means, when to make it constant), in all 10 languages.
  - *Default buttons*: select a button only when the answer is always the same (it becomes a constant, preselected); leave the row on **Varies** when it changes from one container to another. Every button choice of step 1 (product form, packaging, stacking, bundle type, pallet material, compliance checks) and step 3 (except clock sound) can get a usual answer, preselected in every new inspection.
  - *Fill the current inspection now* applies the Keep values and default buttons to the empty fields of the inspection in progress.
  - Settings stay on the phone (`cilc_setup` and `cilc_hist` in local storage). **Backup:** *Export setup* saves them to `DENIS_CILC_setup_YYYY-MM-DD.json` (Downloads); *Import setup* loads such a file (values are merged with the phone's own quick buttons). The date of the last backup is shown. When the app opens with no setup at all (new phone, data cleared), it offers *Import setup* on the welcome screen and in a banner.
  - In the browser and web versions (not the APK, not an iPhone Home Screen app), Setup warns that clearing the browser's *Cookies and site data* erases the setup, and recommends a backup file.
- **Mandatory fields highlighted (v1.58):** required fields still empty (stacking, supplier, container, seal, date, set / pre-cooling / door-closing / return-air temperatures, stuffing start and end, result, inspected by) have an orange bar and background, and so do unanswered button choices (Yes / No checks, packaging, stacking, result…; hidden or disabled ones excepted); required photos get an orange ring, and each step number shows how many are left. The highlight disappears as soon as the field is filled.
- **History (v1.67):** the 🕘 button in the header lists the previous inspections kept on the phone (container, date, supplier, result, lots). For each: *Share PDF* / *Save PDF* (the last PDF made for it), *Reopen* (to view or correct it; the current inspection goes to History in its place) and *Delete*. An inspection goes to History when a new one is started. Setup sets how many are kept (Off, 5, 10 by default, 20 or 50); the oldest is removed automatically. Records, photos and PDFs stay in the phone's app storage (IndexedDB), so they follow the same rules as the inspection in progress (see the storage notes).
- **Risk plan in loading mode (v1.69):** each bundle (or row, loose) shows a badge: **Required: core °C + photo** (orange, with the temperature box and camera ringed), **Optional**, **Photo of this reading needed**, or **✓ Done**. The plan follows the temperature risk level set in Setup and updates as readings are entered:
  - **A** (3 readings): one bundle at the reefer end (row 1), one in the middle of the container and one at the doors (last row). A zone is covered by any reading in it, so the requirement disappears if the reading is taken elsewhere in that zone.
  - **B** (6 readings): 6 bundles spread evenly from the reefer end to the doors, alternating left and right (loose: 6 rows). Once 6 readings exist, the rest is optional.
  - **C**: every bundle (or every row).
  - Every reading needs its photo (thermometer display + product label). *Next row* asks for confirmation when this row still misses a required reading or photo.
- **Demo mode (v1.57):** *Try the demo* on the welcome screen, or in *Start a new inspection*, opens an example inspection already filled in (2 lots, 10 rows of pallets, one non-conformity, temperatures) with a guide card at the top of each step, in the chosen language. The user's own inspection is kept aside and comes back with *Exit demo*; nothing typed in the demo is saved to it or to the quick buttons. A PDF made in demo mode is named `DEMO_…` and carries a large DEMO watermark on every page.
- **Next container:** after the PDF is made, *Next container of this shipment* starts the next one with shipment, lots, booking and packing details kept.
- **Record fingerprint:** page 1 of the PDF shows the SHA-256 fingerprint of the complete embedded record (which includes each photo's own fingerprint), also as a QR code and in the PDF keywords. The import tool recomputes it: *verified*, *altered* (high alert) or *no fingerprint* (older app). It proves the data was not edited after the PDF was made; it cannot prove what happened before (that needs direct upload to a server, planned later).
- **Edit history:** container, seal, recorder serial, set point and air temperatures, stuffing times, result and every core temperature are watched. A change made more than 2 minutes after the first entry is logged (old value, new value, time), printed on the details page of the PDF, stored in `report.edit_history` and raised as an alert by the import tool.

## Camera (scan + photo)
The seal number, the thermorecorder serial number and each lot have **one scan button** (camera with a QR code). It first shows *What to scan* with a small drawing, then opens the camera. The result is always the same: a VGA photo (640 px) of the whole frame with the code circled in green, stored on that field, plus the data read from the code (seal and serial fill their field; a lot label opens the window to assign each part of the code). If no code is found, the photo is still kept and the number can be typed.
In the **iPhone web app** (HTTPS) and the **Android APK** the live camera view is used, with the green frame following the code; allow the camera once. Opening the **standalone HTML as a local file** on a phone blocks the live view (browser security for local files): the phone's normal camera opens instead, and the photo is processed the same way when you come back to the app.

## Protecting the app
`protect.py` turns the app's own code into one dense, mangled, comment-free blob and adds a copyright notice, so the shared HTML is hard to read, copy or modify. Always run it after `build.py`, before committing or building the APK; the shipped `assets/index.html` should be the protected version.

A web page must give the browser code it can run, so client-side code **cannot be truly encrypted** — a determined person can always recover a working copy. Protection here raises the bar against casual copying and "reload-and-edit", not against a determined reverse-engineer. Your real protection is: the signed APK (compiled, not shipped as source), the copyright notice, and keeping the readable `web-src/` source private. Do not hand the readable source to anyone you would not trust with the app.

The same `index.html` also runs in a phone browser (Chrome) without installing anything, useful for testing.

## iPhone (and anyone without the APK)
iPhones cannot install an APK, so iPhone users use the same app as a web app. There is one version for everyone: the same `index.html` runs in the Android app, in Chrome and in Safari on iPhone.

**Publish it once (free, GitHub Pages):** push this folder to GitHub, then in the repository *Settings → Pages → Source* choose **GitHub Actions**. The workflow `.github/workflows/web-app.yml` publishes the app with the files in `web/` (offline cache, icon). The link is `https://<account>.github.io/<repository>/`; send it to the iPhone users.

**On the iPhone:** open the link in **Safari** → Share button → **Add to Home Screen**. The DENIS icon then opens the app full screen, and it works offline after the first opening. Photos (camera or library) and the form are kept on the phone as with Android.

Do not send the .html file itself to iPhone users: an .html file opened from WhatsApp, Mail or the Files app shows in a preview window where the camera and file saving do not work.

On iPhone, **Create PDF** does not download the files automatically: tap **Share PDF**, then **Save to Files**, WhatsApp, Mail…

If an iPhone photo cannot be read, the app says so and suggests *Settings → Camera → Formats → Most Compatible*.

When `index.html` changes, also change `VERSION` in `web/sw.js` so phones load the new version.

---
This document is the property of Maison Denis. All rights reserved.

## Version history
The app was numbered **202610.xx** during its first builds (October 2026), then **v1.29** onward, adding 0.01 for every change. The data schema (see `DATA_FORMAT.md`) changes only when the record structure changes.

| Version | What changed |
|---|---|
| 202610.xx | First builds. The paper checklist (Appendix C) becomes a step-by-step phone app: shipment, container condition with non-conformities marked on 7 container drawings, temperature and thermorecorder, lots, loading plan (Appendix D) with core temperatures, other photos, result and sign-off, review. One PDF report with the full record embedded as `cilc-data.json`; photos at the camera-icon fields; English plus a second language (French, Spanish, Arabic, Korean, Japanese, Chinese, later Russian, Portuguese and Dutch); welcome screen and "Before loading: good to know"; barcode scan of lots, seal and recorder serial; ISO 6346 check digit on the container number. |
| 202610.28 | Shipment follow-up: inspection ID, booking no., container x of y in the shipment, quantity and net weight taken from the loading plan or typed (schema 7); *Start a new inspection* with *next container of this shipment*. |
| v1.29 | New numbering. Product form (BQF / IQF), packaging and blocks per packaged unit on the shipment; packing becomes optional free text (schema 8). |
| v1.30 | Stuffing that ends after midnight is counted correctly (`stuffing_end_next_day`). |
| v1.31 | Temperature deviation above −14 °C flags the report and the loading plan **BY-PASS FIFO** (schema 9). |
| v1.32 | Compact **loading mode**: one row at a time, both bundles on screen. |
| v1.38 | Grade / quality per lot (schema 10). |
| v1.41 | One button to scan a label and keep its photo; the lot label photo is stored (schema 11). |
| v1.42 | Field tools: photo check (blur, exposure) with *Retake / Keep*; photo stamp (field, container, date, time, GPS); number reading without a barcode in the APK (Google ML Kit); NFC logger serial; voice remarks; sunlight and glove mode; next container of the same booking; SHA-256 record fingerprint with QR code on page 1; edit history printed in the PDF; update check and old-copy warning (schema 12). |
| v1.43–1.44 | Fast lot entry: buttons for species (Sardine, Mackerel), form (WR, HG, HGT), grade (P, A, B, C) and net weight per unit (10, 12, 12.5, 15, 20 kg), with *Other…* values remembered as new buttons. Loading mode shows one line per lot with its units, and lot / bundle / container totals. |
| v1.45 | *Invoiced* net weight per unit, and an optional **labelled weight per unit for each bundle**, entered at loading (schema 13). |
| v1.46 | Small "units" caption under each units box in loading mode. |
| v1.47 | Loading mode layout made consistent: same control height, aligned left and right columns, same temperature box size. |
| v1.48 | Lot form: production plant first; the labelled-weight tick only appears under *Other…*. |
| v1.49 | Stuffing start / end moved to step 7, before *Inspected by*; filled by *Start loading now* (now the first button of loading mode) and *Loading finished now*, typed otherwise. |
| v1.50 | Blocks per packaged unit as buttons (1, 2, 3, *Other…*). Temperatures read from photos of the display in the APK, boxed in green on the photo, with a message when nothing can be read. |
| v1.51–1.52 | Temperature reading in the HTML and web versions (open-source Tesseract reader, downloaded once, about 6 MB). |
| v1.53 | Messages are always visible above loading mode; better reading of red LED digits; remembered-value chips no longer squeeze the input. |
| v1.54 | Quick buttons from earlier values on the shipment, lot and sign-off fields, removed by long-press; language display *English + language* or *language only*. Web app on GitHub Pages for iPhone. |
| v1.55 | Reads ĐENIS QR labels (ISO/IEC 15434 format 06) from the label generator in the lot scan, with label checks (errors and warnings) before *Apply*. |
| v1.56 | Old paper-form references removed from the app, the PDF and the record (form number, revision, prepared / approved by); the PDF header now shows the app version and data schema. README with this version history. |
| v1.57 | Demo mode with a step-by-step guide in all 10 languages (example inspection, own inspection kept aside, PDF watermarked DEMO). Fixed the colour of the BY-PASS FIFO box border in the PDF. |
| v1.58 | Setup page: usual entries per field with *Keep* (prefilled) or *Choose* (buttons), default buttons for steps 1 and 3, fill the current inspection. Mandatory empty fields and photos highlighted in orange, with a count on each step number. |
| v1.59 | Setup page shows the field names grouped by step (1/8, 3/8, 7/8). Unanswered button choices are highlighted in orange like the mandatory fields, and counted on the step numbers. |
| v1.60 | Setup: explanation under every field and button group; explicit *Varies* option and Constant / Varies status for each default button. Country of origin with autocomplete (type the first letters; several countries separated by commas), in the inspection and in Setup. |
| v1.61 | Fix: Setup entry buttons showed numbers (0, 1, 2…) instead of the values; the same bug could also turn quick buttons and the photo × button into numbers after a language change. |
| v1.62 | Setup: stacking pictures (palletised / loose) to pick the default; rows that do not apply with the chosen constants are greyed out and cleared (loose stacking: bundle type, pallet material, ISPM 15, slip sheets; not pallet: pallet material, ISPM 15; plastic pallets: ISPM 15; not slip sheet: slip sheets; tote: 25 kg). Selected stacking picture easier to read. |
| v1.63 | Setup backup: export / import file, last backup date, restore offer when the app opens empty; warning about clearing browser data in the browser versions. |
| v1.64 | ĐENIS label scan follows Label Generator v1.46: quality grade (10Z) fills the lot grade; warning when the label does not end with RS EOT; country shown as code and name. |
| v1.65 | Setup modes renamed *Always the same* and *Change often / choose*. Fields set to *Always the same* show no buttons in the inspection, only a ▾ list (or type a new value); back to *Change often / choose* brings the buttons back. |
| v1.66 | Lots (step 4) shown one at a time with a tab per lot (colour, number, lot no.) and a ＋ tab to add one. Temperature risk exposure level moved to Setup (A / B / C, "ask your Maison Denis representative"); the loading plan shows it read-only with a link to Setup. Blocks per packaged unit (1, 2, 3, other) added to Setup default buttons. |
| v1.67 | History: previous inspections (record, photos, PDF) kept on the phone, with share / save PDF, reopen and delete; number kept set in Setup. |
| v1.68 | Fix: loading mode (bundles and loose) was garbled since v1.66 (oval shape, lot names cut off) because the new lot tabs reused a style name of the loading-mode lot table. |
| v1.69 | Loading mode: required / optional core temperature + photo per bundle or row according to the risk level (A, B, C), updated live; confirmation before leaving a row with a missing required reading or photo. Confirmation windows now always appear in front of loading mode. |
| v1.70 | Layout checked automatically in all 10 languages, both language displays, on 320, 360, 390 and 412 px wide phones (every step, loading mode, Setup, History, welcome screen): header buttons no longer pushed off small screens; loading plan (step 5) no longer wider than the screen, temperatures no longer cut; loading-mode temperature box full width on phones up to 390 px; long Setup and result buttons wrap instead of overflowing. Review step could fail when a language without a translation was stored. |
| v1.71 | Quality grade: new button *– No mark* (stored as "-"), matching the label standard where 10Z = "-" means no specific quality mark; a scanned "-" selects it. |
| v1.72 | Lot form: lot no. first (full width, right under the scan button and focused when a lot is added), then production plant and order. |
| v1.73 | Steps in chronological order: 1 Shipment · 2 Before loading – container & pre-cooling (set point, pre-cooling, dock, curtain, new outside photos of the 4 sides, condition & non-conformities, security) · 3 Before loading – production lots · 4 Loading operation · 5 After loading – temperature control (door closing, truck release, transport, thermorecorder) · 6 Other photos · 7 Result & sign-off · 8 Review & PDF. Quantity and net weight moved from step 1 to the plan totals. Big green *Start loading now* button; while loading, a *Loading since …* bar with a red *Loading finished now* button, which then opens step 5. Data schema 14: `container_condition.exterior_photos`. |
| v1.74 | Outside photos merged into the container drawings: 📷 under each side, automatic container detection with 4 adjustable corners, perspective straightening, photo shown inside the drawing on screen and in the PDF; the separate photo card is gone. |
| v1.75 | Alignment: fields side by side now start their input boxes at the same height whatever the label length or language; front, back and interior drawings on one row at the same height, interior photo beside its explanation; the side-photo 📷 sits in the corner of each drawing. *Resume loading* button (green, with the start time) on the loading operation page once loading has started; after loading it shows the end time. Copyright notice (© 2026 Maison Denis – All rights reserved) on the welcome screen, in Setup, in the PDF footer and in the app file. |
