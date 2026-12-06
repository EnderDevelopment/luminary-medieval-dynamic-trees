package com.example.medievaltrees;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

/**
 * Adds the huge medieval trees to overworld biomes at tree generation step.
 */
public final class ModWorldgenInjector {
    private static final TagKey<Biome> MEDIEVAL_FORESTS = TagKey.create(Registries.BIOME,
            Identifier.fromNamespaceAndPath(MedievalTreesMod.MOD_ID, "has_medieval_forests"));

    @SuppressWarnings("unchecked")
    private static ResourceKey<PlacedFeature> placed(ResourceKey<?> key) {
        return (ResourceKey<PlacedFeature>) key;
    }

    public static void init() {
        BiomeModifications.addFeature(BiomeSelectors.tag(MEDIEVAL_FORESTS),
                GenerationStep.Decoration.VEGETAL_DECORATION, placed(ModWorldgen.ANCIENT_OAK_PLACED));
        BiomeModifications.addFeature(BiomeSelectors.tag(MEDIEVAL_FORESTS),
                GenerationStep.Decoration.VEGETAL_DECORATION, placed(ModWorldgen.GRAND_BIRCH_PLACED));
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(),
                GenerationStep.Decoration.VEGETAL_DECORATION, placed(ModWorldgen.MEDIEVAL_SPRUCE_PLACED));
    }

    private ModWorldgenInjector() {
    }
}
