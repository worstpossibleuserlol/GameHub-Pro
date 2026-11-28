# GameHub Pro 1.0.0 Pre-Alpha

## Build identity

- Version: `1.0.0 Pre-Alpha`
- Requested APK artifact: `GameHub_Pro_1.0.0.apk`
- Android module: `android-app/`
- Application ID: `com.gamehubpro.app.prealpha`
- Minimum Android version: Android 8.0 (API 26)
- Build type: debug; Android's debug signing key is used by Gradle
- CI workflow: `.github/workflows/android-prealpha.yml`

The APK is an internal development artifact. It is not a production-signed release.

## What this first build actually contains

- A native Android application entry point.
- A device report based on Android framework APIs: model, Android version, supported ABIs, total RAM, reported OpenGL ES requirement, and the Vulkan feature flags advertised by Android.
- Explicit status labels for planned operating-system targets and services.
- A reproducible GitHub Actions build that renames the output to the requested APK filename.

The device report does not identify the exact GPU renderer, validate Vulkan driver quality, detect usable KVM/GenieZone access, or prove that a guest operating system can boot.

## Not implemented in this Pre-Alpha

- QEMU/crosvm VM runtime or a bootable Linux/Windows guest.
- Linux ARM64 graphical desktop.
- Windows ARM64, Windows x86-64, or Linux x86-64 guest execution.
- Desktop Mode, virtual display, touch-to-mouse input, on-screen PC keyboard, or physical/Bluetooth passthrough.
- Shared folders, clipboard bridge, VM snapshots, backups, or recovery.
- Steam or Epic account authentication, store/library sync, downloads, installation, or launch.
- The official Epic Games Launcher executable.

These items are not advertised as working. They must be implemented and tested before a release claim is made.

## Release gate

1. GitHub Actions must complete the Android build successfully.
2. Install the resulting APK on a real Android device and verify launch, navigation, and the accuracy of the device report.
3. Add and test the Linux guest backend before advertising Linux ARM64 as supported.
4. Test input, desktop rendering, shared folders, and recovery against a real guest.
5. Add Epic integration only after account authentication, library sync, download/install, and launch are verified end to end.
6. Publish a production-signed artifact only after signing and license/attribution checks are complete.


## Build validation log — 2026-11-28

- GitHub Actions run [#46121917380](https://github.com/worstpossibleuserlol/GameHub-Pro/actions/runs/46121917380) completed successfully.
- Build source commit: `b7e19b06425078936abec09829e68540d79219a0`.
- Artifact name: `GameHub_Pro_1.0.0.apk`.
- The downloaded artifact contained the APK with the exact requested filename. Its archive passed ZIP integrity validation.
- APK SHA-256: `12d85ecf4a87eeeabb8b5eeca6bee57345b6cad562432fd2c0ad598bf20b0fbd`.
- The APK has not been installed or functionally tested on a physical Android device. The successful CI build proves compilation and artifact upload only.
- A newer run using the updated Android SDK setup action is being checked separately; it does not change the app source in the successful build above.
