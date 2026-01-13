package storyfate.particles.opt;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.math.Vector3f;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.network.FriendlyByteBuf;

import java.util.Locale;

public abstract class ColorOptionsBase implements ParticleOptions {
//   public static final float MIN_SCALE = 0.01F;
//   public static final float MAX_SCALE = 4.0F;
//   protected final Vector3f color;
//   protected final float scale;

   public String alles;

   public ColorOptionsBase(
//           Vector3f p_175803_, float p_175804_
           String alles
   ) {
//      this.color = p_175803_;
//      this.scale = p_175804_;
      this.alles = alles;
   }

//   public static Vector3f readVector3f(StringReader p_175807_) throws CommandSyntaxException {
//      p_175807_.expect(' ');
//      float f = p_175807_.readFloat();
//      p_175807_.expect(' ');
//      float f1 = p_175807_.readFloat();
//      p_175807_.expect(' ');
//      float f2 = p_175807_.readFloat();
//      return new Vector3f(f, f1, f2);
//   }

//   public static Vector3f readVector3f(FriendlyByteBuf p_175811_) {
//      return new Vector3f(p_175811_.readFloat(), p_175811_.readFloat(), p_175811_.readFloat());
//   }

   public void writeToNetwork(FriendlyByteBuf p_175809_) {
//      p_175809_.writeFloat(this.color.x());
//      p_175809_.writeFloat(this.color.y());
//      p_175809_.writeFloat(this.color.z());
//      p_175809_.writeFloat(this.scale);
        p_175809_.writeUtf(this.alles);
   }

   public String writeToString() {
      return String.format(Locale.ROOT,
//              "%s %.2f %.2f %.2f %.2f"
                "%s %s"
              , Registry.PARTICLE_TYPE.getKey(this.getType()),
//              this.color.x(), this.color.y(), this.color.z(), this.scale
      this.alles
      );
   }

//   public Vector3f getColor() {
//      return this.color;
//   }
//
//   public float getScale() {
//      return this.scale;
//   }
}