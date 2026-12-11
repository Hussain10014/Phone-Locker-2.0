# Phone Locker 2.0 — Build APK on GitHub (no Android Studio needed after this)

Your local sync already succeeded. This setup makes GitHub build the APK
automatically every time you push. You then download the APK from the
Actions tab and install it on your phone.

---

## One-time setup (do this once)

### 1. Create the repository on GitHub
1. Go to https://github.com/new
2. Repository name: `Phone-Locker-2.0` (or anything you like)
3. Select **Public** (private also works, Actions still run)
4. **Do NOT** tick "Add a README" / ".gitignore" / licence — your folder
   already has these files and it avoids merge conflicts
5. Click **Create repository**

GitHub will show you commands like:

```
git init
git add .
git commit -m "Phone Locker 2.0"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/Phone-Locker-2.0.git
git push -u origin main
```

### 2. Push your project folder to GitHub
Open Git Bash / PowerShell / Command Prompt, then run:

```
cd "E:\hussain\Programming\Projects\Phone Locker 2.0"
git init
git add .
git commit -m "Phone Locker 2.0 - first build"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/Phone-Locker-2.0.git
git push -u origin main
```

Replace `YOUR-USERNAME` with your GitHub username.

> If `git push` asks for a password, use a **Personal Access Token**,
> not your account password:
> GitHub → Settings → Developer settings → Personal access tokens →
> Tokens (classic) → Generate new token → tick `repo` → copy it →
> use it as the password when Git asks.

> **Already used Android Studio's Version Control?** If Android Studio
> already initialised git, skip `git init` and just run `git add .`,
> `git commit`, `git remote add ...`, `git push -u origin main`.

The included `.gitignore` already excludes `.gradle/`, `app/build/`,
`.idea/` and `local.properties`, so only source files get uploaded.

### 3. Let GitHub Actions build the APK
1. Open your repo on GitHub → click the **Actions** tab
2. A workflow named **Build APK** should start automatically on `main`
   (green/yellow dot). First build takes ~5–10 minutes.
3. Wait until it shows a green tick ✅

There's nothing else to configure — `.github/workflows/build-apk.yml`
is already in your folder and was pushed with the code.

---

## Download the APK to your phone (every build)

1. Repo → **Actions** tab → click the latest successful **Build APK** run
2. Scroll to the bottom → **Artifacts** section
3. Click `PhoneLocker2-debug-apk` — it downloads a `.zip`
4. Unzip it → you get `PhoneLocker2-debug.apk`
5. Send it to your phone (WhatsApp / USB / email / Drive), open it, tap **Install**
6. If Android blocks it: Settings → Security → allow "Install via unknown apps"
   for your browser/file manager → install again

> Use the **debug** APK for your own phone and your father's phone.
> It is signed with the debug key, installs fine, and — because this app
> only uses the standard UsageStats API + overlay permission (no
> accessibility service, no device admin) — it should not be flagged by
> Play Protect the way your first locker was.

---

## Making changes later

Every push rebuilds automatically:

```
git add .
git commit -m "describe your change"
git push
```

Then download the new APK from Actions as above.
You can also trigger a build manually:
Actions tab → **Build APK** → **Run workflow** → Run workflow.

---

## Troubleshooting

| Problem | Fix |
|---|---|
| No Actions tab / workflow never runs | Confirm `.github/workflows/build-apk.yml` is in the repo root on GitHub. Re-push. |
| Build fails in ~30 seconds | Open the failed run → check the red step. Usually a code compile error — the log names the file/line. |
| `gradlew: Permission denied` local | Already handled in the workflow (`chmod +x gradlew`). |
| Artifact expired / can't find it | Artifacts expire after 30 days. Push again (or Run workflow) to regenerate. |
| APK installs but blocked apps still open | Grant both permissions in-app: Usage access + Display over other apps, and disable battery optimisation for the app. |
| Push rejected (non-fast-forward) | `git pull --rebase origin main` then `git push` again. |

---

## Files added for GitHub builds

- `.github/workflows/build-apk.yml` — auto-builds debug + unsigned release APK
- `.gitignore` — keeps build junk and `local.properties` out of GitHub
- Real Gradle wrapper (`gradlew`, `gradlew.bat`, `gradle/wrapper/*`, Gradle 8.7)
  pinned to match Android Gradle Plugin 8.5.0
