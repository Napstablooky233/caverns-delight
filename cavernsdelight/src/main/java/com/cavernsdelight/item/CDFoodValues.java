package com.cavernsdelight.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import vectorwing.farmersdelight.common.registry.ModEffects;

/**
 * Food values (nutrition, saturation and status effects) for every Cavern's Delight food item.
 * <p>
 * Farmer's Delight effects ({@code COMFORT}, {@code NOURISHMENT}) come from
 * {@code vectorwing.farmersdelight.common.registry.ModEffects}; the rest are vanilla.
 */
public class CDFoodValues {
    // Durations, in ticks (20 ticks = 1 second)
    private static final int SIX_SECONDS = 120;
    private static final int EIGHT_SECONDS = 160;
    private static final int TEN_SECONDS = 200;
    private static final int FIFTEEN_SECONDS = 300;
    private static final int TWENTY_SECONDS = 400;
    private static final int THIRTY_SECONDS = 600;
    private static final int FORTY_FIVE_SECONDS = 900;
    private static final int ONE_MINUTE = 1200;
    private static final int NINETY_SECONDS = 1800;
    private static final int TWO_MINUTES = 2400;
    private static final int THREE_MINUTES = 3600;
    private static final int FOUR_MINUTES = 4800;
    private static final int FIVE_MINUTES = 6000;

    /** Basic snack: raw glow berries, sliced thin. */
    public static final FoodProperties SLICED_GLOW_BERRIES = new FoodProperties.Builder()
            .nutrition(2)
            .saturationModifier(0.3F)
            .build();

    /** Sweet glow berry jam - grants Night Vision. */
    public static final FoodProperties GLOW_BERRY_JAM = new FoodProperties.Builder()
            .nutrition(4)
            .saturationModifier(0.5F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, TEN_SECONDS, 0), 1.0F)
            .build();

    /** Crunchy candy made of amethyst - grants Haste (DIG_SPEED). */
    public static final FoodProperties AMETHYST_ROCK_CANDY = new FoodProperties.Builder()
            .nutrition(3)
            .saturationModifier(0.4F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, TWENTY_SECONDS, 0), 1.0F)
            .build();

    /** Skewers of cave mushrooms, roasted over a dripstone fire. */
    public static final FoodProperties CAVE_MUSHROOM_SKEWERS = new FoodProperties.Builder()
            .nutrition(6)
            .saturationModifier(0.6F)
            .build();

    /** Hearty stew simmered with dripstone minerals - grants Comfort. */
    public static final FoodProperties DRIPSTONE_STEW = new FoodProperties.Builder()
            .nutrition(12)
            .saturationModifier(0.8F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, THREE_MINUTES, 0), 1.0F)
            .build();

    /** Fresh lush moss salad - grants Nourishment. */
    public static final FoodProperties LUSH_MOSS_SALAD = new FoodProperties.Builder()
            .nutrition(8)
            .saturationModifier(0.7F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, TWO_MINUTES, 0), 1.0F)
            .build();

    /** Soothing spore blossom tea - Regeneration + Comfort, can always be drunk. */
    public static final FoodProperties SPORE_BLOSSOM_TEA = new FoodProperties.Builder()
            .nutrition(2)
            .saturationModifier(0.4F)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, TEN_SECONDS, 0), 1.0F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, ONE_MINUTE, 0), 1.0F)
            .alwaysEdible()
            .build();

    /** Cheese aged in the deep dark. */
    public static final FoodProperties SCULK_CHEESE = new FoodProperties.Builder()
            .nutrition(4)
            .saturationModifier(0.6F)
            .build();

    /** A rich fondue of echo-laden cheese - Nourishment + Night Vision. */
    public static final FoodProperties ECHO_FONDUE = new FoodProperties.Builder()
            .nutrition(14)
            .saturationModifier(0.9F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, FOUR_MINUTES, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, ONE_MINUTE, 0), 1.0F)
            .build();

    /**
     * Flaky glow berry tart, baked in the dark.
     * <p>
     * Since v1.2.0 the whole tart is a placeable Farmer's Delight {@code PieBlock} (see
     * {@code CDBlocks.GLOW_BERRY_TART}), so it is eaten slice by slice via
     * {@link #GLOW_BERRY_TART_SLICE}. This value is kept as the "whole pie" reference values.
     */
    public static final FoodProperties GLOW_BERRY_TART = new FoodProperties.Builder()
            .nutrition(7)
            .saturationModifier(0.6F)
            .build();

    // ------------------------------------------------------------------
    // v1.1.0 additions
    // ------------------------------------------------------------------

    /** A humble paste of cave lichen, scraped straight off the stone. */
    public static final FoodProperties LICHEN_PASTE = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.3F)
            .build();

    /** Amethyst nuts roasted until they crackle - grants Haste (DIG_SPEED). */
    public static final FoodProperties ROASTED_AMETHYST_NUTS = new FoodProperties.Builder()
            .nutrition(4)
            .saturationModifier(0.5F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, TEN_SECONDS, 0), 0.8F)
            .fast()
            .build();

    /** A single slice of glow berry tart - quick to eat. */
    public static final FoodProperties GLOW_BERRY_TART_SLICE = new FoodProperties.Builder()
            .nutrition(3)
            .saturationModifier(0.4F)
            .fast()
            .build();

    /** A steaming bowl of cavern ramen - grants Comfort. */
    public static final FoodProperties CAVERN_RAMEN = new FoodProperties.Builder()
            .nutrition(12)
            .saturationModifier(0.85F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, FOUR_MINUTES, 0), 1.0F)
            .build();

    /** Creamy deep dark risotto - grants Nourishment + Night Vision. */
    public static final FoodProperties DEEP_DARK_RISOTTO = new FoodProperties.Builder()
            .nutrition(13)
            .saturationModifier(0.85F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, FOUR_MINUTES, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, THIRTY_SECONDS, 0), 1.0F)
            .build();

    /** Golden fried glow squid rings - grants Night Vision + Comfort. */
    public static final FoodProperties GLOW_SQUID_CALAMARI = new FoodProperties.Builder()
            .nutrition(9)
            .saturationModifier(0.75F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, NINETY_SECONDS, 0), 1.0F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, TWO_MINUTES, 0), 1.0F)
            .build();

    /** A slab of dripstone-roasted meat - grants Nourishment. */
    public static final FoodProperties DRIPSTONE_ROAST = new FoodProperties.Builder()
            .nutrition(13)
            .saturationModifier(0.9F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, FIVE_MINUTES, 0), 1.0F)
            .build();

    /** Rice and azalea petals served in a bowl - grants Comfort + Regeneration. */
    public static final FoodProperties AZALEA_RICE_BOWL = new FoodProperties.Builder()
            .nutrition(10)
            .saturationModifier(0.75F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, THREE_MINUTES, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, EIGHT_SECONDS, 0), 1.0F)
            .build();

    /** Sparkling amethyst soda - grants Haste (DIG_SPEED) + Speed, can always be drunk. */
    public static final FoodProperties AMETHYST_SODA = new FoodProperties.Builder()
            .nutrition(2)
            .saturationModifier(0.3F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, FORTY_FIVE_SECONDS, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, THIRTY_SECONDS, 0), 1.0F)
            .alwaysEdible()
            .build();

    /** Cave honey churned into warm milk - grants Comfort, can always be drunk. */
    public static final FoodProperties CAVE_HONEY_MILK = new FoodProperties.Builder()
            .nutrition(4)
            .saturationModifier(0.5F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, TWO_MINUTES, 0), 1.0F)
            .alwaysEdible()
            .build();

    /** Soft, chewy moss mochi - quick to eat. */
    public static final FoodProperties MOSS_MOCHI = new FoodProperties.Builder()
            .nutrition(5)
            .saturationModifier(0.6F)
            .fast()
            .build();

    /** A dense slice of sculk velvet cake - grants Night Vision + Speed. */
    public static final FoodProperties SCULK_VELVET_CAKE_SLICE = new FoodProperties.Builder()
            .nutrition(6)
            .saturationModifier(0.6F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, THIRTY_SECONDS, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, TWENTY_SECONDS, 0), 1.0F)
            .fast()
            .build();

    // ------------------------------------------------------------------
    // v1.2.0 additions
    // ------------------------------------------------------------------

    /** A thick chowder humming with sculk resonance - grants Nourishment + Night Vision. */
    public static final FoodProperties ECHO_CHOWDER = new FoodProperties.Builder()
            .nutrition(14)
            .saturationModifier(0.9F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, FIVE_MINUTES, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, TWO_MINUTES, 0), 1.0F)
            .build();

    /** Amethyst-studded skewers grilled over a geode - grants Haste (DIG_SPEED). */
    public static final FoodProperties GEODE_SKEWER = new FoodProperties.Builder()
            .nutrition(7)
            .saturationModifier(0.7F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, THIRTY_SECONDS, 0), 1.0F)
            .build();

    /** A wobbling bowl of sculk pudding - grants Night Vision + Comfort, can always be eaten. */
    public static final FoodProperties SCULK_PUDDING = new FoodProperties.Builder()
            .nutrition(6)
            .saturationModifier(0.6F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, ONE_MINUTE, 0), 1.0F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, TWO_MINUTES, 0), 1.0F)
            .alwaysEdible()
            .build();

    // ------------------------------------------------------------------
    // v2.0.0 additions - "The Miner's Underground Kitchen"
    // ------------------------------------------------------------------

    /** A bowl scooped out of a Miner's Hotpot - grants Comfort + Absorption. */
    public static final FoodProperties MINERS_HOTPOT_SERVING = new FoodProperties.Builder()
            .nutrition(11)
            .saturationModifier(0.9F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, FIVE_MINUTES, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, THIRTY_SECONDS, 0), 1.0F)
            .build();

    /** A packed miner's lunchbox - grants Resistance to shrug off cave-ins. */
    public static final FoodProperties MINERS_LUNCHBOX = new FoodProperties.Builder()
            .nutrition(10)
            .saturationModifier(0.85F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, FORTY_FIVE_SECONDS, 0), 1.0F)
            .build();

    /** A rib-sticking stew simmered through a long tunnel shift - grants Comfort + Haste. */
    public static final FoodProperties HEARTY_TUNNEL_STEW = new FoodProperties.Builder()
            .nutrition(11)
            .saturationModifier(0.9F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, FOUR_MINUTES, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, FORTY_FIVE_SECONDS, 0), 1.0F)
            .build();

    /** Pitch-black coffee brewed over a lantern - grants Speed + Haste, can always be drunk. */
    public static final FoodProperties DEEPSLATE_COFFEE = new FoodProperties.Builder()
            .nutrition(2)
            .saturationModifier(0.3F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, ONE_MINUTE, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, ONE_MINUTE, 0), 1.0F)
            .alwaysEdible()
            .build();

    /** A herbal tea steeped from cave herbs - grants Night Vision + Comfort, always drinkable. */
    public static final FoodProperties CAVE_HERB_TEA = new FoodProperties.Builder()
            .nutrition(2)
            .saturationModifier(0.3F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, ONE_MINUTE, 0), 1.0F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, NINETY_SECONDS, 0), 1.0F)
            .alwaysEdible()
            .build();

    /** Crispy chips fried from glow lichen - quick to eat, grants Night Vision. */
    public static final FoodProperties ROASTED_GLOW_LICHEN_CHIPS = new FoodProperties.Builder()
            .nutrition(3)
            .saturationModifier(0.5F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, TWENTY_SECONDS, 0), 1.0F)
            .fast()
            .build();

    /** A thick sandwich packed for the mines - filling and dependable. */
    public static final FoodProperties MINERS_SANDWICH = new FoodProperties.Builder()
            .nutrition(8)
            .saturationModifier(0.8F)
            .build();

    /** Cave mushrooms roasted over a lantern flame - quick to eat, grants Regeneration. */
    public static final FoodProperties ROASTED_CAVE_MUSHROOMS = new FoodProperties.Builder()
            .nutrition(4)
            .saturationModifier(0.6F)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, SIX_SECONDS, 0), 1.0F)
            .fast()
            .build();

    /** Crunchy pickled cave carrots - quick to eat. */
    public static final FoodProperties PICKLED_CAVE_CARROTS = new FoodProperties.Builder()
            .nutrition(4)
            .saturationModifier(0.6F)
            .fast()
            .build();

    /** Cod rubbed with cave salt and left to cure - long-lasting trail food. */
    public static final FoodProperties SALT_CURED_COD = new FoodProperties.Builder()
            .nutrition(5)
            .saturationModifier(0.7F)
            .build();

    // ------------------------------------------------------------------
    // v2.3.0 additions - "Flora & Nether Spices"
    // ------------------------------------------------------------------

    /** A raw clove of cave garlic - sharp, quick to chew and barely filling. */
    public static final FoodProperties CAVE_GARLIC = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.3F)
            .fast()
            .build();

    /** A raw amber cap mushroom - faintly warm to the touch. */
    public static final FoodProperties AMBER_CAP_MUSHROOM = new FoodProperties.Builder()
            .nutrition(2)
            .saturationModifier(0.3F)
            .build();

    /** A raw cinder pepper - so hot it grants Fire Resistance, quick to eat. */
    public static final FoodProperties CINDER_PEPPER = new FoodProperties.Builder()
            .nutrition(2)
            .saturationModifier(0.3F)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, FIFTEEN_SECONDS, 0), 1.0F)
            .fast()
            .build();

    /** Cave garlic roasted over a lantern until sweet - quick to eat. */
    public static final FoodProperties ROASTED_CAVE_GARLIC = new FoodProperties.Builder()
            .nutrition(3)
            .saturationModifier(0.5F)
            .fast()
            .build();

    /** Amber cap mushrooms and garlic skewered and grilled over a geode. */
    public static final FoodProperties AMBER_CAP_SKEWERS = new FoodProperties.Builder()
            .nutrition(7)
            .saturationModifier(0.65F)
            .build();

    /** Cave garlic sauteed with amber caps - grants Comfort. */
    public static final FoodProperties GARLIC_CAVE_MUSHROOMS = new FoodProperties.Builder()
            .nutrition(9)
            .saturationModifier(0.8F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, THREE_MINUTES, 0), 1.0F)
            .build();

    /** Creamy risotto glowing with amber caps - grants Nourishment + Night Vision. */
    public static final FoodProperties AMBER_CAP_RISOTTO = new FoodProperties.Builder()
            .nutrition(12)
            .saturationModifier(0.85F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, FOUR_MINUTES, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, ONE_MINUTE, 0), 1.0F)
            .build();

    /** A bubbling crimson hotpot - grants Fire Resistance + Comfort. */
    public static final FoodProperties CRIMSON_FUNGUS_HOTPOT = new FoodProperties.Builder()
            .nutrition(13)
            .saturationModifier(0.9F)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, TWO_MINUTES, 0), 1.0F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, FOUR_MINUTES, 0), 1.0F)
            .build();

    /** Twisted warped-vine noodles - grants Nourishment + Speed. */
    public static final FoodProperties WARPED_VINE_NOODLES = new FoodProperties.Builder()
            .nutrition(11)
            .saturationModifier(0.85F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, THREE_MINUTES, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, FORTY_FIVE_SECONDS, 0), 1.0F)
            .build();

    /** A chilled compote of weeping berries - grants Fire Resistance + Regeneration, always drinkable. */
    public static final FoodProperties WEEPING_BERRY_COMPOTE = new FoodProperties.Builder()
            .nutrition(5)
            .saturationModifier(0.6F)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, NINETY_SECONDS, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, TEN_SECONDS, 0), 1.0F)
            .alwaysEdible()
            .build();

    /** Strips of jerky rubbed with cinder pepper - quick to eat, grants Fire Resistance. */
    public static final FoodProperties BLAZING_PEPPER_JERKY = new FoodProperties.Builder()
            .nutrition(6)
            .saturationModifier(0.75F)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, FORTY_FIVE_SECONDS, 0), 1.0F)
            .fast()
            .build();

    /** A spicy salad of Nether fungi - grants Fire Resistance. */
    public static final FoodProperties NETHER_FUNGUS_SALAD = new FoodProperties.Builder()
            .nutrition(8)
            .saturationModifier(0.7F)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, ONE_MINUTE, 0), 1.0F)
            .build();

    // ------------------------------------------------------------------
    // v2.4.0 additions - "Deep Cavern Banquet"
    // ------------------------------------------------------------------

    /** A bright salad of cave garlic and glowing berries - grants Night Vision + Regeneration. */
    public static final FoodProperties GLOW_GARLIC_SALAD = new FoodProperties.Builder()
            .nutrition(7)
            .saturationModifier(0.6F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, THIRTY_SECONDS, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, SIX_SECONDS, 0), 1.0F)
            .build();

    /** A creamy amber cap soup - grants Comfort + Night Vision. */
    public static final FoodProperties AMBER_MUSHROOM_SOUP = new FoodProperties.Builder()
            .nutrition(10)
            .saturationModifier(0.8F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, THREE_MINUTES, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, FORTY_FIVE_SECONDS, 0), 1.0F)
            .build();

    /**
     * A blistering broth laced with cinder pepper - grants Comfort + Fire Resistance + Haste.
     */
    public static final FoodProperties CINDER_SPICED_BROTH = new FoodProperties.Builder()
            .nutrition(11)
            .saturationModifier(0.85F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, THREE_MINUTES, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, NINETY_SECONDS, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, FORTY_FIVE_SECONDS, 0), 1.0F)
            .build();

    /** A resounding chowder of sculk cheese and roasted garlic - grants Nourishment + Night Vision. */
    public static final FoodProperties SCULK_GARLIC_CHOWDER = new FoodProperties.Builder()
            .nutrition(11)
            .saturationModifier(0.85F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, THREE_MINUTES, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, TWO_MINUTES, 0), 1.0F)
            .build();

    /**
     * A fiery honey tonic shaken with cinder pepper - grants Fire Resistance + Speed, always drinkable.
     */
    public static final FoodProperties CINDER_HONEY_TONIC = new FoodProperties.Builder()
            .nutrition(4)
            .saturationModifier(0.5F)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, TWO_MINUTES, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, ONE_MINUTE, 0), 1.0F)
            .alwaysEdible()
            .build();

    /**
     * A chilled amber cap tea steeped with spores - grants Comfort + Night Vision + Regeneration,
     * always drinkable.
     */
    public static final FoodProperties AMBER_SPORE_ICED_TEA = new FoodProperties.Builder()
            .nutrition(3)
            .saturationModifier(0.45F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, TWO_MINUTES, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, NINETY_SECONDS, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, TEN_SECONDS, 0), 1.0F)
            .alwaysEdible()
            .build();

    // ------------------------------------------------------------------
    // v2.5.0 additions - "Cavern Sushi & Wasabi"
    // ------------------------------------------------------------------

    /** A raw cave wasabi root - fiery, quick to chew and barely filling. */
    public static final FoodProperties CAVE_WASABI = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.2F)
            .fast()
            .build();

    /** Freshly grated cave wasabi paste - sharp, quick to eat and barely filling. */
    public static final FoodProperties WASABI_PASTE = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.2F)
            .fast()
            .build();

    /** Salt-cured cod pressed over a pillow of rice - quick to eat, grants Night Vision. */
    public static final FoodProperties CURED_COD_NIGIRI = new FoodProperties.Builder()
            .nutrition(7)
            .saturationModifier(0.65F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, TWENTY_SECONDS, 0), 1.0F)
            .fast()
            .build();

    /** A glowing amber cap laid over rice - quick to eat, grants Night Vision. */
    public static final FoodProperties AMBER_CAP_NIGIRI = new FoodProperties.Builder()
            .nutrition(6)
            .saturationModifier(0.6F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, THIRTY_SECONDS, 0), 1.0F)
            .fast()
            .build();

    /** Sculk cheese and wasabi wrapped in kelp - quick to eat, grants Night Vision. */
    public static final FoodProperties SCULK_CHEESE_GUNKAN = new FoodProperties.Builder()
            .nutrition(7)
            .saturationModifier(0.7F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, FORTY_FIVE_SECONDS, 0), 1.0F)
            .fast()
            .build();

    /** A whole roll of glow lichen wrapped around pickled carrots and rice. */
    public static final FoodProperties LICHEN_MOSS_ROLL = new FoodProperties.Builder()
            .nutrition(10)
            .saturationModifier(0.65F)
            .build();

    /** A single slice of lichen moss roll - quick to eat, grants Night Vision. */
    public static final FoodProperties LICHEN_MOSS_ROLL_SLICE = new FoodProperties.Builder()
            .nutrition(4)
            .saturationModifier(0.55F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, TWENTY_SECONDS, 0), 1.0F)
            .fast()
            .build();

    /** A cinder-salmon roll - quick to eat, grants Fire Resistance + Speed. */
    public static final FoodProperties CINDER_SALMON_ROLL = new FoodProperties.Builder()
            .nutrition(8)
            .saturationModifier(0.7F)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, FORTY_FIVE_SECONDS, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, TWENTY_SECONDS, 0), 1.0F)
            .fast()
            .build();

    /** A rice ball laced with wasabi and glow berries - quick to eat, grants Haste. */
    public static final FoodProperties WASABI_GLOW_ONIGIRI = new FoodProperties.Builder()
            .nutrition(6)
            .saturationModifier(0.65F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, THIRTY_SECONDS, 0), 1.0F)
            .fast()
            .build();

    /**
     * A bowl of rice drowned in cave herb tea with cured cod and wasabi - grants Comfort +
     * Night Vision + Regeneration.
     */
    public static final FoodProperties CAVERN_OCHAZUKE = new FoodProperties.Builder()
            .nutrition(11)
            .saturationModifier(0.85F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, THREE_MINUTES, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, NINETY_SECONDS, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, EIGHT_SECONDS, 0), 1.0F)
            .build();

    /**
     * A platter of every cavern sushi - grants Nourishment + Comfort + Night Vision.
     */
    public static final FoodProperties CAVERN_SUSHI_PLATTER = new FoodProperties.Builder()
            .nutrition(14)
            .saturationModifier(0.9F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, FOUR_MINUTES, 0), 1.0F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, THREE_MINUTES, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, TWO_MINUTES, 0), 1.0F)
            .build();

    private CDFoodValues() {
    }
}
