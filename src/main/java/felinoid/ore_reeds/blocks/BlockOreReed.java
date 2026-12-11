package felinoid.ore_reeds.blocks;

import felinoid.ore_reeds.config.ReedConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.level.block.CropGrowEvent;

import java.util.Arrays;

/**
 * 矿石芦苇：一种类似甘蔗、可向上生长的作物方块。
 * 由 1.16.3 Forge 版本迁移到 1.21.1 NeoForge（官方映射）。
 */
public class BlockOreReed extends Block {
    public static final IntegerProperty AGE = BlockStateProperties.AGE_15;
    protected static final VoxelShape SHAPE = Block.box(2.0D, 0.0D, 2.0D, 14.0D, 16.0D, 14.0D);

    public final ReedConfig stats;

    protected BlockOreReed(ReedConfig config) {
        super(createProperties());
        this.stats = config;
        this.registerDefaultState(this.stateDefinition.any().setValue(AGE, Integer.valueOf(0)));
    }

    /** 集中构造方块属性：植物类、可穿透、随机刻、无碰撞、植物音效。 */
    private static net.minecraft.world.level.block.state.BlockBehaviour.Properties createProperties() {
        return net.minecraft.world.level.block.state.BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT)
                .noCollission()
                .randomTicks()
                .instabreak()
                .sound(SoundType.GRASS);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    /**
     * 随机刻触发的生长逻辑（1.16 的 tick(Random) 在 1.21 中对应 randomTick(RandomSource)）。
     * 同时通过 CropGrowEvent.Pre/Post 事件与 1.21 的事件系统保持兼容。
     */
    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (level.getBlockState(pos.below()).is(this) || this.checkForDrop(level, pos, state)) {
            if (level.getBlockState(pos.above()).isAir()) {
                int height = 1;
                while (level.getBlockState(pos.below(height)).is(this)) {
                    ++height;
                }

                if (height < 3) {
                    int age = state.getValue(AGE);

                    // 通过事件系统询问是否允许生长（替代旧的 ForgeHooks.onCropsGrowPre）
                    CropGrowEvent.Pre preEvent = new CropGrowEvent.Pre(level, pos, state);
                    NeoForge.EVENT_BUS.post(preEvent);
                    CropGrowEvent.Pre.Result result = preEvent.getResult();
                    if (result == CropGrowEvent.Pre.Result.DO_NOT_GROW) {
                        return;
                    }
                    boolean forced = result == CropGrowEvent.Pre.Result.GROW;

                    // 降低生长速度：大约每 slowdown 次尝试才生长一级；事件强制生长时忽略该限制
                    if (forced || random.nextInt(stats.slowdown) == 0) {
                        if (age == 15) {
                            level.setBlock(pos.above(), this.defaultBlockState(), 2);
                            level.setBlock(pos, state.setValue(AGE, Integer.valueOf(0)), 2);
                        } else {
                            level.setBlock(pos, state.setValue(AGE, Integer.valueOf(age + 1)), 2);
                        }
                        NeoForge.EVENT_BUS.post(new CropGrowEvent.Post(level, pos, state, level.getBlockState(pos)));
                    }
                }
            }
        }
    }

    /**
     * 邻近方块变化后检查自身是否仍能存活（原 updatePostPlacement）。
     */
    @Override
    protected BlockState updateShape(BlockState stateIn, Direction facing, BlockState facingState,
                                     LevelAccessor level, BlockPos currentPos, BlockPos facingPos) {
        if (!stateIn.canSurvive(level, currentPos)) {
            level.scheduleTick(currentPos, this, 1);
        }
        return super.updateShape(stateIn, facing, facingState, level, currentPos, facingPos);
    }

    /**
     * 判断该方块能否放在当前位置：下方需为同类芦苇，或可生长的基块且四周有 lava。
     */
    @Override
    public boolean canSurvive(BlockState stateIn, LevelReader level, BlockPos pos) {
        BlockState below = level.getBlockState(pos.below());
        Block block = below.getBlock();

        if (block == this) {
            return true;
        } else if (!canGrowOn(block)) {
            return false;
        } else {
            BlockPos blockpos = pos.below();
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                FluidState fluidState = level.getFluidState(blockpos.relative(direction));
                if (fluidState.is(Fluids.LAVA)) {
                    return true;
                }
            }
            return false;
        }
    }

    protected final boolean checkForDrop(Level level, BlockPos pos, BlockState state) {
        if (this.canSurvive(state, level, pos)) {
            return true;
        } else {
            level.destroyBlock(pos, true);
            return false;
        }
    }

    /** 判断某个方块是否为该芦苇允许的生长基块。 */
    protected boolean canGrowOn(Block blockIn) {
        String name = BuiltInRegistries.BLOCK.getKey(blockIn).toString();
        return Arrays.asList(stats.growBlocks).contains(name);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AGE);
    }
}
