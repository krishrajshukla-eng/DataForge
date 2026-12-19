# DhiTekhne — Development Queue (bacha hua kaam, kram se)

Ye queue isliye likhi hai taaki kuch bhool na jaye aur koi nakli daava na ho.
Usool har kaam par: free/open-source hi, legal hi push, copy/plagiarism bilkul nahi,
humanised, user pehle, web aur app barabar, production level.
Rating ka pakka mapdand: `Production-Rating-Rubric.md` (abhi 7.5/10).

## Pehle ye (saboot wale kaam — rating yahi se badhegi)

1. **Asal phone test (v1.8.0)**: ek-parda Welcome, Google G chinh, bot checker turant,
   9 section, News trending, Wanda gati/bhasha/awaaz, theme teeno, three-dots Settings,
   coding 50 / GATE 50, Owner login, profile/History. Jo toote, wahi pehle sahi ho.
2. **Website Google login asal test**: popup aur redirect dono raaste, register, unique
   username, ek hi account app + web. (Firebase Web app, Email/Google, authorized domain
   aur latest rules 2026-12-18 ko ho gaye hain.)
3. **App Check enforce**: pehle verified request metrics me dikhen, tabhi Cloud Firestore
   (aur istemal wali API) enforce ho. Usse pehle Firestore rules hi asal suraksha hain.
   "Firebase token invalid" dobara aaye to provider registration (reCAPTCHA site key /
   Play Integrity + release SHA-256) jaanchna hai.
4. **Asal student tester**: 20–30 student, unka feedback, jo feature asal me chale wahi
   aage badhe. Ye code se nahi hoga — owner ke saath milkar hoga.

## Phir ye (production majbooti)

5. **Naam tay, trademark jaanch baki**: 2026-12-19 ko naam **DhiTekhne** tay hua
   (Sanskrit Dhi + Greek Techne; purana naam DataForge bheed wala tha). Web jaanch me
   is naam ka koi app/company nahi mila, par ye trademark ka pakka daava nahi hai —
   IP India par asal trademark jaanch aur Play Store/domain jaanch abhi baki hai.
   Repo aur download file ka naam abhi DataForge hi hai taaki purane link na tootein.
6. **Cloudflare Worker deploy**: code repo `worker/` me taiyaar hai. Deploy owner ke
   Cloudflare account se hoga, Gemini key owner khud secret me dalega — key kabhi chat
   ya repo me nahi. Phir Worker URL website proxy + CSP me jod kar Wanda/premium-request
   asal test.
7. **Premium server jaanch**: account activation aa gaya hai — transaction ID jama
   karte hi 72 ghante provisional, jaanch ke baad poora mahina account par
   (`Premium-Auto-Activation.md`). Grahak badhne par Razorpay + signed webhook
   (Worker) se poora auto hoga; tab tak manual UPI ki jaanch owner ek tap se karega.
8. **AI seema aur majboot**: per-user quota server par (Worker ke baad), prompt suraksha,
   jawab ki lambai seema. Abhi web par cooldown + lambai seema aur app me timeout/token
   seema hai.
9. **Community suraksha**: research post/comment par report/block/moderation queue,
   spam seema. News jaanch queue aur bot checker pehle se hain.
10. **Firestore pagination**: abhi limit(50) hai; data badhne par page-dar-page lana.

## Content aur pehchan (har hafte thoda)

11. Quiz/notebook/topic content badhana, web-app ek hi content srot jahan ho sake.
    Ginati jitni asal ho, utna hi daava (abhi coding 50 + GATE 50 + quiz 24 = 124).
12. README saaf aur halka: screenshot, demo, architecture tasveer, feature checklist —
    bina badha-chadha daava.
13. Hindi/Hinglish shabdon ka vistaar, accessibility jaanch (contentDescription, contrast).
14. Store listing taiyaari (Play Store data-safety, privacy) — DhiTekhne naam se, trademark jaanch ke baad.
15. PPT / research paper / report / patent / publish: owner ke kehne par agle saal,
    taiyaari document `PPT-Research-Patent-Ready.md` me hai. Bina asal user ankde ke
    koi number nahi likha jayega.

## Nigrani jo pehle se taiyaar hai (owner ki sem taiyaari, no disturbance)

- News roz jaanch, Wanda har 6 ghante, har 4 din poori jaanch, har hafte nayi
  technology/course discovery aur app dekh-bhaal — chup chaap, sirf badi kharabi par
  owner ko khabar.
