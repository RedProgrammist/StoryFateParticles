package storyfate.particles;


import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import storyfate.SFparticles;
import storyfate.particles.opt.Pervij_Provider;

@EventBusSubscriber(modid = SFparticles.MODID, bus = Bus.MOD)
public class ModEventBusEvents {

    @SubscribeEvent
    public static void registerParticleFactories(final RegisterParticleProvidersEvent event){

    Minecraft.getInstance().particleEngine.register(My_ParticleTypes.DUST.get(), Pervij_Provider.Provider::new);


    }

}
