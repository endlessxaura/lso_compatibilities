# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Fixed
- Hexalia's Bloomwrap Robes will now have the appropriate thermal resistance

## [2.1.0] - 2026-12-14

### Added
- Minecolonies mod support
- Immersive Armors mod support

### Changed
- The hot soup was misconfigured. LSO soups tend to be Hot Food I for one minute, so I aligned this datapack with those values.

## [2.0.0] - 2026-12-12

### Added
- Evertyhing Is Copper mod support
- Hexalia mod support

### Changed
- Armor set resistances are now built using a [builder pattern](https://refactoring.guru/design-patterns/builder). This makes the code a lot more readable and extensible. However, dependent projects will need to update their configs to work with the most recent version.
- Block temperatures also now use a builder pattern for states.

## [1.0.1] - 2026-12-10

### Added
- Twilight Forest mod support
- Thirst for the food within the existing mods and Twilight Forest

### Fixed
- The Aether's dimension now has a temperature of 13 degrees celcius.
- Tweaking The Aether's biomes to have a little variance

## [1.0.0] - 2026-12-08

### Added
- Aether mod support
- Deep aether mod support
- Lucky's Armory mod support
- Lucky's Wardrobe mod support