package com.jman.portalbreak.mixin;

import net.minecraft.world.item.EnderEyeItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnderEyeItem.class)
public class EnderEyeItemMixin {

    @Inject(method = "useOn", at = @At("HEAD"), cancellable = true)
    private void preventNormalEyeInCorruptedFrame(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState targetState = level.getBlockState(pos);

        // 1. Make sure it's actually an end portal frame first
        if (targetState.is(Blocks.END_PORTAL_FRAME)) {

            // 2. Safely grab the "corrupted" property from the blockstate
            // Since it's dynamic, we find it by name from the state's properties list
            targetState.getProperties().stream()
                    .filter(p -> p.getName().equals("corrupted") && p instanceof BooleanProperty)
                    .map(p -> (BooleanProperty) p)
                    .findFirst()
                    .ifPresent(corruptedProperty -> {
                        // 3. If the frame IS corrupted, cancel the interaction!
                        if (targetState.getValue(corruptedProperty)) {
                            cir.setReturnValue(InteractionResult.PASS);
                        }
                    });
        }
    }
}