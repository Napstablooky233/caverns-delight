package com.cavernsdelight.client;

import com.cavernsdelight.registry.CDItems;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.lwjgl.glfw.GLFW;

/**
 * The Spelunker's Cookbook - a multi-page spread encyclopedia.
 * <p>
 * The book is a linear list of {@link Spread}s, rebuilt inside {@link #init()} so that it can be
 * measured with the live {@link #font} (and rebuilt again whenever the window resizes or the
 * language changes):
 * <ul>
 *   <li>Spread 0: cover (left) + dedicated table of contents (right, chapter jump buttons only),</li>
 *   <li>one overview spread per chapter (left = text, right = short text + clickable item grid),</li>
 *   <li>then, for every chapter, a flat list of {@link EntryPage}s paired into spreads. Each item
 *       takes as many pages as its text needs ({@code ITEM_FIRST} + zero or more {@code ITEM_CONT}),
 *       so no character of any description or cultivation note is ever truncated. An odd page count
 *       is padded with a {@code CHAPTER_END} page.</li>
 * </ul>
 * Navigation is driven by three fixed utility bookmarks (never one per chapter, so the edge of the
 * book stays tidy no matter how many chapters exist), a bottom bar, the mouse wheel, the arrow keys
 * and ESC. All wrapping goes through {@link #wrapLines(Font, String, int)}, which is CJK-aware
 * (kinsoku line breaking) and never splits numbers or operator tokens.
 */
public class CavernGuideScreen extends Screen {

    // ------------------------------------------------------------------------------------------
    // Book geometry (fits every vanilla GUI scale)
    // ------------------------------------------------------------------------------------------
    private static final int BOOK_W = 304;
    private static final int BOOK_H = 204;
    private static final int PAGE_MARGIN = 10;
    private static final int SPINE_W = 4;
    private static final int PAGE_W = (BOOK_W - PAGE_MARGIN * 2 - SPINE_W) / 2; // 140
    private static final int PAGE_H = BOOK_H - PAGE_MARGIN * 2;                 // 184
    private static final int TEXT_PAD = 5;
    private static final int TEXT_W = PAGE_W - TEXT_PAD * 2;                    // 130
    private static final int LINE_H = 10;
    private static final int ICON_SIZE = 16;
    private static final int BOTTOM_PAD = 8;
    /** Page-local y of the lowest pixel text may reach. */
    private static final int PAGE_BODY_BOTTOM = PAGE_H - BOTTOM_PAD;            // 176

    // Chapter / cover spread header
    private static final int HEADER_ICON_Y = 6;
    private static final int HEADER_TEXT_Y = 10;
    private static final int RULE_Y = 32;
    private static final int BODY_Y = 36;

    // Overview spread: clickable item grid on the right page.
    // 2 rows x 6 columns = 12 slots, so a chapter can expose up to 12 clickable entries
    // (6 icons need 16 + 5 * 22 = 126px, which still fits inside TEXT_W = 130).
    private static final int GRID_COLS = 6;
    private static final int GRID_ROWS = 2;
    private static final int GRID_SPACING_X = 22;
    private static final int GRID_SPACING_Y = 22;
    private static final int GRID_RULE_Y = 111;
    private static final int GRID_LABEL_Y = 118;
    private static final int GRID_ROW0_Y = 131;

    // Per-item entry page
    private static final int ENTRY_HEADER_Y = 5;
    private static final int ENTRY_RULE_Y = 14;
    private static final int ENTRY_FRAME_Y = 16;
    private static final int ENTRY_FRAME_SIZE = 38;
    private static final int ENTRY_ICON_SCALE = 2;
    private static final int ENTRY_ICON_SIZE = ICON_SIZE * ENTRY_ICON_SCALE; // 32
    private static final int ENTRY_NAME_GAP = 2;
    private static final int ENTRY_NAME_MAX_LINES = 2;
    /** First line of body text on a continuation page (no icon frame there). */
    private static final int CONT_TEXT_Y = ENTRY_RULE_Y + 5;                    // 19

    // Cultivation callout box: a touch tighter leading so the box always fits below the text
    private static final int CULT_HEAD_H = 12;
    private static final int CULT_LINE_H = 9;
    private static final int CULT_BOX_TAIL = 3;
    private static final int CULT_BOX_GAP = 6;
    private static final int CULT_TEXT_W = TEXT_W - 10;

    // Chapter-end page: the chapter title sits slightly above the page centre so the featured
    // item block has room underneath it
    private static final int END_TITLE_DY = -44;

    // Table of contents buttons (right page of spread 0).
    // 7 chapters: 38 + 6 * 20 = 158, plus 18px height ends at 176 = PAGE_BODY_BOTTOM, so the
    // whole table of contents fits on one page with zero overflow.
    private static final int TOC_BTN_TOP = 38;
    private static final int TOC_BTN_H = 18;
    private static final int TOC_BTN_GAP = 2;
    private static final int TOC_BTN_STEP = TOC_BTN_H + TOC_BTN_GAP;

    // Exactly three fixed utility bookmarks on the left edge of the book
    private static final int BM_COUNT = 3;
    private static final int BM_W = 18;
    private static final int BM_H = 26;
    private static final int BM_STEP = 30;
    private static final int BM_TOP = 26;
    private static final int BM_REACH = 3;

    // Bottom navigation bar
    private static final int BAR_GAP = 4;
    private static final int BAR_H = 14;
    private static final int BAR_SIDE_PAD = 8;
    private static final int BAR_BTN_W = 54;
    private static final int BAR_CHAPTER_W = 62;
    private static final int BAR_TOC_W = 58;

    // Spread kinds
    private static final int KIND_TOC = 0;
    private static final int KIND_OVERVIEW = 1;
    private static final int KIND_ENTRY = 2;

    // Entry page kinds
    private static final int EP_ITEM_FIRST = 0;
    private static final int EP_ITEM_CONT = 1;
    private static final int EP_CHAPTER_END = 2;
    private static final int EP_BLANK = 3;

    // Chapter indices
    private static final int CH_KITCHEN = 4;
    private static final int CH_FLORA = 5;
    private static final int CH_SUSHI = 6;

    // ------------------------------------------------------------------------------------------
    // Line breaking rules
    // ------------------------------------------------------------------------------------------
    /** Characters that may never start a wrapped line (closing / trailing punctuation). */
    private static final String NO_LINE_START = "。，、；：！？）】》」』”’.,;:!?)]}";
    /** Characters that may never be left alone at the end of a wrapped line (opening punctuation). */
    private static final String NO_LINE_END = "（【《「『“‘([{";
    /** Non-alphanumeric symbols that must stay glued to the token they belong to. */
    private static final String WORD_SYMBOLS = "+-*/=<>%^_&|~$#@'\"";
    /** How far a trailing punctuation mark may hang past the margin instead of wrapping. */
    private static final int KINSOKU_SLACK = 3;

    // ------------------------------------------------------------------------------------------
    // Palette
    // ------------------------------------------------------------------------------------------
    private static final int COL_PAGE = 0xFFF7EDD8;
    private static final int COL_SPINE = 0xFFD8C5A2;
    private static final int COL_SPINE_LINE = 0xFFB9A47E;
    private static final int COL_RULE = 0xFFCDBB96;
    private static final int COL_INK = 0xFF3E3629;
    private static final int COL_INK_FAINT = 0xFF8A7C63;
    private static final int COL_HEADING = 0xFF5A4A33;
    private static final int COL_ACCENT = 0xFF9A6B2F;
    private static final int COL_BAR_TEXT = 0xFFE7DCC2;

    private static final int COL_FRAME_BG = 0xFFE5D7B8;
    private static final int COL_FRAME_EDGE = 0xFFC3AF8A;
    private static final int COL_SLOT = 0x1F8A7455;
    private static final int COL_HOVER_GLOW = 0x55F0E2C1;

    private static final int COL_BTN_BG = 0xFFF6ECD6;
    private static final int COL_BTN_BG_HOVER = 0xFFE6D6B0;
    private static final int COL_BTN_BORDER = 0xFFB9A47E;

    private static final int COL_CULT_BG = 0x3394B36B;
    private static final int COL_CULT_BORDER = 0xFF8AA85E;
    private static final int COL_CULT_STRIPE = 0xFF6E9A4E;
    private static final int COL_CULT_TITLE = 0xFF4E6B32;

    private static final int[] CHAPTER_COLORS = {
            0xFF8E6FC4, // 1 Knives & Tools
            0xFF6E9A4E, // 2 Lush Cave Foraging
            0xFF2F7C7A, // 3 Deep Dark Cuisine
            0xFFB8873E, // 4 Miner's Rations
            0xFF5A6472, // 5 Underground Kitchen
            0xFFBE5A2A, // 6 Cave Flora & Spices
            0xFF4F8A6E  // 7 Cavern Sushi & Wasabi
    };

    private static final int COL_BOOKMARK_TOC = 0xFFB8873E;

    private static final Component AUTHOR_LINE =
            Component.translatable("guide.cavernsdelight.author")
                    .withStyle(ChatFormatting.ITALIC);

    /** Item registry paths of the four plantable crops; they get a cultivation callout box. */
    private static final Set<String> PLANTABLE_CROPS = Set.of(
            "cave_garlic", "amber_cap_mushroom", "cinder_pepper", "cave_wasabi");

    // ------------------------------------------------------------------------------------------
    // Book model (measured and rebuilt inside init(), because it needs the live font)
    // ------------------------------------------------------------------------------------------
    private record Spread(int kind, int chapter, EntryPage left, EntryPage right) {
        boolean isToc() {
            return this.kind == KIND_TOC;
        }

        boolean isOverview() {
            return this.kind == KIND_OVERVIEW;
        }

        boolean isEntry() {
            return this.kind == KIND_ENTRY;
        }
    }

    /**
     * One single page of an item entry (or the decorative chapter-end page).
     *
     * @param kind        {@link #EP_ITEM_FIRST}, {@link #EP_ITEM_CONT} or {@link #EP_CHAPTER_END}
     * @param chapter     owning chapter index
     * @param item        the item this page documents ({@code null} for a chapter-end page)
     * @param titleLines  centred item name lines (first page only)
     * @param descLines   description lines rendered on this page
     * @param cultLines   cultivation box lines rendered on this page (may be a partial slice)
     * @param cultHeading whether the cultivation heading is drawn inside this page's box
     */
    private record EntryPage(int kind, int chapter, Item item, List<String> titleLines,
            List<String> descLines, List<String> cultLines, boolean cultHeading) {
    }

    public record Chapter(String id, String titleKey, String tocKey, String leftBodyKey,
            String rightBodyKey, Item iconItem, List<Item> items) {
    }

    // ------------------------------------------------------------------------------------------
    // Screen state
    // ------------------------------------------------------------------------------------------
    private int leftPos;
    private int topPos;
    private int pageY;
    private int leftTextX;
    private int rightTextX;
    private int spreadIndex;

    private List<Chapter> chapterList = List.of();
    private List<Spread> spreadList = List.of();
    private int[] overviewIndex = new int[0];
    private Map<Item, Integer> itemSpreadMap = new HashMap<>();

    private ItemStack hoveredStack = ItemStack.EMPTY;
    private Component hoveredText;

    public CavernGuideScreen() {
        super(Component.translatable("guide.cavernsdelight.title"));
    }

    // ------------------------------------------------------------------------------------------
    // Chapter catalogue
    // ------------------------------------------------------------------------------------------
    private static List<Chapter> buildChapters() {
        List<Chapter> list = new ArrayList<>();

        // 1 - Tools & Utilities
        list.add(new Chapter("tools",
                "guide.cavernsdelight.ch.tools.title",
                "guide.cavernsdelight.ch.tools.toc",
                "guide.cavernsdelight.ch.tools.left",
                "guide.cavernsdelight.ch.tools.right",
                CDItems.AMETHYST_KNIFE.get(),
                List.of(
                        CDItems.AMETHYST_KNIFE.get(),
                        CDItems.ECHO_KNIFE.get(),
                        CDItems.CAVERN_COOKBOOK.get(),
                        CDItems.CAVERN_CHEF_EMBLEM.get(),
                        CDItems.GLOW_BERRY_CRATE.get(),
                        CDItems.CAVE_MUSHROOM_CRATE.get())));

        // 2 - Lush Cave Foraging
        list.add(new Chapter("lush",
                "guide.cavernsdelight.ch.lush.title",
                "guide.cavernsdelight.ch.lush.toc",
                "guide.cavernsdelight.ch.lush.left",
                "guide.cavernsdelight.ch.lush.right",
                CDItems.LUSH_MOSS_SALAD.get(),
                List.of(
                        CDItems.SLICED_GLOW_BERRIES.get(),
                        CDItems.LICHEN_PASTE.get(),
                        CDItems.LUSH_MOSS_SALAD.get(),
                        CDItems.GLOW_GARLIC_SALAD.get(),
                        CDItems.GLOW_BERRY_TART.get(),
                        CDItems.GLOW_BERRY_JAM.get(),
                        CDItems.SPORE_BLOSSOM_TEA.get(),
                        CDItems.AMETHYST_SODA.get(),
                        CDItems.AMBER_SPORE_ICED_TEA.get(),
                        CDItems.CAVE_HONEY_MILK.get())));

        // 3 - Deep Dark Cuisine
        list.add(new Chapter("deepdark",
                "guide.cavernsdelight.ch.deepdark.title",
                "guide.cavernsdelight.ch.deepdark.toc",
                "guide.cavernsdelight.ch.deepdark.left",
                "guide.cavernsdelight.ch.deepdark.right",
                CDItems.ECHO_FONDUE.get(),
                List.of(
                        CDItems.SCULK_CHEESE.get(),
                        CDItems.ECHO_FONDUE.get(),
                        CDItems.ECHO_CHOWDER.get(),
                        CDItems.SCULK_GARLIC_CHOWDER.get(),
                        CDItems.DEEP_DARK_RISOTTO.get(),
                        CDItems.SCULK_VELVET_CAKE_SLICE.get(),
                        CDItems.SCULK_PUDDING.get(),
                        CDItems.GLOW_SQUID_CALAMARI.get())));

        // 4 - Miner's Rations & Soups
        list.add(new Chapter("rations",
                "guide.cavernsdelight.ch.rations.title",
                "guide.cavernsdelight.ch.rations.toc",
                "guide.cavernsdelight.ch.rations.left",
                "guide.cavernsdelight.ch.rations.right",
                CDItems.MINERS_LUNCHBOX.get(),
                List.of(
                        CDItems.DRIPSTONE_STEW.get(),
                        CDItems.HEARTY_TUNNEL_STEW.get(),
                        CDItems.CAVERN_RAMEN.get(),
                        CDItems.MINERS_HOTPOT_FEAST.get(),
                        CDItems.MINERS_LUNCHBOX.get(),
                        CDItems.MINERS_SANDWICH.get(),
                        CDItems.PICKLED_CAVE_CARROTS.get(),
                        CDItems.SALT_CURED_COD.get(),
                        CDItems.DEEPSLATE_COFFEE.get(),
                        CDItems.CAVE_HERB_TEA.get())));

        // 5 - Underground Kitchens
        list.add(new Chapter("kitchen",
                "guide.cavernsdelight.ch.kitchen.title",
                "guide.cavernsdelight.ch.kitchen.toc",
                "guide.cavernsdelight.ch.kitchen.left",
                "guide.cavernsdelight.ch.kitchen.right",
                CDItems.MINERS_LANTERN.get(),
                List.of(
                        CDItems.MINERS_LANTERN.get(),
                        CDItems.DEEPSLATE_PANTRY_SHELF.get(),
                        CDItems.TIN_CAN_STACK.get(),
                        CDItems.WEATHERED_SUPPLY_CRATE.get(),
                        CDItems.HANGING_CAVE_GARLIC_BRAID.get(),
                        CDItems.CAVE_SPICE_JAR_RACK.get(),
                        CDItems.CAVERN_HERB_PLANTER.get(),
                        CDItems.MINERS_COPPER_KETTLE.get(),
                        CDItems.MINERS_HOTPOT_SERVING.get(),
                        CDItems.ROASTED_CAVE_MUSHROOMS.get())));

        // 6 - Cave Flora & Nether Spices
        list.add(new Chapter("flora",
                "guide.cavernsdelight.ch.flora.title",
                "guide.cavernsdelight.ch.flora.toc",
                "guide.cavernsdelight.ch.flora.left",
                "guide.cavernsdelight.ch.flora.right",
                CDItems.CINDER_PEPPER.get(),
                List.of(
                        CDItems.CAVE_GARLIC.get(),
                        CDItems.AMBER_CAP_MUSHROOM.get(),
                        CDItems.CINDER_PEPPER.get(),
                        CDItems.ROASTED_CAVE_GARLIC.get(),
                        CDItems.AMBER_CAP_SKEWERS.get(),
                        CDItems.AMBER_MUSHROOM_SOUP.get(),
                        CDItems.AMBER_CAP_RISOTTO.get(),
                        CDItems.CRIMSON_FUNGUS_HOTPOT.get(),
                        CDItems.CINDER_SPICED_BROTH.get(),
                        CDItems.CINDER_HONEY_TONIC.get())));

        // 7 - Cavern Sushi & Wasabi
        list.add(new Chapter("sushi",
                "guide.cavernsdelight.ch.sushi.title",
                "guide.cavernsdelight.ch.sushi.toc",
                "guide.cavernsdelight.ch.sushi.left",
                "guide.cavernsdelight.ch.sushi.right",
                CDItems.CAVERN_SUSHI_PLATTER.get(),
                List.of(
                        CDItems.CAVE_WASABI.get(),
                        CDItems.WASABI_PASTE.get(),
                        CDItems.CURED_COD_NIGIRI.get(),
                        CDItems.AMBER_CAP_NIGIRI.get(),
                        CDItems.SCULK_CHEESE_GUNKAN.get(),
                        CDItems.LICHEN_MOSS_ROLL.get(),
                        CDItems.LICHEN_MOSS_ROLL_SLICE.get(),
                        CDItems.CINDER_SALMON_ROLL.get(),
                        CDItems.WASABI_GLOW_ONIGIRI.get(),
                        CDItems.CAVERN_OCHAZUKE.get(),
                        CDItems.CAVERN_SUSHI_PLATTER.get())));

        return list;
    }

    // ------------------------------------------------------------------------------------------
    // Book assembly (font-aware, re-run from init() whenever the font may have changed)
    // ------------------------------------------------------------------------------------------

    /** Rebuilds every spread from scratch, paginating each item by its measured text height. */
    private void rebuildBook() {
        if (this.font == null) {
            return;
        }
        List<Chapter> chapters = buildChapters();
        List<Spread> spreads = new ArrayList<>();
        spreads.add(new Spread(KIND_TOC, -1, null, null));

        int[] overviews = new int[chapters.size()];
        Map<Item, Integer> itemPages = new HashMap<>();

        for (int c = 0; c < chapters.size(); c++) {
            overviews[c] = spreads.size();
            spreads.add(new Spread(KIND_OVERVIEW, c, null, null));

            List<EntryPage> pages = new ArrayList<>();
            for (Item item : chapters.get(c).items()) {
                List<EntryPage> itemEntries = new ArrayList<>();
                buildItemPages(chapters, c, item, itemEntries);
                // Keep multi-page items (description + cultivation box) on the same two-page spread:
                // if an item spans 2+ pages and would start on the right page, push it to the left
                // page of the next spread so both pages are visible side by side.
                if (itemEntries.size() > 1 && (pages.size() % 2 == 1)) {
                    pages.add(new EntryPage(EP_BLANK, c, null, List.of(), List.of(), List.of(),
                            false));
                }
                pages.addAll(itemEntries);
            }

            // Every ITEM_FIRST page owns its item; remember which spread it lands on.
            int firstSpread = spreads.size();
            for (int i = 0; i < pages.size(); i++) {
                EntryPage page = pages.get(i);
                if (page.kind() == EP_ITEM_FIRST && page.item() != null) {
                    itemPages.putIfAbsent(page.item(), firstSpread + i / 2);
                }
            }

            for (int i = 0; i < pages.size(); i += 2) {
                EntryPage left = pages.get(i);
                EntryPage right = (i + 1 < pages.size())
                        ? pages.get(i + 1)
                        : new EntryPage(EP_CHAPTER_END, c, null, List.of(), List.of(), List.of(),
                                false);
                spreads.add(new Spread(KIND_ENTRY, c, left, right));
            }
        }

        this.chapterList = chapters;
        this.spreadList = spreads;
        this.overviewIndex = overviews;
        this.itemSpreadMap = itemPages;
    }

    /**
     * Emits the {@link EntryPage}s for a single item: always one {@code ITEM_FIRST} page, then as
     * many {@code ITEM_CONT} pages as are needed for the remaining description lines and the whole
     * cultivation callout box.
     */
    private void buildItemPages(List<Chapter> chapters, int chapter, Item item,
            List<EntryPage> out) {
        Chapter ch = chapters.get(chapter);
        List<String> titleLines = entryTitleLines(new ItemStack(item));

        String descKey = "guide.cavernsdelight.item." + itemPath(item) + ".desc";
        Component description = hasTranslation(descKey)
                ? Component.translatable(descKey)
                : Component.translatable(ch.rightBodyKey());
        List<String> desc = wrapLines(this.font, description.getString(), TEXT_W);

        String cultKey = "guide.cavernsdelight.item." + itemPath(item) + ".cultivation";
        List<String> cult = (isPlantableCrop(item) && hasTranslation(cultKey))
                ? wrapLines(this.font, Component.translatable(cultKey).getString(), CULT_TEXT_W)
                : List.of();

        // ---- Page 1: breadcrumb + framed icon + name + divider + as much text as fits ----
        int descY = firstPageDescY(titleLines.size());
        int firstAvail = Math.max(0, (PAGE_BODY_BOTTOM - descY) / LINE_H);
        int descIdx = Math.min(desc.size(), firstAvail);
        List<String> firstDesc = new ArrayList<>(desc.subList(0, descIdx));

        List<String> firstCult = new ArrayList<>();
        boolean firstCultHeading = false;
        int cultIdx = 0;
        boolean cultHeadingPending = !cult.isEmpty();

        if (descIdx >= desc.size() && !cult.isEmpty()) {
            int boxTopMin = descY + descIdx * LINE_H + CULT_BOX_GAP;
            int boxH = CULT_HEAD_H + cult.size() * CULT_LINE_H + CULT_BOX_TAIL;
            if (boxTopMin + boxH <= PAGE_BODY_BOTTOM) {
                firstCult.addAll(cult);
                firstCultHeading = true;
                cultIdx = cult.size();
                cultHeadingPending = false;
            }
        }

        out.add(new EntryPage(EP_ITEM_FIRST, chapter, item, List.copyOf(titleLines),
                List.copyOf(firstDesc), List.copyOf(firstCult), firstCultHeading));

        // ---- Continuation pages: whatever is left, spilling as far as needed ----
        while (descIdx < desc.size() || cultIdx < cult.size()) {
            int avail = Math.max(0, (PAGE_BODY_BOTTOM - CONT_TEXT_Y) / LINE_H);
            int take = Math.min(desc.size() - descIdx, avail);
            List<String> contDesc = new ArrayList<>(desc.subList(descIdx, descIdx + take));
            descIdx += take;

            List<String> contCult = new ArrayList<>();
            boolean contCultHeading = false;
            if (descIdx >= desc.size() && cultIdx < cult.size()) {
                int headH = cultHeadingPending ? CULT_HEAD_H : 0;
                int boxTopMin = take > 0
                        ? CONT_TEXT_Y + take * LINE_H + CULT_BOX_GAP
                        : CONT_TEXT_Y;
                int fitLines = Math.max(0,
                        (PAGE_BODY_BOTTOM - boxTopMin - headH - CULT_BOX_TAIL) / CULT_LINE_H);
                int takeCult = Math.min(cult.size() - cultIdx, fitLines);
                if (takeCult > 0) {
                    contCult.addAll(cult.subList(cultIdx, cultIdx + takeCult));
                    cultIdx += takeCult;
                    contCultHeading = cultHeadingPending;
                    cultHeadingPending = false;
                }
            }

            if (take == 0 && contCult.isEmpty()) {
                // Defensive: packaging is mathematically guaranteed to make progress, but never
                // risk an endless loop if the geometry is ever tweaked.
                break;
            }

            out.add(new EntryPage(EP_ITEM_CONT, chapter, item, List.of(), List.copyOf(contDesc),
                    List.copyOf(contCult), contCultHeading));
        }
    }

    /** Page-local y of the first description line on an {@code ITEM_FIRST} page. */
    private static int firstPageDescY(int nameLineCount) {
        int nameY = ENTRY_FRAME_Y + ENTRY_FRAME_SIZE + ENTRY_NAME_GAP;
        int rule2Y = nameY + nameLineCount * LINE_H + 2;
        return rule2Y + 5;
    }

    /** The centred item name, wrapped to at most {@link #ENTRY_NAME_MAX_LINES} lines. */
    private List<String> entryTitleLines(ItemStack stack) {
        List<String> lines = wrapLines(this.font, stack.getHoverName().getString(), TEXT_W);
        if (lines.size() <= ENTRY_NAME_MAX_LINES) {
            return lines;
        }
        List<String> cut = new ArrayList<>();
        cut.add(lines.get(0));
        StringBuilder rest = new StringBuilder();
        for (int i = 1; i < lines.size(); i++) {
            rest.append(lines.get(i));
        }
        cut.add(elide(this.font, rest.toString(), TEXT_W));
        return cut;
    }

    /** {@code <Item Name>（续）} - or the English fallback when the suffix key is absent. */
    private static Component continuationTitle(Item item) {
        Component name = new ItemStack(item).getHoverName();
        String key = "guide.cavernsdelight.cont_suffix";
        Component suffix = hasTranslation(key)
                ? Component.translatable(key)
                : Component.literal(" (cont.)");
        return Component.empty().append(name).append(suffix);
    }

    private List<Chapter> chapters() {
        return this.chapterList;
    }

    // ------------------------------------------------------------------------------------------
    // Screen lifecycle
    // ------------------------------------------------------------------------------------------
    @Override
    protected void init() {
        this.leftPos = (this.width - BOOK_W) / 2;
        this.topPos = (this.height - BOOK_H) / 2;
        this.pageY = this.topPos + PAGE_MARGIN;
        this.leftTextX = this.leftPos + PAGE_MARGIN + TEXT_PAD;
        this.rightTextX = this.leftPos + PAGE_MARGIN + PAGE_W + SPINE_W + TEXT_PAD;

        // Remember what the reader was looking at: a resize or a language switch must not
        // throw them back to the cover, and the page geometry has to be re-measured anyway.
        Spread previous = this.spreadList.isEmpty() ? null : spread();

        rebuildBook();
        this.spreadIndex = resolveAnchor(previous);
    }

    private Spread spread() {
        return this.spreadList.get(this.spreadIndex);
    }

    /** Finds the rebuilt spread that corresponds to {@code previous}, or the closest match. */
    private int resolveAnchor(Spread previous) {
        if (this.spreadList.isEmpty()) {
            return 0;
        }
        if (previous != null) {
            for (int i = 0; i < this.spreadList.size(); i++) {
                Spread s = this.spreadList.get(i);
                if (s.kind() == previous.kind() && s.chapter() == previous.chapter()
                        && samePage(s.left(), previous.left())
                        && samePage(s.right(), previous.right())) {
                    return i;
                }
            }
            // The exact page is gone (e.g. the text got shorter): fall back to the item itself.
            Item anchorItem = previous.left() != null ? previous.left().item() : null;
            if (anchorItem == null && previous.right() != null) {
                anchorItem = previous.right().item();
            }
            if (anchorItem != null) {
                Integer target = this.itemSpreadMap.get(anchorItem);
                if (target != null) {
                    return Math.max(0, Math.min(target, this.spreadList.size() - 1));
                }
            }
        }
        return 0;
    }

    private static boolean samePage(EntryPage a, EntryPage b) {
        if (a == null || b == null) {
            return a == b;
        }
        return a.kind() == b.kind() && a.chapter() == b.chapter() && a.item() == b.item();
    }

    private int pageBottom() {
        return this.pageY + PAGE_H - BOTTOM_PAD;
    }

    // ------------------------------------------------------------------------------------------
    // Navigation
    // ------------------------------------------------------------------------------------------
    private void goToSpread(int index) {
        if (this.spreadList.isEmpty()) {
            return;
        }
        int clamped = Math.max(0, Math.min(index, this.spreadList.size() - 1));
        if (clamped == this.spreadIndex) {
            return;
        }
        this.spreadIndex = clamped;
        playPageSound();
    }

    private void goToChapterOverview(int chapter) {
        if (chapter < 0 || chapter >= this.overviewIndex.length) {
            return;
        }
        goToSpread(this.overviewIndex[chapter]);
    }

    private void goToItem(Item item) {
        Integer target = this.itemSpreadMap.get(item);
        if (target != null) {
            goToSpread(target);
        }
    }

    private void playPageSound() {
        if (this.minecraft != null) {
            this.minecraft.getSoundManager()
                    .play(SimpleSoundInstance.forUI(SoundEvents.BOOK_PAGE_TURN, 1.0F));
        }
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double delta) {
        if (delta > 0.0D) {
            goToSpread(this.spreadIndex - 1);
            return true;
        }
        if (delta < 0.0D) {
            goToSpread(this.spreadIndex + 1);
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontal, delta);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_LEFT || keyCode == GLFW.GLFW_KEY_PAGE_UP) {
            goToSpread(this.spreadIndex - 1);
            return true;
        }
        if (keyCode == GLFW.GLFW_KEY_RIGHT || keyCode == GLFW.GLFW_KEY_PAGE_DOWN) {
            goToSpread(this.spreadIndex + 1);
            return true;
        }
        if (keyCode == GLFW.GLFW_KEY_HOME) {
            goToSpread(0);
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    // ------------------------------------------------------------------------------------------
    // Rendering
    // ------------------------------------------------------------------------------------------
    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(guiGraphics, mouseX, mouseY, partialTick);

        this.hoveredStack = ItemStack.EMPTY;
        this.hoveredText = null;

        if (this.font == null || this.spreadList.isEmpty()) {
            super.render(guiGraphics, mouseX, mouseY, partialTick);
            return;
        }

        this.renderBook(guiGraphics);
        this.renderBookmarks(guiGraphics, mouseX, mouseY);
        this.renderPages(guiGraphics, mouseX, mouseY);
        this.renderBar(guiGraphics, mouseX, mouseY);

        super.render(guiGraphics, mouseX, mouseY, partialTick);

        if (this.hoveredText != null) {
            guiGraphics.renderTooltip(this.font, this.hoveredText, mouseX, mouseY);
        } else if (!this.hoveredStack.isEmpty()) {
            guiGraphics.renderTooltip(this.font, this.hoveredStack, mouseX, mouseY);
        }
    }

    private void renderBook(GuiGraphics guiGraphics) {
        int x = this.leftPos;
        int y = this.topPos;

        // Drop shadow
        guiGraphics.fill(x + 4, y + 4, x + BOOK_W + 4, y + BOOK_H + 4, 0x50000000);

        // Cover
        guiGraphics.fill(x - 2, y - 2, x + BOOK_W + 2, y + BOOK_H + 2, 0xFF4A3624);
        guiGraphics.fill(x, y, x + BOOK_W, y + BOOK_H, COL_PAGE);

        // Spine
        int spineX = x + PAGE_MARGIN + PAGE_W;
        guiGraphics.fill(spineX, y + PAGE_MARGIN, spineX + SPINE_W, y + BOOK_H - PAGE_MARGIN,
                COL_SPINE);
        guiGraphics.fill(spineX + SPINE_W / 2, y + PAGE_MARGIN, spineX + SPINE_W / 2 + 1,
                y + BOOK_H - PAGE_MARGIN, COL_SPINE_LINE);

        // Page edge highlights
        guiGraphics.fill(x, y + BOOK_H - 1, x + BOOK_W, y + BOOK_H, 0xFFE2D2B2);
        guiGraphics.fill(x, y, x + BOOK_W, y + 1, 0xFFE2D2B2);
    }

    private void renderBookmarks(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        for (int i = 0; i < BM_COUNT; i++) {
            boolean active = bookmarkActive(i);
            int base = bookmarkColor(i);
            int reach = active ? BM_REACH : 0;
            int x = this.leftPos - BM_W + 2 - reach;
            int y = this.topPos + BM_TOP + i * BM_STEP;
            int w = BM_W + reach;

            int fill = active ? brighten(base, 1.18F) : brighten(base, 0.74F);
            int border = brighten(base, 0.45F);

            guiGraphics.fill(x, y, x + w, y + BM_H, fill);
            guiGraphics.fill(x, y, x + w, y + 1, border);
            guiGraphics.fill(x, y + BM_H - 1, x + w, y + BM_H, border);
            guiGraphics.fill(x, y, x + 1, y + BM_H, border);
            guiGraphics.fill(x + w - 1, y, x + w, y + BM_H, border);

            guiGraphics.renderItem(new ItemStack(bookmarkIcon(i)),
                    x + (w - ICON_SIZE) / 2, y + (BM_H - ICON_SIZE) / 2);

            if (hovering(this.leftPos - BM_W + 2 - BM_REACH, y, BM_W + BM_REACH, BM_H, mouseX,
                    mouseY)) {
                this.hoveredText = Component.translatable(bookmarkLabelKey(i));
            }
        }
    }

    private void renderPages(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        Spread spread = spread();
        if (spread.isToc()) {
            renderTocLeft(guiGraphics);
            renderTocRight(guiGraphics, mouseX, mouseY);
        } else if (spread.isOverview()) {
            renderOverviewLeft(guiGraphics, spread.chapter());
            renderOverviewRight(guiGraphics, spread.chapter(), mouseX, mouseY);
        } else {
            if (spread.left() != null) {
                renderEntryPage(guiGraphics, this.leftTextX, spread.left(), mouseX, mouseY);
            }
            if (spread.right() != null) {
                renderEntryPage(guiGraphics, this.rightTextX, spread.right(), mouseX, mouseY);
            }
        }
    }

    // ---- Spread 0: cover + table of contents -------------------------------------------------

    private void renderTocLeft(GuiGraphics guiGraphics) {
        int x = this.leftTextX;
        int top = this.pageY;

        guiGraphics.renderItem(new ItemStack(CDItems.CAVERN_COOKBOOK.get()), x,
                top + HEADER_ICON_Y);
        drawHeading(guiGraphics, x + ICON_SIZE + 4, top + HEADER_TEXT_Y,
                "guide.cavernsdelight.title", TEXT_W - ICON_SIZE - 4);
        guiGraphics.fill(x, top + RULE_Y, x + TEXT_W, top + RULE_Y + 1, COL_RULE);

        int centerX = x + TEXT_W / 2;
        guiGraphics.drawCenteredString(this.font, AUTHOR_LINE, centerX, top + BODY_Y,
                COL_INK_FAINT);

        int ruleY = top + BODY_Y + 12;
        guiGraphics.fill(x, ruleY, x + TEXT_W, ruleY + 1, COL_RULE);

        int bodyY = ruleY + 5;
        drawWrapped(guiGraphics, x, bodyY, linesThatFit(bodyY, pageBottom()),
                Component.translatable("guide.cavernsdelight.ch.toc.left"), COL_INK);
    }

    private void renderTocRight(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        int x = this.rightTextX;
        int top = this.pageY;

        guiGraphics.drawCenteredString(this.font,
                Component.translatable("guide.cavernsdelight.toc_btn"), x + TEXT_W / 2, top + 14,
                COL_HEADING);
        guiGraphics.fill(x, top + RULE_Y, x + TEXT_W, top + RULE_Y + 1, COL_RULE);

        for (int c = 0; c < chapters().size(); c++) {
            int y = top + TOC_BTN_TOP + c * TOC_BTN_STEP;
            if (y + TOC_BTN_H > pageBottom()) {
                break;
            }
            drawTocButton(guiGraphics, x, y, TEXT_W, TOC_BTN_H, c, mouseX, mouseY);
        }
    }

    private void drawTocButton(GuiGraphics guiGraphics, int x, int y, int w, int h, int chapter,
            int mouseX, int mouseY) {
        Chapter ch = chapters().get(chapter);
        int accent = CHAPTER_COLORS[chapter % CHAPTER_COLORS.length];
        boolean hovered = hovering(x, y, w, h, mouseX, mouseY);

        guiGraphics.fill(x, y, x + w, y + h, hovered ? COL_BTN_BG_HOVER : COL_BTN_BG);
        guiGraphics.fill(x, y, x + w, y + 1, COL_BTN_BORDER);
        guiGraphics.fill(x, y + h - 1, x + w, y + h, COL_BTN_BORDER);
        guiGraphics.fill(x, y, x + 1, y + h, COL_BTN_BORDER);
        guiGraphics.fill(x + w - 1, y, x + w, y + h, COL_BTN_BORDER);

        // Chapter accent stripe + index number
        guiGraphics.fill(x + 1, y + 1, x + 4, y + h - 1, accent);
        String number = String.valueOf(chapter + 1);
        int textY = y + (h - 8) / 2;
        guiGraphics.drawString(this.font, number, x + 7, textY, COL_INK_FAINT, false);

        String label = elide(this.font, Component.translatable(ch.tocKey()).getString(),
                w - 16 - 8);
        guiGraphics.drawString(this.font, label, x + 16, textY, hovered ? COL_ACCENT : COL_INK,
                false);
    }

    // ---- Chapter overview spread -------------------------------------------------------------

    private void renderOverviewLeft(GuiGraphics guiGraphics, int chapter) {
        Chapter ch = chapters().get(chapter);
        int x = this.leftTextX;
        int top = this.pageY;

        guiGraphics.renderItem(new ItemStack(ch.iconItem()), x, top + HEADER_ICON_Y);
        drawHeading(guiGraphics, x + ICON_SIZE + 4, top + HEADER_TEXT_Y, ch.titleKey(),
                TEXT_W - ICON_SIZE - 4);
        guiGraphics.fill(x, top + RULE_Y, x + TEXT_W, top + RULE_Y + 1, COL_RULE);

        int bodyY = top + BODY_Y;
        drawWrapped(guiGraphics, x, bodyY, linesThatFit(bodyY, pageBottom()),
                Component.translatable(ch.leftBodyKey()), COL_INK);
    }

    private void renderOverviewRight(GuiGraphics guiGraphics, int chapter, int mouseX,
            int mouseY) {
        Chapter ch = chapters().get(chapter);
        int x = this.rightTextX;
        int top = this.pageY;

        // Concise overview text, hard-clamped above the grid rule so it can never touch the icons.
        int bodyY = top + BODY_Y;
        int bodyMaxLines = linesThatFit(bodyY, top + GRID_RULE_Y - 4);
        drawWrapped(guiGraphics, x, bodyY, bodyMaxLines, Component.translatable(ch.rightBodyKey()),
                COL_INK);

        guiGraphics.fill(x, top + GRID_RULE_Y, x + TEXT_W, top + GRID_RULE_Y + 1, COL_RULE);
        guiGraphics.drawCenteredString(this.font,
                Component.translatable("guide.cavernsdelight.entries_hint"), x + TEXT_W / 2,
                top + GRID_LABEL_Y, COL_ACCENT);

        renderItemGrid(guiGraphics, chapter, mouseX, mouseY);
    }

    private void renderItemGrid(GuiGraphics guiGraphics, int chapter, int mouseX, int mouseY) {
        List<Item> items = chapters().get(chapter).items();
        int count = Math.min(items.size(), GRID_COLS * GRID_ROWS);
        if (count <= 0) {
            return;
        }
        int rows = (count + GRID_COLS - 1) / GRID_COLS;
        int perRow = (count + rows - 1) / rows;

        for (int i = 0; i < count; i++) {
            int row = i / perRow;
            int col = i % perRow;
            int rowCount = Math.min(perRow, count - row * perRow);
            int rowWidth = ICON_SIZE + (rowCount - 1) * GRID_SPACING_X;
            int startX = this.rightTextX + (TEXT_W - rowWidth) / 2;
            int iconX = startX + col * GRID_SPACING_X;
            int iconY = this.pageY + GRID_ROW0_Y + row * GRID_SPACING_Y;

            ItemStack stack = new ItemStack(items.get(i));
            boolean hovered = hovering(iconX, iconY, ICON_SIZE, ICON_SIZE, mouseX, mouseY);
            guiGraphics.fill(iconX - 2, iconY - 2, iconX + ICON_SIZE + 2, iconY + ICON_SIZE + 2,
                    hovered ? COL_HOVER_GLOW : COL_SLOT);
            guiGraphics.renderItem(stack, iconX, iconY);

            if (hovered) {
                this.hoveredStack = stack;
            }
        }
    }

    private Item gridItemAt(int chapter, double mouseX, double mouseY) {
        List<Item> items = chapters().get(chapter).items();
        int count = Math.min(items.size(), GRID_COLS * GRID_ROWS);
        if (count <= 0) {
            return null;
        }
        int rows = (count + GRID_COLS - 1) / GRID_COLS;
        int perRow = (count + rows - 1) / rows;

        for (int i = 0; i < count; i++) {
            int row = i / perRow;
            int col = i % perRow;
            int rowCount = Math.min(perRow, count - row * perRow);
            int rowWidth = ICON_SIZE + (rowCount - 1) * GRID_SPACING_X;
            int startX = this.rightTextX + (TEXT_W - rowWidth) / 2;
            int iconX = startX + col * GRID_SPACING_X;
            int iconY = this.pageY + GRID_ROW0_Y + row * GRID_SPACING_Y;
            if (hovering(iconX, iconY, ICON_SIZE, ICON_SIZE, mouseX, mouseY)) {
                return items.get(i);
            }
        }
        return null;
    }

    // ---- Per-item entry pages ----------------------------------------------------------------

    /** Draws one measured {@link EntryPage}: first page, continuation page or chapter end. */
    private void renderEntryPage(GuiGraphics guiGraphics, int textX, EntryPage page, int mouseX,
            int mouseY) {
        if (page.kind() == EP_BLANK) {
            return;
        }
        if (page.kind() == EP_CHAPTER_END) {
            renderChapterEndPage(guiGraphics, textX, page.chapter(), mouseX, mouseY);
            return;
        }

        int pageTop = this.pageY;
        int bottom = pageTop + PAGE_BODY_BOTTOM;
        int centerX = textX + TEXT_W / 2;
        boolean first = page.kind() == EP_ITEM_FIRST;

        // (a) Muted header (chapter breadcrumb or "Name (cont.)") + divider
        String rawHeader = first
                ? Component.translatable(chapters().get(page.chapter()).titleKey()).getString()
                : continuationTitle(page.item()).getString();
        String header = elide(this.font, rawHeader, TEXT_W);
        guiGraphics.drawString(this.font, header, textX, pageTop + ENTRY_HEADER_Y, COL_INK_FAINT,
                false);
        guiGraphics.fill(textX, pageTop + ENTRY_RULE_Y, textX + TEXT_W, pageTop + ENTRY_RULE_Y + 1,
                COL_RULE);

        int textY;
        if (first) {
            // (b) Centred 2x item icon inside a subtle parchment frame
            ItemStack stack = new ItemStack(page.item());
            int frameX = centerX - ENTRY_FRAME_SIZE / 2;
            int frameY = pageTop + ENTRY_FRAME_Y;
            guiGraphics.fill(frameX, frameY, frameX + ENTRY_FRAME_SIZE, frameY + ENTRY_FRAME_SIZE,
                    COL_FRAME_BG);
            guiGraphics.fill(frameX, frameY, frameX + ENTRY_FRAME_SIZE, frameY + 1, COL_FRAME_EDGE);
            guiGraphics.fill(frameX, frameY + ENTRY_FRAME_SIZE - 1, frameX + ENTRY_FRAME_SIZE,
                    frameY + ENTRY_FRAME_SIZE, COL_FRAME_EDGE);
            guiGraphics.fill(frameX, frameY + 1, frameX + 1, frameY + ENTRY_FRAME_SIZE - 1,
                    COL_FRAME_EDGE);
            guiGraphics.fill(frameX + ENTRY_FRAME_SIZE - 1, frameY + 1,
                    frameX + ENTRY_FRAME_SIZE, frameY + ENTRY_FRAME_SIZE - 1, COL_FRAME_EDGE);

            int iconX = frameX + (ENTRY_FRAME_SIZE - ENTRY_ICON_SIZE) / 2;
            int iconY = frameY + (ENTRY_FRAME_SIZE - ENTRY_ICON_SIZE) / 2;
            boolean iconHovered = hovering(iconX, iconY, ENTRY_ICON_SIZE, ENTRY_ICON_SIZE, mouseX,
                    mouseY);
            if (iconHovered) {
                this.hoveredStack = stack;
            }
            guiGraphics.pose().pushPose();
            guiGraphics.pose().translate((float) iconX, (float) iconY, 0.0F);
            guiGraphics.pose().scale((float) ENTRY_ICON_SCALE, (float) ENTRY_ICON_SCALE, 1.0F);
            guiGraphics.renderItem(stack, 0, 0);
            guiGraphics.pose().popPose();

            // Centred item name (measured at build time, at most two lines)
            int nameY = pageTop + ENTRY_FRAME_Y + ENTRY_FRAME_SIZE + ENTRY_NAME_GAP;
            List<String> nameLines = page.titleLines();
            for (int i = 0; i < nameLines.size(); i++) {
                String line = nameLines.get(i);
                guiGraphics.drawString(this.font, line, centerX - this.font.width(line) / 2,
                        nameY + i * LINE_H, COL_HEADING, false);
            }

            // (c) Divider under the name
            int rule2Y = nameY + nameLines.size() * LINE_H + 2;
            guiGraphics.fill(textX, rule2Y, textX + TEXT_W, rule2Y + 1, COL_RULE);
            textY = pageTop + firstPageDescY(nameLines.size());
        } else {
            textY = pageTop + CONT_TEXT_Y;
        }

        // (d) Description lines measured for this page
        List<String> descLines = page.descLines();
        for (int i = 0; i < descLines.size(); i++) {
            guiGraphics.drawString(this.font, descLines.get(i), textX, textY + i * LINE_H, COL_INK,
                    false);
        }

        // (e) Tinted cultivation callout box, bottom-anchored
        if (!page.cultLines().isEmpty()) {
            drawCultBox(guiGraphics, textX, bottom, page.cultLines(), page.cultHeading());
        }
    }

    private void drawCultBox(GuiGraphics guiGraphics, int textX, int bottom,
            List<String> cultLines, boolean heading) {
        int headH = heading ? CULT_HEAD_H : 4;
        int boxH = headH + cultLines.size() * CULT_LINE_H + CULT_BOX_TAIL;
        int boxTop = bottom - boxH;

        guiGraphics.fill(textX, boxTop, textX + TEXT_W, bottom, COL_CULT_BG);
        guiGraphics.fill(textX, boxTop, textX + TEXT_W, boxTop + 1, COL_CULT_BORDER);
        guiGraphics.fill(textX, bottom - 1, textX + TEXT_W, bottom, COL_CULT_BORDER);
        guiGraphics.fill(textX, boxTop, textX + 1, bottom, COL_CULT_BORDER);
        guiGraphics.fill(textX + TEXT_W - 1, boxTop, textX + TEXT_W, bottom, COL_CULT_BORDER);
        guiGraphics.fill(textX + 1, boxTop + 1, textX + 4, bottom - 1, COL_CULT_STRIPE);

        if (heading) {
            String headingText = elide(this.font, Component
                    .translatable("guide.cavernsdelight.cultivation_heading").getString(),
                    TEXT_W - 10);
            guiGraphics.drawString(this.font, headingText, textX + 7, boxTop + 3,
                    COL_CULT_TITLE, false);
        }
        for (int i = 0; i < cultLines.size(); i++) {
            int lineY = boxTop + headH + i * CULT_LINE_H;
            if (lineY + CULT_LINE_H > bottom - 1) {
                break; // defensive only: the paginator never ships a box that does not fit
            }
            guiGraphics.drawString(this.font, cultLines.get(i), textX + 7, lineY, COL_INK, false);
        }
    }

    private int chapterEndTitleY() {
        return this.pageY + PAGE_H / 2 + END_TITLE_DY;
    }

    private int chapterEndFeaturedX(int textX) {
        return textX + TEXT_W / 2 - ICON_SIZE / 2;
    }

    private int chapterEndFeaturedY() {
        return chapterEndTitleY() + 48;
    }

    private void renderChapterEndPage(GuiGraphics guiGraphics, int textX, int chapter, int mouseX,
            int mouseY) {
        if (chapter < 0 || chapter >= chapters().size()) {
            return;
        }
        Chapter ch = chapters().get(chapter);
        int centerX = textX + TEXT_W / 2;
        int y = chapterEndTitleY();

        String title = elide(this.font, Component.translatable(ch.titleKey()).getString(), TEXT_W);
        guiGraphics.drawString(this.font, title, centerX - this.font.width(title) / 2, y,
                COL_HEADING, false);
        guiGraphics.fill(textX, y + 13, textX + TEXT_W, y + 14, COL_RULE);
        guiGraphics.drawCenteredString(this.font,
                Component.translatable("guide.cavernsdelight.chapter_end"), centerX, y + 19,
                COL_INK_FAINT);

        // Featured item of the chapter: clicking it jumps straight to its entry page.
        guiGraphics.drawCenteredString(this.font,
                Component.translatable("guide.cavernsdelight.featured"), centerX, y + 34,
                COL_ACCENT);
        ItemStack featured = new ItemStack(ch.iconItem());
        int iconX = chapterEndFeaturedX(textX);
        int iconY = chapterEndFeaturedY();
        boolean hovered = hovering(iconX - 3, iconY - 3, ICON_SIZE + 6, ICON_SIZE + 6, mouseX,
                mouseY);
        guiGraphics.fill(iconX - 3, iconY - 3, iconX + ICON_SIZE + 3, iconY + ICON_SIZE + 3,
                hovered ? COL_HOVER_GLOW : COL_SLOT);
        guiGraphics.renderItem(featured, iconX, iconY);
        if (hovered) {
            this.hoveredStack = featured;
        }
    }

    // ---- Bottom navigation bar ---------------------------------------------------------------

    private int barY() {
        return this.topPos + BOOK_H + 5;
    }

    private int prevX() {
        return this.leftPos + BAR_SIDE_PAD;
    }

    private int chapterBtnX() {
        return prevX() + BAR_BTN_W + BAR_GAP;
    }

    private int contentsX() {
        return chapterBtnX() + BAR_CHAPTER_W + BAR_GAP;
    }

    private int nextX() {
        return contentsX() + BAR_TOC_W + BAR_GAP;
    }

    private void renderBar(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        int y = barY();
        Spread spread = spread();

        drawBarButton(guiGraphics, prevX(), y, BAR_BTN_W, "guide.cavernsdelight.prev",
                this.spreadIndex > 0, mouseX, mouseY);
        drawBarButton(guiGraphics, chapterBtnX(), y, BAR_CHAPTER_W,
                "guide.cavernsdelight.back_to_chapter", spread.isEntry(), mouseX, mouseY);
        drawBarButton(guiGraphics, contentsX(), y, BAR_TOC_W, "guide.cavernsdelight.toc_btn",
                this.spreadIndex != 0, mouseX, mouseY);
        drawBarButton(guiGraphics, nextX(), y, BAR_BTN_W, "guide.cavernsdelight.next",
                this.spreadIndex < spreadList.size() - 1, mouseX, mouseY);

        String indicator = (this.spreadIndex + 1) + " / " + spreadList.size();
        int indicatorX = this.leftPos + BOOK_W - BAR_SIDE_PAD - this.font.width(indicator);
        guiGraphics.drawString(this.font, indicator, indicatorX, y + (BAR_H - 8) / 2, COL_BAR_TEXT,
                false);
    }

    private void drawBarButton(GuiGraphics guiGraphics, int x, int y, int w, String labelKey,
            boolean enabled, int mouseX, int mouseY) {
        boolean hovered = enabled && hovering(x, y, w, BAR_H, mouseX, mouseY);

        guiGraphics.fill(x, y, x + w, y + BAR_H, hovered ? COL_BTN_BG_HOVER : COL_BTN_BG);
        int border = enabled ? COL_BTN_BORDER : 0xFFD8CBB0;
        guiGraphics.fill(x, y, x + w, y + 1, border);
        guiGraphics.fill(x, y + BAR_H - 1, x + w, y + BAR_H, border);
        guiGraphics.fill(x, y, x + 1, y + BAR_H, border);
        guiGraphics.fill(x + w - 1, y, x + w, y + BAR_H, border);

        String label = elide(this.font, Component.translatable(labelKey).getString(), w - 8);
        int color = enabled ? (hovered ? COL_ACCENT : COL_INK) : COL_INK_FAINT;
        guiGraphics.drawString(this.font, label, x + (w - this.font.width(label)) / 2,
                y + (BAR_H - 8) / 2, color, false);
    }

    // ------------------------------------------------------------------------------------------
    // Input
    // ------------------------------------------------------------------------------------------
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0 || this.spreadList.isEmpty()) {
            return super.mouseClicked(mouseX, mouseY, button);
        }
        Spread spread = spread();

        // Table of contents jump buttons
        if (spread.isToc()) {
            for (int c = 0; c < chapters().size(); c++) {
                int y = this.pageY + TOC_BTN_TOP + c * TOC_BTN_STEP;
                if (hovering(this.rightTextX, y, TEXT_W, TOC_BTN_H, mouseX, mouseY)) {
                    goToChapterOverview(c);
                    return true;
                }
            }
        }

        // Fixed utility bookmarks
        for (int i = 0; i < BM_COUNT; i++) {
            int y = this.topPos + BM_TOP + i * BM_STEP;
            if (hovering(this.leftPos - BM_W + 2 - BM_REACH, y, BM_W + BM_REACH, BM_H, mouseX,
                    mouseY)) {
                goToSpread(bookmarkTarget(i));
                return true;
            }
        }

        // Bottom bar
        int barY = barY();
        if (this.spreadIndex > 0 && hovering(prevX(), barY, BAR_BTN_W, BAR_H, mouseX, mouseY)) {
            goToSpread(this.spreadIndex - 1);
            return true;
        }
        if (spread.isEntry() && hovering(chapterBtnX(), barY, BAR_CHAPTER_W, BAR_H, mouseX,
                mouseY)) {
            goToChapterOverview(spread.chapter());
            return true;
        }
        if (this.spreadIndex != 0 && hovering(contentsX(), barY, BAR_TOC_W, BAR_H, mouseX,
                mouseY)) {
            goToSpread(0);
            return true;
        }
        if (this.spreadIndex < spreadList.size() - 1 && hovering(nextX(), barY, BAR_BTN_W, BAR_H,
                mouseX, mouseY)) {
            goToSpread(this.spreadIndex + 1);
            return true;
        }

        // Overview item grid -> jump straight to that item's first page
        if (spread.isOverview()) {
            Item clicked = gridItemAt(spread.chapter(), mouseX, mouseY);
            if (clicked != null) {
                goToItem(clicked);
                return true;
            }
        }

        // Featured dish on a chapter-end page -> jump to its entry page
        if (spread.isEntry() && spread.right() != null
                && spread.right().kind() == EP_CHAPTER_END && spread.chapter() >= 0
                && spread.chapter() < chapters().size()) {
            int iconX = chapterEndFeaturedX(this.rightTextX);
            int iconY = chapterEndFeaturedY();
            if (hovering(iconX - 3, iconY - 3, ICON_SIZE + 6, ICON_SIZE + 6, mouseX, mouseY)) {
                goToItem(chapters().get(spread.chapter()).iconItem());
                return true;
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    // ------------------------------------------------------------------------------------------
    // The three fixed bookmarks
    // ------------------------------------------------------------------------------------------
    private boolean bookmarkActive(int index) {
        Spread spread = spread();
        return switch (index) {
            case 0 -> spread.isToc();
            case 1 -> !spread.isToc() && spread.chapter() == CH_FLORA;
            case 2 -> !spread.isToc() && spread.chapter() == CH_KITCHEN;
            default -> false;
        };
    }

    private int bookmarkTarget(int index) {
        return switch (index) {
            case 0 -> 0;
            case 1 -> overviewIndexOrZero(CH_FLORA);
            case 2 -> overviewIndexOrZero(CH_KITCHEN);
            default -> 0;
        };
    }

    private int overviewIndexOrZero(int chapter) {
        return (chapter >= 0 && chapter < this.overviewIndex.length) ? this.overviewIndex[chapter]
                : 0;
    }

    private Item bookmarkIcon(int index) {
        return switch (index) {
            case 0 -> CDItems.CAVERN_COOKBOOK.get();
            case 1 -> CDItems.AMBER_CAP_MUSHROOM.get();
            case 2 -> CDItems.MINERS_LANTERN.get();
            default -> CDItems.CAVERN_COOKBOOK.get();
        };
    }

    private String bookmarkLabelKey(int index) {
        return switch (index) {
            case 0 -> "guide.cavernsdelight.bookmark.toc";
            case 1 -> "guide.cavernsdelight.bookmark.flora";
            case 2 -> "guide.cavernsdelight.bookmark.kitchen";
            default -> "guide.cavernsdelight.bookmark.toc";
        };
    }

    private int bookmarkColor(int index) {
        return switch (index) {
            case 0 -> COL_BOOKMARK_TOC;
            case 1 -> CHAPTER_COLORS[CH_FLORA];
            case 2 -> CHAPTER_COLORS[CH_KITCHEN];
            default -> COL_BOOKMARK_TOC;
        };
    }

    // ------------------------------------------------------------------------------------------
    // Text helpers
    // ------------------------------------------------------------------------------------------

    /** Maximum number of text lines whose last line still ends at or above {@code maxY}. */
    private static int linesThatFit(int startY, int maxY) {
        return Math.max(1, (maxY - startY) / LINE_H);
    }

    /**
     * CJK-aware line wrapper used for every piece of text in the book.
     * <ul>
     *   <li>explicit {@code \n} always starts a new line,</li>
     *   <li>closing punctuation never starts a line (it may hang up to
     *       {@link #KINSOKU_SLACK} pixels, or drags the previous character down with it),</li>
     *   <li>opening punctuation never ends a line,</li>
     *   <li>contiguous ASCII word / number / operator runs ({@code Y-32～48}, {@code ≤12},
     *       {@code <=12}, {@code 100%}) are never split apart.</li>
     * </ul>
     */
    private static List<String> wrapLines(Font font, String text, int maxWidth) {
        List<String> out = new ArrayList<>();
        if (text == null || text.isEmpty()) {
            out.add("");
            return out;
        }
        int limit = Math.max(12, maxWidth);
        for (String paragraph : text.split("\n", -1)) {
            out.addAll(wrapParagraph(font, paragraph, limit));
        }
        return out;
    }

    private static List<String> wrapParagraph(Font font, String paragraph, int limit) {
        List<String> lines = new ArrayList<>();
        if (paragraph.isEmpty()) {
            lines.add("");
            return lines;
        }

        List<String> tokens = tokenize(font, paragraph, limit);
        StringBuilder cur = new StringBuilder();

        for (String token : tokens) {
            if (token.equals(" ")) {
                if (cur.length() == 0) {
                    continue; // never start a line with a space
                }
                if (font.width(cur.toString() + " ") <= limit) {
                    cur.append(' ');
                }
                continue;
            }

            if (cur.length() == 0 || font.width(cur + token) <= limit) {
                cur.append(token);
                continue;
            }

            // The token does not fit: trim trailing blanks before deciding where to break.
            stripTrailingSpaces(cur);

            if (isNoLineStart(token.charAt(0))) {
                // Kinsoku: never start a line with closing punctuation.
                int overflow = font.width(cur + token) - limit;
                if (overflow <= KINSOKU_SLACK || cur.codePointCount(0, cur.length()) <= 1) {
                    cur.append(token);
                    continue;
                }
                int cp = cur.codePointBefore(cur.length());
                int split = cur.length() - Character.charCount(cp);
                String head = cur.substring(0, split);
                String pulled = cur.substring(split);
                lines.add(head.stripTrailing());
                cur = new StringBuilder(pulled).append(token);
                continue;
            }

            // Kinsoku: never leave opening punctuation dangling at the end of a line.
            StringBuilder carry = new StringBuilder();
            while (cur.length() > 1 && isNoLineEnd(cur.charAt(cur.length() - 1))) {
                char c = cur.charAt(cur.length() - 1);
                cur.deleteCharAt(cur.length() - 1);
                carry.insert(0, c);
            }
            String carryText = carry.toString();
            if (!carryText.isEmpty() && font.width(carryText + token) > limit) {
                cur.append(carryText); // carrying it would overflow: keep the line as it was
                carryText = "";
            }
            lines.add(cur.toString().stripTrailing());
            cur = new StringBuilder(carryText).append(token);
        }

        if (cur.length() > 0) {
            lines.add(cur.toString().stripTrailing());
        }
        if (lines.isEmpty()) {
            lines.add("");
        }
        return lines;
    }

    /**
     * Splits one paragraph into indivisible tokens: single CJK characters, single punctuation
     * marks, single spaces, and contiguous ASCII word / number / operator runs. Runs that are
     * wider than the whole line are pre-split per code point so they can never overflow.
     */
    private static List<String> tokenize(Font font, String s, int limit) {
        List<String> out = new ArrayList<>();
        int n = s.length();
        int i = 0;
        while (i < n) {
            char c = s.charAt(i);
            if (c == ' ' || c == '\t') {
                out.add(" ");
                i++;
                continue;
            }
            if (isNoLineStart(c) || isNoLineEnd(c)) {
                out.add(String.valueOf(c));
                i++;
                continue;
            }
            if (isWordChar(c)) {
                int j = i + 1;
                while (j < n) {
                    char d = s.charAt(j);
                    if (d == ' ' || d == '\t' || isNoLineStart(d) || isNoLineEnd(d)
                            || !isWordChar(d)) {
                        break;
                    }
                    j++;
                }
                String token = s.substring(i, j);
                i = j;
                if (font.width(token) > limit) {
                    int k = 0;
                    while (k < token.length()) {
                        int cp = token.codePointAt(k);
                        int step = Character.charCount(cp);
                        out.add(token.substring(k, k + step));
                        k += step;
                    }
                } else {
                    out.add(token);
                }
                continue;
            }
            int cp = s.codePointAt(i);
            int step = Character.charCount(cp);
            out.add(s.substring(i, i + step));
            i += step;
        }
        return out;
    }

    /** Characters that may never open a wrapped line. */
    private static boolean isNoLineStart(char c) {
        return NO_LINE_START.indexOf(c) >= 0;
    }

    /** Characters that may never close a wrapped line. */
    private static boolean isNoLineEnd(char c) {
        return NO_LINE_END.indexOf(c) >= 0;
    }

    /** Characters belonging to an indivisible ASCII word / number / operator token. */
    private static boolean isWordChar(char c) {
        if (c < 128) {
            return Character.isLetterOrDigit(c) || WORD_SYMBOLS.indexOf(c) >= 0;
        }
        return c == '≤' || c == '≥' || c == '～' || c == '×' || c == '±' || c == '°';
    }

    private static void stripTrailingSpaces(StringBuilder sb) {
        while (sb.length() > 0 && sb.charAt(sb.length() - 1) == ' ') {
            sb.setLength(sb.length() - 1);
        }
    }

    private void drawWrapped(GuiGraphics guiGraphics, int x, int y, int maxLines, Component text,
            int color) {
        List<String> lines = wrapLines(this.font, text.getString(), TEXT_W);
        int shown = Math.min(lines.size(), maxLines);
        for (int i = 0; i < shown; i++) {
            guiGraphics.drawString(this.font, lines.get(i), x, y + i * LINE_H, color, false);
        }
    }

    private void drawHeading(GuiGraphics guiGraphics, int x, int y, String key, int width) {
        List<String> lines =
                wrapLines(this.font, Component.translatable(key).getString(), Math.max(24, width));
        int shown = Math.min(lines.size(), 2);
        for (int i = 0; i < shown; i++) {
            guiGraphics.drawString(this.font, lines.get(i), x, y + i * LINE_H, COL_HEADING, false);
        }
    }

    private static String elide(Font font, String text, int maxWidth) {
        if (text == null || text.isEmpty()) {
            return "";
        }
        if (font.width(text) <= maxWidth) {
            return text;
        }
        String ellipsis = "...";
        int available = maxWidth - font.width(ellipsis);
        if (available <= 0) {
            return font.plainSubstrByWidth(text, maxWidth);
        }
        return font.plainSubstrByWidth(text, available) + ellipsis;
    }

    private static boolean hasTranslation(String key) {
        if (key == null || key.isEmpty()) {
            return false;
        }
        String translated = Component.translatable(key).getString();
        return !translated.isEmpty() && !translated.equals(key);
    }

    private static String itemPath(Item item) {
        ResourceLocation id = BuiltInRegistries.ITEM.getKey(item);
        return (id != null) ? id.getPath() : "";
    }

    private static boolean isPlantableCrop(Item item) {
        return PLANTABLE_CROPS.contains(itemPath(item));
    }

    // ------------------------------------------------------------------------------------------
    // Misc helpers
    // ------------------------------------------------------------------------------------------
    private static boolean hovering(int x, int y, int w, int h, double mouseX, double mouseY) {
        // (kept static so both rendering and input can share the exact same hit boxes)
        return mouseX >= x && mouseX < x + w && mouseY >= y && mouseY < y + h;
    }

    private static int brighten(int argb, float factor) {
        int a = (argb >>> 24) & 0xFF;
        int r = Math.min(255, (int) (((argb >> 16) & 0xFF) * factor));
        int g = Math.min(255, (int) (((argb >> 8) & 0xFF) * factor));
        int b = Math.min(255, (int) ((argb & 0xFF) * factor));
        return (a << 24) | (r << 16) | (g << 8) | b;
    }
}
