package net.masterodf.libroportalesmod.block.custom;

import com.mojang.serialization.MapCodec;
import net.masterodf.libroportalesmod.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class MorteroBlock extends Block {
    public static final MapCodec<MorteroBlock> CODEC = simpleCodec(MorteroBlock::new);

    private static final VoxelShape SHAPE = Block.box(3, 0, 3, 13, 6, 13);
    public static final IntegerProperty MOLIENDA = IntegerProperty.create("molienda", 0, 2);

    private static final int CLICS_POR_MINERAL = 3;

    public MorteroBlock(Properties properties) {
        super(properties);
        registerDefaultState(this.stateDefinition.any().setValue(MOLIENDA, 0));
    }

    @Override
    protected MapCodec<? extends Block> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(MOLIENDA);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                              Player player, InteractionHand hand, BlockHitResult hitResult) {
        int molienda = state.getValue(MOLIENDA);

        if (molienda == 0 && !stack.is(ModItems.BODARITA_MINERAL.get())) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }

        if (!level.isClientSide()) {
            if (molienda == 0) {
                stack.consume(1, player);
            }

            int nuevaMolienda = molienda + 1;
            if (nuevaMolienda < CLICS_POR_MINERAL) {
                level.setBlock(pos, state.setValue(MOLIENDA, nuevaMolienda), Block.UPDATE_ALL);
            } else {
                level.setBlock(pos, state.setValue(MOLIENDA, 0), Block.UPDATE_ALL);
                darPolvo(player);
            }
        }

        return ItemInteractionResult.sidedSuccess(level.isClientSide());
    }

    private void darPolvo(Player player) {
        ItemStack polvo = new ItemStack(ModItems.POLVO_BODARITA.get());
        if (!player.getInventory().add(polvo)) {
            player.drop(polvo, false);
        }
    }
}