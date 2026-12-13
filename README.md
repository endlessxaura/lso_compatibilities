# LSO Compatibilities
This datapack adds a number of compatibilities between [Legendary Survival Overhaul](https://www.curseforge.com/minecraft/mc-mods/legendary-survival-overhaul) and other mods. It adds thirst, temperature, and resistances to consumables, held items, and armor. It currently supports the following mods:
- [The Aether](https://www.curseforge.com/minecraft/mc-mods/aether)
- [Deep Aether](https://www.curseforge.com/minecraft/mc-mods/deep-aether)
- [Everything is Copper](https://www.curseforge.com/minecraft/mc-mods/everythingcopper)
- [Hexalia](https://www.curseforge.com/minecraft/mc-mods/hexalia)
- [Lucky's Armory](https://www.curseforge.com/minecraft/mc-mods/luckys-armory)
- [Lucky's Wardrobe](https://www.curseforge.com/minecraft/mc-mods/luckys-wardrobe)
- [Minecolonies](https://www.curseforge.com/minecraft/mc-mods/minecolonies)
- [Twilight Forest](https://www.curseforge.com/minecraft/mc-mods/the-twilight-forest)

# Project Structure
The project structure is fairly straightforward. Configuration classes load in default values for temperature and resistance of some select armors, particularly armor sets. Those configurations are read by data providers to construct those data values. The providers are loaded by a data generator in this mod.

## Configuration
This mod has a `config` sub-package containing the default values for each mod. They are prefixed with the mod they apply to. For example, the `AetherConfig` is for the `aether` mod. Within the `AetherConfig` mod is an `aetherDimensionTemperature` that controls the base temperature of the `aether` dimension. Historically, these generated config file for a mod, but now they simply set the default values for the datapack itself.

Within these are some configuration category types at `config.categories`. Those define standard ways to reference a bunch of items. `ArmorSetResistances`, for example, maps a single material, like `zanite`, to their armor items, like `zanite_helmet`. They each contain an `apply` function that simplifies creation of the data values, which are used by data providers.

## Data Providers
The data providers within the `data.providers` sub-package create the values used within LSO. Like configurations, these are also prefixed with the mod id, e.g. `com.endlessxxaura.lso_compatibilities.data.providers.AetherTemperatureProvider` for the `aether` mod. These read config values to set up the actual values. This is often done through a configuration categories `apply()` function.

There are two kinds of relevant data providers in LSO: `TemperatureDataProvider` and `ThirstDataProvider`. These are subclassed to `ConditionalTemperatureDataProvider` and `ConditionalThirstDataProvider`. These subclasses simply prevent running the provider unless the given mod id is present.

## Data Generation
Finally, the `DataGenerators` class runs each of the providers. It does so by responding to the `GatherDataEvent` within the NeoForge event bus for this mod. 

You'll notice that the `LSOCompat` class itself is rather space. This just serves as an entry into the mod. It does not work: everything is done within each file. That is, each file is responsible for its own operations.

# Credits
This mod would not be possible without these wonderful creators:
- [The NeoForged community](https://github.com/neoforged), for the API we all depend on
- [Legendary Workshop](https://www.curseforge.com/members/legendary_workshop/projects), the creators of LSO

And of course, all of the mods this has compatibility with deserve your support:
- [The Aether Team](https://www.curseforge.com/members/theaetherteam/projects), for such a beautiful mod
- [Team Twilight](https://github.com/TeamTwilight), for the most popular dimension mod in Minecraft
- [Team Razor](https://www.curseforge.com/members/teamrazor/projects), creators of the Deep Aether
- [Lucky Owl](https://www.curseforge.com/members/luckyowl/projects), who makes some lovely Vanilla+ mods
- [Lobsert John](https://www.curseforge.com/members/lobsterjonn/projects) with a slew of small QOL mods
- [Astralya Studios](https://www.curseforge.com/members/astralyastudios/projects), authors of Hexalia and other lovely nature mods
- [LDT TEAM](https://github.com/ldtteam) for Minecolonies, my favorite mod