package com.jman.portalbreak.item;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.NonNull;

import java.util.Objects;

import static net.minecraft.world.level.block.EndPortalFrameBlock.HAS_EYE;

public class EyeRemover extends Item {
    public EyeRemover(Properties properties) {
        super(properties);
    }

    @Override
    public @NonNull InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockState blockstate = level.getBlockState(context.getClickedPos());
        BlockPos pos = context.getClickedPos();

        // 1. Fetch the property dynamically by its string identifier
        net.minecraft.world.level.block.state.properties.BooleanProperty corruptedProperty =
                (net.minecraft.world.level.block.state.properties.BooleanProperty) blockstate.getProperties().stream()
                        .filter(p -> p.getName().equals("corrupted") && p instanceof net.minecraft.world.level.block.state.properties.BooleanProperty)
                        .findFirst()
                        .orElse(null);


        if(blockstate.is(Blocks.END_PORTAL_FRAME)) {
            if(blockstate.getValue(HAS_EYE) || blockstate.getValue(Objects.requireNonNull(corruptedProperty))) {
                level.setBlockAndUpdate(context.getClickedPos(), blockstate.setValue(HAS_EYE, false).setValue(Objects.requireNonNull(corruptedProperty), false));
                for(int X1 = -3; X1 < 4; X1++) {
                    for(int Z1 = -3; Z1 < 4; Z1++) {
                        if(level.getBlockState(pos.offset(X1, 0, Z1)) == Blocks.END_PORTAL.defaultBlockState()) {
                            level.setBlock(pos.offset(X1, 0, Z1), Blocks.AIR.defaultBlockState(), 3);
                        }
                    }
                }
                level.playSound(
                        null, // 1. The player to ignore (null means broadcast to everyone nearby)
                        pos, // 2. The BlockPos where the sound should originate
                        SoundEvents.BEACON_DEACTIVATE, // 3. The actual sound event registry object
                        SoundSource.BLOCKS, // 4. The sound category (allows players to adjust it in settings)
                        1.0F, // 5. Volume (1.0 is standard)
                        1.0F // 6. Pitch (1.0 is standard speed/tone)
                );

                assert context.getPlayer() != null;
                context.getItemInHand().hurtAndBreak(1, context.getPlayer(), context.getHand());
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.PASS;
    }
}
