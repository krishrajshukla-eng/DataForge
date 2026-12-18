# DataForge Wanda Proxy (Cloudflare Worker)

Code taiyaar hai, deploy owner ke Cloudflare account se hoga — abhi blocked hai, koi key chat me mat bhejo.

Kaam:
- `POST /chat` — Wanda ke liye Gemini proxy, API key browser me nahi jaati, per-IP rate limit hai.
- `POST /premium-request` — UPI bhugtan ke baad transaction ID + email + plan KV me `pending-owner-review` sthiti me rakhta hai. Owner jaanch karke premium sakriya karega. Ye auto-payment nahi hai; Razorpay grahak badhne par judega.

Deploy (owner, apne account se):
1. `npx wrangler kv namespace create DATAFORGE_KV` — mili ID `wrangler.toml` me daalo.
2. `npx wrangler secret put GEMINI_API_KEY` — key wahi daalo, chat/repo me kabhi nahi.
3. Model naam deploy se pehle Google ke dastavej se verify karo (`GEMINI_MODEL` var).
4. `npx wrangler deploy`, phir website me proxy URL jodo aur CSP connect-src me wo origin jodo.
