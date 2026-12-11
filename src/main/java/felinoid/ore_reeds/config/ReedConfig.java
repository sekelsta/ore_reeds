package felinoid.ore_reeds.config;

/**
 * 每种矿石芦苇的生长参数。
 * 这些值目前以代码内常量的形式提供；在 1.16 时代曾使用 Forge 的
 * {@code @Config} 注解自动生成配置文件，该 API 在新版已移除，
 * 因此保留为纯数据对象。若需可配置项，可改用 NeoForge 的
 * ModConfigSpec / ConfigFileTypeHandler 单独实现。
 */
public class ReedConfig {
    /** 允许该芦苇生长的方块 ID 列表，例如 "ore_reeds:gem_essence"。 */
    public final String[] growBlocks;

    /** 减缓生长：大约每 slowdown 次随机刻才尝试生长一次。 */
    public final int slowdown;

    public ReedConfig(String[] growBlocks, int slowdown) {
        this.growBlocks = growBlocks;
        this.slowdown = Math.max(1, slowdown);
    }
}
