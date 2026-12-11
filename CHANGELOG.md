# Changelog
All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

## [0.4.1] - 2026-12-11
### Fixed
- Log spam in 26.4

## [0.4.0] - 2026-12-10
### Removed
- Entity selector permissions/weights/limits

## [0.3.6] - 2026-05-18
### Added
- Game rule menu support (@qwertycxz)

## [0.3.5] - 2026-01-24
### Fixed
- Missing mixin in 1.20.1

## [0.3.4] - 2026-01-05
### Fixed
- Mixin crash in 1.21.6–1.21.10

## [0.3.3] - 2026-01-04
### Fixed
- Mixin crash in 1.21.1–1.21.5

## [0.3.2] - 2026-01-04
### Changed
- Promoted to stable

### Fixed
- Client mixin crash on 1.21.11

## [0.3.1] - 2025-08-13
### Fixed
- Performance degradation in 0.3.0

## [0.3.0] - 2025-08-05
### Added
- Fine-grained selector permission
- Selector weights
- Selector limits

## [0.2.11] - 2025-07-10
### Fixed
- Gamemode switcher in 1.21.6+

## [0.2.10] - 2025-06-19
### Fixed
- Entity selector issues on 1.21.6

## [0.2.9] - 2025-05-29
### Added
- 1.21.6-pre release

### Fixed
- Use java 17 to compile 1.20.1

## [0.2.8] - 2025-05-23
### Changed
- Use stonecutter to support 1.20.1, 1.21.1, 1.21.4 and 1.21.5

## [0.2.7] - 2025-05-21
### Fixed
- Behaviour of 'minecraft.bypass.whitelist' permission

## [0.2.6] - 2025-05-04
### Changed
- Improved mod compatibility

## [0.2.5] - 2025-05-01
### Fixed
- Server watchdog crashes
- Client side crash

## [0.2.4] - 2024-08-08
### Added
- Debug chart permission

## [0.2.3] - 2024-02-10
### Added
- Redirector mod compatibility

## [0.2.2] - 2023-08-27
### Removed
- Multi-version residue

### Fixed
- Using wrong fallback command node requirement

### Changed
- `minecraft.command.<command>.*` are granted by default

## [0.2.1] - 2023-07-01
### Fixed
- Checking permissions to early

## [0.2.0] - 2023-06-07
### Removed
- Multiversion support
### Fixed
- `minecraft.gamemode.<gametype>` permission in 1.19.3 and later
### Changed
- Operator block permissions
- Updated to 1.20

## [0.1.5] - 2023-03-19
### Fixed
- Registry version detection

## [0.1.4] - 2023-02-06
### Added
- Execute command modifiers

### Fixed
- Version range check
- Incompatibility with *ShetiPhianCore*

## [0.1.3] - 2022-12-13
### Changed
- Updated to 1.19.3

### Fixed
- `minecraft.adminbroadcast.receive` not working

## [0.1.2] - 2022-11-14
### Fixed
- Whitelisted players with `minecraft.bypass.whitelist` set to false are not able to join

### Changed
- Improved gamemode selector

## [0.1.1] - 2022-10-22
### Changed
- Use API for offline permissions

## [0.1.0] - 2022-10-07
Init
