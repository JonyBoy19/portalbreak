package com.jman.portalbreak.item;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EndPortalFrameBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import org.jspecify.annotations.NonNull;

public class CorruptedEye extends Item {
    public CorruptedEye(Item.Properties properties) {
        super(properties);
    }

    @Override
    public @NonNull InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState targetState = level.getBlockState(pos);

        // 1. Base validation: Must be an end portal frame, can't already have an eye
        if (!targetState.is(Blocks.END_PORTAL_FRAME) || targetState.getValue(EndPortalFrameBlock.HAS_EYE)) {
            return InteractionResult.PASS;
        }

        // 2. Find our dynamically injected "corrupted" property from the blockstate
        BooleanProperty corruptedProperty = (BooleanProperty) targetState.getProperties().stream()
                .filter(p -> p.getName().equals("corrupted") && p instanceof BooleanProperty)
                .findFirst()
                .orElse(null);

        // Safety check: If the property somehow doesn't exist, stop here
        if (corruptedProperty == null || targetState.getValue(corruptedProperty)) {
            return InteractionResult.PASS;
        }

        // 3. Client-side stop (swing hand animation smoothly, but do no logic)
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        // 4. Server-side execution
        // Set corrupted to true (and leave HAS_EYE as false so the portal doesn't open!)
        BlockState newState = targetState.setValue(corruptedProperty, true);

        Block.pushEntitiesUp(targetState, newState, level, pos);
        level.setBlock(pos, newState, 2); // Updates the block state in the world
        level.updateNeighbourForOutputSignal(pos, Blocks.END_PORTAL_FRAME);

        // Shrink item stack in player's hand by 1
        context.getItemInHand().shrink(1);

        // Play a neat corruption sound (using the standard ender eye placement sound here)
        level.playSound(null, pos, SoundEvents.END_PORTAL_FRAME_FILL, SoundSource.BLOCKS, 1.0F, 1.0F);

        return InteractionResult.SUCCESS;
    }
}