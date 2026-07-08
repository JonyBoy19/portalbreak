package com.jman.portalbreak.item;

import com.jman.portalbreak.Portalbreak;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class PortalBreakCreativeTabs {
    public static final ResourceKey<CreativeModeTab> PORTAL_BREAK_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(), Identifier.fromNamespaceAndPath(Portalbreak.MOD_ID, "portal_break")
    );

    public static final CreativeModeTab PORTAL_BREAK_TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(ModItems.EYE_REMOVER))
            .title(Component.translatable("creativeTab.portal_break"))
            .displayItems((params, output) -> {
                // Non-Material Items
                output.accept(ModItems.EYE_REMOVER);
                output.accept(ModItems.CORRUPTED_EYE);
                output.accept(ModItems.FRAME_BREAKER);
            })
            .build();
}
