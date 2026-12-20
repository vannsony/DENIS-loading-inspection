/* Offline cache for the DENIS inspection web app. Change VERSION when index.html changes, so phones fetch the new one.
   v1.94: the app runs from this cache; a new version is downloaded in the background and installed only when the
   user taps "Update now" in the app's message (the page then sends "skipWaiting"). */
const VERSION = "cilc-1.94";
const FILES = ["./", "index.html", "manifest.webmanifest", "icon-192.png", "icon-512.png", "apple-touch-icon.png"];
self.addEventListener("install", e => {
  e.waitUntil(caches.open(VERSION).then(c => c.addAll(FILES.map(u => new Request(u, { cache: "reload" })))));
});
self.addEventListener("message", e => { if (e.data === "skipWaiting") self.skipWaiting(); });
self.addEventListener("activate", e => { e.waitUntil(caches.keys().then(k => Promise.all(k.filter(n => n !== VERSION).map(n => caches.delete(n)))).then(() => self.clients.claim())); });
self.addEventListener("fetch", e => {
  if (e.request.method !== "GET") return;
  const u = new URL(e.request.url);
  if (u.origin !== location.origin) return;
  /* version check: always the network */
  if (u.pathname.endsWith("/version.json")) return;
  /* the app itself: the installed version (cache first), the network only if it is not cached yet */
  const app = e.request.mode === "navigate" || FILES.some(f => f !== "./" && u.pathname.endsWith("/" + f));
  if (app) {
    e.respondWith(caches.match(e.request, { ignoreSearch: true }).then(r => r || (e.request.mode === "navigate" ? caches.match("index.html") : null))
      .then(r => r || fetch(e.request).then(n => { const c = n.clone(); caches.open(VERSION).then(x => x.put(e.request, c)); return n; })));
    return;
  }
  e.respondWith(fetch(e.request).then(r => { const c = r.clone(); caches.open(VERSION).then(x => x.put(e.request, c)); return r; })
    .catch(() => caches.match(e.request, { ignoreSearch: true })));
});
