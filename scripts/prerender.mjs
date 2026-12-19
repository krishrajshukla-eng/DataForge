// Pre-renders docs/index.html (JS-built sections) into dist/index.html so crawlers and
// link previews see real content. Run: node scripts/prerender.mjs
import { JSDOM, VirtualConsole } from "jsdom";
import fs from "node:fs";
import path from "node:path";

const src = path.resolve("docs");
const out = path.resolve("dist");
fs.rmSync(out, { recursive: true, force: true });
fs.cpSync(src, out, { recursive: true });

let html = fs.readFileSync(path.join(src, "index.html"), "utf8");
const errors = [];
const vc = new VirtualConsole();
vc.on("jsdomError", (e) => errors.push(String(e.message || e)));
// Fetch top news headlines from official RSS feeds at build time (headline,
// source, date, official link only — article text is never copied).
const FEEDS = [
  ["AI Launch", "Gadgets 360", "https://feeds.feedburner.com/gadgets360-latest"],
  ["AI Launch", "Google AI Blog", "https://blog.google/technology/ai/rss/"],
  ["Trading", "Economic Times Markets", "https://economictimes.indiatimes.com/markets/rssfeeds/1977021501.cms"],
  ["Trading", "Livemint Markets", "https://www.livemint.com/rss/markets"],
  ["Business", "BBC Business", "https://feeds.bbci.co.uk/news/business/rss.xml"],
  ["Business", "India Today", "https://www.indiatoday.in/rss/home"],
  ["Technology", "BBC Technology", "https://feeds.bbci.co.uk/news/technology/rss.xml"],
  ["Technology", "Economic Times Tech", "https://economictimes.indiatimes.com/tech/rssfeeds/13357270.cms"],
  ["Engineering", "IEEE Spectrum", "https://spectrum.ieee.org/rss/fulltext"],
  ["Engineering", "PIB", "https://pib.gov.in/RssMain.aspx?ModId=6&Lang=1&Regid=3"],
  ["Finance", "Economic Times Economy", "https://economictimes.indiatimes.com/news/economy/rssfeeds/1373380680.cms"],
  ["Finance", "BBC World", "https://feeds.bbci.co.uk/news/world/rss.xml"],
];
function decodeEntities(t) {
  return t.replace(/<!\[CDATA\[([\s\S]*?)\]\]>/g, "$1")
    .replace(/&amp;/g, "&").replace(/&lt;/g, "<").replace(/&gt;/g, ">")
    .replace(/&quot;/g, '"').replace(/&#39;|&apos;/g, "'").replace(/<[^>]+>/g, "").trim();
}
async function fetchNews() {
  const items = [];
  await Promise.all(FEEDS.map(async ([cat, source, url]) => {
    try {
      const res = await fetch(url, { headers: { "user-agent": "Mozilla/5.0 DhiTechne" }, signal: AbortSignal.timeout(15000) });
      if (!res.ok) { console.warn("feed failed", source, res.status); return; }
      const xml = await res.text();
      const blocks = xml.split(/<item[\s>]/).slice(1, 16);
      for (const b of blocks) {
        const title = decodeEntities((b.match(/<title>([\s\S]*?)<\/title>/) || [])[1] || "");
        const link = decodeEntities((b.match(/<link>([\s\S]*?)<\/link>/) || [])[1] || "");
        const date = decodeEntities((b.match(/<pubDate>([\s\S]*?)<\/pubDate>/) || [])[1] || "").slice(0, 25);
        if (title && link.startsWith("http")) items.push({ cat, source, title, url: link, date });
      }
    } catch (e) { console.warn("feed error", source, String(e)); }
  }));
  // Dedupe by title, then pick round-robin across categories so a
  // high-volume feed cannot push a whole category (e.g. Engineering)
  // out of the top 100. Within each category, newest first.
  const seen = new Set(); const uniq = [];
  for (const it of items) { if (!seen.has(it.title)) { seen.add(it.title); uniq.push(it); } }
  const byCat = new Map();
  for (const it of uniq) {
    if (!byCat.has(it.cat)) byCat.set(it.cat, []);
    byCat.get(it.cat).push(it);
  }
  for (const list of byCat.values()) list.sort((a,b)=>(Date.parse(b.date)||0)-(Date.parse(a.date)||0));
  const out = [];
  let added = true;
  while (out.length < 100 && added) {
    added = false;
    for (const list of byCat.values()) {
      if (list.length && out.length < 100) { out.push(list.shift()); added = true; }
    }
  }
  out.sort((a,b)=>(Date.parse(b.date)||0)-(Date.parse(a.date)||0)); return out;
}
const news = await fetchNews();
console.log("News headlines fetched:", news.length);
html = html.replace('<script type="application/json" id="news-data">[]</script>',
  '<script type="application/json" id="news-data">' + JSON.stringify(news).replace(/</g, "\\u003c") + "</" + "script>");
const dom = new JSDOM(html, {
  runScripts: "dangerously",
  pretendToBeVisual: true,
  url: "https://krishrajshukla-eng.github.io/DataForge/",
  virtualConsole: vc,
  beforeParse(window) {
    // JSDOM lacks some browser APIs the page uses at startup; stub them so
    // prerendering does not fail. These only affect the build-time snapshot.
    window.matchMedia = (query) => ({
      matches: false,
      media: query,
      onchange: null,
      addListener() {},
      removeListener() {},
      addEventListener() {},
      removeEventListener() {},
      dispatchEvent: () => false,
    });
    window.IntersectionObserver = class {
      observe() {}
      unobserve() {}
      disconnect() {}
      takeRecords() { return []; }
    };
    window.ResizeObserver = class {
      observe() {}
      unobserve() {}
      disconnect() {}
    };
    window.scrollTo = () => {};
    // JSDOM has no fetch; the page's live-news refresh would throw
    // "fetch is not defined" and fail the whole deploy. Reject quietly:
    // the build-time headlines embedded above are what the snapshot shows.
    window.fetch = () => Promise.reject(new Error("fetch unavailable during prerender"));
  },
});
await new Promise((r) => setTimeout(r, 800));
const doc = dom.window.document;



// Remove runtime-only UI state that should not be frozen into the snapshot.
doc.querySelectorAll("#wanda-messages > *").forEach((n) => n.remove());
const result = "<!DOCTYPE html>\n" + doc.documentElement.outerHTML;
const probes = ["#field-grid", "#coding-grid", "#dsa-list", "#path-stages"].map((q) => [q, (doc.querySelector(q)?.innerHTML || "").length]);
if (probes.some(([, n]) => n < 200) || errors.length) {
  console.error("Prerender check failed", probes, errors.slice(0, 5));
  process.exit(1);
}
fs.writeFileSync(path.join(out, "index.html"), result);
console.log("Prerendered OK", probes, (result.length / 1024).toFixed(0) + " KB");
// Page timers (Wanda/avatar/news refresh) would otherwise keep Node
// alive and hang the deploy job after a successful prerender.
dom.window.close();
process.exit(0);
