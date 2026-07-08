package com.jman.portalbreak.mixin;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EndPortalFrameBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EndPortalFrameBlock.class)
public class EndPortalFrameBlockMixin extends Block {

    // 1. Define the unique corrupted property (similar to HAS_EYE)
    @Unique
    private static final BooleanProperty CORRUPTED = BooleanProperty.create("corrupted");

    public EndPortalFrameBlockMixin(BlockBehaviour.Properties properties) {
        super(properties);
    }

    // 2. Set the default state of the block to corrupted = false during initialization
    @Inject(method = "<init>", at = @At("RETURN"))
    private void injectDefaultCorruptedState(BlockBehaviour.Properties properties, CallbackInfo ci) {
        this.registerDefaultState(this.defaultBlockState().setValue(CORRUPTED, false));
    }

    // 3. Add the CORRUPTED property to the block state definition builder
    @Inject(method = "createBlockStateDefinition", at = @At("RETURN"))
    private void injectCorruptedProperty(StateDefinition.Builder<Block, BlockState> builder, CallbackInfo ci) {
        builder.add(CORRUPTED);
    }

    // 4. Update the selection/collision shape so it looks full if it HAS_EYE OR if it is CORRUPTED
    // 4. Update the selection/collision shape safely using public methods
    @Inject(method = "getShape", at = @At("HEAD"), cancellable = true)
    private void injectCorruptedShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context, CallbackInfoReturnable<VoxelShape> cir) {
        if (state.getValue(CORRUPTED)) {
            // Re-creates the exact vanilla SHAPE_FULL geometry safely
            VoxelShape emptyShape = Block.column(16.0, 0.0, 13.0);
            VoxelShape fullShape = net.minecraft.world.phys.shapes.Shapes.or(emptyShape, Block.column(8.0, 13.0, 16.0));

            cir.setReturnValue(fullShape);
        }
    }
}