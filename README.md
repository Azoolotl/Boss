# Boss — Fabric Mod Build Project

This repository is configured to compile a Fabric mod for **Minecraft 1.21.11** with **Java 21**.

## Where to put your source code

- **Common and server-side Java:** `src/main/java/`
- **Client-only Java:** `src/client/java/`
- **Mod metadata, textures, models, sounds, language files and other resources:** `src/main/resources/`

Keep Java package names aligned with their folder paths. For example, a class declared as `package com.azoolotl.boss;` belongs in `src/main/java/com/azoolotl/boss/`.

The starter entrypoints are:
- `src/main/java/com/azoolotl/boss/BossMod.java`
- `src/client/java/com/azoolotl/boss/BossClient.java`

If your source already has its own main initializer or package, replace the starter entrypoint and update the `entrypoints` section in `src/main/resources/fabric.mod.json` to match it.

## Build locally

Use JDK 21.

**Windows**
```powershell
.\gradlew.bat build
```

**Linux / macOS**
```bash
./gradlew build
```

The remapped mod JAR is produced in `build/libs/` (normally `boss-1.0.0.jar`). A separate `-sources.jar` is also generated.

## Automatic build

Every push and pull request triggers the GitHub Actions workflow at `.github/workflows/build.yml`. Open the repository's **Actions** tab, open the latest successful **Build Fabric Mod** run, and download the **Boss-Fabric-JAR** artifact.

## Project versions

- Minecraft: 1.21.11
- Java: 21
- Fabric Loader: 0.20.1
- Fabric API: 0.141.1+1.21.11
- Yarn: 1.21.11+build.5
- Gradle: 9.9.4
