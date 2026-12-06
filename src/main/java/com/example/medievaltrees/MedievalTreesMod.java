package com.example.medievaltrees;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public final class MedievalTreesMod implements ModInitializer {
    public static final String MOD_ID = "medievaltrees";

    public static Identifier id(String name) {
        return Identifier.fromNamespaceAndPath(MOD_ID, name);
    }

    @Override
    public void onInitialize() {
        ModWorldgenInjector.init();
        ModItems.init();
        ModCommands.init();
        ModEvents.init();
    }
}
