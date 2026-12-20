# NOVA TUNE Starter v0.1
Android Java prototype with AMOLED-inspired UI and local audio picker/playback. Not yet a complete music service.

## Build using GitHub on mobile
1. Upload these files to the root of your empty GitHub repository, keeping folders intact.
2. Open the Actions tab and select **Build NOVA TUNE APK**. Choose **Run workflow** (or push to `main`).
3. Once the workflow succeeds, open the run and download **NovaTune-debug-apk** under Artifacts.
4. Extract the artifact ZIP on your phone and install `app-debug.apk` if you trust the build.

The APK is a debug build. The project has not been compiled or tested in this environment.
No YouTube or Spotify streaming is included. Playback stops when the Activity is destroyed; background playback is not yet implemented.
