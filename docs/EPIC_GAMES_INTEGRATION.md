# Epic Games integration plan

Epic Games is included in the GameHub Pro product plan. The Pre-Alpha Android shell does not yet sign in to Epic or access an Epic library.

## Two separate targets

1. **Epic account and library integration:** account authorization, owned-game catalog, metadata, installation state, download/update queue, cloud-save support where available, and launching through a compatible runtime.
2. **Official Epic Games Launcher compatibility:** running Epic's Windows launcher executable inside a working Windows guest or another verified compatible Windows runtime. This is a separate compatibility target and must not be represented as an Android-native Epic app.

The first target can be developed before the official Windows launcher is proven compatible. A store-library integration is not the same thing as packaging or redistributing Epic's proprietary launcher.

## Candidate open-source components

- [GameNative](https://github.com/utkarshdalal/GameNative): GPL-3.0 Android project with Epic store integration. It is the closest Android reference for account/library flows and game-launch integration. Inspect the exact source files and its third-party notices before copying or adapting anything. Do not copy its signing keys, keystore files, release credentials, analytics identifiers, or unrelated proprietary components.
- [Legendary](https://github.com/legendary-gl/legendary): GPL-3.0 command-line client for Epic account authentication, game listing, downloading, installation, updating, and launching. Its upstream project currently documents Linux, Windows, and macOS support; Android integration would require a compatible execution environment and a tested port/integration layer.
- [Heroic Games Launcher](https://github.com/Heroic-Games-Launcher/HeroicGamesLauncher): GPL-3.0 desktop launcher for Epic, GOG, and Amazon. It uses Legendary for Epic services. Its Electron desktop application is not a drop-in Android module.

All reuse requires preserving applicable copyright notices, license texts, modification notices, and third-party attributions. Public availability or project-owner permission from this repository's maintainer does not override another author's license or trademark rights.

## Authentication and compatibility rules

- Use an upstream-supported authorization flow; never embed private account credentials or hard-code secret tokens in the app.
- Store any user authorization data using Android's secure storage facilities and provide a disconnect/revoke path.
- Do not scrape private endpoints or bypass Epic's authentication, anti-cheat, DRM, or account protections.
- Show separate states for account linked, game owned, game installed, launch attempted, and game verified working.
- Test downloads, updates, cloud saves, online authentication, and game launch separately. A successful library sync does not prove that a title runs.
