package com.example.medievaltrees;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

/**
 * Holds resource keys for the huge medieval trees defined in the worldgen datapack JSON.
 * The feature JSON files live under data/medievaltrees/worldgen/.
 */
public final class ModWorldgen {
    public static final ResourceKey<?> ANCIENT_OAK_PLACED =
            ResourceKey.create(Registries.PLACED_FEATURE, MedievalTreesMod.id("ancient_oak_placed"));

    public static final ResourceKey<?> GRAND_BIRCH_PLACED =
            ResourceKey.create(Registries.PLACED_FEATURE, MedievalTreesMod.id("grand_birch_placed"));

    public static final ResourceKey<?> MEDIEVAL_SPRUCE_PLACED =
            ResourceKey.create(Registries.PLACED_FEATURE, MedievalTreesMod.id("medieval_spruce_placed"));

    private ModWorldgen() {
    }
}
