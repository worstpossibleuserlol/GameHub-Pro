# Third-party component review for 1.0.0 Pre-Alpha

This is an initial compatibility and licensing review, not a declaration that any external code has been copied into the Android app.

| Project | Observed license | Potential use | Important limitation |
|---|---|---|---|
| [GameHub](https://github.com/tkashkin/GameHub) | GPL-3.0 | Existing desktop launcher/data-source reference | Archived Linux desktop Vala/GTK project; it is not an Android build target |
| [GameNative](https://github.com/utkarshdalal/GameNative) | GPL-3.0 | Android reference for PC game libraries and Epic integration | Must review its specific modules, submodules, notices, and build inputs; do not copy signing credentials |
| [Legendary](https://github.com/legendary-gl/legendary) | GPL-3.0 | Epic account/library/download/launch backend candidate | CLI-first; documented platforms do not include Android |
| [Heroic Games Launcher](https://github.com/Heroic-Games-Launcher/HeroicGamesLauncher) | GPL-3.0 | Epic store UX and integration reference for Linux desktop | Electron desktop app; not a direct Android dependency |
| [DroidVM](https://github.com/Droid-VM/DroidVM) | GPL-3.0 plus repository-specific additional permissions for upstream contribution | Reference for Android VM management, QEMU/crosvm, VNC, and guest integration | Its README requires root and a supported hypervisor device node; listed MediaTek hardware starts at Dimensity 9000 with GenieZone. It is not a safe universal default for the project's Android target range |

## Current integration decision

- Keep the original GameHub source and its GPL-3.0 notices intact.
- Build the Android application as a separate native module because GTK/Polkit/X11 desktop dependencies do not form an Android app.
- Study GameNative's Epic implementation and Legendary's Epic backend before selecting the exact integration boundary.
- Treat DroidVM hypervisor support as optional and probe device/kernel capabilities at runtime; never infer support from the SoC marketing name alone.
- Prefer QEMU software emulation as a potential broad-compatibility fallback, but only advertise it after a working Android build and real guest boot tests.
- Do not bundle third-party launchers, runtimes, firmware, game files, private keys, or account tokens without reviewing their distribution terms and provenance.

## License hygiene

The existing GameHub code is GPL-3.0. Any derivative work that incorporates GPL-3.0 code must follow the license obligations for the combined work. Keep a per-component record of source URL, pinned commit, license, local modifications, required notices, and shipped binary/source correspondence. Re-check each dependency's license and submodules at the exact commit used; repository-level license badges do not replace file-level notice review.
