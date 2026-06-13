package storyfate.particles;


import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.ChatFormatting;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import storyfate.particles.opt.ColorOptionsBase;

import java.util.ArrayList;
import java.util.Arrays;


@OnlyIn(Dist.CLIENT)
public class Pervij<T extends ColorOptionsBase> extends TextureSheetParticle {
   private final SpriteSet sprites;
   double skx, sky, skz;
   Vec3 zel;
   boolean gzelx, gzely, gzelz;
   int zelrezim = -1;
   int lightcolor = 15728880;

   double minus_r, minus_g, minus_b, minus_s, minus_alpha,
           minus_roll, minus_lightcolor, minus_skx, minus_sky, minus_skz, minus_image, image;
   int image_cnt;
   int render_num;
   double mnoj_skx, mnoj_sky, mnoj_skz;

   double pow_g, pow_y;
   int pow_ch;

   static ArrayList<ParticleRenderType> renders = new ArrayList<>(
           Arrays.asList(My_Render.RENDERER, My_Render.TERRAIN_SHEET, My_Render.NO_RENDER, My_Render.CUSTOM,
                   My_Render.PARTICLE_SHEET_LIT, My_Render.PARTICLE_SHEET_OPAQUE, My_Render.PARTICLE_SHEET_OPAQUE,

                   My_Render.ADDITIVE_TRANSLUCENT, My_Render.NORMAL_TRANSLUCENT, My_Render.SOLAR_STRIKE_PARTICLE_RENDER_TYPE,
                   My_Render.RUNE_TILE_PARTICLE, My_Render.SOLAR_STRIKE_PARTICLE_SCREEN
                   )
   );


   protected Pervij(ClientLevel p_172094_, double p_172095_, double p_172096_, double p_172097_, double p_172098_, double p_172099_, double p_172100_, T p_172101_, SpriteSet p_172102_) {
      super(p_172094_, p_172095_, p_172096_, p_172097_, p_172098_, p_172099_, p_172100_);

      this.friction = 0;
      this.gravity = 0;


      this.sprites = p_172102_;
      this.xd = p_172098_;
      this.yd = p_172099_;
      this.zd = p_172100_;
      skx = p_172098_;
      sky = p_172099_;
      skz = p_172100_;

      CompoundTag alles = p_172101_.alles;
      //znak
      this.hasPhysics = Basa.rgbool(alles, "fiz", false);
      this.rCol = Basa.rg(alles, "r", 1);
      this.gCol = Basa.rg(alles, "g", 1);
      this.bCol = Basa.rg(alles, "b", 1);
      this.quadSize = Basa.rg(alles, "s", 0.1f);
      this.lifetime = Basa.rgint(alles, "lifetime", 40);
      this.alpha = Basa.rg(alles, "alpha", 1);
      roll = Basa.rg(alles, "roll", 0);
      image_cnt = Basa.rgint(alles, "image_cnt", 100);
      image = Basa.rgint(alles, "image");
      render_num = Basa.rgint(alles, "render");
      this.setSprite(sprites.get((int) Math.round(image), image_cnt));

      gzelx = alles.contains("zelx");
      gzely = alles.contains("zely");
      gzelz = alles.contains("zelz");

      if(gzelx || gzely || gzelz){
         zel = new Vec3(Basa.rg(alles, "zelx"), Basa.rg(alles, "zely"), Basa.rg(alles, "zelz"));
         zelrezim = Basa.rgint(alles, "zelrezim");
      }
      lightcolor = Basa.rgint(alles, "lightcolor", 15728880);

      minus_r = Basa.rg(alles, "minus_r");
      minus_g = Basa.rg(alles, "minus_g");
      minus_b = Basa.rg(alles, "minus_b");
      minus_s = Basa.rg(alles, "minus_s");
      minus_alpha = Basa.rg(alles, "minus_alpha");
      minus_roll = Basa.rg(alles, "minus_roll");
      minus_skx = Basa.rg(alles, "minus_skx");
      minus_sky = Basa.rg(alles, "minus_sky");
      minus_skz = Basa.rg(alles, "minus_skz");
      mnoj_skx = Basa.rg(alles, "mnoj_skx", 1);
      mnoj_sky = Basa.rg(alles, "mnoj_sky", 1);
      mnoj_skz = Basa.rg(alles, "mnoj_skz", 1);
      minus_image = Basa.rg(alles, "minus_image");
      minus_lightcolor = Basa.rg(alles, "minus_lightcolor");

      pow_g = Basa.rg(alles, "pow_g");
      pow_y = Basa.rg(alles, "pow_y");
      pow_ch = Basa.rgint(alles, "pow_ch", 1);

   }
   @Override
   public int getLightColor(float p_172146_) {
      //        float f = 2;
//        f = Mth.clamp(f, 0.0F, 1.0F);
//        int i = super.getLightColor(p_172146_);
//        int j = i & 255;
//        int k = i >> 16 & 255;
//        j = j + (int)(f * 15.0F * 16.0F);
//        if (j > 240) {
//            j = 240;
//        }


      return lightcolor;}

   public ParticleRenderType getRenderType() {
      return renders.get(render_num);
   }


   public void tick() {
      super.tick();


      rCol = (float) Basa.grani(0, 1, rCol - minus_r);
      gCol = (float) Basa.grani(0, 1, gCol - minus_g);
      bCol = (float) Basa.grani(0, 1, bCol - minus_b);
      quadSize = (float) Basa.grani(0.0001, 30, quadSize - minus_s);
      alpha = (float) Basa.grani(0, 10000, alpha - minus_alpha);
      oRoll = roll;
      roll -= minus_roll;
      skx -= minus_skx;
      sky -= minus_sky;
      skz -= minus_skz;

      skx *= mnoj_skx;
      sky *= mnoj_sky;
      skz *= mnoj_skz;

      lightcolor = (int) (lightcolor - minus_lightcolor);
      image = Basa.grani(0, image_cnt, image - minus_image);
      this.setSprite(sprites.get((int) Math.round(image), image_cnt));




      if(darfzubewegen()) {


      if(zelrezim == 1){
         Vec3 jetzt = new Vec3(x, y, z), nach = new Vec3(x + skx, y + sky, z + skz);
         if(!gzelx || Math.abs(zel.x - jetzt.x) > Math.abs(zel.x - nach.x))this.x += skx;
         if(!gzely || Math.abs(zel.y - jetzt.y) > Math.abs(zel.y - nach.y))this.y += sky;
         if(!gzelz || Math.abs(zel.z - jetzt.z) > Math.abs(zel.z - nach.z))this.z += skz;
      }
      else {
         this.x += skx;
         this.y += sky;
         this.z += skz;
      }
      }

      Vec3 centr = new Vec3(x, y, z), mesto = new Vec3(x + skx, y + sky, z + skz);
      double r = centr.distanceTo(mesto);
      if(pow_g != 0 && r > 0 && age % pow_ch == 0){


         double ug = Math.asin((skx) / r);
         if (skz <= 0) {
            if (skx <= 0) {
               ug = Math.PI * 2 - Math.acos((skz) / r);
            } else {
               ug = Math.acos((skz) / r);
            }
         }
         ug += Math.toRadians(pow_g);

         skx = Math.sin(ug) * r;
         skz = Math.cos(ug) * r;
//         Basa.otpr(new Vec3(skx, sky, skz).length() + "");
      }
   }

   private boolean darfzubewegen() {

      if(zelrezim != 0) return true;
      Vec3 jetzt = new Vec3(x, y, z), nach = new Vec3(x + skx, y + sky, z + skz);
      double zzx = jetzt.x, zzy = jetzt.y, zzz = jetzt.z;
      double nachx = jetzt.x, nachy = jetzt.y, nachz = jetzt.z;
      if(gzelx) {
         zzx = zel.x;
         nachx = nach.x;
      }
      if(gzely) {
         zzy = zel.y;
         nachy = nach.y;
      }
      if(gzelz) {
         zzz = zel.z;
         nachz = nach.z;
      }
      nach = new Vec3(nachx, nachy, nachz);
      Vec3 darfzel = new Vec3(zzx, zzy, zzz);
//      Basa.otpr(Basa.okrvek(jetzt, 100) + " - " + Basa.okr(jetzt.distanceTo(darfzel), 100) +  Basa.okrvek(nach, 100) + " - " + Basa.okr(nach.distanceTo(darfzel), 100));
      if(zelrezim == 0 && jetzt.distanceTo(darfzel) <= nach.distanceTo(darfzel)){
         return false;
      }
      return true;
   }




}