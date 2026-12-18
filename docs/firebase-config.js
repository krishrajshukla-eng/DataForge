// DataForge website ka Firebase config — EK hi jagah, yahi bharna hai.
//
// Kya bharna baki hai: sirf apiKey aur appId (neeche khaali hain).
// Kahan se milega: Firebase console > Project settings (gear) > Your apps >
// Web app (</> wala) jodo, wahan jo config dikhe usme se apiKey aur appId
// yahan chipka do. Poore step FIREBASE-SETUP.md me hain.
//
// Ye web config public hoti hai (website par sabko dikhti hai) — ye password
// ya secret nahi hai. Asal suraksha Firestore rules (firestore.rules) se hai.
// Password, keystore ya koi secret yahan kabhi mat likho.
export const FIREBASE_CONFIG = {
  apiKey: "",
  authDomain: "gen-lang-client-0484541423.firebaseapp.com",
  projectId: "gen-lang-client-0484541423",
  appId: "",
};

// App aur website ek hi named Firestore database use karte hain,
// taaki ek hi account aur progress dono jagah chale.
export const FIRESTORE_DATABASE_ID =
  "ai-studio-android-dataforg-bb6143fe-b7d8-42a9-b45e-ed01754a1b2a";
