# Working on ExOpenMio

ExOpenMio reconstructs Mio Client, a client-side Fabric utility mod for Minecraft 1.21.1. Much of the Java was decompiled and remapped to Yarn. Follow callers and registration code to understand a feature. Names like `Helper_2` often hide important behavior.

## Git commit attribution

Every future commit containing Codex-generated changes must include the following trailer exactly once in the final trailer block, separated from the commit message body by a blank line.

```text
Co-authored-by: Codex <noreply@openai.com>
```

Preserve the user's existing Git author name and email. Do not override the author, change Git identity settings, or rewrite previous commits to add this trailer.

## Where to start

- `src/main/resources/fabric.mod.json` declares the mod ID `mio`, the Fabric entrypoints, the mixin configuration and the access widener.
- Under `src/main/java/nick/`, `Plugin` handles pre-launch class loading. `Loader.onInitialize()` triggers static initialization of `me.mioclient.Helper_2`. Check both paths for startup problems.
- Under `src/main/java/me/mioclient/`, start with `module/Module.java` and the category directories in `module/` for features. Check `api/Setting.java` for settings, `event/` for events and `mixin/` for Minecraft hooks. Many supporting classes live directly in `me.mioclient`.
- Trace registration through `nick.Modules`, `nick.Commands` and `nick.Settings`. A new class alone may never be registered.

## Editing reconstructed code

- Keep changes focused. Avoid bulk formatting or renaming decompiler-generated helpers alongside a behavior fix.
- Before renaming a class or field, search for its dotted name, slash-separated name and string literals. `nick.Settings.initialize` looks up fields reflectively using keys like `me/mioclient/module/.../Class.field`. Check the matching `nick/Setting*.java` tables and preserve saved configuration keys.
- For mixin changes, check `src/main/resources/mio.mixins.json` and the target signature against the pinned Yarn mappings. Check `mio.accesswidener` when changing access to Minecraft members.
- Preserve the macOS headless AWT handling in `MixinMain`. See `RUNTIME_REPORT.md` for the terrain-loading and keyboard input regression.

## Build and verification

Use JDK 21 and the Gradle wrapper from the repository root. Check `build.gradle` and `gradle.properties` for dependency versions and artifact naming. The loader is built from source. Keep the legacy loader JAR out of the project and mods folder. See `SAFETY.md` for network defaults and local audio checks.

| Check | Windows PowerShell | macOS / Linux |
| --- | --- | --- |
| Compile Java | `.\gradlew.bat compileJava` | `./gradlew compileJava` |
| Build JARs in `build/libs/` | `.\gradlew.bat build` | `./gradlew build` |
| Launch development client | `.\gradlew.bat runClient` | `./gradlew runClient` |

Run `safetyCheck` after integration changes. The checks in `src/test` run without Fabric. For runtime changes, enter a single-player world, open ClickGUI with Right Shift and exercise the changed feature. For setting changes, check that the value survives a restart. Inspect `run/logs/latest.log` for initialization or mixin errors. Report which checks ran and any remaining gaps.
