# DataForge Production Rating — pakka mapdand

Ye document isliye hai taaki koi bhi agent ya insaan jaanche, rating ek jaisi aaye.
Rating andaze se nahi, neeche wale saboot (evidence) se banti hai. Har hissa 2 number ka hai,
kul 10. Aadha number tab katega jab shart aadhi poori ho. Saboot na ho to number nahi milega —
"lagta hai chal raha hoga" par number kabhi nahi.

## Hamare usool (har jaanch me pehle ye dekho)

1. **Free aur open-source hi** — paid service bina owner ki haan ke nahi.
2. **Legal hi push hoga** — kisi ki copy nahi (plagiarism bilkul nahi): saari seekh, sawal aur
   samjhaya hua apne shabdo me; photo sirf legal license wali, credit aur license ke saath;
   gaane sirf official link, download/rehost kabhi nahi; nakli quote ya kisi ke naam par jhoothi
   baat kabhi nahi; Google "G" jaisa chinh sirf usi service ke sign-in button par, sahi roop me.
3. **User pehle** — download saaf, madad pehle, koi button jhootha kaam na kare.
4. **Web aur app barabar** — feature dono par, ya farak ki wajah likhi ho (jaise avatar sirf web par,
   owner ke kehne par).
5. **Nakli daava nahi** — jitne sawal/Legend/agent asal me hain, utna hi likha jaye; naukri ki
   guarantee kabhi nahi; certificate self-progress ka saboot hai, degree nahi.
6. **Humanised lage** — garam rang, dost jaisi bhasha, haath ke note jaisi chhoti khaasiyat;
   AI-made lagne wala neon/gradient bhar-bhar ke nahi.
7. **Production level** — signed release, CI jaanch, privacy, bot jaanch, suraksha niyam.

## Rating ke 5 hisse (har ek 2 number)

### 1. Kaam karta hai ya nahi — 2
- Poora number: CI "Test, lint and build debug APK" success; web ke har button/section/slide ki
  jaanch (koi duplicate id nahi, koi toota hash link nahi, har button ka handler); News asal
  headline dikhaye; Wanda asal jawab de; login/register/Google asal me chale.
- Aadha katega: koi ek asal test baki ho (jaise naye version ka phone test ya Google login ka
  asal test).
- 2026-12-18 ki sthiti: **1.5** — CI success, static jaanch saaf (252 id, 0 duplicate, 0 toota
  link, 9 nav section, 14 section), News/Wanda live jaanche gaye; Google login aur naye version
  ka asal phone test baki hai.

### 2. Content sachha aur apna — 2
- Poora number: ginati asal ho (app me coding 50 + GATE 50 + quiz 24 = 124 sawal; 51 Legend desh
  ke saath; 56 AI agent), sab apne shabdo me, photo par credit/license, koi nakli quote nahi.
- 2026-12-18 ki sthiti: **2** — ginati jaanchi gayi, credit/license har photo par hai, seekh apne
  shabdo me hai.

### 3. Suraksha aur privacy — 2
- Poora number: Firestore rules publish, bot jaanch (tick + sum), privacy policy, data delete ka
  raasta, AI sawal ka text save nahi, App Check enforce.
- Aadha katega: App Check enforce na ho ya premium jaanch sirf client par ho.
- 2026-12-18 ki sthiti: **1.5** — rules publish, bot jaanch turant, privacy saaf; App Check abhi
  Unenforce hai (verified request aane par hi enforce hoga) aur premium activation code ki jaanch
  abhi client par hai.

### 4. Design, humanised, web-app barabar — 2
- Poora number: 9 section dono par, teeno theme, avatar/swagat, khali jagah bhari, mobile par saaf.
- Aadha katega: koi hissa scroll ke peeche chhupe ya phone par asal dikhai jaanch baki ho.
- 2026-12-18 ki sthiti: **1.5** — sab hai; upar ki patti me aakhri section scroll par dikhte hain
  aur naye version ki phone dikhai jaanch baki hai.

### 5. Production aur business taiyaari — 2
- Poora number: signed release Latest, download kaam kare, Plans asal payment ke saath, asal user
  test ka saboot, naam/trademark pakka, store listing taiyaar.
- Aadha- aadha katega: asal user test na ho; naam/trademark khula ho; payment manual ho.
- 2026-12-18 ki sthiti: **1** — signed release aur manual UPI Plans chalte hain; asal student
  tester ka feedback abhi nahi, naam (DataForge bheed wala hai) aur trademark ka faisla khula hai.

## Kul rating (2026-12-18)

**1.5 + 2 + 1.5 + 1.5 + 1 = 7.5 / 10**

Pehle bina mapdand ke 8/10 bola gaya tha. Pakke mapdand se 7.5 hai — farak isliye ki ab har
aadha number saboot se kat-ta hai. Rating badhegi jab: Google login + phone test asal me pass ho
(+0.5), App Check enforce ho (+0.5), asal student tester khush hon (+0.5), naam/trademark pakka
ho (+0.5). Tab 9.5 ke paas. 10 tabhi jab asal user roz khush hokar laut-te hon.

## Har jaanch ki checklist

- [ ] CI success dekha, release job skipped hona aam hai (manual-only)
- [ ] Web: duplicate id, toote hash link, bina handler button — ginati likhi
- [ ] 9 section, slide Peeche/Aage, theme teeno, avatar, Welcome ek parda
- [ ] News headline, Wanda jawab, bot jaanch sahi jawab par turant
- [ ] Sign in khule (download na ho), Google G chinh, popup band par redirect raasta
- [ ] Plans QR/UPI, nakli checkout nahi
- [ ] App: tab barabar, three-dots alag, Owner sirf owner login par
- [ ] Ginati asal: 124 sawal, 51 Legend, 56 agent — daava utna hi
- [ ] Photo credit/license, apne shabdo ki seekh, koi copy nahi
- [ ] Jo test nahi hua, report me saaf likha — andaze par number nahi
