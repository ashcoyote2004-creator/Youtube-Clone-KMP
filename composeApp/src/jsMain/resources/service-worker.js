const CACHE_NAME = 'app-cache-v2';
const assetsToCache = [
  '/',
  '/index.html',
  '/manifest.json',
  '/favicon.png',
  '/youtube_color_icon.xml',
];

self.addEventListener('install', (event) => {
  event.waitUntil(
    caches.open(CACHE_NAME).then((cache) => {
      return cache.addAll(assetsToCache);
    })
  );
});

self.addEventListener('fetch', (event) => {
  // Runtime config must never be served stale.
  if (new URL(event.request.url).pathname === '/config.js') { return; }
  event.respondWith(
    caches.match(event.request).then((response) => {
      return response || fetch(event.request);
    })
  );
});

self.addEventListener('activate', (event) => {
  event.waitUntil(
    caches.keys().then((keyList) => {
      return Promise.all(
        keyList.map((key) => {
          if (key !== CACHE_NAME) {
            return caches.delete(key);
          }
        })
      );
    })
  );
});
