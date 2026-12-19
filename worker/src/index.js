// DhiTekhne API proxy (Cloudflare Worker): /chat (Gemini) and /premium-request (KV).
// Secrets never reach the browser. Set GEMINI_API_KEY with `wrangler secret put GEMINI_API_KEY`.

const SYSTEM_PROMPT =
  "You are Wanda, a warm, concise helper inside DhiTekhne, a free open-source learning site for engineering students. " +
  "Answer in the user's language (English, Hindi or Hinglish). Keep replies under 150 words. Be practical and honest; " +
  "do not invent facts about DhiTekhne features. Decline harmful requests.";

function cors(env, req) {
  const origin = req.headers.get("Origin") || "";
  const allowed = (env.ALLOWED_ORIGINS || "").split(",").map((x) => x.trim()).filter(Boolean);
  const ok = allowed.includes(origin);
  return {
    ok,
    headers: {
      "Access-Control-Allow-Origin": ok ? origin : allowed[0] || "",
      "Access-Control-Allow-Methods": "POST, OPTIONS",
      "Access-Control-Allow-Headers": "Content-Type",
      "Vary": "Origin",
    },
  };
}

const json = (obj, status, headers) =>
  new Response(JSON.stringify(obj), { status, headers: { "Content-Type": "application/json", ...headers } });

// Simple per-IP limiter (KV is eventually consistent, so this is a soft limit).
async function limited(env, req, bucket, max) {
  if (!env.KV) return true; // fail-closed: KV bina rate-limit nahi, to rok do
  const ip = req.headers.get("CF-Connecting-IP") || "unknown";
  const key = `rl:${bucket}:${ip}:${Math.floor(Date.now() / 60000)}`;
  const n = parseInt((await env.KV.get(key)) || "0", 10);
  if (n >= max) return true;
  await env.KV.put(key, String(n + 1), { expirationTtl: 120 });
  return false;
}

export default {
  async fetch(req, env) {
    const c = cors(env, req);
    if (req.method === "OPTIONS") return new Response(null, { status: 204, headers: c.headers });
    if (req.method !== "POST") return json({ error: "Method not allowed" }, 405, c.headers);
    if (!c.ok) return json({ error: "Origin not allowed" }, 403, c.headers);

    const url = new URL(req.url);
    let body;
    try {
      const raw = await req.text();
      if (raw.length > 8000) return json({ error: "Too large" }, 413, c.headers);
      body = JSON.parse(raw);
    } catch {
      return json({ error: "Bad JSON" }, 400, c.headers);
    }

    if (url.pathname === "/premium-request") {
      // UPI bhugtan ke baad user transaction ID bhejta hai; owner jaanch karke
      // premium sakriya karta hai. Ye auto-payment nahi hai.
      const email = String(body.email || "").trim().toLowerCase();
      const txn = String(body.transactionId || "").trim();
      const plan = String(body.plan || "").trim();
      if (!/^[^\s@]+@[^\s@]+\.[^\s@]{2,}$/.test(email) || email.length > 120) return json({ error: "Invalid email" }, 400, c.headers);
      if (!/^[A-Za-z0-9-]{6,40}$/.test(txn)) return json({ error: "Invalid transaction id" }, 400, c.headers);
      if (!["premium", "pro"].includes(plan)) return json({ error: "Invalid plan" }, 400, c.headers);
      if (await limited(env, req, "pr", 5)) return json({ error: "Slow down" }, 429, c.headers);
      const existing = await env.KV.get(`premium-txn:${txn}`);
      if (existing) return json({ error: "Transaction already submitted" }, 409, c.headers);
      await env.KV.put(`premium-txn:${txn}`, JSON.stringify({ email, txn, plan, at: new Date().toISOString(), status: "pending-owner-review" }));
      return json({ ok: true, status: "pending-owner-review" }, 200, c.headers);
    }

    if (url.pathname === "/chat") {
      if (!env.GEMINI_API_KEY) return json({ error: "Not configured" }, 503, c.headers);
      if (await limited(env, req, "chat", 12)) return json({ error: "Slow down" }, 429, c.headers);
      const msgs = Array.isArray(body.messages) ? body.messages.slice(-8) : [];
      const contents = msgs
        .filter((m) => m && (m.role === "user" || m.role === "assistant") && typeof m.content === "string")
        .map((m) => ({ role: m.role === "assistant" ? "model" : "user", parts: [{ text: m.content.slice(0, 1000) }] }));
      if (!contents.length || contents[contents.length - 1].role !== "user") return json({ error: "Bad messages" }, 400, c.headers);

      const model = env.GEMINI_MODEL || "gemini-2.5-flash";
      const r = await fetch(`https://generativelanguage.googleapis.com/v1beta/models/${model}:generateContent`, {
        method: "POST",
        headers: { "Content-Type": "application/json", "x-goog-api-key": env.GEMINI_API_KEY },
        body: JSON.stringify({
          systemInstruction: { parts: [{ text: SYSTEM_PROMPT }] },
          contents,
          generationConfig: { maxOutputTokens: 400, temperature: 0.6 },
        }),
      });
      if (!r.ok) return json({ error: "Upstream error" }, 502, c.headers);
      const data = await r.json();
      const reply = (data.candidates?.[0]?.content?.parts || []).map((p) => p.text || "").join("").trim();
      if (!reply) return json({ error: "Empty reply" }, 502, c.headers);
      return json({ reply }, 200, c.headers);
    }
    return json({ error: "Not found" }, 404, c.headers);
  },
};
