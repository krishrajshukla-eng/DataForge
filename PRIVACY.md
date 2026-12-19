# DhiTekhne Privacy Policy

Last updated: 2026-12-19

DhiTekhne is a free, open-source learning app and web workspace. This page
explains, in plain language, what data the Android app stores, why, and how
you can delete it. It describes the app as it actually behaves today; if
behaviour changes, this page changes with it.

## What we store, and why

When you sign in with Google, the app creates a profile in Cloud Firestore
(Firebase) containing:

- Your account ID and the display name from your Google account
- Your chosen learning track, skill level and daily study minutes
- Your progress: XP, streak, completed topics, solved challenges, bookmarks
- Quiz attempts, roadmap items and interview-evaluation reports you generate

This data exists so your progress follows you across sessions. It is readable
by your own signed-in account under the Firestore security rules in
[`firestore.rules`](firestore.rules). The verified project owner can see, in
Owner mode only: your name, email, username, progress counts, section
activity, login-device last-seen records, premium transaction-ID requests,
and reviews/news you submit for approval. The owner never sees your password
or the text of questions you ask Wanda/AI.

## Analytics (owner counts)

To understand roughly how many people use DhiTekhne and which sections are
popular, the app logs two minimal events:

- A visit event: account ID, chosen track, and server time
- A section event: account ID, section name (for example `LEARN` or
  `AI_SATHI`), and server time, at most once per section per minute

These events deliberately do **not** contain your name, email, device type,
or anything you typed. In particular, questions you ask Wanda are never
written to analytics. Analytics events are visible only to the project owner
account and to you.

## Public content

Research posts and comments you publish are public to signed-in users and
show the display name you posted with. Do not post personal information you
do not want others to see.

## AI features

Questions you send to AI features (Wanda, code review, interview
evaluation) are sent to the configured AI provider (Firebase AI Logic /
Google Gemini) to generate a reply. They are not stored in DhiTekhne
analytics. The provider's own terms apply to that processing.

## Web workspace

The web workspace (`docs/index.html`) runs in your browser. Progress and any
AI API key you choose to paste are stored only in your browser's
`localStorage` and sent directly to the provider you selected. Clearing your
browser storage deletes them.

## Retention and deletion

- **Delete in the app:** open your profile, tap **Delete My Data**, and
  confirm. This permanently deletes your profile, progress, quiz attempts,
  roadmap items, interview reports and analytics events, then signs you out.
- Public research posts and comments are community content and are not
  removed by Delete My Data. To request their removal, open an issue on the
  [GitHub repository](https://github.com/krishrajshukla-eng/DhiTekhne/issues)
  from an account that identifies you as the author, or use the contact
  details in the README.
- Deleting data does not delete your Google account. Signing in again after
  deletion creates a fresh, empty profile.

## Voice input (microphone)

Wanda ka mic button dabane par hi app microphone permission maangta hai
(RECORD_AUDIO). Awaaz Android ke speech recognition se text banti hai; wo
text AI provider ko ja sakta hai jaise likha hua sawal jata hai. DhiTekhne
audio record karke apne server par nahi rakhta. Mic band rakhna hai to
permission mat do — typing hamesha chalti hai.

## Bot protection, honestly

The sign-in screen shows a quick math check. That only slows down casual
automation; it is not server-verified security. Firebase App Check is **not enforced yet** (Play Integrity is planned after
Play Store release), so it does not currently block unauthorized clients. Firestore rules additionally require a signed-in account,
server timestamps, fixed field sets and size limits on every write.

## Contact

Questions about this policy: open an issue on the
[GitHub repository](https://github.com/krishrajshukla-eng/DhiTekhne/issues).
