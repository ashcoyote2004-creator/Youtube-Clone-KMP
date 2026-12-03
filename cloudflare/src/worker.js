// Own video backend. No YouTube API, no Google keys.
// Serves a YouTube-v3-shaped JSON so the original KMP client models keep working.
import { VIDEOS, CHANNEL } from "./catalog.js";

const json = (o) => new Response(JSON.stringify(o), {
  headers: { "content-type": "application/json", "cache-control": "public, max-age=60" },
});

const videoItem = (v) => ({
  kind: "youtube#video", id: v.id,
  snippet: { publishedAt: v.publishedAt, channelId: CHANNEL.id, title: v.title,
    description: v.description, channelTitle: CHANNEL.title,
    thumbnails: { default: { url: v.thumbnail }, medium: { url: v.thumbnail }, high: { url: v.thumbnail } } },
  contentDetails: { duration: v.duration },
  statistics: { viewCount: String(v.views), likeCount: String(v.likes), commentCount: "0" },
});

export default {
  async fetch(req, env) {
    const url = new URL(req.url);
    const p = url.pathname;

    if (p.startsWith("/media/")) {
      const key = decodeURIComponent(p.slice(7));
      const v = VIDEOS.find((x) => x.id === key);
      if (env.MEDIA) {
        const obj = await env.MEDIA.get(key, { range: req.headers });
        if (!obj) return new Response("Not found", { status: 404 });
        const h = new Headers(); obj.writeHttpMetadata(h);
        h.set("accept-ranges", "bytes");
        return new Response(obj.body, { status: obj.range ? 206 : 200, headers: h });
      }
      return v ? Response.redirect(v.url, 302) : new Response("Not found", { status: 404 });
    }

    if (p.startsWith("/api/v1/")) {
      const route = p.slice(8);
      const q = (url.searchParams.get("q") || "").toLowerCase();
      if (route === "videos") {
        const ids = (url.searchParams.get("id") || "").split(",").filter(Boolean);
        const list = ids.length ? VIDEOS.filter((v) => ids.includes(v.id)) : VIDEOS;
        return json({ kind: "youtube#videoListResponse", items: list.map(videoItem) });
      }
      if (route === "search") {
        const list = VIDEOS.filter((v) => !q || v.title.toLowerCase().includes(q));
        return json({ kind: "youtube#searchListResponse", items: list.map((v) => ({
          kind: "youtube#searchResult", id: { kind: "youtube#video", videoId: v.id }, snippet: videoItem(v).snippet })) });
      }
      if (route === "channels") {
        return json({ kind: "youtube#channelListResponse", items: [{ id: CHANNEL.id,
          snippet: { title: CHANNEL.title, description: CHANNEL.description },
          statistics: { videoCount: String(VIDEOS.length), subscriberCount: "0", viewCount: "0" } }] });
      }
      if (route === "commentThreads") return json({ kind: "youtube#commentThreadListResponse", items: [] });
      return json({ items: [] });
    }
    return env.ASSETS.fetch(req);
  },
};
