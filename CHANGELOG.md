# Changelog

All notable changes to **DhiTekhne** (pehle DhiTekhne) are documented in this file. Purani entries me purana naam itihaas ke roop me rakha hai.

## [Unreleased]

## [2.0.2] - 2026-12-19

- **Official login page (web)**: Sign in ab alag saaf login page (`login.html`) kholta hai — ek hi Google button, email login/register, password dikhao/chhupao, saaf captcha (tick + sum, naya sum), teen bhasha (English/Hinglish/भाषा). Pehle modal me do Google button aur lamba form tha.
- **`auth/internal-error` sahi kiya**: redirect result ab sirf tab jaancha jata hai jab humne khud Google redirect bheja ho (har load par jaanchne se nakli internal-error dikhta tha); Google popup band/block/internal-error par official Google page wala redirect raasta ek baar apne aap try hota hai; page ki suraksha setting (CSP) me Google redirect form ki anumati jodi gayi, jo pehle roki ja rahi thi. Domain Firebase me anumati wala na ho to saaf sandesh milta hai ki owner ko kaun sa domain jodna hai — email login tab bhi chalta hai. **Owner ka kadam baki hai: Firebase Authentication ke authorized domains me `dhitekhne.pages.dev` jodna hoga, warna us domain par Google login Firebase rokega.**

## [2.0.1] - 2026-12-19

- **Payment page alag (web + app)**: Plans page par ab coupon/payment/QR nahi dikhte. Plan chuno aur click karo — alag payment page khulta hai; coupon, bhugtan ka tareeka, 10-minute QR aur transaction ID jama karna sirf usi payment page par hai. Payment page band karne par QR bhi band ho jata hai. Keemat, coupon chhoot (₹149/₹399), UPI rakam aur Razorpay DEMO pehle jaise hi hain.


## [2.0.0] - 2026-12-19

- **Ek baar me login (web + app)**: web par Google sign-in ab har device par pehle popup se khulta hai (phone par redirect pehle tha, wahi atak raha tha); Firebase taiyaar hone se pehle click karo to click yaad rehta hai aur taiyaar hote hi login apne aap aage badhta hai — doosra click nahi lagta. Profile save fail ho jaye to bhi asal login nahi rukta. Web par password reset bhi joda. **Owner ka ek kadam baki hai: Firebase Authentication ke authorized domains me `dhitekhne.pages.dev` jodna hoga, warna us domain par Google login Firebase rokega — code se ye setting nahi badalti.**
- **Alag-alag captcha sahi kaam kare**: web Welcome captcha aur login captcha ab alag hain (Welcome pass login captcha ko bypass nahi karta); app me Welcome aur AuthScreen captcha alag hain, tick aur sum kisi bhi kram me kar sakte ho, sahi jawab likhte hi jaanch poori. Dono jagah naya sum lene ka button hai.
- **Apna payment gateway — QR sirf Bhugtan karo par, 10 minute**: QR/UPI ID baar-baar nahi dikhte. Coupon + plan + tareeka chun kar "Bhugtan karo" dabao, tabhi chuni rakam (₹199/₹499, coupon par ₹149/₹399) band karke QR 10 minute ke liye sakriya hota hai, countdown dikhta hai aur samay poora hote hi QR khud band ho jata hai. Plan/coupon/tareeka badalte hi purana QR band — galat rakam ka QR kabhi nahi rehta. UPI app link me bhi wahi rakam bhari milti hai; naam KRISHRAJ SHUKLA jaanchne ki chetaavni saath hai. Card/Netbanking pehle jaisa saaf Razorpay DEMO hai.
- **Personal account pehle, app baad me (Insta jaisa)**: app me naya user naam, umar, email aur password (do baar, kam se kam 8 akshar) se account banata hai, tabhi app khulta hai. Google/email login ke baad bhi naam+umar poora hue bina app nahi khulta. **Password hamesha chhupa rehta hai — kabhi dikhaya, profile me save ya log nahi hota; wo sirf Firebase Auth ke paas surakshit hai, Google par Google ke paas rehta hai aur yahan manga hi nahi jata.** Umar sirf khud ke private profile me rehti hai. Nayi `firestore.rules` publish karni hongi taaki umar server profile me save ho.
- **Wanda naam lekar bulati hai**: login user ko Wanda naam se greeting karti hai — jaise "How are you, Wasim?" — web aur app dono par, chuni bhasha me. Naam na ho to aam greeting.
- **Profile photo / avatar (Telegram jaisa)**: Profile me gol avatar ke saath apni photo lagao, badlo ya hatao — web aur app dono par. Photo chhoti (256px) karke sirf khud ke account profile me rehti hai, isliye web par lagayi photo app me bhi dikhti hai; photo na ho to naam ke akshar wala avatar. Share karne par photo nahi jati. Nayi firestore.rules publish karni hongi taaki photo account me save ho.
- **Har field ke Telegram channel**: Help & Feedback me field-wise asal public Telegram link — Data Science (ODS.ai), AI/ML (KDnuggets), Python, GATE (Gate Smashers, GATE Wallah official, GO Classes), Coding (CodeChef official), Hackathon (WeMakeDevs), Jobs/Internships India. Har link jaanch kar diya gaya hai; ye channel DhiTekhne ke nahi hain, job ke liye paisa kabhi na dene aur official website par jaanchne ki chetaavni saath hai.
- **Login interface sudhaar**: web par Google button upar, Login/Register tab saaf, haal batane wali patti; app me Naya account/Login tab alag, naam-umar sirf account banate samay, password reset sirf Login me.

## [1.9.9] - 2026-12-19

- **Apna payment interface + Razorpay DEMO (web + app)**: coupon ke baad plan aur bhugtan ka tareeka chuno — keemat, chhoot aur kul rakam saaf dikhti hai. UPI asal hai. Card/Netbanking abhi saaf likha Razorpay DEMO hai: asal paisa nahi lagega, card jaankari yahan kabhi nahi li jati, demo se Premium sakriya nahi hota aur nakli purchase asal nahi dikhai jati. Purchase ki poori jaankari (plan, keemat, coupon, chhoot, kul rakam, tareeka, transaction ID) owner ko email karne ka button hai; asal purchase owner kataar me bhi dikhti hai. Asal card/netbanking aur apne aap email notification Razorpay account + webhook judne ke baad hoga.

## [1.9.8] - 2026-12-19

- **App interface video jaisa**: neela-narangi rang, safed background, gol card, har section ki rang-birangi tile aur neeli gradient patti. Asal kaam, login, premium aur bhasha waisa hi.

## [1.9.7] - 2026-12-19

- **Demo-video coupon (web + app)**: Plans me bhugtan se pehle coupon lagane ka box joda. Video wala code **DEMOVIDEO** lagane par Premium ₹199 ki jagah **₹149** (₹50 chhoot) aur Pro ₹499 ki jagah **₹399** (₹100 chhoot) lagta hai — nakli discount nahi, UPI button me asal kam rakam bhari milti hai aur plan card/select/QR caption par bhi kam keemat dikhti hai. Galat code par keemat nahi badalti aur saaf sandesh milta hai; coupon hatane par purani keemat wapas. Transaction ID jama karte samay request me coupon, chhoot aur asal keemat likhi jati hai taaki owner bhugtan jaanchte samay kam rakam dekh kar galat na samjhe (owner kataar me coupon dikhta hai). Firestore rules me sirf yahi do kam rakam manzoor hain, iske alawa koi kam rakam nahi chalegi; bina coupon wali request pehle jaisi hi hai. **Owner ko nayi firestore.rules ek baar publish karni hongi, tabhi coupon wali request jama hogi.** Teeno bhasha (English/Hinglish/भाषा) me coupon sandesh.

## [1.9.6] - 2026-12-19

- **Phone website hilna band**: desktop mode hata kar kisi section par click karne se website hilti thi. Wajahen sahi ki — section slide ka side-me-khisakna (translateX) hata kar halki fade rakhi, page scroll-snap band (ek samay par ek hi section dikhta hai, snap sirf jhatka deta tha), nav pill ko dikhane ke liye poori website ghumane wala scrollIntoView hata kar sirf nav patti ke andar turant scroll rakha (pill dikh raha ho to kuch nahi hota), active pill ka font-weight sthir rakha taaki chaudai badal kar baaki pill na khisakein, scrollbar aane-jaane se chaudai na badle iske liye scrollbar-gutter stable, aur section badalne par upar jaana ab turant hota hai (smooth animation se page hilta hua upar jaata tha). Header sthir rehta hai.

## [1.9.5] - 2026-12-19

- **Production audit fix**: three-dot Help & Feedback ab asal me khulta hai (hashchange), #demo aur About-the-name slide label sahi.
- **Premium suraksha**: purana format-code aur browser-storage se tools nahi khulte; sirf account entitlement (provisional/approved) se khulte hain. Offline Pack Pro-only daave se milaya.
- **Android email login**: email se login, password reset aur registration par email verification joda; raw Firebase error user ko nahi dikhta.
- **Sachche daave**: App Check abhi enforced nahi — site, privacy aur owner health report yahi kehte hain; owner kya dekh sakta hai privacy me saaf; "Trending" khabar daava hataya (tareekh kram hai); version screen asal BuildConfig dikhati hai.
- **Wanda**: "history/high" jaise sawal par greeting nahi, premium sawal par premium jawab pehle.
- **Delete My Data**: devices, apna review aur pending news bhi delete; fail hone par sign-out nahi hota. Log me email/UID nahi jata.
- Website link ab https://dhitekhne.pages.dev/ hai (Firebase authorized domain me ye domain jodna owner ka ek kadam baki hai, warna wahan Google login rukega).

## [1.9.4] - 2026-12-19

- **Hero saaf (Opensky screenshot review)**: naam-kahani box hero se hata kar neeche "About the name" me rakha, hero me ek line me saaf fayda aur "Start your first Field Lab" button, 3 benefit card, 3 step workflow, pricing saaf (Free ₹0 / Premium ₹199 / Pro ₹499), "Why trust us" (official srot, asal review jaanch ke baad, nakli testimonial/learner count/partner logo nahi, password log nahi), Refreshment ka matlab saaf samjhaya (padhai ke beech mann halka), LIVE NEWS ka maksad saaf, Wanda/AI Helper dhyaan na kheenche.
- **Opensky review sudhaar**: hero text halka (chhota, kam bhaari), Sign in aur Download button prominent (Download bhara hua, Sign in moti kinari ke saath), hero me asal user review ki saaf patti (jaanch ke baad hi review dikhta hai, nakli testimonial nahi — phone par poori chaudaai me), LIVE badge ab "LIVE NEWS" hai taaki maksad saaf ho (roz taaza khabar official srot se), aur Ask Wanda button chhota/halka kiya taaki dhyaan na kheenche (app me pulse band).
- **Phone sajawat sahi ki**: desktop mode hatane par phone me sab ek dusre par chadh raha tha. Web par phone header ab teen saaf pankti me hai — pehli me DhiTekhne + LIVE left aur three-dot sabse upar-dahine kone par, dusri me Sign in aur Download barabar size me, teesri me 8 section ek line me slide hote hue (pehla section kat-ta nahi). Wanda neeche-dahine kone par saaf rehti hai, uska panel phone ki chaudaai me fit hota hai aur footer uske peeche nahi chhupta. App me chhoti screen par top bar compact (logo/naam chhota, three-dot ki jagah surakshit), section patti left se slide hoti hai taaki pehle section katein nahi, aur Wanda button ke peeche content nahi chhupta.


## [1.9.3] - 2026-12-19

- **Header sajawat (screenshot hisaab se)**: Help & Feedback upar wali section patti se hataya kyunki wo three-dot list me hai hi — ab bache 8 section (Learn se Hackathon) beech me centralised ek hi line me hain, web + app dono par. DhiTekhne naam LIVE badge ke saath thoda bada karke aur left rakha. Sign in aur Download button ka size ek jaisa kiya. Three-dot sabse upar-dahine kone (endpoint) par hai — jaise Wanda neeche-dahine kone par rehti hai, waise hi three-dot upar. Help & Feedback section khud band nahi hua, three-dot se khulta hai.
- **Opensky review sudhaar**: form ke aas paas khaali jagah bhari (jawab-samay, bhejne se pehle ki salah, review-jaanch card), Sign in/Download halke taaki dhyaan na kheenchein, form validation (kam se kam 10 akshar) aur saaf confirmation, review section Help me upar dikhta hai, chhota halka text bada aur saaf, sirf asal testimonial (nakli nahi), jawab aam taur par 2–3 kaam wale din (pakka vaada nahi), FAQ search, aur LIVE badge header me saaf bada — web + app, teeno bhasha me.

## [1.9.2] - 2026-12-19

- **Header ek line me**: beech wala Fit button hataya (zoom ke − aur + button rahe, pasand yaad rehti hai). Help & Feedback ab dusri pankti me nahi jaata — Learn se Help & Feedback tak 9 section ek hi line me hain, phir Light, Sign in, Download, −, + aur last me three-dot. Header poori chaudaai leta hai taaki left-right khaali jagah kaam aaye; chhoti screen par line slide hoti hai, wrap nahi hoti.
- **Bas ek Profile option, settings usi ke andar**: upar bheed khatam — web header me Sign in, Download aur Profile (⋮), app top bar me sirf Profile (owner ke liye owner toggle alag). Profile par click karte hi andar saari settings: 🌐 Language (English / Hinglish / भाषा), zoom − / + (Fit button nahi), theme (Dark / Light / Eye Comfort / System) aur Settings, General, App History, Specification, Modification, Logo, Theme Setting section. Shuru (Welcome) par language select pehle jaisa hai; chuni bhasha Wanda samet poori site/app par laagu hoti hai aur yaad rehti hai.
- **Three-dot saaf list (WhatsApp jaisi)**: ⋮ dabane par seedhi list khulti hai — 👤 Profile, ⚙️ Settings, 🌐 Language / भाषा, 🔍 Zoom, 🎨 Theme, 🆘 Help & Feedback. Har option apni jagah kholta hai, web + app dono par.
- **Active login devices**: profile settings me dikhta hai account kis-kis device par login hai — device naam, platform (Android app/Web), last seen samay, aur "Ye device" nishan. Record sirf khud ke account me rehta hai, doosre user ko nahi dikhta. Imaandari: list un devices ki hai jahan is feature ke baad account khula hai; purane login apne aap nahi aate. Nayi `firestore.rules` publish karni hongi.
- **Welcome screen turant poori bhasha badle**: English chunte hi Welcome ki har line English (Legend ki line "A gift for mathematics", Tick wala note, greeting), भाषा par poori Hindi, Hinglish par Hinglish. Bhasha badalne ke baad badalti Legend line purani bhasha me reh jaati thi — wo galti sahi ki, rotation bhi chuni bhasha me chalta hai. App Welcome ke bot sandesh Hindi me bhi jode.

## [1.9.0] - 2026-12-19

- **AI Helper 91 agents**: Lovable, Bolt, v0, Claude Code, Muse, Google AI Studio, JetBrains AI Assistant, Grok, Microsoft Copilot, Google Lens, DeepL, Rytr, Sudowrite, Canva AI, Krea AI, Recraft, Figma AI, HeyGen, Synthesia, Luma Dream Machine, Google Veo, Speechify, Adobe Podcast, SciSpace, Connected Papers, ResearchRabbit, Otter.ai, Akkio, Google Colab apna DhiTekhne Wanda, Muse Noor, MonstarX, OpenAI, Omni aur Rush jode — har ek ka kaam, kab istemal karein, keemat (free/paid) aur official link, web + app dono par, teeno bhasha me. Claude ki detail bhi badhai (lambe document/code, likhna, analysis, coding).

- **Poora anuvaad, web + app**: bahar English chuno to andar poora professional English, Hinglish chuno to Hinglish (professional English shabd jahan sahi — Premium, Dashboard, Sign in), aur भाषा chuno to poori Hindi Devanagari me. Website par 1,532-entry dictionary + dynamic content (section, filter, modal, Wanda sujhav) bhi bhasha ke saath badalta hai; app me L10n system (2,174 dictionary keys) Welcome, Wanda aur Settings teeno jagah se sync hai aur pasand yaad rehti hai. DhiTekhne, Wanda, vyaktiyon ke naam, code aur takneeki naam (Python, GATE, DSA, UPI, Firebase) asal roop me rehte hain. News ki asal headline source ki bhasha me rehti hai, uske label chuni bhasha me. Imaandari: app ke 8 curriculum lesson ke lambe prose aur code examples abhi asal roop me hain.
- **Repo aur website ka naam DhiTekhne; download file ka rename baaki**: GitHub repository `krishrajshukla-eng/DhiTekhne`, website `https://krishrajshukla-eng.github.io/DhiTekhne/`. Android APK ke file-naam ka rename workflow update push hone aur agli release ke baad hoga — maujooda latest release (v1.8.0) ka APK asset abhi purane naam se hai, isliye saare download button/link latest release page (https://github.com/krishrajshukla-eng/DhiTekhne/releases/latest) par jaate hain aur wahan maujood APK asset par tap karke download hota hai; koi direct naye-naam-wali APK file ka link nahi diya gaya. Package ID aur saved-data keys wahi hain, isliye login/progress surakshit; andar ke class naam user ko dikhai nahi dete, ve nahi badle. Purana naam sirf itihaas (changelog, naam-kahani) me bacha hai.
- **Review section (asal, owner moderation)**: login user star + review de sakta hai (ek user, ek review), review pehle pending rehta hai, owner approve kare tabhi public list me dikhta hai; average asal approved reviews se. Web + app, teeno bhasha me. Nayi `firestore.rules` publish karni hongi.
- **News sab category me**: live feed ka pehla prayas ab rss2json se hota hai (allorigins par Trading/Business feed fail ho rahe the), Business ke liye India Today (access denied) ki jagah CNBC Business. Headline, source, date aur official link hi — khabar copy nahi.

## [1.8.0] - 2026-12-19

- **Naya naam DhiTekhne**: app aur website ka naam DhiTekhne se badal kar **DhiTekhne** rakha — Sanskrit **Dhi** (बुद्धि, wisdom) + Greek **Techne** (kala aur kaushal), saath me Hindi **Marg** (raasta), Japanese **Kaizen** (roz thoda sudhaar) aur French **Lumière** (roshni). Tagline: *buddhi aur kaushal se apna raasta banao, roz sudhro, roshni ki taraf badho.* Naya DT logo (web, app icon, README) aur naam ki kahani website ke hero, README aur app ke Logo/Welcome hisse me.
- **Purane link surakshit (us samay ki sthiti)**: v1.8.0 ke samay download file `DhiTekhne-Android.apk` thi; repository aur website baad me DhiTekhne naam par gaye, aur APK file-naam ka rename workflow + agli release ke baad hoga (tab tak latest release page se download). package ID aur saved-data keys bhi wahi hain, isliye login, progress aur premium data surakshit rahega. Andar ke code ke kuch purane naam (class/file) user ko dikhai nahi dete, ve jaan-boojh kar nahi badle.
- **Trademark sachhai**: naam ki web jaanch me DhiTekhne naam ka koi app ya company nahi mila, par ye trademark registration ka pakka daava nahi hai — asal jaanch IP India par alag se hogi.

## [1.7.2] - 2026-12-19

- **Premium account par apne aap**: sign in karke UPI transaction ID jama karte hi 72 ghante ka provisional access grahak ke account par turant sakriya ho jata hai — owner maujood na ho tab bhi features chalte hain, web aur app dono par. Bhugtan ki jaanch ke baad owner Owner mode ki kataar se ek tap Approve karega aur poora mahina usi account par sakriya ho jayega; activation code email karne ki zaroorat khatam (purana code website par ab bhi chalta hai). Imaandari: manual UPI ka transaction ID akela bhugtan ka saboot nahi, isliye poora mahina jaanch ke baad hi milta hai; ek ID ek hi baar aur provisional 25 din me ek hi baar, taaki nakli ID se baar-baar muft na mile. Design: `docs/startup/Premium-Auto-Activation.md`. Nayi `firestore.rules` console me publish karni hongi.
- **LinkedIn link**: website footer aur Help & Feedback, app ke Help & Feedback me Krishraj Shukla ki LinkedIn profile ka link joda.

## [1.7.1] - 2026-12-19

- **Wanda extra reply band**: bhasha badalne par alag confirmation, fallback wali extra line aur dohre tap par "ek pal rukho" wala jawab hata diya. Jawab chhota, sirf jo poochha wahi. Web + app.
- **Google login pehli baar me**: website par phone par seedha Google page (redirect) khulta hai, popup ruke to khud redirect; app me khud khulne wali Google sheet manual click se takrati thi, wo band ki.
- **Bot protector ek baar me**: pehla sum wahi jo dikh raha hai, tick baad me lagao ya sum baad me likho — jaanch turant poori, dusra click nahi. Web + app.
- **Bhasha har jagah ek**: English chuna to site ke mukhya shabd aur Wanda English me, Hinglish chuna to Hinglish, aur Hindi wala chunav ab "भाषा" Devanagari me dikhta hai. Welcome aur Wanda ka chunav aapas me jude hain.
- **Professional business-ready bhasha**: app ke mukhya sandesh, payment, help, profile aur error ab formal professional English/aadar-poorvak bhasha me hain; casual shabd hata diye.
- **Firebase token invalid band**: release app me apanjikrit App Check provider invalid token de raha tha, wo hata diya (Play Integrity Play Store ke baad). Raw token/Firebase error ab user ko kabhi nahi dikhta, saaf Hindi sandesh aata hai.

## [1.7.0] - 2026-12-19

- **Wanda seedha jawab**: "how are you / kya haal hai / क्या हाल है" par ab Wanda dost jaisa chhota seedha jawab deti hai, padhai ka lecture nahi. Jo poochha wahi pehle; padhai ka sawal ho tabhi padhai. Web + app.
- **Bhasha chunav asal me badalta hai**: English / Hindi / Hinglish chunne par jawab ki bhasha pakki badalti hai — likha aur bola dono. Bhasha badalte hi Wanda usi bhasha me bolkar batati hai; sujhav, swagat, mic aur awaaz bhi chunav ke hisaab se. English me Devanagari badlav band.
- **Wanda quality gate**: online jawab garbled, bhasha-mismatch ya nakli baat-cheet wala ho to saaf karke jaancha jata hai; kharab ho aur apna pakka jawab maujood ho to wahi dikhta hai.
- **Owner mode me email + activity**: har user ki email, kab aaya, kis section me gaya aur progress — sirf verified owner login par, Firestore rules se surakshit (email sirf apne auth email se milti-julti ho tabhi save hoti hai). Password aur AI sawal kabhi nahi. Purane user ki email unke agle login par aa jayegi. Nayi `firestore.rules` console me publish karni hai.

## [1.6.9] - 2026-12-18

- **XP ek hi baar**: topic ya challenge dobara complete karne par XP har tap par badh jata tha — progress nakli ho sakta tha. Ab Firestore transaction asal sthiti padh kar sirf pehli baar XP deta hai; roadmap milestone on/off ghumane se bhi XP nahi badhega. Niyam `XpAwardPolicy` me hai aur unit test se bandha hai.
- **9 section saare dikhenge**: website upar ki patti me aakhri section (Hackathon kata hua, Help & Feedback scroll ke peeche) chhup jate the. Ab badi aur beech wali screen par patti do pankti me lapet jati hai, saare 9 naam poore dikhte hain; chhote phone par ek pankti slide hoti hai aur jis section me ho wo khud saamne aa jata hai.
- **Wanda par halki seema**: do sawal ke beech 1.5 second ka antar aur sawal 1000 akshar tak — muft AI seva par bojh kam, user ko saaf Hindi sandesh, jawab ki gati waisi hi.
- **Engineer wali feel — original journey painting**: School → College → Pehli Job → Apna Business → Growth ki painting web par SVG aur app me Canvas se, bilkul apni banayi hui, koi copy tasveer nahi. Raaste ki bindiyaan chalti hain, suraj ki kirnein dheere ghoomti hain, jhanda/briefcase halka hilta hai — overload nahi, reduced-motion par sab sthir.
- **Dusri learning website se tulna, kami poori**: `docs/startup/Competitor-Comparison.md` me Khan Academy, freeCodeCamp, Codecademy, Coursera, LeetCode, GeeksforGeeks, Unstop, Duolingo se tulna — unme kya achha, hamare me kya kami, aur apne tareeke se kya sudhara. Copy kuch nahi.
- **Aaj ka lakshya + asal streak**: roz ek chhota asal kaam (14 lakshya, tareekh se tay), ho jaye to nishan, lagan ka asal ank web (browser) aur app (phone) dono par. Nakli streak nahi.
- **Poori site khoj**: "Kya seekhna hai?" dabba — python, gate, job, news likho, seedha wahi section khule. 12 pravishti.
- **Daava sachha kiya**: hero me "Top 100 khabar" hata kar asal "15 taaza khabar" likha.
- **AI Sathi hata diya, ek hi AI dost Wanda**: jaanch me mila AI Sathi aur Wanda ek hi Firebase AI peeche se chalte the, par Sathi ke paas offline jawab nahi tha — token/App Check atke to Sathi toota lagta tha. Token activate karna Firebase console ka kaam hai, code se nahi hota, aur bina Play Store ke Play Integrity pakka nahi. Isliye toota button rakhne ke bajaye AI Sathi hata diya: Learn wala button ab seedha Wanda kholta hai, jo online na chale to apne DhiTekhne gyaan se jawab deti hai. Login parde par bhi naam Wanda kar diya.
- **Formal aur bharosemand roop (GPT Luna ki genuine baatein)**: payment ke shabd formal — "Upgrade to Premium — ₹199/month (UPI)", saaf angrezi payment note, Free/Premium/Pro ki tulna table, FAQ, refund aur cancel ki saaf jaankari, Privacy/Terms/Contact ke link saamne. Side scroll band (page kabhi aade nahi ghumta), Wanda chat chhoti screen par halki (78dvh se zyada nahi). Nakli testimonial bilkul nahi.
- **Asal Demo hissa**: "DEMO — namuna data, asal user ka nahi" saaf likha hai. 4 kadam me app kaise kaam karta hai aur namuna Progress Report (Python/SQL/DSA/Interview bar, sitaare) dikhaya hai, saath me Field Lab/Practice/Plans ke seedhe link. App me Hackathon Demo pehle se hai.
- **Development queue likhi**: `docs/startup/Development-Queue.md` me bacha hua kaam kram se — asal phone/Google test, App Check enforce, asal student tester, naam/trademark, Cloudflare Worker, Razorpay/server premium, content badhana. Kuch chhupa nahi, nakli daava nahi.

## [1.6.8] - 2026-12-18

- **Production jaanch aur pakki rating**: har symbol/button/section/slide ki jaanch web + app (252 id, 0 duplicate, 0 toota link, 9 section), nakli daave saaf kiye, aur `docs/startup/Production-Rating-Rubric.md` me pakka mapdand likha taaki koi bhi agent jaanche to rating ek jaisi aaye — usool (free/open-source, legal hi, copy nahi, user pehle, web-app barabar, humanised) ke saath. Pakke mapdand se rating 7.5/10, badhne ke raaste saaf likhe hain.
- **Bot checker turant**: sahi jawab dene par bhi "bahut tez" keh kar naya sum mil jata tha, isiliye lag lagta tha. Ab samay jaanch naram hai (350ms), tez sahi jawab par sum/tick nahi badalta — ek pal ruk kar wahi jawab chalega. Tick ke saath sahi jawab likhte hi jaanch apne aap poori, alag Verify click ka intezaar nahi. Web + app.
- **Google sign-in sahi aur professional**: web + app Google button par sahi rang wala Google "G" chinh, safed saaf gol button. Website par Google popup atakne ki ek wajah CSP me Firebase auth iframe ki anumati na hona thi — jod di. Popup band/block ho to saaf Hindi sandesh aur "Google page par jaakar sign in karo" redirect dusra raasta, redirect ke baad login poora hota hai. Bot jaanch ek baar pass ho jaye to dobara rukawat nahi banti, button load se pehle dabane par bhi saaf sandesh, dohra click band, aur profile save atakne par bhi login safal maana jata hai.
- **Welcome ek hi parda**: app aur website khulte hi do interface aa rahe the — pehle Welcome/Legend/bot jaanch, phir alag "Legend Organizational Unit" parda. Ab dono milakar ek hi sundar parda hai: Welcome to DhiTekhne, Legend Organizational Unit ki line, samay ke hisaab se swagat, bhasha chunav, badalta Legend card, "I am not a robot" tick + sum bot checker seedha usi parde par, aur Explore Now dabate hi seedha andar — koi dusra parda nahi. Neeche "Developed and Designed by Krishraj Shukla" saaf dikhta hai. Web + app.

## [1.6.7] - 2026-12-18

- **Firebase web config taiyaar, ek jagah**: website ka Firebase config ab alag chhoti file `docs/firebase-config.js` me hai — authDomain/projectId pehle se bhare, sirf `apiKey` aur `appId` bharna baki hai, bharte hi web login/register/Google sign-in chalega. Config adhoora ho to saaf sandesh batata hai kaunsi value baki hai; unauthorized-domain, band login tareeka, galat apiKey jaise galtiyon ke Hindi sandesh jode. Console ke step-by-step nirdesh `FIREBASE-SETUP.md` me: Web app jodna, Email/Password + Google chalu karna, authorized domain, rules publish, App Check savdhani. Firestore rules pehle se taiyaar hain (unique username, profile, activity).

## [1.6.6] - 2026-12-18

- **All fields hata diya, ek ek karke khulega**: Field Lab me "All fields" wala hissa hata diya — achha nahi lag raha tha. Ab ek samay ek hi field khulta hai, slide ki tarah: upar field ke button, Peeche/Aage button, dots aur "Computer science · 1 / 5" jaisa label. App me bhi waisa hi: "All Tracks" hata diya, Curriculum me ek samay ek hi track, Peeche/Aage aur dots ke saath. Web + app.

## [1.6.5] - 2026-12-18

- **AI/ML Hub bhara hua**: AI/ML hamara main perspective hai, isliye Learn me poora hub — 6 career raaste (ML Engineer, Data Scientist, GenAI/LLM, Computer Vision, MLOps, AI Product Builder), 6 project ideas, aur official/legal/free resources guide-video-practice roop me. Web + app.
- **News trending asal me dikhega**: website par khabar khaali aa rahi thi (deploy snapshot me khabar ghusi hi nahi thi). Ab browser seedha official RSS sroto se taaza khabar laata hai, saare feed ek saath, sabse taaza upar 🔥 Trending nishan ke saath, category filter kaam karta hai. App me bhi saare feed parallel aur taaza pehle. Headline, srot, tareekh aur official link hi — khabar copy nahi.
- **Wanda tez**: pehle model ek ke baad ek 18-18 second lete the. Ab do model ek saath daudte hain, jo pehle jawab de wahi (9 second seema), Horde 25 second se zyada nahi, baat-cheet ka bojh kam. App me primary seema 25 se 12 second, fallback 35 se 18 second, jawab chhota aur streaming pehle jaisa.
- **App download madad**: download link jaancha gaya, seedha official APK khulta hai; website par saaf madad card — Chrome me kholo, purana app hata kar naya lagao, release page ka fallback link.
- **Career khali jagah bhari**: Career section ke neeche college/job/business drawing sajawat, pakke sources (LinkedIn Jobs, Unstop, National Career Service, GitHub, Kaggle, Devpost) aur apne shabdo ke motivational thoughts. Web + app.
- **Greeting me boss**: sir/ma'am hata kar boss, naam ho to naam. Web + app.

## [1.6.4] - 2026-12-18

- **Bot checker pakka — "I am not a robot" + sum**: Welcome par Explore dabane se seedha andar nahi; pehle tick aur jod-ghata sum ki jaanch, phir Explore. Login aur register dono par wahi jaanch (pehle sirf register par thi), Google sign-in par bhi. Bahut tez jawab (900ms se kam) bot jaisi gati maana jata hai, galat jawab par naya sum, 3 galti par 30 second ki rukawat jo dugni hoti jati hai. Web + app dono. Imaandari se: ye casual bots rokti hai, asal suraksha Firebase App Check aur Firestore rules hai.
- **Field Lab khali jagah bhari**: card ki unchai barabar, beech ki khali jagah me kshetra se sambandhit drawing sajawat (Civil 🏗️🌉, Mechanical ⚙️, Electrical ⚡ aadi), page bhara lage, Dark me bhi saaf.
- **Avatar jodi sthir**: first page par ladka-ladki aakar gayab nahi honge; purani band-pasand saaf, band button sirf isi baar ke liye chhupata hai, agle visit par dost phir dikhenge.
- **Har section me topic drawing sajawat**: college 🎓, job 💼, business 📈, automation 🤖, finance 💹, news 📰 jaise sambandhit original emoji drishya har section me, khali jagah bhari, halki float harkat, reduced-motion par sthir. Koi copy tasveer nahi, copyright surakshit. Web + app.

## [1.6.3] - 2026-12-18

- **100 sawal ka daava asal**: GATE questions 31 se badh kar 50 (19 naye DhiTekhne original drill, explanation ke saath). App me coding 50 + GATE 50 + topic quiz 24 = kul 124 practice sawal. Website par 100 DSA starter problems pehle se asal hain. Test joda jo kul ginti 100 se upar pakki karta hai.
- **Wanda theme rang**: Light theme me orange ki jagah neela, Wanda Light me neeli, Dark aur Eye Comfort me hari — web + app, humanised santulan ke saath.
- **Upcoming branches**: AI & GenAI, Data Science Advanced, Finance & FinTech, Cybersecurity, Cloud & DevOps, Robotics & IoT, Blockchain & Web3, HealthTech, SpaceTech — imaandari se coming soon, web + app, user ki pasand pehle banegi.
- **Best greeting, research ke hisaab se**: samay ke hisaab se Good morning/afternoon/evening, Hindi me सुप्रभात/शुभ दोपहर/शुभ संध्या, naam ho to naam warna sir/ma'am, teeno bhasha me vyakaran sahi. Unique pehchan: "Aapka swagat hai DhiTekhne me — jahan roz ki chhoti mehnat career me dhalti hai."
- **Avatar dost humanised**: website ke student avatar doston ko naam aur garam pehchan mili — Meera aur Aarav, chai-note jaisi baat, halki jeevant harkat, reduced-motion par sthir. App me avatar nahi, sirf web par.
- **Sab cheez jaanch**: web ke 9 section, button, Wanda, News, Plans, theme, three-dots aur app content ki jaanch is release ke saath.

## [1.6.2] - 2026-12-18

- **Wanda neeli, theme pasand yaad**: Wanda button laal se neela web + app dono me. App me Light, Dark, Eye Comfort (aur System) Theme Setting se badlein, pasand phone me save rehti hai, app band karke kholne par bhi wahi theme.
- **Three-dots menu profile se alag**: aadmi (profile) icon par sirf profile khulta hai; three-dots par Settings, General, App History, Specification (version/device), Modification (kya badla), Logo aur Theme Setting (Dark/Light/Eye Comfort/System) khulta hai.
- **Coding aur GATE asal me badhe**: app me coding challenges 22 se badh kar 50 (28 naye DhiTekhne original, apne shabdo me, hint + reference solution + test rules ke saath) aur GATE questions 5 se badh kar 31 (26 naye original drill, CS + DA subjects, explanation ke saath). Jitna daava utna asal — Practice tab par ginti apne aap asal sankhya dikhati hai.
- **Avatar sirf website par**: ladka-ladki avatar jodi Android app se hata di. Website ke upar wale hisse me original student ladka-ladki, laptop ke saath dost jaise, robot nahi; kisi tasveer/cartoon/brand ki copy nahi. App saaf aur halka.
- **Duniya bhar ke Legend, desh ke saath**: kul 51 Legend — Bharat ke Ratan Tata, J.R.D. Tata, Narayana Murthy, Azim Premji, Sabeer Bhatia, Vinod Khosla aadi ke saath Canada, Japan, America, France, China, Britain, Finland, Netherlands, Poland, Greece aadi ke science/tech contributors; har card par desh saaf, seekh apne shabdo me, nakli quote nahi, legal photo ya monogram.
- **Wanda bhasha chune**: Hinglish, Hindi, English — likhna aur bolna dono, web + app, pasand yaad rehti hai.
- **Kagazi taiyaari**: PPT, research paper, report, patent aur publish ke liye saaf dastavej `docs/startup/PPT-Research-Patent-Ready.md`, imaandari se, jhootha daava nahi.
- **Wanda asal AI agent jaise**: online pehle, ek provider fail ho to doosra/model phir koshish, baat-cheet yaad, sahi Hindi; offline gyaan se asal jawab, "online nahi mil raha" baar-baar nahi, sirf ek baar imaandari se.
- **Humanised roop web + app**: garam kagaz jaisi satah, haath ke note jaisi halki tedhi khaasiyat, founder ki kahani, dost jaisi bhasha; har jagah ek jaisa AI wala roop nahi.
- **App ke rang human-made jaise**: neon cyan/baijani chamak hata kar garam kagaz, gehara teal, terracotta aur olive rang; Dark, Light aur Eye Comfort teeno me saaf contrast, santulit professional roop.
- DhiTekhne naam ke paas news-channel jaisa LIVE nishan aur DF logo ki halki chamak/blink: reduced-motion par sthir. Web header/welcome aur app top bar/welcome dono me.

## [1.6.1] - 2026-12-18

### 9 section, contrast, Legend photo, avatar dost
- **Upar 9 section web + app**: Learn, Practice, Career, Refreshment, Plans, AI Helper, News, Hackathon, Help & Feedback. Upar ki patti halki/saaf, mobile par slide/scroll, current section dark, har section kaam karta hai. App me Explore (Research) Learn ke andar surakshit hai.
- **Contrast sudhaar**: Dark/Light/Eye Comfort teeno me header, nav, filter chip, card text, button aur language select saaf dikhta hai. Bhasha/Language box safed-par-safed wala dosh khatam.
- **Legend legal photo**: Welcome + Refreshment me 14 Legend ki legal photo credit/license/source ke saath (Wikimedia Commons/GODL/public domain/CC). C.V. Raman aur Soichiro Honda ki pakki duniya-bhar legal photo nahi mili, isliye monogram + kaaran imaandari se. Photo load na ho to monogram fallback.
- **Avatar ladka-ladki jodi**: original tech-dress avatar dost khaali jagah me, aate hi welcome, naam lekar "RUKNA NHI H, AAPKO BHOT AAGE JANA H", 45 minute chai, 1 ghanta rukna nahi, 2 ghante "Aaj mood me ho boss, aag laga doge" — beech me apne shabdo ke motivational thoughts, band karne ka option, chuni bhasha.
- **Vibe Coding + nayi languages**: Learn me AI ke saath code karna, prompt likhna, code jaanchna, galti sudharna, advanced banna; Rust, Go, Kotlin, TypeScript, SQL Advanced, ML, Data Science, DSA — har topic ka ek jaisa roop Official Guide, Video, Practice, web + app.
- **Certificate/profile**: Mera Profile aur Plans me saaf likha hai certificate ke liye profile share karein, naam/progress certificate par aayega, Premium/Pro ke saath, self-progress certificate degree nahi.

## [1.6.0] - 2026-12-18

### Sudhaar: named database, quota, news, welcome
- Named Firestore database har jagah (khabar bhejo, profile, history, owner) — default database wala galat istemal band, isiliye avatar/feature data dikh nahi raha tha.
- Har listener par limit(50) seema, owner page 50 — Firebase free quota bachega.
- Website News: news-data main script se pehle, khabar dikhegi.
- Welcome bhasha stage badalne par reset nahi hogi.

### Welcome, logo, theme
- Energetic green/silver/blue/orange DF logo app icon, website favicon/header aur README me ek jaisa.
- Welcome interface web + app: Legend slide animation (legal photo na milne par original monogram, koi copy photo nahi), Explore DhiTekhne, phir Legend Organizational Unit / Web Platform Designed for Engineers, Developed and Designed by Krishraj Shukla.
- Theme teeno: Dark, Light, Eye Comfort — pasand yaad rehti hai. Website bhara aur santulit, hero aankde ke saath.

### History section
- Profile/three dots me Meri History: section gaya, quiz diya, khabar bheji — samay ke saath, sirf khud ko. AI sawal text history me nahi. Web par is browser ki activity.

### User khabar, jaanch, owner user list
- **Khabar bhejo**: user headline, shreni, official source link aur varnan bhej sakta hai. Khabar seedha site par nahi jati, jaanch kataar me rehti hai; bina source approve nahi; ek user ki pending seema 5.
- **Owner jaanch**: Owner section me kataar, approve par Verified, asweekar par kaaran. Profile me apni khabar Verified/Unverified nishan ke saath, sirf khud ko aur owner ko.
- **Owner user list**: section wise 1st, 2nd user, click par usi ki detail — visit, section, progress, bheji khabar. AI sawal/private jankari nahi.
- Firestore rules: news_submissions suraksha, owner ko progress padhne ki anumati. Console me rules publish owner karega.

### AI Helper, News, Profile card
- **AI Helper**: 56 AI agents ka brief web + app, shreni (coding, padhai, likhna, tasveer, video, awaaz, research, data), khoj/filter, pagination, official link, keemat imaandari se.
- **News**: top 100 khabar official RSS sroto se (Economic Times, India Today, BBC, Livemint, Gadgets 360, PIB, IEEE Spectrum, Google AI Blog) — headline, srot, tareekh, official link; khabar copy nahi. Shreni: AI Launch, Trading, Business, Technology, Engineering, Finance. Web par site bante samay taaza, app me khulte hi taaza.
- **Three dots profile**: upar ⋮ menu, Naukri/LinkedIn jaisa professional card — naam, headline, skills, project, lakshya, progress. User bhare/badle, wahi share ho; private jankari share me kabhi nahi.

### Poora review fix
- **Suraksha**: website se premium activation code banane ki suvidha hata di — koi bhi owner email likh kar code bana sakta tha. Code ab sirf app ke verified Owner section se banta hai.
- **Plans UPI**: bhugtan ke UPI button Plans page par hi hain, user ko GitHub README nahi kholna padta.
- **Profile XP animation**: profile me animated progress bar joda (modules + problems ki asal pragati). Nakli streak ginati hata di — streak asal me ginna abhi banta nahi tha, uski jagah Modules ginati hai.
- Footer ka purana web build number sudhara.

## [1.5.0] - 2026-12-18

### Hackathon Guide & News
- **Web + app**: Career samooh ke andar Hackathon Guide (team, problem, 24-48 ghante plan, ideas, demo, galtiyaan) apne shabdo me; News ke liye official source link (SIH, Unstop, Devpost, GATE, NTA, PIB, ISRO, NSE, BSE) credit ke saath. Khabar copy nahi, live feed ka nakli daava nahi.

### Owner section web + app
- **App Owner section**: sirf verified owner email login par; learner ID ka aakhri hissa, samay, section, progress ginati, kul visitor, Firebase Spark capacity meter (50,000 reads/day, 20,000 writes/day) 70%/90% chetaavni ke saath, UPI jaanch ke baad premium activation code banana. AI sawal ka text owner ko bhi nahi dikhta.
- **Web Owner section**: Firebase login na hone par nakli data nahi; asal owner data app se, capacity/privacy saaf, owner email par activation code suvidha.
- **Firestore rules**: premium_activations collection sirf verified owner admin ke liye. Rules console me publish karna owner ka kaam hai.

## [1.4.1] - 2026-12-18

### Wanda online chat, Hindi awaaz, website nav saaf
- **Wanda online-first**: internet ho to app (Firebase AI) aur website (free provider cascade) dono par normal baatcheet online AI se, itihaas ke saath; internet na ho ya online busy ho to offline gyaan imaandar note ke saath. Sawaal ka text log nahi hota.
- **Wanda Hindi awaaz**: app me hi-IN voice chunav, raftaar 0.95 pitch 1.05, Roman Hindi Devanagari me badal kar, markdown/emoji saaf, lambe jawab tukdo me. Website par speechSynthesis Hindi awaaz toggle ke saath.
- **Website nav**: nakli group-label hata kar seedhe chalne wale link, Pricing ki jagah Plans, jis section me ho wo nav me dark, header halka, khali jagah kam.

### Sliding sections, Refreshment fix
- **Web sliding pages**: ek samay par ek section slide ki tarah dikhta hai — nav click, aage-peeche button, dots, keyboard teer, hash link. Lambi listing scroll khatam. Reveal-hide hata diya jisse lambe section (Refreshment) adrishya reh jate the.
- **App Refreshment pager**: Legends / Mind Chill / Playlist ungli se slide hote hain, tab aur dots sync rehte hain. Bottom tab ka naam Peace se Refreshment.
- **App Learn + Practice sliding**: Learn ab Home / Notebooks / Curriculum slides me hai aur Practice Coding / GATE slides me — ungli se slide, barabar tab, dots sync, reduced-motion par bina animation. Koi feature hata nahi, saare button wahi kaam karte hain.

## [1.4.0] - 2026-12-18

### Website Refreshment, honest sign-in, working premium, hardening
- **Sign in fix**: web Sign in ab app download nahi karta; saaf sign-in modal, DSA progress local + export/import sync.
- **Refreshment web par**: 16 Legend cards (seekh apne shabdo me, photo/quote nahi), Mind Chill timers, YouTube search playlist. James Bond People section se hata.
- **Premium sach me chalta hai**: Free ₹0 / Premium ₹199 / Pro ₹499 experiment; planner, DSA analytics, certificate, offline pack, playbooks. UPI transaction ID owner jaanch se activation; nakli catalog vaade hate. Core learning free.
- **SEO/security**: canonical, og/twitter meta, favicon, robots, CSP, noscript, contrast sudhaar, startup imaandar bhasha.
- **Android hardening**: ProGuard Firestore keep rules, allowBackup false, dead quote data hata, Hindi strings shuruaat, voice privacy note.
- **Docs**: TERMS.md, 5 startup documents + 13-din roadmap, prerender script, Wanda Worker code (deploy owner account se).

### Interactive animations + hackathon demo
- **Live movement (Android)**: Wanda button gently breathes (stops when her chat is open or system animations are off), main sections slide/fade between tabs, GATE quiz answers give instant feedback — correct option grows with a green tick, wrong pick shakes once. All animation uses built-in Jetpack Compose, no new dependencies or assets, so APK size impact is negligible.
- **Hackathon demo mode**: profile menu opens a 2-minute offline guided demo (5 steps, next/back, progress bar and dots, judge lines in simple Hindi/English) ending with a direct jump to Wanda. No network, no tracking.
- **Equal Learn tabs**: "Curriculum & Notebooks" and "Roadmap & Tracker" are now exactly equal width/height with clean centered text, clear selected state and consistent radius/padding (user screenshot feedback).
- **Web portal**: sections reveal gently on scroll (IntersectionObserver), hero counters animate (100 DSA problems, 5 fields, 15 coding resources), and cards lift on hover. `prefers-reduced-motion` disables all of it; sign-in/download prominence and section scroll-snap unchanged.


### Refreshment section (Legend cards + Mind Chill + Playlist)
- **Refreshment** purane Peace tab ki jagah: teen hisse — Legends, Mind Chill, Playlist. Koi nayi tracking nahi.
- **Legend cards**: Aryabhata, Kalam, Einstein, Ramanujan, Ada Lovelace, Turing, C.V. Raman, Marie Curie, Bill Gates, Jeff Bezos, Elon Musk, Sundar Pichai, Soichiro Honda (Japan), Osho, Socrates aur Aristotle — chaar categories me: Bharat ke Legend, Science Legend, Tech Legend, Sochne Wale, filter chips ke saath. Jeete-ji legends ki bhi koi photo nahi, koi endorsement ka daava nahi. Card tap karne par flip hokar seekh aur "aaj ka action" khulta hai. Koi nakli quote nahi — seekh hamare apne shabdon me hai, aur photo ki jagah original monogram gradient ring ke saath hai taaki copyright ka koi issue na ho.
- **Aaj ke Legend**: roz saal ke din ke hisaab se apne aap badalta hai, sab users ko ek hi din ek hi legend dikhta hai.
- **Mind Chill**: 4-4-4 breathing animated gole aur round ginti ke saath, 20-20-20 aankhon ka niyam, gardan-kandha stretch steps.
- **Legend Playlist**: Focus, Motivation aur Calm categories; gaane YouTube par official channels se khulte hain, app me koi audio download ya rehost nahi hota.

### Quiz + Interview Progress Report
- **Progress Report screen** (profile se khulta hai): quiz accuracy, attempts, best quiz, interview average aur topic-wise report card, sab user ke asli attempts se — koi nakli data nahi, data na ho to imaandar empty state with "Pehla quiz do" button.
- **Star rating (1-5)** saaf formula se: performance = quiz accuracy ka 70% + interview average ka 30%; 85%+ = 5 star (kam se kam 5 attempts ke saath), 70%+ = 4, 55%+ = 3, 40%+ = 2. Star ek-ek karke chamakte hue aate hain aur formula Hindi me samjhaya gaya hai.
- **Kamzor topic salah**: sabse kam accuracy wale topic par practice button seedha usi topic par le jata hai.
- **Report share**: Android share sheet se text summary (star, accuracy, attempts) — koi private jaankari share nahi hoti.

## [1.3.0] - 2026-12-18

### Wanda in the Android app + web portal focus
- **Wanda (Android)**: floating red Wanda button on every main screen opens her chat, with her own original red mark drawn in code (no borrowed imagery). She reuses the existing Firebase AI service with her own persona, answers in simple Roman Hindi/English, and falls back to honest on-device knowledge when online AI is unavailable. Question text is never logged (Step 2 privacy rule).
- **Wanda voice (free, on-device)**: Android TextToSpeech speaks her greeting on first open — "Hello, main Wanda, aapki DhiTekhne sathi, aapke career ka bojh halka karne aayi hu." — and reads answers aloud with a voice on/off toggle. Mic input uses Android SpeechRecognizer (Hindi) with graceful permission handling; the app works fully without mic permission.
- **Web portal**: clear **Sign in** and big **Download app** buttons in the header, big free-download button in the hero (always the latest signed APK), and gentle section scroll-snap so moving down feels page by page. No useless link tables existed to remove; footer links kept as they are all useful.

### Privacy & bot protection (Step 2)
- **Analytics minimized**: visit/section events now store only account ID, track/section and server time. Display name, device type and free-text action details are no longer logged, and AI Sathi questions are never written to analytics. Owner dashboard shows aggregate counts with anonymous learner labels.
- **Delete My Data**: profile dialog action permanently deletes the user's profile, progress, quiz attempts, roadmap items, interview reports and analytics events, then signs out.
- **PRIVACY.md** added and linked from the README, describing stored data, analytics, retention and deletion honestly.
- **Firestore rules hardened**: analytics writes require exact field sets and server timestamps (`== request.time`); users may delete their own analytics events; research `paperUrl` must be `https://`.
- **Honest bot-protection wording**: the sign-in math check is labelled a speed bump, not verified security; README documents the Firebase console steps to enforce App Check.

### Added
- **Wanda AI helper (web workspace, `docs/index.html`)**: floating "Ask Wanda" chat widget with a **Competitors** tab.
  - **On-device knowledge engine**: answers DhiTekhne questions instantly and offline — fields, engineering problem briefs, coding resources, DSA topics and links, pathway estimates, plan previews, startup validation tips and reflections.
  - **Best-effort online AI for general questions**: keyless cascade tries Pollinations (with retry) and then the open-source AI Horde volunteer network, with automatic fallback to the on-device knowledge search and a typing hint if free workers are slow.
  - **Optional own AI key**: AI settings let you paste a free Google Gemini, Groq or OpenRouter API key; it is stored only in the browser's `localStorage` and sent directly to that provider. A heads-up note appears if a saved key fails and the free cascade answers instead.
  - **Competitors tab**: compares Wanda with ChatGPT, Google Gemini, Claude, Perplexity, Khanmigo and GitHub Copilot, and shows how DhiTekhne relates to freeCodeCamp, LeetCode, HackerRank, Kaggle, OSSU, Coursera/NPTEL and GATE Overflow.
  - **Online AI toggle**: can be switched off so Wanda stays fully offline; on-device answers still work when the network or free endpoints are unavailable.

### Changed
- **Release pipeline**: CI is being changed to run unit tests, lint, and a debug build as an artifact only; debug APKs are no longer published to GitHub Releases (each CI run previously generated a fresh debug keystore, so published APK signatures could rotate between releases). Signed releases will be published manually via the workflow, using release signing secrets (workflow file change pending GitHub App workflows permission; see PR #1).
- **Version sync**: app version is now 1.3.0 (versionCode 4), matching this changelog.
- **Fresh-clone build**: the app compiles without `app/google-services.json`; the Google Sign-In web client ID comes from the `DEFAULT_WEB_CLIENT_ID` environment variable / Gradle property instead of a generated string resource, and sign-in stays disabled when it is not set.

## [1.2.0] - 2026-12-17

### Changed
- **Rebuilt Open-Source Web Workspace (`docs/index.html`)** to match the updated DhiTekhne web experience, as a single self-contained static page (no proprietary backend required, MIT licensed):
  - **Field Explorer**: 5 engineering problem briefs across Computer Science, AI/ML, Electrical, Mechanical, and Civil & Infrastructure with expandable first-pass approaches, curated open-source/practice links, and field filters.
  - **Coding Learning Library**: 15 curated Python, JavaScript, Java, C++, and HTML & CSS resources with topic filters, plus optional coding-channel links (no feeds or notifications connected).
  - **Academic DSA Practice**: 100 LeetCode-linked problems across 13 topics with search, topic/status filters, pagination (20 per page), solved/unsolved tracking, and progress saved in-browser via `localStorage`.
  - **Pathway Builder (Career Coach)**: Field + experience + weekly-hours inputs generate a 4-milestone pathway map with a flexible weeks estimate and recommended resources.
  - **People & Perspective**: 13 original reflections across Tech leaders and Innovators & visionaries.
  - **Startup Opportunity Research**: Offline research starter with customer-framing prompts, low-cost validation steps, and live evidence search links.
  - **Plans Preview**: Free / Premium (₹299) / Pro Premium (₹799) preview with plan details; paid tiers remain inactive and no payments are collected.
  - Warm terracotta-and-cream visual refresh, responsive layout for phones/tablets/desktops, keyboard-accessible controls, and no console errors.
- Added footer links to the GitHub repository, Android APK download, MIT License, and issue tracker.

## [1.1.0] - 2026-12-11

### Added
- **Bot Protection ("I'm not a robot")**: Interactive human verification challenge + timing guard gating Google Sign-In alongside Firebase App Check.
- **Verified Owner Mode**: Strictly visible only for the verified owner account (`krishrajshukla@gmail.com`), featuring:
  - Hierarchical **User Activity Tree** & App Reach Funnel showing where every user navigates.
  - **Live Ecosystem Health Monitor** with real Firestore round-trip latency probes and a **5-minute auto-refresh** countdown.
  - Complete **4-Tier Ecosystem Architecture Blueprint**.
  - Cloud-synced **5,000+ Concurrent User Scale Configuration** (target capacity, refresh interval, bounded query pagination, bot shield & offline cache toggles).
- **Expanded Problem Solving & GATE Arena**: LeetCode & HackerRank Python/SQL problems with explicit Solved/Unsolved status toggles, official links, Short-Term & Long-Term Growth Tips, and offline GATE CS/DA drills.
- **AI Sathi Companion**: Multi-turn streaming AI chatbot accessible from every screen.
- **Career Hub & Dual Interview Lab**: Candidate training and Recruiter capability evaluator (`CAPABLE` / `DEVELOPING` / `NEEDS_PRACTICE`), Companies directory, Job vs. Business career ladders, Skills matrix, and LinkedIn/Instagram/YouTube mentors.
- **All-Engineering Unsolved Frontiers**: Expanded real-world open problems across CS/AI, Civil, Mechanical, Aerospace, Energy, Biomedical, and Climate engineering.
- **Legendary Motivation & Mind Peace Mode**: Quotes from Dr. A.P.J. Abdul Kalam, Swami Vivekananda, Aryabhata, Ramanujan, C.V. Raman, Einstein, Curie, and Tesla, plus a 4-7-8 Breathing Timer and calming song suggestions.
- **Responsive Zoom Controls**: 80%–140% UI scaling for phones, tablets, and laptops/Chromebooks.

## [1.0.0] - 2026-12-11

### Added
- Initial release of DhiTekhne with Data Scientist, Data Engineer, and Data Analyst curriculum, offline quizzes, interactive Python notebooks, daily coding challenges, AI study roadmaps, portfolio/resource hub, and live research feed.
