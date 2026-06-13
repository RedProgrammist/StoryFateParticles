package storyfate.particles.opt;


import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.math.Vector3f;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.phys.Vec3;
import storyfate.particles.My_ParticleTypes;

public class ColorOptions extends ColorOptionsBase {

   public ColorOptions(CompoundTag alles) {
      super(alles);
   }

   public ParticleType<ColorOptions> getType() {
      return My_ParticleTypes.DUST.get();
   }
}