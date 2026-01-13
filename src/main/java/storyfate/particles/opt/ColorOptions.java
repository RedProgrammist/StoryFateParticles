package storyfate.particles.opt;


import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.math.Vector3f;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.phys.Vec3;
import storyfate.particles.My_ParticleTypes;

public class ColorOptions extends ColorOptionsBase {
   public static final Vector3f REDSTONE_PARTICLE_COLOR = new Vector3f(Vec3.fromRGB24(16711680));
   public static final ColorOptions REDSTONE = new ColorOptions(
//           REDSTONE_PARTICLE_COLOR, 1.0F
           "{}"
   );
   public static final Codec<ColorOptions> CODEC = RecordCodecBuilder.create((p_175793_) -> {
      return p_175793_.group(
//              Vector3f.CODEC.fieldOf("color").forGetter((p_175797_) -> {
//         return p_175797_.color;
//      }), Codec.FLOAT.fieldOf("scale").forGetter((p_175795_) -> {
//         return p_175795_.scale;
//      })
              Codec.STRING.fieldOf("alles").forGetter(obj -> obj.alles)
      ).apply(p_175793_, ColorOptions::new);
   });
   public static final Deserializer<ColorOptions> DESERIALIZER = new Deserializer<ColorOptions>() {
      public ColorOptions fromCommand(ParticleType<ColorOptions> p_123689_, StringReader p_123690_) throws CommandSyntaxException {
//         Vector3f vector3f = readVector3f(p_123690_);
//         p_123690_.expect(' ');
//         float f = p_123690_.readFloat();
         String alles = p_123690_.readString();
         return new ColorOptions(
//                 vector3f, f
         alles
         );
      }

      public ColorOptions fromNetwork(ParticleType<ColorOptions> p_123692_, FriendlyByteBuf p_123693_) {
         return new ColorOptions(
//                 readVector3f(p_123693_), p_123693_.readFloat()
                 p_123693_.readUtf()
         );
      }
   };

   public ColorOptions(
//           Vector3f p_175790_, float p_175791_
           String alles
   ) {
//      super(p_175790_, p_175791_);
      super(alles);
//      Basa.otpr("rabotaet " + p_175790_);
   }

   public ParticleType<ColorOptions> getType() {
      return My_ParticleTypes.DUST.get();
   }
}