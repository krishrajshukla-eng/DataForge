# Technical & Security Audit — DhiTekhne (sankshep)

## Majbooti
- Android: Kotlin/Compose, Firebase Auth/Firestore, App Check, signed release, CI test+lint+build.
- Privacy: AI sawal ka text log nahi hota, Delete My Data hai, PRIVACY.md hai.
- Web: static GitHub Pages, koi server kharcha nahi, DSA progress local.
- Secrets GitHub Actions secrets me; keystore owner ke paas, kabhi share nahi.

## Khatre aur kaam baaki
1. Firebase console: naye Firestore rules publish + App Check enforce owner ko karna hai.
2. Web sign-in: Firebase web config nahi hai, isliye web par asal account login abhi nahi; imaandar sign-in section + export/import sync hai.
3. AI quota/rate limit: app me per-user seema aur Wanda proxy (Cloudflare Worker code taiyaar, deploy owner account se) baaki.
4. Firestore queries par limit/pagination, XP dohraane se rok — agla hardening kaam.
5. CSP header web par joda gaya; Wanda/fonts/DSA asal browser me jaanchna baaki.
6. .github/workflows integration se push nahi hota; deploy-pages workflow browser/user ke haath se lagega.
7. Tests: unit tests hain; UI/accessibility/Lighthouse asal device par jaanch baaki.

## Lambe samay ke niyam
Har change: branch + PR + CI green + dono surface (app/web) jaanch. Koi shortcut nahi, koi nakli vaada nahi.
