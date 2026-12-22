package com.cavernsdelight.registry;

import com.cavernsdelight.CavernsDelight;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * Creative mode tab for Cavern's Delight.
 * <p>
 * Items are listed explicitly, grouped by category, so the tab reads like a well-ordered pantry
 * instead of following raw registration order. A safety pass at the end of
 * {@link #displayItems} appends anything that was forgotten, so a newly registered item can never
 * silently vanish from the tab.
 */
public class CDCreativeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CavernsDelight.MODID);

    /** Ordered categories; each inner list is displayed top to bottom, in order. */
    private static final List<List<DeferredHolder<Item, Item>>> CATEGORIES = List.of(
            // (1) Guidebook, Tools & Emblem
            List.of(
                    CDItems.CAVERN_COOKBOOK,
                    CDItems.AMETHYST_KNIFE,
                    CDItems.ECHO_KNIFE,
                    CDItems.CAVERN_CHEF_EMBLEM),
            // (2) Decorative, Lighting & Storage Blocks
            List.of(
                    CDItems.MINERS_LANTERN,
                    CDItems.DEEPSLATE_PANTRY_SHELF,
                    CDItems.TIN_CAN_STACK,
                    CDItems.WEATHERED_SUPPLY_CRATE,
                    CDItems.GLOW_BERRY_CRATE,
                    CDItems.CAVE_MUSHROOM_CRATE,
                    CDItems.HANGING_CAVE_GARLIC_BRAID,
                    CDItems.CAVE_SPICE_JAR_RACK,
                    CDItems.CAVERN_HERB_PLANTER,
                    CDItems.MINERS_COPPER_KETTLE),
            // (3) Plantable Crops & Basic Ingredients
            List.of(
                    CDItems.CAVE_GARLIC,
                    CDItems.AMBER_CAP_MUSHROOM,
                    CDItems.CINDER_PEPPER,
                    CDItems.CAVE_WASABI,
                    CDItems.SLICED_GLOW_BERRIES,
                    CDItems.LICHEN_PASTE,
                    CDItems.WASABI_PASTE,
                    CDItems.SCULK_CHEESE,
                    CDItems.ROASTED_CAVE_GARLIC,
                    CDItems.ROASTED_CAVE_MUSHROOMS,
                    CDItems.PICKLED_CAVE_CARROTS,
                    CDItems.SALT_CURED_COD),
            // (4) Salads
            List.of(
                    CDItems.LUSH_MOSS_SALAD,
                    CDItems.GLOW_GARLIC_SALAD,
                    CDItems.NETHER_FUNGUS_SALAD),
            // (5) Snacks, Skewers & Trail Rations
            List.of(
                    CDItems.AMETHYST_ROCK_CANDY,
                    CDItems.ROASTED_AMETHYST_NUTS,
                    CDItems.ROASTED_GLOW_LICHEN_CHIPS,
                    CDItems.MOSS_MOCHI,
                    CDItems.CAVE_MUSHROOM_SKEWERS,
                    CDItems.GEODE_SKEWER,
                    CDItems.AMBER_CAP_SKEWERS,
                    CDItems.BLAZING_PEPPER_JERKY,
                    CDItems.MINERS_SANDWICH,
                    CDItems.MINERS_LUNCHBOX),
            // (6) Sushi, Rolls & Onigiri
            List.of(
                    CDItems.CURED_COD_NIGIRI,
                    CDItems.AMBER_CAP_NIGIRI,
                    CDItems.SCULK_CHEESE_GUNKAN,
                    CDItems.LICHEN_MOSS_ROLL,
                    CDItems.LICHEN_MOSS_ROLL_SLICE,
                    CDItems.CINDER_SALMON_ROLL,
                    CDItems.WASABI_GLOW_ONIGIRI,
                    CDItems.CAVERN_SUSHI_PLATTER),
            // (7) Soups, Stews, Noodles & Hearty Meals (Bowl)
            List.of(
                    CDItems.DRIPSTONE_STEW,
                    CDItems.HEARTY_TUNNEL_STEW,
                    CDItems.AMBER_MUSHROOM_SOUP,
                    CDItems.CINDER_SPICED_BROTH,
                    CDItems.ECHO_CHOWDER,
                    CDItems.SCULK_GARLIC_CHOWDER,
                    CDItems.ECHO_FONDUE,
                    CDItems.GARLIC_CAVE_MUSHROOMS,
                    CDItems.GLOW_SQUID_CALAMARI,
                    CDItems.DRIPSTONE_ROAST,
                    CDItems.AZALEA_RICE_BOWL,
                    CDItems.DEEP_DARK_RISOTTO,
                    CDItems.AMBER_CAP_RISOTTO,
                    CDItems.CAVERN_RAMEN,
                    CDItems.WARPED_VINE_NOODLES,
                    CDItems.CRIMSON_FUNGUS_HOTPOT,
                    CDItems.CAVERN_OCHAZUKE),
            // (8) Drinks (Bottle)
            List.of(
                    CDItems.GLOW_BERRY_JAM,
                    CDItems.SPORE_BLOSSOM_TEA,
                    CDItems.AMETHYST_SODA,
                    CDItems.CAVE_HONEY_MILK,
                    CDItems.DEEPSLATE_COFFEE,
                    CDItems.CAVE_HERB_TEA,
                    CDItems.WEEPING_BERRY_COMPOTE,
                    CDItems.CINDER_HONEY_TONIC,
                    CDItems.AMBER_SPORE_ICED_TEA),
            // (9) Desserts, Pies & Feasts
            List.of(
                    CDItems.SCULK_VELVET_CAKE_SLICE,
                    CDItems.SCULK_PUDDING,
                    CDItems.GLOW_BERRY_TART,
                    CDItems.GLOW_BERRY_TART_SLICE,
                    CDItems.MINERS_HOTPOT_FEAST,
                    CDItems.MINERS_HOTPOT_SERVING)
    );

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CAVERNS_DELIGHT_TAB =
            CREATIVE_MODE_TABS.register("cavernsdelight", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.cavernsdelight"))
                    .withTabsBefore(CreativeModeTabs.FOOD_AND_DRINKS)
                    .icon(() -> CDItems.AMETHYST_KNIFE.get().getDefaultInstance())
                    .displayItems(CDCreativeTab::displayItems)
                    .build());

    /**
     * Fills the tab: first the curated category order, then any registered item that was not
     * listed above (safety net against omissions).
     */
    private static void displayItems(CreativeModeTab.ItemDisplayParameters parameters,
            CreativeModeTab.Output output) {
        Set<Item> added = new HashSet<>();

        for (List<DeferredHolder<Item, Item>> category : CATEGORIES) {
            for (DeferredHolder<Item, Item> entry : category) {
                Item item = entry.get();
                if (added.add(item)) {
                    output.accept(item);
                }
            }
        }

        // Safety net - never let a registered item be missing from the tab.
        CDItems.ITEMS.getEntries().forEach(entry -> {
            Item item = entry.get();
            if (added.add(item)) {
                output.accept(item);
            }
        });
    }

    private CDCreativeTab() {
    }
}
