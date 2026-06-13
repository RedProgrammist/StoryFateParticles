package storyfate.svaz;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;

public interface StoryFateParticlesAPI {
    void spawnTestParticles(ServerLevel level, Vec3 pos);
}