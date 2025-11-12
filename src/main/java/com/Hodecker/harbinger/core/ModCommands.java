package com.yourname.harbinger.core;

import com.mojang.brigadier.CommandDispatcher;
import com.yourname.harbinger.event.HarbingerSequenceManager;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import static net.minecraft.server.command.CommandManager.*;

public class ModCommands {

    public static void registerCommands() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            registerDetonateCommand(dispatcher);
        });
    }

    private static void registerDetonateCommand(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(literal("harbinger_detonate")
            .requires(source -> source.hasPermissionLevel(2))
            .executes(context -> {
                ServerWorld world = context.getSource().getWorld();
                Vec3d position = context.getSource().getPosition();
                
                // INICIA A SEQUÊNCIA (INCOMPLETA)
                HarbingerSequenceManager.startSequence(world, position);
                
                context.getSource().sendFeedback(() -> "Detonação iniciada.", true);
                return 1;
            })
        );
    }
}