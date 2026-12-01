KNOCKBACK TUNER — FABRIC 1.21.1
================================

This is a source project for Minecraft Java 1.21.1, Fabric.
It is designed for a world/server where the mod is installed and permitted.

REQUIREMENTS
- Java Development Kit (JDK) 21
- Gradle 8.10.2 or newer compatible Gradle installation, OR IntelliJ IDEA with Gradle support
- Internet connection on the first build so Gradle can download Minecraft/Fabric dependencies

BUILD WITHOUT GITHUB
1. Extract this ZIP.
2. Install JDK 21.
3. Open the extracted KnockbackTuner folder in IntelliJ IDEA as a Gradle project.
   OR install Gradle and double-click build.bat.
4. Wait for Gradle to finish.
5. The built mod is in: build\libs\knockbacktuner-1.0.0.jar

INSTALL
- Install Fabric Loader for Minecraft 1.21.1.
- Install Fabric API 0.116.18+1.21.1.
- Put knockbacktuner-1.0.0.jar in the mods folder on BOTH the client and the server.
- Restart the game/server.

CONTROLS
- KP + (numpad plus): open the GUI
- K: toggle the no-knockback option
- Slider: 0.00 to 1.00 multiplier
  0.00 = no knockback; 1.00 = normal knockback

IMPORTANT
The server mod is authoritative. The client sends the selected multiplier to the
server, and the server applies it to that player's knockback. This is intended for
a server/world where you control the setup or have permission. It is not a way to
change knockback on an unmodded server.

If your keyboard has no numpad, the GUI key can be changed in KnockbackConfig.java
and rebuilt. The initial project keeps the GUI key out of the vanilla Controls list.
