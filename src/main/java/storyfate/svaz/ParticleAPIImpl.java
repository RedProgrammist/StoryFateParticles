package storyfate.svaz;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;


public class ParticleAPIImpl implements StoryFateParticlesAPI {

    @Override
    public void spawnTestParticles(ServerLevel level, Vec3 pos) {
        // ПРОСТОЙ ТЕСТ
        level.sendParticles(
                net.minecraft.core.particles.ParticleTypes.HAPPY_VILLAGER,
                pos.x, pos.y + 1, pos.z,
                20,
                0.3, 0.3, 0.3,
                0.01
        );
    }
}