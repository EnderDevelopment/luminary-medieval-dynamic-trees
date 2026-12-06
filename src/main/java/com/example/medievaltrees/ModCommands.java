package com.example.medievaltrees;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class ModCommands {
    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("medievaltrees").executes(context -> {
                    context.getSource().sendSuccess(() -> Component.literal(
                            "Medieval Lush Trees: huge dynamic trees now grow across the realm!"), false);
                    return 1;
                })));
    }
}
