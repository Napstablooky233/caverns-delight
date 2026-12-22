package com.cavernsdelight.registry;

import com.cavernsdelight.CavernsDelight;
import com.cavernsdelight.item.CDFoodValues;
import com.cavernsdelight.item.CavernCookbookItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import vectorwing.farmersdelight.common.item.ConsumableItem;
import vectorwing.farmersdelight.common.item.DrinkableItem;
import vectorwing.farmersdelight.common.item.KnifeItem;

/**
 * All items registered by Cavern's Delight.
 */
public class CDItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, CavernsDelight.MODID);

    // Blocks
    public static final RegistryObject<Item> GLOW_BERRY_CRATE = ITEMS.register("glow_berry_crate",
            () -> new BlockItem(CDBlocks.GLOW_BERRY_CRATE.get(), new Item.Properties().tab(CDCreativeTab.TAB)));

    public static final RegistryObject<Item> CAVE_MUSHROOM_CRATE = ITEMS.register("cave_mushroom_crate",
            () -> new BlockItem(CDBlocks.CAVE_MUSHROOM_CRATE.get(), new Item.Properties().tab(CDCreativeTab.TAB)));

    // Tools
    public static final RegistryObject<Item> AMETHYST_KNIFE = ITEMS.register("amethyst_knife",
            () -> new KnifeItem(Tiers.IRON, 0.5F, -2.0F, new Item.Properties().tab(CDCreativeTab.TAB)));

    // Ingredients & snacks
    public static final RegistryObject<Item> SLICED_GLOW_BERRIES = ITEMS.register("sliced_glow_berries",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.SLICED_GLOW_BERRIES)));

    public static final RegistryObject<Item> GLOW_BERRY_JAM = ITEMS.register("glow_berry_jam",
            () -> new DrinkableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.GLOW_BERRY_JAM)
                    .craftRemainder(Items.GLASS_BOTTLE)
                    .stacksTo(16), true));

    public static final RegistryObject<Item> AMETHYST_ROCK_CANDY = ITEMS.register("amethyst_rock_candy",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.AMETHYST_ROCK_CANDY)));

    public static final RegistryObject<Item> CAVE_MUSHROOM_SKEWERS = ITEMS.register("cave_mushroom_skewers",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.CAVE_MUSHROOM_SKEWERS)));

    // Meals
    public static final RegistryObject<Item> DRIPSTONE_STEW = ITEMS.register("dripstone_stew",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.DRIPSTONE_STEW)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    public static final RegistryObject<Item> LUSH_MOSS_SALAD = ITEMS.register("lush_moss_salad",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.LUSH_MOSS_SALAD)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    public static final RegistryObject<Item> SPORE_BLOSSOM_TEA = ITEMS.register("spore_blossom_tea",
            () -> new DrinkableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.SPORE_BLOSSOM_TEA)
                    .craftRemainder(Items.GLASS_BOTTLE)
                    .stacksTo(16), true));

    public static final RegistryObject<Item> SCULK_CHEESE = ITEMS.register("sculk_cheese",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.SCULK_CHEESE)));

    public static final RegistryObject<Item> ECHO_FONDUE = ITEMS.register("echo_fondue",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.ECHO_FONDUE)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    /** Placeable whole glow berry tart (block item backed by Farmer's Delight's PieBlock). */
    public static final RegistryObject<Item> GLOW_BERRY_TART = ITEMS.register("glow_berry_tart",
            () -> new BlockItem(CDBlocks.GLOW_BERRY_TART.get(), new Item.Properties().tab(CDCreativeTab.TAB)));

    // ------------------------------------------------------------------
    // v1.1.0 additions - ingredients & snacks
    // ------------------------------------------------------------------
    public static final RegistryObject<Item> LICHEN_PASTE = ITEMS.register("lichen_paste",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.LICHEN_PASTE)));

    public static final RegistryObject<Item> ROASTED_AMETHYST_NUTS = ITEMS.register("roasted_amethyst_nuts",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.ROASTED_AMETHYST_NUTS)));

    public static final RegistryObject<Item> GLOW_BERRY_TART_SLICE = ITEMS.register("glow_berry_tart_slice",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.GLOW_BERRY_TART_SLICE)));

    public static final RegistryObject<Item> MOSS_MOCHI = ITEMS.register("moss_mochi",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.MOSS_MOCHI)));

    public static final RegistryObject<Item> SCULK_VELVET_CAKE_SLICE = ITEMS.register("sculk_velvet_cake_slice",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.SCULK_VELVET_CAKE_SLICE)));

    // v1.1.0 additions - meals
    public static final RegistryObject<Item> CAVERN_RAMEN = ITEMS.register("cavern_ramen",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.CAVERN_RAMEN)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    public static final RegistryObject<Item> DEEP_DARK_RISOTTO = ITEMS.register("deep_dark_risotto",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.DEEP_DARK_RISOTTO)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    public static final RegistryObject<Item> GLOW_SQUID_CALAMARI = ITEMS.register("glow_squid_calamari",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.GLOW_SQUID_CALAMARI)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    public static final RegistryObject<Item> DRIPSTONE_ROAST = ITEMS.register("dripstone_roast",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.DRIPSTONE_ROAST)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    public static final RegistryObject<Item> AZALEA_RICE_BOWL = ITEMS.register("azalea_rice_bowl",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.AZALEA_RICE_BOWL)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    // v1.1.0 additions - drinks
    public static final RegistryObject<Item> AMETHYST_SODA = ITEMS.register("amethyst_soda",
            () -> new DrinkableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.AMETHYST_SODA)
                    .craftRemainder(Items.GLASS_BOTTLE)
                    .stacksTo(16), true));

    public static final RegistryObject<Item> CAVE_HONEY_MILK = ITEMS.register("cave_honey_milk",
            () -> new DrinkableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.CAVE_HONEY_MILK)
                    .craftRemainder(Items.GLASS_BOTTLE)
                    .stacksTo(16), true));

    // ------------------------------------------------------------------
    // v1.2.0 additions
    // ------------------------------------------------------------------

    // Tools
    /** A knife forged in the deep dark - fire resistant, netherite-grade. */
    public static final RegistryObject<Item> ECHO_KNIFE = ITEMS.register("echo_knife",
            () -> new KnifeItem(Tiers.NETHERITE, 0.5F, -2.0F, new Item.Properties().tab(CDCreativeTab.TAB).fireResistant()));

    // Meals
    /** A bowl of resonant echo chowder - grants Nourishment + Night Vision. */
    public static final RegistryObject<Item> ECHO_CHOWDER = ITEMS.register("echo_chowder",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.ECHO_CHOWDER)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    /** Geode-grown skewers - grants Haste. */
    public static final RegistryObject<Item> GEODE_SKEWER = ITEMS.register("geode_skewer",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.GEODE_SKEWER)));

    /** A bottle of wobbly sculk pudding - grants Night Vision + Comfort, always edible. */
    public static final RegistryObject<Item> SCULK_PUDDING = ITEMS.register("sculk_pudding",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.SCULK_PUDDING)
                    .craftRemainder(Items.GLASS_BOTTLE)
                    .stacksTo(16), true));

    // Collectibles
    /** Trophy emblem awarded for mastering cavern cooking - also the advancement icon. */
    public static final RegistryObject<Item> CAVERN_CHEF_EMBLEM = ITEMS.register("cavern_chef_emblem",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).stacksTo(1).rarity(Rarity.RARE)));

    // ------------------------------------------------------------------
    // v2.0.0 additions - "The Miner's Underground Kitchen"
    // ------------------------------------------------------------------

    // Blocks
    /** A bright miner's lantern, placeable like a vanilla lantern. */
    public static final RegistryObject<Item> MINERS_LANTERN = ITEMS.register("miners_lantern",
            () -> new BlockItem(CDBlocks.MINERS_LANTERN.get(), new Item.Properties().tab(CDCreativeTab.TAB)));

    /** A deepslate shelf for storing jars and cans underground. */
    public static final RegistryObject<Item> DEEPSLATE_PANTRY_SHELF = ITEMS.register("deepslate_pantry_shelf",
            () -> new BlockItem(CDBlocks.DEEPSLATE_PANTRY_SHELF.get(), new Item.Properties().tab(CDCreativeTab.TAB)));

    /** A decorative stack of empty tin cans. */
    public static final RegistryObject<Item> TIN_CAN_STACK = ITEMS.register("tin_can_stack",
            () -> new BlockItem(CDBlocks.TIN_CAN_STACK.get(), new Item.Properties().tab(CDCreativeTab.TAB)));

    /** A weathered supply crate left behind by earlier mining crews. */
    public static final RegistryObject<Item> WEATHERED_SUPPLY_CRATE = ITEMS.register("weathered_supply_crate",
            () -> new BlockItem(CDBlocks.WEATHERED_SUPPLY_CRATE.get(), new Item.Properties().tab(CDCreativeTab.TAB)));

    /** Placeable Miner's Hotpot feast - right-click with a bowl to take a serving. */
    public static final RegistryObject<Item> MINERS_HOTPOT_FEAST = ITEMS.register("miners_hotpot_feast",
            () -> new BlockItem(CDBlocks.MINERS_HOTPOT_FEAST.get(), new Item.Properties().tab(CDCreativeTab.TAB).stacksTo(1)));

    // Meals
    /** A single bowl scooped from the Miner's Hotpot - grants Comfort + Absorption. */
    public static final RegistryObject<Item> MINERS_HOTPOT_SERVING = ITEMS.register("miners_hotpot_serving",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.MINERS_HOTPOT_SERVING)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    /** A thick stew carried through the longest tunnel shifts - grants Comfort + Haste. */
    public static final RegistryObject<Item> HEARTY_TUNNEL_STEW = ITEMS.register("hearty_tunnel_stew",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.HEARTY_TUNNEL_STEW)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    // Drinks
    /** Pitch-black coffee brewed over a lantern - grants Speed + Haste, always drinkable. */
    public static final RegistryObject<Item> DEEPSLATE_COFFEE = ITEMS.register("deepslate_coffee",
            () -> new DrinkableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.DEEPSLATE_COFFEE)
                    .craftRemainder(Items.GLASS_BOTTLE)
                    .stacksTo(16), true));

    /** A herbal tea steeped from cave herbs - grants Night Vision + Comfort, always drinkable. */
    public static final RegistryObject<Item> CAVE_HERB_TEA = ITEMS.register("cave_herb_tea",
            () -> new DrinkableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.CAVE_HERB_TEA)
                    .craftRemainder(Items.GLASS_BOTTLE)
                    .stacksTo(16), true));

    // Snacks & trail food
    /** A packed miner's lunchbox - grants Resistance. */
    public static final RegistryObject<Item> MINERS_LUNCHBOX = ITEMS.register("miners_lunchbox",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.MINERS_LUNCHBOX)));

    /** Crispy glow lichen chips - quick to eat, grants Night Vision. */
    public static final RegistryObject<Item> ROASTED_GLOW_LICHEN_CHIPS = ITEMS.register("roasted_glow_lichen_chips",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.ROASTED_GLOW_LICHEN_CHIPS)));

    /** A thick sandwich packed for the mines. */
    public static final RegistryObject<Item> MINERS_SANDWICH = ITEMS.register("miners_sandwich",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.MINERS_SANDWICH)));

    /** Cave mushrooms roasted over a lantern flame - quick to eat, grants Regeneration. */
    public static final RegistryObject<Item> ROASTED_CAVE_MUSHROOMS = ITEMS.register("roasted_cave_mushrooms",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.ROASTED_CAVE_MUSHROOMS)));

    /** Crunchy pickled cave carrots - quick to eat. */
    public static final RegistryObject<Item> PICKLED_CAVE_CARROTS = ITEMS.register("pickled_cave_carrots",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.PICKLED_CAVE_CARROTS)));

    /** Cod rubbed with cave salt and left to cure. */
    public static final RegistryObject<Item> SALT_CURED_COD = ITEMS.register("salt_cured_cod",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.SALT_CURED_COD)));

    // ------------------------------------------------------------------
    // v2.1.0 additions - the Cavern Cookbook
    // ------------------------------------------------------------------

    /** The Cavern Cookbook - right-click to open the in-game guide. */
    public static final RegistryObject<Item> CAVERN_COOKBOOK = ITEMS.register("cavern_cookbook",
            () -> new CavernCookbookItem(new Item.Properties().tab(CDCreativeTab.TAB).stacksTo(1)));

    // ------------------------------------------------------------------
    // v2.3.0 additions - "Flora & Nether Spices"
    // ------------------------------------------------------------------

    // Wild plants (placeable)
    /** A clove of cave garlic - plant it on stone, deepslate or mossy cave floors. */
    public static final RegistryObject<Item> CAVE_GARLIC = ITEMS.register("cave_garlic",
            () -> new BlockItem(CDBlocks.CAVE_GARLIC.get(),
                    new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.CAVE_GARLIC)));

    /** An amber cap mushroom - plant it in the dark and it glows softly. */
    public static final RegistryObject<Item> AMBER_CAP_MUSHROOM = ITEMS.register("amber_cap_mushroom",
            () -> new BlockItem(CDBlocks.AMBER_CAP_MUSHROOM.get(),
                    new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.AMBER_CAP_MUSHROOM)));

    /** A cinder pepper - grows only in the Nether, and survives lava like the rest of it. */
    public static final RegistryObject<Item> CINDER_PEPPER = ITEMS.register("cinder_pepper",
            () -> new BlockItem(CDBlocks.CINDER_PEPPER.get(),
                    new Item.Properties().tab(CDCreativeTab.TAB).fireResistant().food(CDFoodValues.CINDER_PEPPER)));

    // Snacks
    /** Cave garlic roasted in its skin - quick to eat. */
    public static final RegistryObject<Item> ROASTED_CAVE_GARLIC = ITEMS.register("roasted_cave_garlic",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.ROASTED_CAVE_GARLIC)));

    /** Skewers of amber cap mushroom and cave garlic. */
    public static final RegistryObject<Item> AMBER_CAP_SKEWERS = ITEMS.register("amber_cap_skewers",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.AMBER_CAP_SKEWERS)));

    /** Strips of jerky rubbed with blazing cinder pepper - fire resistant trail food. */
    public static final RegistryObject<Item> BLAZING_PEPPER_JERKY = ITEMS.register("blazing_pepper_jerky",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).fireResistant()
                    .food(CDFoodValues.BLAZING_PEPPER_JERKY)));

    // Meals
    /** Cave garlic sauteed with amber caps - grants Comfort. */
    public static final RegistryObject<Item> GARLIC_CAVE_MUSHROOMS = ITEMS.register("garlic_cave_mushrooms",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.GARLIC_CAVE_MUSHROOMS)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    /** Creamy amber cap risotto - grants Nourishment + Night Vision. */
    public static final RegistryObject<Item> AMBER_CAP_RISOTTO = ITEMS.register("amber_cap_risotto",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.AMBER_CAP_RISOTTO)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    /** A bubbling crimson fungus hotpot - grants Fire Resistance + Comfort. */
    public static final RegistryObject<Item> CRIMSON_FUNGUS_HOTPOT = ITEMS.register("crimson_fungus_hotpot",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.CRIMSON_FUNGUS_HOTPOT)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    /** Twisted warped-vine noodles - grants Nourishment + Speed. */
    public static final RegistryObject<Item> WARPED_VINE_NOODLES = ITEMS.register("warped_vine_noodles",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.WARPED_VINE_NOODLES)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    /** A spicy salad of Nether fungi - grants Fire Resistance. */
    public static final RegistryObject<Item> NETHER_FUNGUS_SALAD = ITEMS.register("nether_fungus_salad",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.NETHER_FUNGUS_SALAD)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    // Drinks
    /** A chilled glass of weeping berry compote - always drinkable, grants Fire Resistance + Regeneration. */
    public static final RegistryObject<Item> WEEPING_BERRY_COMPOTE = ITEMS.register("weeping_berry_compote",
            () -> new DrinkableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.WEEPING_BERRY_COMPOTE)
                    .craftRemainder(Items.GLASS_BOTTLE)
                    .stacksTo(16), true));

    // ------------------------------------------------------------------
    // v2.4.0 additions - "Deep Cavern Banquet"
    // ------------------------------------------------------------------

    // Salads
    /** A bright salad of cave garlic and glow berries - grants Night Vision + Regeneration. */
    public static final RegistryObject<Item> GLOW_GARLIC_SALAD = ITEMS.register("glow_garlic_salad",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.GLOW_GARLIC_SALAD)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    // Meals
    /** A creamy amber cap soup - grants Comfort + Night Vision. */
    public static final RegistryObject<Item> AMBER_MUSHROOM_SOUP = ITEMS.register("amber_mushroom_soup",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.AMBER_MUSHROOM_SOUP)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    /** A blistering cinder-pepper broth - grants Comfort + Fire Resistance + Haste. */
    public static final RegistryObject<Item> CINDER_SPICED_BROTH = ITEMS.register("cinder_spiced_broth",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.CINDER_SPICED_BROTH)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    /** A resonant chowder of sculk cheese and roasted garlic - grants Nourishment + Night Vision. */
    public static final RegistryObject<Item> SCULK_GARLIC_CHOWDER = ITEMS.register("sculk_garlic_chowder",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.SCULK_GARLIC_CHOWDER)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    // Drinks
    /** A fiery honey tonic - grants Fire Resistance + Speed, always drinkable. */
    public static final RegistryObject<Item> CINDER_HONEY_TONIC = ITEMS.register("cinder_honey_tonic",
            () -> new DrinkableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.CINDER_HONEY_TONIC)
                    .craftRemainder(Items.GLASS_BOTTLE)
                    .stacksTo(16), true));

    /** A chilled amber cap iced tea - grants Comfort + Night Vision + Regeneration, always drinkable. */
    public static final RegistryObject<Item> AMBER_SPORE_ICED_TEA = ITEMS.register("amber_spore_iced_tea",
            () -> new DrinkableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.AMBER_SPORE_ICED_TEA)
                    .craftRemainder(Items.GLASS_BOTTLE)
                    .stacksTo(16), true));

    // ------------------------------------------------------------------
    // v2.5.0 additions - "Cavern Sushi & Wasabi"
    // ------------------------------------------------------------------

    // Wild plants (placeable)
    /** A knobbly cave wasabi root - plant it on stone, deepslate or mossy cave floors. */
    public static final RegistryObject<Item> CAVE_WASABI = ITEMS.register("cave_wasabi",
            () -> new BlockItem(CDBlocks.CAVE_WASABI.get(),
                    new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.CAVE_WASABI)));

    // Ingredients
    /** Freshly grated cave wasabi paste - sharp, quick to eat and barely filling. */
    public static final RegistryObject<Item> WASABI_PASTE = ITEMS.register("wasabi_paste",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.WASABI_PASTE)));

    // Sushi, rolls & onigiri
    /** Salt-cured cod pressed over rice - quick to eat, grants Night Vision. */
    public static final RegistryObject<Item> CURED_COD_NIGIRI = ITEMS.register("cured_cod_nigiri",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.CURED_COD_NIGIRI)));

    /** A glowing amber cap laid over rice - quick to eat, grants Night Vision. */
    public static final RegistryObject<Item> AMBER_CAP_NIGIRI = ITEMS.register("amber_cap_nigiri",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.AMBER_CAP_NIGIRI)));

    /** Sculk cheese and wasabi wrapped in kelp - quick to eat, grants Night Vision. */
    public static final RegistryObject<Item> SCULK_CHEESE_GUNKAN = ITEMS.register("sculk_cheese_gunkan",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.SCULK_CHEESE_GUNKAN)));

    /** A whole roll of glow lichen wrapped around pickled carrots and rice. */
    public static final RegistryObject<Item> LICHEN_MOSS_ROLL = ITEMS.register("lichen_moss_roll",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.LICHEN_MOSS_ROLL)));

    /** A single slice of lichen moss roll - quick to eat, grants Night Vision. */
    public static final RegistryObject<Item> LICHEN_MOSS_ROLL_SLICE = ITEMS.register("lichen_moss_roll_slice",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.LICHEN_MOSS_ROLL_SLICE)));

    /** A cinder-salmon roll - quick to eat, grants Fire Resistance + Speed. */
    public static final RegistryObject<Item> CINDER_SALMON_ROLL = ITEMS.register("cinder_salmon_roll",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.CINDER_SALMON_ROLL)));

    /** A rice ball laced with wasabi and glow berries - quick to eat, grants Haste. */
    public static final RegistryObject<Item> WASABI_GLOW_ONIGIRI = ITEMS.register("wasabi_glow_onigiri",
            () -> new Item(new Item.Properties().tab(CDCreativeTab.TAB).food(CDFoodValues.WASABI_GLOW_ONIGIRI)));

    // Meals (Bowl)
    /** A bowl of rice drowned in cave herb tea - grants Comfort + Night Vision + Regeneration. */
    public static final RegistryObject<Item> CAVERN_OCHAZUKE = ITEMS.register("cavern_ochazuke",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.CAVERN_OCHAZUKE)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    /** A platter of every cavern sushi - grants Nourishment + Comfort + Night Vision. */
    public static final RegistryObject<Item> CAVERN_SUSHI_PLATTER = ITEMS.register("cavern_sushi_platter",
            () -> new ConsumableItem(new Item.Properties().tab(CDCreativeTab.TAB)
                    .food(CDFoodValues.CAVERN_SUSHI_PLATTER)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    // ------------------------------------------------------------------
    // v2.6.0 additions - cozy decorations
    // ------------------------------------------------------------------

    // Blocks
    /** A braid of cave garlic hung up to dry - a decorative, horizontally facing block. */
    public static final RegistryObject<Item> HANGING_CAVE_GARLIC_BRAID = ITEMS.register("hanging_cave_garlic_braid",
            () -> new BlockItem(CDBlocks.HANGING_CAVE_GARLIC_BRAID.get(), new Item.Properties().tab(CDCreativeTab.TAB)));

    /** A little wooden rack holding spice jars - a decorative, horizontally facing block. */
    public static final RegistryObject<Item> CAVE_SPICE_JAR_RACK = ITEMS.register("cave_spice_jar_rack",
            () -> new BlockItem(CDBlocks.CAVE_SPICE_JAR_RACK.get(), new Item.Properties().tab(CDCreativeTab.TAB)));

    /** A mossy planter of glowing cavern herbs - a decorative, horizontally facing block. */
    public static final RegistryObject<Item> CAVERN_HERB_PLANTER = ITEMS.register("cavern_herb_planter",
            () -> new BlockItem(CDBlocks.CAVERN_HERB_PLANTER.get(), new Item.Properties().tab(CDCreativeTab.TAB)));

    /** A dented copper kettle for the cave kitchen - a decorative, horizontally facing block. */
    public static final RegistryObject<Item> MINERS_COPPER_KETTLE = ITEMS.register("miners_copper_kettle",
            () -> new BlockItem(CDBlocks.MINERS_COPPER_KETTLE.get(), new Item.Properties().tab(CDCreativeTab.TAB)));

    private CDItems() {
    }
}
