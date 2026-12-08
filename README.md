# Cactus, Sand & String Utility Mods (Minecraft 26.3 - Fabric)

A collection of 3 client-side Minecraft **26.3** Fabric utility mods designed to simplify building cactus farms.

## Included Mods

* **No Sand On Cactus** (`no-sand-on-cactus`) — `v1.0.0` | Default Key: `` ` `` (`KEY_GRAVE`)
  Prevents placing sand directly on top of a cactus (including placing against an adjacent block where it would land on top), while still allowing placement next to it.

* **No Adjacent Sand & String** (`no-adjacent-sand-string`) — `v1.1.0` | Default Key: `` ` `` (`KEY_GRAVE`)
  Prevents placing sand blocks or strings directly adjacent to or on top of each other, while still allowing diagonal placement.

* **Cactus On Any Sand Face** (`cactus-on-any-sand-face`) — `v1.1.0` | Default Key: `` ` `` (`KEY_GRAVE`)
  Allows planting a cactus directly on top of a sand block by right-clicking any face of the sand (including the sides and bottom).

> All toggle keybinds can be customized via **Options → Controls → Key Binds**.

## Installation

1. Install **Fabric Loader (>= 0.20.1)** and **Fabric API (`0.169.0+26.3`)** for Minecraft **26.3**.
2. Copy the `.jar` files from the `releases/` folder into your `%appdata%\.minecraft\mods` directory.
3. All mods are strictly `client`-side and work in both singleplayer and multiplayer servers.

## Building from Source

Inside any mod's root folder, run the following command using **Java 25**:
```bash
./gradlew build
