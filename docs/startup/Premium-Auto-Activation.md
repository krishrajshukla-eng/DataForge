# Premium account activation — design (owner na ho tab bhi)

Owner ki maang: koi Premium le to owner maujood na ho tab bhi features uske
account par mil jayein.

## Sachhai pehle

Manual UPI (personal UPI ID par bhugtan) ka transaction / UTR ID akela
bhugtan ka saboot nahi hai — koi bhi nakli ID likh sakta hai, aur bank/UPI
se muft, legal tareeke se us ID ki jaanch ka koi public raasta nahi hai.
Isliye "ID dala = poora mahina" karna fraud ka khula raasta hota. Jhootha
auto-activation nahi dikhaya jayega.

## Ab kya chalta hai (web + app, ek hi account)

1. Grahak sign in karke UPI bhugtan karta hai, phir transaction ID jama
   karta hai.
2. Request uske account se jud jati hai (`premium_requests`, doc id hi
   transaction ID — ek ID ek hi baar, dobara istemal band).
3. **Turant 72 ghante ka provisional access** account par sakriya ho jata
   hai (`premium_entitlements`), saaf label ke saath ki jaanch chal rahi
   hai. Owner so raha ho, exam de raha ho — features tab bhi chalte hain.
   Provisional 25 din me ek hi baar milta hai, taaki nakli ID se baar-baar
   muft na mile.
4. Owner jab aaye, app ke Owner mode me "Premium jaanch kataar" me email,
   plan, rakam aur transaction ID dikhta hai. UPI app/bank me bhugtan
   jaanch kar ek tap Approve — poora mahina (30 din) grahak ke account par
   apne aap sakriya, code email karne ki zaroorat khatam. Asweekar karne
   par provisional access band ho jata hai.
5. Purana activation-code wala raasta website par ab bhi chalta hai
   (purane grahakon ke liye).

Suraksha Firestore rules se hai: request sirf apne account ke liye, email
auth email se milti hui, rakam plan se bandhi, provisional ki seema
(72 ghante / 25 din) rules me pakki, entitlement padhna sirf apna ya
verified owner. Nayi `firestore.rules` Firebase console me publish karni
hongi tabhi ye chalega.

## Asli poora auto kab hoga

Jab grahak badhein: Razorpay (ya koi payment gateway) judne par bhugtan
gateway par hoga, gateway ka signed webhook Cloudflare Worker par aayega,
Worker signature jaanch karke entitlement ko `active` karega — tab owner
ke bina, jaanch ke saath, poora mahina turant sakriya hoga. Worker ka
khaka `worker/` me hai; gateway account aur secret owner khud dalega,
kabhi chat/repo me nahi.

## Payment interface aur Razorpay demo (2026-12-19)

Web + app me apna payment interface hai: coupon pehle, phir plan aur tareeka (UPI asal; Card/Netbanking Razorpay DEMO, saaf likha). Demo me asal paisa nahi lagta, card jaankari kabhi nahi li jati, Premium sakriya nahi hota. Purchase ki poori jaankari owner (krishrajshukla@gmail.com) ko email karne ka button hai aur asal purchase owner kataar me dikhti hai. Apne aap email notification ke liye Razorpay webhook + email service (Worker deploy) chahiye — bina uske auto-email ka jhootha daava nahi.
