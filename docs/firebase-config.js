// DataForge website ka Firebase config — EK hi jagah, yahi bharna hai.
//
// apiKey aur appId Firebase console ke Web app (</> wala) se bhare gaye hain.
// Poore step FIREBASE-SETUP.md me hain.
//
// Ye web config public hoti hai (website par sabko dikhti hai) — ye password
// ya secret nahi hai. Asal suraksha Firestore rules (firestore.rules) se hai.
// Password, keystore ya koi secret yahan kabhi mat likho.
export const FIREBASE_CONFIG = {
  apiKey: "AIzaSyAsolg2R27X6tGrjT_pA50_EHVMw1e6B2I",
  authDomain: "gen-lang-client-0484541423.firebaseapp.com",
  projectId: "gen-lang-client-0484541423",
  appId: "1:693378306202:web:b00e3938ce4191e5634f23",
};

// App aur website ek hi named Firestore database use karte hain,
// taaki ek hi account aur progress dono jagah chale.
export const FIRESTORE_DATABASE_ID =
  "ai-studio-android-dataforg-bb6143fe-b7d8-42a9-b45e-ed01754a1b2a";
