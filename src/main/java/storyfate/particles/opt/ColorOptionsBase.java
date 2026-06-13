package storyfate.particles.opt;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.math.Vector3f;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;

import java.util.Locale;

public abstract class ColorOptionsBase implements ParticleOptions {


   public CompoundTag alles;

   public ColorOptionsBase(CompoundTag alles) {

      this.alles = alles;
   }



   public void writeToNetwork(FriendlyByteBuf p_175809_) {
        p_175809_.writeNbt(this.alles);
   }

    @Override
    public String writeToString() {
        return String.format(Locale.ROOT, "%s %s", Registry.PARTICLE_TYPE.getKey(this.getType()), this.alles.toString());
    }


}