# Firebase Web Login — Setup (owner ke step)

Website ka login/register code taiyaar hai. Sirf Firebase console wala hissa
baki hai, jo sirf owner ke account se hota hai. Neeche ke step ek ek karke
karo. Password ya koi secret chat me kabhi mat bhejo — web config
(`apiKey`/`appId`) public hoti hai, wo bharna surakshit hai.

## 1. Web app jodo (apiKey + appId milega)

1. [Firebase console](https://console.firebase.google.com/) kholo, apna
   project **Default Gemini Project** chuno.
2. Left upar gear ⚙️ **Project settings** par click karo.
3. Neeche **Your apps** me **Web** wala nishan `</>` dabao.
4. App nickname likho: `DhiTechne Web`. **Firebase Hosting wala tick mat
   lagao** (website GitHub Pages par hai).
5. **Register app** dabao. Jo config dikhe, usme se sirf do value chahiye:
   `apiKey` aur `appId`.
6. Repo ki file `docs/firebase-config.js` kholo aur khaali jagah me ye do
   value bhar do. `authDomain` aur `projectId` pehle se bhare hain.
   Bharte hi website login chalega — aur koi code badlaav nahi chahiye.

## 2. Login tareeke chalu karo

1. Console me **Build > Authentication > Sign-in method** kholo.
2. **Email/Password** chalu (Enable) karke Save karo.
3. **Google** chalu karke Save karo (support email apna chuno).

## 3. Website ka domain anumati me jodo

1. **Authentication > Settings > Authorized domains** kholo.
2. **Add domain** me likho: `krishrajshukla-eng.github.io`
   (bina `https://` ke, bina `/DhiTechne/` ke).
3. Ye na ho to Google login par "unauthorized-domain" galti aayegi —
   website ab ye galti Hindi me saaf batati hai.

## 4. Firestore rules publish karo

Rules repo me taiyaar hain (`firestore.rules`) — unique username, apna
profile, activity, owner jaanch sab isme hai.

1. Console me **Build > Firestore Database** kholo. Dhyaan do: upar sahi
   database chuna ho — wahi named database jo app use karta hai
   (`ai-studio-android-dataforg-...` se shuru hota hai), `(default)` nahi.
2. **Rules** tab kholo, repo ki `firestore.rules` ka poora text chipkao,
   **Publish** dabao.
3. Rules purane rahe to username/profile save par "permission-denied"
   aayega — website ye bhi Hindi me batati hai.

## 5. App Check — abhi enforce mat karo

Cloud Firestore App Check abhi **Unenforce** hi rakho. Pehle 100% request
unverified thi, enforce karne se data ruk gaya tha. Release app me ab koi
App Check provider nahi lagta, kyunki apanjikrit reCAPTCHA provider
"Firebase token invalid" de raha tha. Play Store par jaane ke baad Play
Integrity register karke, console me verified request dikhne par hi
Enforce karna. Tab tak Firestore rules hi asal suraksha hain.

## 6. Test checklist (config bharne ke baad)

1. Website kholo, **Sign in** dabao — "config adhoora hai" wala sandesh
   nahi aana chahiye.
2. **Register** se naya account banao (naam, unique username, email,
   password, bot jaanch). Username liya hua ho to sujhaav milega.
3. Logout karke wahi email-password se **login** karo.
4. **Google** se login karo.
5. App me wahi account login karke dekho — ek hi account dono jagah.
6. Galat password par Hindi sandesh aana chahiye, angrezi code nahi.
