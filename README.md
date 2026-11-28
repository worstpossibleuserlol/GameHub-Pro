# GameHub Pro

**An ambitious Android PC ecosystem built as a two-person project and based on the GameHub codebase.**

GameHub Pro aims to bring a complete, flexible PC-style environment to Android devices. The long-term vision is to support full Windows and Linux virtual machines, multiple guest CPU architectures, PC gaming libraries, desktop interaction, and a unified management experience in one Android application.

> **Project status:** This repository currently contains the inherited GameHub codebase. The Android-focused platform described below is the project vision and development roadmap, not a claim that every listed feature is already implemented or working. Features will be marked as available only after they are built and tested.

## Our vision

One Android app. Two operating systems. Four primary guest targets:

- Windows ARM64
- Windows x86-64
- Linux ARM64
- Linux x86-64

Windows and Linux will run in separate environments with independent virtual machines, storage, settings, and runtime configurations. Where technically supported, shared folders and clipboard integration may allow the environments to exchange files and text.

GameHub Pro is intended for a broad range of Android devices—not only devices with Mali graphics. Compatibility will depend on the device's actual CPU, GPU, drivers, Android version, available memory, storage, and virtualization support.

## Planned features

### Unified launcher and library

- A modern, gaming-oriented home screen inspired by the organization and library experience of GameHub.
- A unified library for games and applications, with environment, installation state, launch options, and compatibility information.
- Planned Steam and Epic Games library integrations, subject to supported authentication methods, APIs, and each platform's terms.
- Clear distinctions between owned, installed, launchable, and actually tested games. Ownership will never be presented as proof of compatibility.

### Windows and Linux environments

- Full Windows guest operating systems rather than relying only on Wine or Proton.
- Full Linux distributions with graphical desktop environments, package management, and ordinary Linux applications.
- Separate virtual machines for each operating system and architecture.
- VM creation, configuration, import, export, cloning, snapshots, backups, and recovery tools where the selected backend supports them.
- Configurable virtual CPU, memory, storage, display, and networking settings, with safeguards against unsafe resource allocation.

### Runtime Center

A central place to manage virtualization and compatibility components, potentially including:

- QEMU and supported hardware-virtualization backends such as KVM when exposed by the device.
- CPU emulation components, UEFI firmware, storage controllers, graphics and audio backends, and guest integration tools.
- Runtime installation, updates, version selection, integrity checks, and diagnostics.
- User-imported runtime components where licensing and technical compatibility allow.

### Desktop Mode and input

- A PC-style desktop experience with a taskbar, application launcher, windows, file manager, workspaces, and display controls.
- Automatic Desktop Mode when a physical keyboard and mouse are detected, with user override.
- Touchscreen interaction for devices without peripherals.
- An on-screen keyboard enabled by default, appearing when text input is needed, with access to special keys and function keys.
- Optional controller navigation and configurable controller profiles. A controller will not be required.

### Device, USB, Bluetooth, and shared resources

- Hardware detection for CPU architecture, GPU and driver capabilities, graphics APIs, memory, storage, and available virtualization features.
- Support investigation across Mali, Adreno, PowerVR, Immortalis, and other Android GPU families.
- USB and Bluetooth keyboard, mouse, controller, audio, and storage support where Android permissions and the virtualization backend allow it.
- Shared folders between Android and guest systems, plus shared clipboard support where guest integration makes it possible.
- Display, audio, networking, and peripheral diagnostics.

### Compatibility and performance

- A Compatibility Center that reports evidence-based results: **Compatible**, **Partially compatible**, **Experimental**, **Unsupported**, or **Not tested**.
- Performance monitoring for available metrics such as FPS, frame time, CPU, GPU, memory, temperature, storage, and network activity.
- Per-game settings, display profiles, fullscreen options, and controller configurations.
- Recovery guidance for failed boots, damaged virtual disks, and runtime problems.

## Important technical limits

GameHub Pro will not promise universal acceleration or compatibility based on a device's marketing name or GPU alone. ARM64 guests may use hardware virtualization only when the Android device, kernel, and selected backend expose and support it. Running x86-64 guests on an ARM Android device will generally require CPU emulation and may be significantly slower.

GPU acceleration, USB/Bluetooth passthrough, microphone forwarding, multiple monitors, suspend/resume, and bridged networking are all dependent on hardware, Android restrictions, drivers, and backend support. Unsupported capabilities must be reported honestly rather than simulated or advertised as working.

Windows installation and activation must follow Microsoft's licensing requirements. Steam, Epic Games, and other third-party services remain subject to their respective terms and technical limitations.

## First milestone branch layout

The first milestone is split into focused work branches so each part can be developed and reviewed separately. All five branches begin from the same documented `master` baseline:

| Branch | Scope |
|---|---|
| `milestone-1-foundation` | Android application foundation, device capability detection, and VM/runtime scaffolding |
| `milestone-1-linux-arm64` | Booting and running a full Linux ARM64 guest with a virtual disk |
| `milestone-1-desktop-mode` | A usable guest desktop interface, display handling, and desktop interaction |
| `milestone-1-input-bluetooth` | Touch input, on-screen keyboard, and supported physical or Bluetooth keyboard/mouse input |
| `milestone-1-shared-folders` | Safe shared-folder access between Android storage and the Linux guest |

These are development workstreams, not completed features. Each branch must be implemented and tested before its work is considered finished. Changes should be reviewed and integrated into `master` only after they are ready. The branches are intentionally separate; hardware-dependent features must be validated on actual devices.

## Development roadmap

The roadmap is a direction, not a promise that every milestone is complete.

1. **Foundation:** inspect and adapt the inherited codebase, establish the Android application architecture, device detection, launcher, VM management, and Runtime Center.
2. **Linux environments:** investigate and implement Linux ARM64 boot first, then Linux x86-64 through emulation, including storage, networking, and a graphical desktop.
3. **Windows environments:** investigate Windows ARM64 virtualization and Windows x86-64 emulation, followed by installation, input, storage, graphics, and audio support.
4. **Desktop Mode:** build the desktop interface, window management, automatic keyboard-and-mouse detection, and touchscreen keyboard.
5. **Connectivity:** add supported USB and Bluetooth devices, controller support, shared folders, clipboard, and audio integration.
6. **Gaming libraries:** investigate Steam and Epic integrations, library organization, installation tracking, launch workflows, and compatibility reporting.
7. **Reliability and advanced tools:** snapshots, backups, recovery, VM import/export, performance monitoring, and expanded networking and display options.
8. **Testing and release preparation:** validate each operating system and architecture independently, test across different Android devices, fix bugs, and publish only builds whose status is accurately documented.

A proposed first milestone is a usable Linux ARM64 desktop environment with touchscreen input, a physical keyboard and mouse, shared-folder support, and a stable desktop interface. Other targets will follow as their foundations are validated.

## Compatibility policy

Device support is a test result, not an assumption. We aim to support as many Android devices as practical, including different CPU and GPU vendors. A device may support one guest configuration but not another. Results will be recorded separately for each tested device, guest architecture, operating system, runtime, and relevant graphics backend.

Experimental features will not be treated as stable defaults until testing supports that decision. Performance claims will be based on measurements, not invented estimates.

## Project structure and team

GameHub Pro is a **duo project**:

- **Project owner:** the user, responsible for the project direction, priorities, decisions, device testing, feedback, and approvals.
- **AI development partner:** ChatGPT by OpenAI, assisting with research, technical planning, architecture, documentation, code review, debugging, and test planning.

There is no ten-person development team or hidden group of contributors. The project is planned and coordinated by these two partners. The project owner makes final decisions, and technical work must be checked against the actual repository and test results.

## Credits and acknowledgements

- **GameHub upstream project:** the original project and codebase on which this repository is based. The upstream project, its authors, and its contributors retain credit for their original work.
- **GameHub Pro project owner:** project concept, product direction, feature priorities, requirements, and hands-on testing.
- **ChatGPT (OpenAI):** AI-assisted research, planning, documentation, implementation support, and debugging assistance.

GameHub Pro is an independent project. It is not an official release of the original GameHub project, and no endorsement by the upstream maintainers is implied. Third-party names and services belong to their respective owners.

## Upstream project and licensing

This repository includes the upstream GameHub codebase and its existing `COPYING` file, which identifies the GNU General Public License, version 3. Preserve the applicable license and copyright notices when modifying or redistributing covered code. Review the full license and the notices attached to individual files before distributing builds or incorporating additional components.

The original GameHub name, artwork, and icon are upstream project assets. This project intends to retain the original GameHub app icon rather than create a redesigned Pro icon, subject to the applicable rights and license terms. The GameHub Pro name is used to identify this independent fork; it does not imply ownership of upstream trademarks or branding.

## Current status and contributions

This is an early-stage project vision and planning document. Do not assume that planned features are available until the repository contains the implementation and the feature has been tested. Build instructions and supported platforms will be updated when the Android application and its build process are established.

Because this is a two-person project, outside contributions are not part of the current team plan. Bug reports, reproducible test results, and technical feedback may still help us identify issues and improve the project.

---

**GameHub Pro — a shared project to bring a flexible PC experience to Android, built carefully and tested honestly.**


## Android 1.0.0 Pre-Alpha

The Android application is being developed in the separate `android-app/` Gradle project. The inherited `src/` tree is the original Vala/GTK Linux desktop application and is **not** an Android build target.

The first Android Pre-Alpha foundation provides a native device-information screen and a reproducible debug-APK workflow. It is not yet a working PC emulator: Linux/Windows guest boot, runtime installation, Desktop Mode, guest input, shared folders, and Epic Games sign-in/download/launch are not implemented in this build. These features remain gated until their backends are connected and tested.

The configured CI artifact name is `GameHub_Pro_1.0.0.apk`. It is a debug-signed Pre-Alpha artifact, not a production-signed release. A successful Android build must be confirmed in GitHub Actions before an APK is considered available.
