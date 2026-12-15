# Before you publish

Done in the app: delete my data, privacy policy text, store text, data answers.

Still needed (cannot be done from code):
1. **Apple Developer Program** ($99 a year, adult account holder). Free accounts cannot publish or use Sign in with Apple. Google Play: one-time $25 (BuddyVerse's account works).
2. **Sign in with Apple.** App Store rule 4.8 asks apps with Google sign-in to offer an equivalent private option. Email sign-in and no-account use may be accepted, but a reviewer can ask for Apple.
3. **Host the privacy policy** at a public web address (GitHub Pages works) and add a support email. Put your real contact email in `PRIVACY_POLICY.md`.
4. **Screenshots** from real phones or the Simulator (6.7-inch and 5.5-inch for Apple; phone and tablet for Google).
5. **Release builds:** an Android App Bundle signed with a release key and its SHA-1 added in Firebase; an App Store build signed with distribution certificates. Test the release build on a real phone first.
6. **Create a test account** for the reviewers and write it in the listing.
7. **Re-check the Firestore rules** and Firebase usage limits.
8. **Not done:** Spanish and other languages. The text is spread through the code and recipes and needs a native speaker to check.
