package com.luisjaviel.naruto.world;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class ShinobiCommands {
    private ShinobiCommands() {}

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("naruto")
                .then(Commands.literal("ayuda").executes(context -> {
                    context.getSource().sendSuccess(
                            () -> Component.literal("§6Naruto Shippuden Mod §7- comandos disponibles:"), false);
                    context.getSource().sendSuccess(
                            () -> Component.literal("§e/naruto aldeas §7- muestra los puntos de referencia de las aldeas."), false);
                    return 1;
                }))
                .then(Commands.literal("aldeas").executes(context -> {
                    var source = context.getSource();
                    source.sendSuccess(() -> Component.literal("§6Puntos de referencia del mundo shinobi:"), false);
                    source.sendSuccess(() -> Component.literal("§aKonoha: §f0, 100, 0"), false);
                    source.sendSuccess(() -> Component.literal("§eSunagakure: §f1000, 100, 0"), false);
                    source.sendSuccess(() -> Component.literal("§bKirigakure: §f0, 100, 1000"), false);
                    source.sendSuccess(() -> Component.literal("§dKumogakure: §f-1000, 150, 0"), false);
                    source.sendSuccess(() -> Component.literal("§7Iwagakure: §f0, 100, -1000"), false);
                    source.sendSuccess(() -> Component.literal("§8Son marcadores orientativos: las aldeas aún no están generadas."), false);
                    return 1;
                })));
    }
}
