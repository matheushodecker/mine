package com.yourname.harbinger.event;

import com.yourname.harbinger.core.ModBlocks;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import java.util.ArrayList;
import java.util.List;

// ESTE É O GERENCIADOR DA SEQUÊNCIA (O ESQUELETO)
public class HarbingerSequenceManager {

    private final ServerWorld world;
    private final Vec3d epicenter;
    private int sequenceTick;
    private static final List<HarbingerSequenceManager> activeSequences = new ArrayList<>();

    public HarbingerSequenceManager(ServerWorld world, Vec3d epicenter) {
        this.world = world;
        this.epicenter = epicenter;
        this.sequenceTick = 0;
    }

    public static void startSequence(ServerWorld world, Vec3d epicenter) {
        activeSequences.add(new HarbingerSequenceManager(world, epicenter));
        // NOTA: Você precisa de um ServerTickEvent para chamar o método 'tick()'
        // em cada instância desta lista.
    }

    public void tick() {
        sequenceTick++;

        // ESTÁGIO 1: FLASH (Tick 1-5)
        if (sequenceTick == 1) {
            // TODO: API DO IRIS para injetar shader de flash (NÃO EXISTE)
        }

        // ESTÁGIO 2: DISTORÇÃO (Tick 5-30)
        if (sequenceTick == 5) {
            // TODO: API DO IRIS para injetar shader de distorção (NÃO EXISTE)
        }

        // ESTÁGIO 3: DESTRUIÇÃO (Tick 30-100)
        if (sequenceTick >= 30 && sequenceTick <= 100) {
            double radius = (sequenceTick - 30) * 3.0;
            performReactiveDestruction(radius);
        }

        // ESTÁGIO 4/5: NUVEM VOLUMÉTRICA (Tick 10+)
        if (sequenceTick == 10) {
            // TODO: API DO IRIS para renderizar shader de nuvem (NÃO EXISTE)
        }
    }

    // Esta parte (destruição) é a única que funcionará
    private void performReactiveDestruction(double radius) {
        int radiusInt = (int) radius;
        BlockPos center = new BlockPos((int)epicenter.x, (int)epicenter.y, (int)epicenter.z);

        // Arremessar Entidades
        Box entityBox = new Box(center).expand(radiusInt);
        for (Entity entity : world.getEntitiesByClass(Entity.class, entityBox, (e) -> true)) {
             Vec3d direction = entity.getPos().subtract(epicenter).normalize();
             entity.setVelocity(direction.multiply(5.0).add(0, 2.0, 0));
        }

        // Quebrar Blocos
        for (int x = -radiusInt; x <= radiusInt; x++) {
            for (int y = -radiusInt; y <= radiusInt; y++) {
                for (int z = -radiusInt; z <= radiusInt; z++) {
                    if (x*x + y*y + z*z <= radius*radius) {
                        BlockPos pos = center.add(x, y, z);
                        BlockState state = world.getBlockState(pos);
                        if (state.isOf(Blocks.SAND) && pos.getManhattanDistance(center) < 10) {
                            world.setBlockState(pos, ModBlocks.TRINITITE.getDefaultState());
                        } else if (!state.isAir()) {
                            world.breakBlock(pos, true, null);
                        }
                    }
                }
            }
        }
    }
}