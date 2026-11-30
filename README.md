# Iron Man Persian — Integrated Prototype (Forge 1.20.1)

This repository is a single integrated Forge 1.20.1 / Java 17 project.

## Implemented prototype features
- K key opens the Persian Skill Tree screen.
- Persian HUD: quest objectives at top-right and progression status at bottom-left.
- Inventory-material thresholds unlock prototype skill flags.
- Two resource objectives and a Mark 2 progression condition.
- Registered Iron Man-themed prototype items.
- GitHub Actions workflow builds and uploads the JAR artifact.

## Important limits of this prototype
This is not yet a complete playable Iron Man suit mod. The current prototype does not implement functional armor equipment, persistent server-side player progression, flight, active abilities, custom armor models, a full JARVIS system, or a narrative campaign. The current progression logic is a client-side prototype and is not suitable for a public multiplayer server. These features require further implementation and testing.

## Build
- Minecraft 1.20.1
- Forge 47.x
- Java 17
- Gradle 8.8

GitHub Actions runs `gradle build`; the artifact is uploaded as `IronManPersian-JAR`.
