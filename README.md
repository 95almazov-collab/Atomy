# ATOMY: Nuclear Apocalypse

An original industrial nuclear-tech Minecraft Forge 1.20.1 mod, taking inspiration from the scale and progression of classic tech mods.

## Current content
- Uranium ore, raw uranium, uranium dust, enriched uranium and depleted uranium.
- Steel, steel plates, graphite, copper wire, advanced circuits and electric motors.
- Reactor casing, ore crusher, metal press, centrifuge and fuel assembler.
- Atomic Bomb, Hydrogen Bomb and Tsar Bomb as fictional Minecraft items.
- English and Russian localization and a dedicated creative tab.

## Industrial production line
1. Mine uranium ore to obtain raw uranium.
2. Use the Ore Crusher: right-click it while holding raw uranium to produce 2 uranium dust.
3. Use the Metal Press: right-click it while holding a steel ingot to produce 2 steel plates.
4. Use the Centrifuge: right-click it while holding uranium dust to produce enriched uranium.
5. Use the Fuel Assembler: right-click it while holding enriched uranium to produce a fuel rod.
6. Craft advanced circuits and electric motors from industrial components.

The first machine tier is interactive and processes items directly from the player's hand. It is a starter implementation, not yet a full inventory/GUI and energy network. Reactor simulation, power cables, machine GUI, multiblock structures, radiation gameplay and advanced processing chains are planned as future systems.

## Setup
- Minecraft 1.20.1
- Minecraft Forge 47.2.0
- Java 17

Run a development client with `gradlew runClient`; build with `gradlew build`.

ATOMY uses original code and vanilla placeholder textures. It is inspired by broad industrial-tech gameplay ideas, without copying HBM code or assets. All nuclear effects are fictional Minecraft gameplay.
