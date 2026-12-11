# Contributing to DataForge

Thank you for your interest in contributing to **DataForge**! Whether you are adding new Data Science lessons, GATE CS/DA practice questions, LeetCode/HackerRank drills, or improving Jetpack Compose layouts, your contributions are welcome.

## How to Contribute

1. **Fork the repository** on GitHub: `https://github.com/krishrajshukla-eng/DataForge`
2. **Create a feature branch**:
   ```bash
   git checkout -b feat/your-feature-name
   ```
3. **Make your changes** following our architecture guidelines:
   - Use **Kotlin** and **Jetpack Compose (Material 3)**.
   - Keep UI screens modular and under 500 lines where practical.
   - Use `Modifier.testTag(...)` on all primary interactive components.
   - Never hardcode API keys, credentials, or private tokens.
4. **Verify your build & security rules**:
   ```bash
   ./gradlew :app:assembleDebug
   firebase emulators:exec --only firestore "node --test firestore.test.js"
   ```
5. **Commit with clear messages** and open a **Pull Request** describing your changes and screenshots (if UI-related).

## Areas Where Contributions Help Most
- New Data Engineering, MLOps, and Applied Statistics modules
- Additional GATE CS & Data Science/AI (DA) verified questions
- More real-world unsolved engineering frontier references
- Accessibility, tablet/Chromebook ergonomics, and unit tests

## Support the Maintainer
If you'd like to support this open-source project financially, check the [Support & UPI Payments](README.md#-support--upi-payments) section in `README.md`.
