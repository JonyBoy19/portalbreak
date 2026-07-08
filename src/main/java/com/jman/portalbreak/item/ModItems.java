package com.jman.portalbreak.item;

import com.jman.portalbreak.Portalbreak;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ModItems{
    public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
        // Create the item key.
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Portalbreak.MOD_ID, name));

        // Create the item instance.
        T item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static final CorruptedEye CORRUPTED_EYE = register("corrupted_eye", CorruptedEye::new, new Item.Properties());

    public static final EyeRemover EYE_REMOVER = register("eye_remover", EyeRemover::new, new Item.Properties().durability(12));
    public static final FrameBreaker FRAME_BREAKER = register("frame_breaker", FrameBreaker::new, new Item.Properties().durability(4));

    public static void initialize() {
    }
}
