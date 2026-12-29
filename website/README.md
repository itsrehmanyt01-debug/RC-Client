# RC Client Website

A custom, responsive landing page for RC Client. The site lives in `website/` so it does not interfere with the existing Minecraft client source tree.

## What's included
- Original RC Client visual identity, responsive layout and motion effects
- Feature, cosmetics concept, downloads and news sections
- Sign-in / create-account modal UI
- Firebase Authentication integration points: email/password, Google popup and password reset
- GitHub Pages deployment workflow

## 1. Configure Firebase Authentication
The account UI is included, but real accounts require a Firebase project (GitHub Pages is static hosting and cannot store accounts securely by itself).

1. Create a project at https://console.firebase.google.com/.
2. Add a Web App and copy its Firebase config.
3. In Firebase Console → Authentication → Sign-in method, enable **Email/Password** and **Google**.
4. In Authentication → Settings → Authorized domains, add your GitHub Pages domain (for example, `itsrehmanyt01-debug.github.io`).
5. Open `website/index.html` and replace the empty `firebaseConfig` values in the module script with your Firebase web-app config.
6. Commit the change. Firebase web config is intended to be public; do not put service-account keys or private server credentials in this file.

Until this is configured, the site clearly reports that authentication is not configured. No fake/local-only account system is presented as secure login.

## 2. Publish on GitHub Pages
The workflow at `.github/workflows/pages.yml` deploys the `website/` directory whenever changes are pushed to `main`.

If GitHub Pages has not been enabled for this repository yet:
- Open **Settings → Pages**.
- Under **Build and deployment**, choose **GitHub Actions**.
- Ensure Actions are allowed to deploy Pages.

The expected site address is:
https://itsrehmanyt01-debug.github.io/RC-Client/

## 3. Real downloads
The Download buttons currently link to the repository's Releases page. Publish a Windows installer/launcher release there before advertising a direct download. Cosmetic previews are design concepts, not proof that those cosmetics are implemented in the Minecraft client.

## 4. Local preview
Open `website/index.html` in a browser. For module imports and Firebase testing, use a local static server rather than opening the file directly.
