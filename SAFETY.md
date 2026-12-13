# Safety and optional services

## Migrating from an older installation

Use a separate game directory for development. Do not install the original loader alongside this mod. Both declare the same mod ID. Legacy IRC, reading the Mio authentication token, the splash screen country lookup and the automatic ZIP download have been removed. Old files on your machine are left alone.

The mod ignores the old `mio-fabric/webhook.json`. If you previously saved a webhook there or typed one in chat, rotate the webhook in Discord and remove any obsolete copies from configs, logs and backups you control. Never paste a webhook into game chat.

## Optional connections

The switches below are off by default and independent of saved presets. Set a JVM argument on the **game process** only if you want the corresponding integration. The relevant module, setting or command must also be active. Existing presets can already have these features enabled.

| JVM argument | What it permits |
| --- | --- |
| `-Dexopenmio.imgur=true` | Upload screenshots to Imgur in Imgur mode. When blocked, normal local screenshot saving remains active. |
| `-Dexopenmio.presence=true` | Discord desktop IPC and Rich Presence. Review display options such as the current server address. |
| `-Dexopenmio.profiles=true` | Player lookups on Mojang and Laby, and opening NameMC from the name command. |
| `-Dexopenmio.stats=true` | Stats requests to api.2b2t.vc. |
| `-Dexopenmio.prices=true` | Price requests to api.coinconvert.net. |
| `-Dexopenmio.latency=true` | Extra TCP latency probes to the current game server. |

Discord notifications require a process environment variable named `EXOPENMIO_DISCORD_WEBHOOK` containing a standard HTTPS Discord webhook. Supply it only to the intended game process. Environment variables can be inherited by child processes. The mod accepts only discord.com webhook endpoints, never saves the URL and reports only configuration status via `webhook get`. Review chat and direct message forwarding before enabling the module.

These controls cover the mod integrations listed above. Minecraft authentication, multiplayer, the launcher, Gradle and other mods have their own network behavior.

## Optional killstreak sounds

The client reads local Ogg files and skips missing packs. The original archive is excluded from version control. With JDK 21, use the offline tool from the repository root on a local copy of the archive.

```sh
java tools/CheckSounds.java
java tools/CheckSounds.java path/to/killstreaks.zip
java tools/CheckSounds.java path/to/killstreaks.zip --install
```

The installer only creates a new `run/mio-fabric/sounds/killstreaks` directory. It checks the archive SHA-256, folder and file names, entry sizes, Ogg page checksums, Vorbis identification and sample limits before writing. It never overwrites an existing pack. The pin records the reviewed download from `mioclient.me/assets/killstreaks.zip`. It cannot establish publisher identity or guarantee decoder safety. Review changed bytes before updating any pin.

## Verification scope

The Gradle wrapper JAR and 8.8 binary distribution pins come from [Gradle's release checksums](https://gradle.org/release-checksums/). The two resource hashes in `SafetyChecks` record the reviewed checkout. The binary resources contain a 1,965-record string table and a 256 by 256 PNG. The reconstructed loader still uses reflection and JVM internals.

Gradle checks the hashes in `gradle/verification-metadata.xml`. Most were recorded from the first build in a fresh cache. They detect subsequent changes and do not independently authenticate that first download. Linux and macOS game libraries were checked against the Minecraft version manifest before recording their SHA-256 values. Loom's locally remapped Fabric API and merged game outputs are excluded because they are generated during setup. Review any checksum change against its upstream source before accepting it.

For runtime testing use a disposable game profile without credentials and block outbound traffic independently. Check startup, a single-player world, the GUI, screenshots and missing sound folders. Static checks cannot establish runtime network isolation.
