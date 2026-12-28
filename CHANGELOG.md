## Create: Enchantment Industry 2.5.5 for Minecraft 1.21.1

### Added
* Hold right-click on an Experience Lantern's top panel to set its player XP drain range from 1 to 4 blocks (default 1). Each lantern keeps its setting on moving contraptions. XP orb collection is unchanged. The updated Ponder scene demonstrates the controls ([#409](https://github.com/DragonsPlusMinecraft/CreateEnchantmentIndustry/issues/409)).
* Engineer's Goggles now show both the selected level and the adjusted level the Blaze Enchanter uses to find eligible enchantments in direct and template modes ([#459](https://github.com/DragonsPlusMinecraft/CreateEnchantmentIndustry/issues/459)).
* With Apotheosis installed, Attribute Filters can now match loose gems, equipment of a specific rarity, items with affixes, and items with extractable affixes ([#524](https://github.com/DragonsPlusMinecraft/CreateEnchantmentIndustry/issues/524)).

### Changed
* Mechanical Grindstones are quieter and play their grinding sound at most once every 10 ticks per machine ([#519](https://github.com/DragonsPlusMinecraft/CreateEnchantmentIndustry/issues/519)).

### Fixed
* Fixed regular Blaze Forgers exceeding the normal enchantment level cap when merging or applying enchantments above the Super Forging limit. The default limits for Mending and Infinity are unchanged (related to [#525](https://github.com/DragonsPlusMinecraft/CreateEnchantmentIndustry/issues/525)).
* JEI now shows the fluid cost the Printer actually charges for enchanted books. The global multiplier applies only when no custom cost is set for that enchantment level.
* With partial copying enabled, Printers now skip denied enchantments when copying books and calculating XP costs. Books with no allowed enchantments are rejected.
* Corrected the fluid IDs for Ender IO and Reliquary so their experience fluids are recognized at 20 mB per XP ([#536](https://github.com/DragonsPlusMinecraft/CreateEnchantmentIndustry/issues/536)).
