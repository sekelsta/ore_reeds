package felinoid.ore_reeds.config;

/**
 * 各类矿石芦苇的默认生长配置。
 * 旧版本这些字段由 Forge {@code @Config} 注解驱动并写入配置文件；
 * 该机制在 1.21.1 已不存在，故改为静态常量配置。
 */
public final class ReedsConfig {
    private ReedsConfig() {}

    public static final ReedConfig blaze = new ReedConfig(new String[] {"ore_reeds:gem_essence"}, 2);

    public static final ReedConfig clay = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);

    public static final ReedConfig coal = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);

    public static final ReedConfig copper = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);

    public static final ReedConfig diamond = new ReedConfig(new String[] {"ore_reeds:gem_essence"}, 2);

    public static final ReedConfig emerald = new ReedConfig(new String[] {"ore_reeds:gem_essence"}, 2);

    public static final ReedConfig ender_pearl = new ReedConfig(new String[] {"ore_reeds:gem_essence"}, 2);

    public static final ReedConfig glowstone = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);

    public static final ReedConfig gold = new ReedConfig(new String[] {"ore_reeds:gem_essence"}, 2);

    public static final ReedConfig iron = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);

    public static final ReedConfig lapis = new ReedConfig(new String[] {"ore_reeds:gem_essence"}, 2);

    public static final ReedConfig nether_quartz = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);

    public static final ReedConfig obsidian = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);

    public static final ReedConfig redstone = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);

    public static final ReedConfig zinc = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);

    // ---- Kc 联动芦苇配置 ----
    public static final ReedConfig amethyst = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig ancient_debris = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig anglesite = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig benitoite = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig certus_quartz = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig deepslate_coal = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig deepslate_copper = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig deepslate_diamond = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig deepslate_emerald = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig deepslate_gold = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig deepslate_inferium = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig deepslate_iron = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig deepslate_lapis = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig deepslate_prosperity = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig deepslate_redstone = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig deepslate_uraninite = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig deepslate_zinc = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig dimensionalshard = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig end_dimensionalshard = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig end_inferium = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig end_prosperity = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig ender = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig inferium = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig nether_dimensionalshard = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig nether_gold = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig nether_inferium = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig nether_prosperity = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig prosperity = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig soulium = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig uraninite = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
    public static final ReedConfig yellorite = new ReedConfig(new String[] {"ore_reeds:gem_essence", "ore_reeds:ore_essence"}, 2);
}
