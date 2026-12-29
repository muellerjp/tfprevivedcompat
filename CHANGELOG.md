# Changelog

All notable changes are documented here.
## [Unreleased]

### Bug Fixes
- **recipes**: Allow afc logs and woods to be stripped on the cutting board

## [0.1.27] - 2026-12-23

### Bug Fixes
- **balancing**: Basic stonemasonry no longer waits for a level 1 town hall

## [0.1.26] - 2026-12-23

### Bug Fixes
- **data**: Stop loading the mod's data a second time as an extra pack
- **mod_config**: Load after every mod whose data we override
- **recipes**: Repair 26 recipe overrides that failed to parse

## [0.1.25] - 2026-12-17

### Bug Fixes
- **recipes**: Builder's assistant hammers use wrought iron and cut diamonds

## [0.1.24] - 2026-12-16

### Bug Fixes
- **recipes**: Stonemason hut uses tfc rock bricks instead of minecraft:stone_bricks
- **recipes**: Make enchanter, courier (iron) and beekeeper huts craftable with tfc
- **tags**: Add tfc and afc stripped logs and woods to c:stripped_logs and c:stripped_woods

## [0.1.23] - 2026-12-15

### Bug Fixes
- **balancing**: Stonemason level 1 no longer needs research, stone cake now gates levels 2-5

## [0.1.22] - 2026-08-26

### Bug Fixes
- **balancing**: Rebalancing sickness healing, as a glod block per citizen to heal smallpox is to much, especially in early game

## [0.1.21] - 2026-08-20

### Bug Fixes
- **balancing**: Raising kaolinite from .2 to .5 chance from burning clay
- **balancing**: Crafting hardened rock from cobblestone instead of raw rock

## [0.1.20] - 2026-08-18

### Bug Fixes
- **lighting**: Adding recipes to miner, mechanic and builder, such that they can create minecraft:torches from tfc:torches. Balancing wise, this is needed because especially the torches in the mine are burning out far to fast.

## [0.1.19] - 2026-07-31

### Bug Fixes
- **balancing**: Extending dining hall recipe to inlcude all types of tree fruits

## [0.1.18] - 2026-07-31

### Bug Fixes
- **balancing**: Shifting andesite alloy from raw andesite to smooth andesite

## [0.1.17] - 2026-07-30

### Bug Fixes
- **balancing**: Reenabling hayblock crafting

## [0.1.16] - 2026-07-09

### Bug Fixes
- **recipes**: Replacing minecraft:torch with tfc:torch

## [0.1.15] - 2026-07-08

### Bug Fixes
- **balancing**: Changed sticks from 2 planks to 2 lumber

## [0.1.14] - 2026-06-30

### Bug Fixes
- **create**: Fix dried_kelp recipes


### Features
- **wopper**: Add tfc wopper recipes

## [0.1.13] - 2026-06-21

### Bug Fixes
- **bugs**: Fixed quern mixin, fixed measles recipe

## [0.1.12] - 2026-06-21

### Bug Fixes
- **minecolonies**: Make minecolonies diseases healable with tfc items

## [0.1.11] - 2026-06-19

### Bug Fixes
- **hay**: Removing hay_block and patching all recipes to use tfc:thatch; reason: balancing

## [0.1.10] - 2026-06-09

### Bug Fixes
- **DO**: Adding smooth stone and metal grates to DO
- **DO**: Make tfc rocks available for DO

## [0.1.9] - 2026-06-03

### Bug Fixes
- **DO**: Add tfc metal blocks with and without weathering
- **recipe**: Fixed oversight on golden carrot

## [0.1.8] - 2026-05-29

### Bug Fixes
- **tags**: Regrouping tags and adding couple new tag groups
- **minecolonies**: Minor rebalancing and retiering of hutblocks, fixed gold related recipes


### Features
- **minecolonies**: Adapting minecolonies research for the modpack, using tfc items instead of vanilla and some rebalancing
- **minecolonies**: Added advancements and a bridge to hook hqm quests into advancements; changed gate recipes

## [0.1.7] - 2026-05-24

### Bug Fixes
- **structurize**: Make buildtool accessible immediatly

## [0.1.6] - 2026-05-10

### Bug Fixes
- **recipes**: Add wrought iron to the gobal iron ingot tag, enabling all minecraft iron recipes; updated .gitignore
- **recipes**: Add minecolonies hut blocks
- **recipes**: Ingot related recipes for ars ocultas, ars elemental, starbunclemania, occultism
- **recipe**: Architectures cutter
- **recipes**: Add vanilla furnace and smoker for minecolonies

## [0.1.5] - 2026-05-08

### Bug Fixes
- **mod_config**: Ensuring that the mod is loaded last so that all recipes are overwritten correctly
- **recipes**: Trying to fix everything using metals
- **recipes**: Introducing custom tags to separate tfc bricks, slab and walls by mossy and not mossy; fixing all recipes using minecraft:stone_bricks

## [0.1.4] - 2026-05-07

### Bug Fixes
- **recipes**: Fixed stones, gravels, sands, planks and nuggets

## [0.1.3] - 2026-05-07

### Bug Fixes
- **workflows**: Added write permissions to release; fixed branchnames and added proper versioning to build.yml
- **logo**: Making the background transparent
- **LOGO**: Changing image format to alpha capable

## [0.1.2] - 2026-05-07

### Bug Fixes
- **changelog**: Named the wrong branch


### Features
- **changelog**: Adding changelog and release_log with respective pipelines

## [0.1.1] - 2026-05-07

### Bug Fixes
- **gradle**: Classpath correction

## [0.1.0] - 2026-05-07

### Bug Fixes
- **release**: Setting release pipeline up; adding Logo


