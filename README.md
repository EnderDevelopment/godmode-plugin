# GodMode Plugin

GodMode is a lightweight Minecraft Spigot plugin that gives players godlike combat and movement abilities. When a player has god mode enabled, the plugin continuously applies powerful Strength, Resistance, Regeneration, Speed, and Jump Boost potion effects, making the tagged player dramatically stronger and tougher in-game. Players toggle god mode for themselves with a simple command guarded by a permission, and effects are reapplied automatically in the background so they never lapse. There are no particles or status icons to clutter the screen, keeping the experience clean.

## Install

1. Build the plugin or download the compiled `GodMode.jar`.
   - To build from source, install Maven and Java 17, then run `mvn package` in the project root. The jar will be created in the `target/` directory.
2. Copy `GodMode.jar` into the `plugins/` folder of your Spigot or Paper server (API 1.20+, tested against 1.20.4).
3. Restart the server. The console should show "GodMode enabled."

## Use

1. Make sure you have the `godmode.toggle` permission (server operators have it by default).
2. In game, run `/godmode` to enable god mode. You receive Strength, Resistance, Regeneration, Speed, and Jump Boost (level 4 for combat effects, level 2 speed, level 3 jump boost).
3. Effects are silently refreshed every 10 seconds while god mode is active.
4. Run `/godmode` again to disable god mode.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/76f480a1-0d26-44aa-acd3-55473d37343f?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=76f480a1-0d26-44aa-acd3-55473d37343f
