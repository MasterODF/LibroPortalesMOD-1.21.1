package net.masterodf.libroportalesmod.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class PincelItem extends Item {
    private static final int LADO = 4;

    public PincelItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos posClic = context.getClickedPos();
        Direction cara = context.getClickedFace();
        Player jugador = context.getPlayer();

        // check pared
        if (!cara.getAxis().isHorizontal()) {
            return InteractionResult.PASS;
        }

        Direction derecha = cara.getCounterClockWise();

        // check sea 4 x 4 de espacio
        if (!hayParedLibre(level, posClic, cara, derecha)) {
            if (!level.isClientSide() && jugador != null) {
                jugador.displayClientMessage(
                        Component.translatable("mensaje.masterodflibroportalesmod.pincel.sin_espacio"), true);
            }
            return InteractionResult.PASS;
        }

        // de momento que se printee un aviso, lo de abrir lo demás vendrá en otro commit
        // pq aún no sé hacerlo lol
        if (!level.isClientSide() && jugador != null) {
            jugador.displayClientMessage(
                    Component.translatable("mensaje.masterodflibroportalesmod.pincel.espacio_valido"), true);
        }

        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    private boolean hayParedLibre(Level level, BlockPos origen, Direction cara, Direction derecha) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        for (int y = 0; y < LADO; y++) {
            for (int x = 0; x < LADO; x++) {
                pos.set(origen).move(derecha, x).move(Direction.UP, y);
                BlockState pared = level.getBlockState(pos);
                if (!pared.isFaceSturdy(level, pos, cara)) {
                    return false;
                }

                // bloques en frente deberían ser aire
                pos.move(cara);
                if (!level.getBlockState(pos).isAir()) {
                    return false;
                }
            }
        }
        return true;
    }
}