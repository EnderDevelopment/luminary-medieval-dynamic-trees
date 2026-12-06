package com.example.medievaltrees;

import net.minecraft.resources.Identifier;

public final class ModIds {
    public static Identifier configured(String name) {
        return Identifier.fromNamespaceAndPath(MedievalTreesMod.MOD_ID, name);
    }

    private ModIds() {
    }
}
