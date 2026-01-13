package storyfate.particles;


import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import storyfate.SFparticles;

import static net.minecraftforge.registries.ForgeRegistries.PARTICLE_TYPES;

public class My_ParticleTypes {
   public static final DeferredRegister<ParticleType<?>> PARTICLES =
           DeferredRegister.create(PARTICLE_TYPES, SFparticles.MODID);


public static final RegistryObject<ParticleType> DUST =
        PARTICLES.register("dust", () -> {
            return new SimpleParticleType(true);
        });

    public static void register2(IEventBus eventBus) {
        PARTICLES.register(eventBus);
    }


}