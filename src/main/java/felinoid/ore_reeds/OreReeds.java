package felinoid.ore_reeds;

import felinoid.ore_reeds.blocks.ModBlocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

/**
 * Ore Reeds 模组入口。
 * 由 1.16.3 Forge 版本迁移到 1.21.1 NeoForge：
 * - 构造函数接收 IEventBus，注册各 DeferredRegister；
 * - 旧的 MinecraftForge.EVENT_BUS.register(ModBlocks.class) 已不再需要。
 */
@Mod(OreReeds.MODID)
public class OreReeds {
    public static final String MODID = "ore_reeds";

    public OreReeds(IEventBus modEventBus) {
        ModBlocks.register(modEventBus);
    }
}
