# Return by Death — Fabric 26.4.1

A client-side Fabric mod that plays a sound whenever your Minecraft player respawns.
It detects the replacement of the local player entity, so it works in singleplayer
and on multiplayer servers without needing the mod installed server-side.

## Important: add your own audio file

The Re:Zero sound recording is copyrighted, so this project does not include it.
Add an audio file you are allowed to use at:

`src/main/resources/assets/return_by_death/sounds/return_by_death.ogg`

The filename and folder must match exactly. OGG Vorbis is the expected format.
The mod is configured to play that file at normal volume and pitch.

## Build

Requirements:
- Java JDK 25
- Gradle 9.8
- Internet connection for Gradle to download Minecraft/Fabric dependencies

From this folder, run:

**Windows**
```bat
gradle build
```

**macOS/Linux**
```sh
gradle build
```

The finished mod JAR will be in `build/libs/return-by-death-1.0.0.jar`.

## Install
1. Install Fabric Loader for Minecraft 26.4.1.
2. Install Fabric API 0.170.0+26.4.1.
3. Put the built JAR in your `.minecraft/mods` folder.
4. Launch the Fabric 26.4.1 profile.

This is a client-side mod. You do not need to install it on a server.

## Notes
- The sound only plays after an actual respawn, not on the initial world join.
- The project targets Minecraft 26.4.1 (the 26.4 line) and Fabric Loader 0.20.1.


## Build automatically online (GitHub Actions)

This project includes `.github/workflows/build.yml`.

1. Create a GitHub repository and upload the **contents** of this project folder.
2. Open the repository's **Actions** tab.
3. Select **Build Return by Death** and click **Run workflow** (or push a commit to `main`/`master`).
4. When the run finishes, open it and download the `return-by-death-jar` artifact.

GitHub Actions builds the project using Java 25 and Gradle 9.8.0. If the build fails,
open the failed run and share the error log so the project can be corrected.
