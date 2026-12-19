# Security Policy

## Supported Versions

| Version | Supported |
| :--- | :---: |
| 1.1.x | Yes |
| 1.0.x | Security fixes only |

## Built-In Security Architecture

DhiTechne enforces defense-in-depth across client and cloud layers:
1. **Bot Protection**: Interactive "I'm not a robot" human verification + timing check on sign-in combined with **Firebase App Check (reCAPTCHA)**.
2. **Authentication**: Google Sign-In via Jetpack Credential Manager (`GetSignInWithGoogleOption`). Anonymous or unverified sign-ins are prohibited.
3. **Zero-Trust Cloud Rules**: Every Firestore collection enforces strict schema validation, field allowlists, and ownership isolation in `firestore.rules`.
4. **Verified Owner Isolation**: Owner Mode controls and global visitor/activity tree queries are restricted strictly to the verified owner account (`email_verified == true`).
5. **No Embedded Secret Keys**: AI features use Firebase AI Logic rather than hardcoded API keys in client code.

## Reporting a Vulnerability

If you discover a security vulnerability, please **do not** open a public GitHub issue. Instead, email **krishrajshukla@gmail.com** with:
- A clear description of the vulnerability and reproduction steps
- Affected files or Firestore rule paths
- Suggested remediation (if known)

We aim to acknowledge reports within 48 hours and ship verified fixes promptly.
