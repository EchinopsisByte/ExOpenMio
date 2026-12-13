# ExOpenMio

Enchanted and maintained open-source reconstruction of the Mio Client (Minecraft 1.21.1 Fabric utility mod) from its obfuscated jar — deobfuscated, decompiled, remapped to Yarn, and patched into a buildable Fabric Loom project.

## Build and checks

Use JDK 21 and the Gradle 8.8 wrapper. Fabric Loom 1.7.4 targets Minecraft 1.21.1 with Yarn 1.21.1+build.3. On Windows use `.\gradlew.bat` in place of `./gradlew`.

- `./gradlew build` runs the offline safety checks and produces `build/libs/mio-client-1.0.0.jar`.
- `./gradlew safetyCheck` checks integration defaults, URL handling, selected hashes and legacy references. Gradle itself needs network access to populate a new cache.
- `./gradlew runClient` launches the development client. The loader is compiled from source. Remove any legacy `mio-loader.jar` from the mods folder before launching.

See [Safety and optional services](SAFETY.md) for migration, network settings and local sound setup. See [AGENTS.md](AGENTS.md) for the source layout.

## Reconstruction pipeline

1. Deobfuscate `mio.jar` → `mio-deobf.jar`
2. tiny-remapper `intermediary → named (yarn)`
3. Vineflower 1.10.1 decompile (CFR fallback for a handful of methods)
4. `fix-*.py` post-processors — record/enum cleanups, super() ordering, illegal identifiers
5. Hand-fix remaining cast / sealed-class / external-dep errors

## License

Reconstruction for research and education. Original Mio Client copyright belongs to its author.
