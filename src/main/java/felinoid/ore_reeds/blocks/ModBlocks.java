package felinoid.ore_reeds.blocks;

import felinoid.ore_reeds.OreReeds;
import felinoid.ore_reeds.config.ReedConfig;
import felinoid.ore_reeds.config.ReedsConfig;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

/**
 * 方块、方块物品与创造模式标签的注册中心。
 * 由 1.16 的 RegistryEvent 手动注册迁移为 1.21.1 的 DeferredRegister。
 */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(OreReeds.MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(OreReeds.MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, OreReeds.MODID);

    // ---- 结晶方块 ----
    public static final DeferredBlock<Block> ORE_ESSENCE = registerBlock("ore_essence",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 3.0F)));

    public static final DeferredBlock<Block> GEM_ESSENCE = registerBlock("gem_essence",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).strength(3.0F, 3.0F)));

    // ---- 矿石芦苇 ----
    public static final DeferredBlock<BlockOreReed> BLAZE_REED = registerReed("blaze_reed", ReedsConfig.blaze);
    public static final DeferredBlock<BlockOreReed> CLAY_REED = registerReed("clay_reed", ReedsConfig.clay);
    public static final DeferredBlock<BlockOreReed> COAL_REED = registerReed("coal_reed", ReedsConfig.coal);
    public static final DeferredBlock<BlockOreReed> COPPER_REED = registerReed("copper_reed", ReedsConfig.copper);
    public static final DeferredBlock<BlockOreReed> DIAMOND_REED = registerReed("diamond_reed", ReedsConfig.diamond);
    public static final DeferredBlock<BlockOreReed> EMERALD_REED = registerReed("emerald_reed", ReedsConfig.emerald);
    public static final DeferredBlock<BlockOreReed> ENDER_PEARL_REED = registerReed("ender_pearl_reed", ReedsConfig.ender_pearl);
    public static final DeferredBlock<BlockOreReed> GLOWSTONE_REED = registerReed("glowstone_reed", ReedsConfig.glowstone);
    public static final DeferredBlock<BlockOreReed> GOLD_REED = registerReed("gold_reed", ReedsConfig.gold);
    public static final DeferredBlock<BlockOreReed> IRON_REED = registerReed("iron_reed", ReedsConfig.iron);
    public static final DeferredBlock<BlockOreReed> LAPIS_REED = registerReed("lapis_reed", ReedsConfig.lapis);
    public static final DeferredBlock<BlockOreReed> NETHER_QUARTZ_REED = registerReed("nether_quartz_reed", ReedsConfig.nether_quartz);
    public static final DeferredBlock<BlockOreReed> OBSIDIAN_REED = registerReed("obsidian_reed", ReedsConfig.obsidian);
    public static final DeferredBlock<BlockOreReed> REDSTONE_REED = registerReed("redstone_reed", ReedsConfig.redstone);
    public static final DeferredBlock<BlockOreReed> ZINC_REED = registerReed("zinc_reed", ReedsConfig.zinc);

    // ---- Kc 联动芦苇（外部模组）----
    public static final DeferredBlock<BlockOreReed> AMETHYST_REED = registerReed("amethyst_reed", ReedsConfig.amethyst);
    public static final DeferredBlock<BlockOreReed> ANCIENT_DEBRIS_REED = registerReed("ancient_debris_reed", ReedsConfig.ancient_debris);
    public static final DeferredBlock<BlockOreReed> ANGLESITE_REED = registerReed("anglesite_reed", ReedsConfig.anglesite);
    public static final DeferredBlock<BlockOreReed> BENITOITE_REED = registerReed("benitoite_reed", ReedsConfig.benitoite);
    public static final DeferredBlock<BlockOreReed> CERTUS_QUARTZ_REED = registerReed("certus_quartz_reed", ReedsConfig.certus_quartz);
    public static final DeferredBlock<BlockOreReed> DEEPSLATE_COAL_REED = registerReed("deepslate_coal_reed", ReedsConfig.deepslate_coal);
    public static final DeferredBlock<BlockOreReed> DEEPSLATE_COPPER_REED = registerReed("deepslate_copper_reed", ReedsConfig.deepslate_copper);
    public static final DeferredBlock<BlockOreReed> DEEPSLATE_DIAMOND_REED = registerReed("deepslate_diamond_reed", ReedsConfig.deepslate_diamond);
    public static final DeferredBlock<BlockOreReed> DEEPSLATE_EMERALD_REED = registerReed("deepslate_emerald_reed", ReedsConfig.deepslate_emerald);
    public static final DeferredBlock<BlockOreReed> DEEPSLATE_GOLD_REED = registerReed("deepslate_gold_reed", ReedsConfig.deepslate_gold);
    public static final DeferredBlock<BlockOreReed> DEEPSLATE_INFERIUM_REED = registerReed("deepslate_inferium_reed", ReedsConfig.deepslate_inferium);
    public static final DeferredBlock<BlockOreReed> DEEPSLATE_IRON_REED = registerReed("deepslate_iron_reed", ReedsConfig.deepslate_iron);
    public static final DeferredBlock<BlockOreReed> DEEPSLATE_LAPIS_REED = registerReed("deepslate_lapis_reed", ReedsConfig.deepslate_lapis);
    public static final DeferredBlock<BlockOreReed> DEEPSLATE_PROSPERITY_REED = registerReed("deepslate_prosperity_reed", ReedsConfig.deepslate_prosperity);
    public static final DeferredBlock<BlockOreReed> DEEPSLATE_REDSTONE_REED = registerReed("deepslate_redstone_reed", ReedsConfig.deepslate_redstone);
    public static final DeferredBlock<BlockOreReed> DEEPSLATE_URANINITE_REED = registerReed("deepslate_uraninite_reed", ReedsConfig.deepslate_uraninite);
    public static final DeferredBlock<BlockOreReed> DEEPSLATE_ZINC_REED = registerReed("deepslate_zinc_reed", ReedsConfig.deepslate_zinc);
    public static final DeferredBlock<BlockOreReed> DIMENSIONALSHARD_REED = registerReed("dimensionalshard_reed", ReedsConfig.dimensionalshard);
    public static final DeferredBlock<BlockOreReed> END_DIMENSIONALSHARD_REED = registerReed("end_dimensionalshard_reed", ReedsConfig.end_dimensionalshard);
    public static final DeferredBlock<BlockOreReed> END_INFERIUM_REED = registerReed("end_inferium_reed", ReedsConfig.end_inferium);
    public static final DeferredBlock<BlockOreReed> END_PROSPERITY_REED = registerReed("end_prosperity_reed", ReedsConfig.end_prosperity);
    public static final DeferredBlock<BlockOreReed> ENDER_REED = registerReed("ender_reed", ReedsConfig.ender);
    public static final DeferredBlock<BlockOreReed> INFERIUM_REED = registerReed("inferium_reed", ReedsConfig.inferium);
    public static final DeferredBlock<BlockOreReed> NETHER_DIMENSIONALSHARD_REED = registerReed("nether_dimensionalshard_reed", ReedsConfig.nether_dimensionalshard);
    public static final DeferredBlock<BlockOreReed> NETHER_GOLD_REED = registerReed("nether_gold_reed", ReedsConfig.nether_gold);
    public static final DeferredBlock<BlockOreReed> NETHER_INFERIUM_REED = registerReed("nether_inferium_reed", ReedsConfig.nether_inferium);
    public static final DeferredBlock<BlockOreReed> NETHER_PROSPERITY_REED = registerReed("nether_prosperity_reed", ReedsConfig.nether_prosperity);
    public static final DeferredBlock<BlockOreReed> PROSPERITY_REED = registerReed("prosperity_reed", ReedsConfig.prosperity);
    public static final DeferredBlock<BlockOreReed> SOULIUM_REED = registerReed("soulium_reed", ReedsConfig.soulium);
    public static final DeferredBlock<BlockOreReed> URANINITE_REED = registerReed("uraninite_reed", ReedsConfig.uraninite);
    public static final DeferredBlock<BlockOreReed> YELLORITE_REED = registerReed("yellorite_reed", ReedsConfig.yellorite);

    // ---- 创造模式标签（替代 1.16 的自定义 ItemGroup）----
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ORE_REEDS_TAB =
            CREATIVE_TABS.register("tab_ore_reeds", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.tabOreReeds"))
                    .icon(() -> new ItemStack(ORE_ESSENCE.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ORE_ESSENCE.get());
                        output.accept(GEM_ESSENCE.get());
                        output.accept(BLAZE_REED.get());
                        output.accept(CLAY_REED.get());
                        output.accept(COAL_REED.get());
                        output.accept(COPPER_REED.get());
                        output.accept(DIAMOND_REED.get());
                        output.accept(EMERALD_REED.get());
                        output.accept(ENDER_PEARL_REED.get());
                        output.accept(GLOWSTONE_REED.get());
                        output.accept(GOLD_REED.get());
                        output.accept(IRON_REED.get());
                        output.accept(LAPIS_REED.get());
                        output.accept(NETHER_QUARTZ_REED.get());
                        output.accept(OBSIDIAN_REED.get());
                        output.accept(REDSTONE_REED.get());
                        output.accept(ZINC_REED.get());
                        output.accept(AMETHYST_REED.get());
                        output.accept(ANCIENT_DEBRIS_REED.get());
                        output.accept(ANGLESITE_REED.get());
                        output.accept(BENITOITE_REED.get());
                        output.accept(CERTUS_QUARTZ_REED.get());
                        output.accept(DEEPSLATE_COAL_REED.get());
                        output.accept(DEEPSLATE_COPPER_REED.get());
                        output.accept(DEEPSLATE_DIAMOND_REED.get());
                        output.accept(DEEPSLATE_EMERALD_REED.get());
                        output.accept(DEEPSLATE_GOLD_REED.get());
                        output.accept(DEEPSLATE_INFERIUM_REED.get());
                        output.accept(DEEPSLATE_IRON_REED.get());
                        output.accept(DEEPSLATE_LAPIS_REED.get());
                        output.accept(DEEPSLATE_PROSPERITY_REED.get());
                        output.accept(DEEPSLATE_REDSTONE_REED.get());
                        output.accept(DEEPSLATE_URANINITE_REED.get());
                        output.accept(DEEPSLATE_ZINC_REED.get());
                        output.accept(DIMENSIONALSHARD_REED.get());
                        output.accept(END_DIMENSIONALSHARD_REED.get());
                        output.accept(END_INFERIUM_REED.get());
                        output.accept(END_PROSPERITY_REED.get());
                        output.accept(ENDER_REED.get());
                        output.accept(INFERIUM_REED.get());
                        output.accept(NETHER_DIMENSIONALSHARD_REED.get());
                        output.accept(NETHER_GOLD_REED.get());
                        output.accept(NETHER_INFERIUM_REED.get());
                        output.accept(NETHER_PROSPERITY_REED.get());
                        output.accept(PROSPERITY_REED.get());
                        output.accept(SOULIUM_REED.get());
                        output.accept(URANINITE_REED.get());
                        output.accept(YELLORITE_REED.get());
                    })
                    .build());

    private ModBlocks() {}

    /** 注册方块并同时注册对应的 BlockItem。 */
    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> registered = BLOCKS.register(name, block);
        ITEMS.register(name, () -> new BlockItem(registered.get(), new Item.Properties()));
        return registered;
    }

    private static DeferredBlock<BlockOreReed> registerReed(String name, ReedConfig config) {
        return registerBlock(name, () -> new BlockOreReed(config));
    }

    public static void register(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        CREATIVE_TABS.register(modEventBus);
    }
}
