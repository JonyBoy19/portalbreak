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

import static net.minecraft.world.level.block.EndPortalFrameBlock.HAS_EYE;

public class FrameBreaker extends Item {
    public FrameBreaker(Properties properties) {
        super(properties);
    }

    @Override
    public @NonNull InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockState blockstate = level.getBlockState(context.getClickedPos());
        BlockPos pos = context.getClickedPos();

        net.minecraft.world.level.block.state.properties.BooleanProperty corruptedProperty =
                (net.minecraft.world.level.block.state.properties.BooleanProperty) blockstate.getProperties().stream()
                        .filter(p -> p.getName().equals("corrupted") && p instanceof net.minecraft.world.level.block.state.properties.BooleanProperty)
                        .findFirst()
                        .orElse(null);

        if(blockstate.is(Blocks.END_PORTAL_FRAME)) {
            if (!blockstate.getValue(HAS_EYE)) {
                assert corruptedProperty != null;
                if (!blockstate.getValue(corruptedProperty)) {
                    level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
                    level.playSound(
                            null,
                            pos,
                            SoundEvents.BEACON_DEACTIVATE,
                            SoundSource.BLOCKS,
                            0.3F,
                            0.8F
                    );
                    level.playSound(
                            null,
                            pos,
                            SoundEvents.AMETHYST_BLOCK_BREAK,
                            SoundSource.BLOCKS,
                            1.0F,
                            1.0F
                    );

                    assert context.getPlayer() != null;
                    context.getItemInHand().hurtAndBreak(1, context.getPlayer(), context.getHand());
                    return InteractionResult.SUCCESS;
                }
            }
        }
        return InteractionResult.PASS;
    }
}
