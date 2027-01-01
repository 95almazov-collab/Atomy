# ATOMY: Nuclear Apocalypse

An original industrial nuclear-tech Minecraft Forge 1.20.1 mod.

## Nuclear gameplay

- Atomic, hydrogen and tsar bombs place a nuclear charge instead of detonating instantly.
- Charges have a visible fuse and can be triggered early with the Remote Detonator while aiming at the charge.
- The Nuclear Launcher places a larger delayed charge at a distant point in the player's line of sight.
- Three yields have different blast radii and produce a large explosion, smoke, fire and a client-side flash/camera-shake effect.
- Detonations leave a terrain aftermath: scorched soil, radioactive ash and trinitite.

The nuclear system is implemented as a server-side block entity with a saved fuse timer. The client receives a visual-effects packet; the actual explosion and terrain changes are calculated by the server.

## Industrial production line

1. Mine uranium ore to obtain raw uranium.
2. Use the Ore Crusher: right-click it while holding raw uranium to produce 2 uranium dust.
3. Use the Metal Press: right-click it while holding a steel ingot to produce 2 steel plates.
4. Use the Centrifuge: right-click it while holding uranium dust to produce enriched uranium.
5. Use the Fuel Assembler: right-click it while holding enriched uranium to produce a fuel rod.
6. Craft advanced circuits and electric motors from industrial components.

The first machine tier is still a starter implementation: machines process items directly from the player's hand rather than using inventories, GUI screens or an energy network. Reactor simulation, power cables, multiblock structures, radiation gameplay and advanced processing chains remain future systems.

## Setup

- Minecraft 1.20.1
- Minecraft Forge 47.2.0
- Java 17

Run the development client with gradlew runClient; build with gradlew build.

ATOMY uses original code and vanilla texture references. It follows the broad gameplay direction of the supplied RealNuke reference while keeping its own implementation and assets.
