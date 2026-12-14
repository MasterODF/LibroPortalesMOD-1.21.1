package net.masterodf.libroportalesmod.block.custom;

import com.mojang.serialization.MapCodec;
import net.masterodf.libroportalesmod.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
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

    // Cansancio por clic. Cada 4 de cansancio se pierde 1 punto (de saturación o, si no queda, de comida).
    // 2 muslos = 4 puntos = 16 de cansancio, repartido en 3 clics. Ponemos 5.34 y no 16/3 porque
    // Minecraft solo resta cuando el cansancio SUPERA 4: con 16 justos, el último punto se quedaría pendiente.
    private static final float CANSANCIO_POR_CLIC = 5.34F;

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
            // Con el hambre a 0 no se puede moler (en creativo el hambre no cuenta)
            if (player.getFoodData().getFoodLevel() <= 0 && !player.hasInfiniteMaterials()) {
                player.displayClientMessage(
                        Component.translatable("mensaje.masterodflibroportalesmod.mortero.sin_fuerzas"), true);
                // Aun así "consumimos" el clic: si no, el bloque que lleves en la mano se colocaría
                return ItemInteractionResult.CONSUME;
            }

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

            // Cada clic cansa y suena (null = que lo oigan todos los jugadores cercanos, también quien muele)
            player.causeFoodExhaustion(CANSANCIO_POR_CLIC);
            level.playSound(null, pos, SoundEvents.GRINDSTONE_USE, SoundSource.BLOCKS, 1.0F, 1.0F);
        }

        return ItemInteractionResult.sidedSuccess(level.isClientSide());
    }

    // Se llama cuando este bloque deja de estar aquí: roto con lo que sea, explotado, sustituido...
    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        // Si sigue siendo un mortero (solo ha cambiado MOLIENDA) o lo mueve un pistón, el mineral no se pierde
        boolean dejaDeSerMortero = !state.is(newState.getBlock());
        if (dejaDeSerMortero && !movedByPiston && state.getValue(MOLIENDA) > 0) {
            // Había un mineral a medio moler: lo suelta entero
            popResource(level, pos, new ItemStack(ModItems.BODARITA_MINERAL.get()));
        }
        super.onRemove(state, level, pos, newState, movedByPiston);
    }

    private void darPolvo(Player player) {
        ItemStack polvo = new ItemStack(ModItems.POLVO_BODARITA.get());
        if (!player.getInventory().add(polvo)) {
            player.drop(polvo, false);
        }
    }
}