// Pre-renders docs/index.html (JS-built sections) into dist/index.html so crawlers and
// link previews see real content. Run: node scripts/prerender.mjs
import { JSDOM, VirtualConsole } from "jsdom";
import fs from "node:fs";
import path from "node:path";

const src = path.resolve("docs");
const out = path.resolve("dist");
fs.rmSync(out, { recursive: true, force: true });
fs.cpSync(src, out, { recursive: true });

const html = fs.readFileSync(path.join(src, "index.html"), "utf8");
const errors = [];
const vc = new VirtualConsole();
vc.on("jsdomError", (e) => errors.push(String(e.message || e)));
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
