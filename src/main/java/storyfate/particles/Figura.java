package storyfate.particles;



import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;
import storyfate.particles.dvizenia_mizenia.Dvig;
import storyfate.particles.dvizenia_mizenia.Dvig_spiral;
import storyfate.particles.dvizenia_mizenia.Dvig_sum;
import storyfate.particles.dvizenia_mizenia.UpVec;

import java.util.ArrayList;
import java.util.Arrays;

public class Figura {


    public static void linia(ParticleOptions part, ServerLevel sw, Vec3 a, Vec3 b, int k, Dvig dvig){

        for(int i = 0; i < k; i++){


            Vec3 res = new Vec3(a.x + (b.x - a.x) * i / k, a.y + (b.y - a.y) * i / k, a.z + (b.z - a.z) * i / k), v = dvig.kuda(a, res);

            sw.sendParticles(part,  res.x, res.y, res.z, 0, v.x, v.y, v.z, dvig.skr);

        }
    }


    public static void schar(ParticleOptions part, ServerLevel sw, Vec3 centr, double rrr, int k, Dvig dvig){

        for(int i = 0; i < k; i++){

            double r = Basa.rand(rrr);
            double ug = Basa.rand(Math.PI * 2);
            double ugvert = Basa.rand(Math.PI * 2);
            double h = r * Math.cos(ugvert);
            r = r * Math.sin(ugvert);
            Vec3 v = dvig.kuda(centr, new Vec3(centr.x + r * Math.sin(ug), centr.y + h, centr.z + r * Math.cos(ug)));
            sw.sendParticles(part,  centr.x + r * Math.sin(ug), centr.y + h, centr.z + r * Math.cos(ug), 0, v.x, v.y, v.z, dvig.skr);

        }}

   /* public static void schar_s_centrom(ParticleOptions part, ServerLevel sw, Vec3 centr, double rrr, int k, Dvig dvig, double proc){
        for(int i = 0; i < k; i++){

            double r1 = Basa.rand(rrr), r2 = Basa.rand(Math.sqrt(Math.sqrt(rrr)));
            double r = r1 / 100 * (100 - proc) + r2 * r2 * r2 * r2 / 100 * proc;
            double ug = Basa.rand(Math.PI * 2);
            double h1 = Basa.rand(rrr), h2 = Basa.rand(Math.sqrt(Math.sqrt(rrr)));
            double h = h1 / 100 * (100 - proc) + h2 * h2 * h2 * h2 / 100 * proc;
            Vec3 v = dvig.kuda(centr, new Vec3(centr.x + r * Math.sin(ug), centr.y + h, centr.z + r * Math.cos(ug)));
            sw.sendParticles(part,  centr.x + r * Math.sin(ug), centr.y + h, centr.z + r * Math.cos(ug), 0, v.x, v.y, v.z, dvig.skr);

        }
    }*/

    public static void aura(ParticleOptions part, ServerLevel sw, Vec3 centr, double rrr, double vis, int k, Dvig dvig){
        for(int i = 0; i < k; i++){

            double x = Basa.rand(rrr * 2) - rrr, y = Basa.rand(2) + Basa.rand(vis * 2) - vis, z = Basa.rand(rrr * 2) - rrr;
            Vec3 v = dvig.kuda(centr, new Vec3(x + centr.x, y + centr.y, z + centr.z));
            sw.sendParticles(part,  x + centr.x, y + centr.y, z + centr.z, 0, v.x, v.y, v.z, dvig.skr);

        }
    }

    public static void soska(ParticleOptions part, ServerLevel sw, Vec3 istock, Vec3 centr, double startproz, double endproz, double rrr, double vis, int k, Dvig dvig){

        Vec3 istxz = new Vec3(istock.x, centr.y, istock.z);
        Vec3 isty = new Vec3(istock.x, istock.y, centr.z);
        double ugolxz = Math.asin((centr.x - istock.x) / centr.distanceTo(istxz));
        double ugoly = Math.asin((centr.x - istock.x) / centr.distanceTo(isty));
        for(int i = 0; i < k; i++){
            double proz = Basa.rand(endproz - startproz) + startproz;
            Vec3 mesto = new Vec3(istock.x + (centr.x - istock.x) * proz / 100, istock.y + (centr.y - istock.y) * proz / 100, istock.z + (centr.z - istock.z) * proz / 100);


            double x = Basa.rand(rrr * 2) - rrr, y = Basa.rand(vis * 2) - vis, z = Basa.rand(rrr * 2) - rrr;
            double mx = x * Math.cos(ugolxz) * (100 - proz) / 100, my = y * Math.sin(ugoly) * (100 - proz) / 100, mz = z * Math.sin(ugolxz) * (100 - proz) / 100;
            Vec3 v = dvig.kuda(centr, new Vec3(mx + mesto.x, my + mesto.y, mz + mesto.z));
            sw.sendParticles(part,  mx + mesto.x, my + mesto.y, mz + mesto.z, 0, v.x, v.y, v.z, dvig.skr);

        }
    }

    public static void soska(Kastil_Part part, ServerLevel sw, Vec3 istock, Vec3 centr, double startproz, double endproz, double rrr, double vis, int k, Dvig dvig){

        Vec3 istxz = new Vec3(istock.x, centr.y, istock.z);
        Vec3 isty = new Vec3(istock.x, istock.y, centr.z);
        double ugolxz = Math.asin((centr.x - istock.x) / centr.distanceTo(istxz));
        double ugoly = Math.asin((centr.x - istock.x) / centr.distanceTo(isty));
        for(int i = 0; i < k; i++){
            double proz = Basa.rand(endproz - startproz) + startproz;
            Vec3 mesto = new Vec3(istock.x + (centr.x - istock.x) * proz / 100, istock.y + (centr.y - istock.y) * proz / 100, istock.z + (centr.z - istock.z) * proz / 100);


            double x = Basa.rand(rrr * 2) - rrr, y = Basa.rand(vis * 2) - vis, z = Basa.rand(rrr * 2) - rrr;
            double mx = x * Math.cos(ugolxz) * (100 - proz) / 100, my = y * Math.sin(ugoly) * (100 - proz) / 100, mz = z * Math.sin(ugolxz) * (100 - proz) / 100;
            Vec3 v = dvig.kuda(centr, new Vec3(mx + mesto.x, my + mesto.y, mz + mesto.z));
            sw.sendParticles(part.part(),  mx + mesto.x, my + mesto.y, mz + mesto.z, 0, v.x, v.y, v.z, dvig.skr);

        }
    }

    public static Vec3 schar_tochka(double r){
        double ug = Basa.rand(Math.PI * 2);
        double ugvert = Basa.rand(Math.PI * 2);
        double h = r * Math.cos(ugvert);
        r = r * Math.sin(ugvert);
        return new Vec3(r * Math.sin(ug), h, r * Math.cos(ug));
    }
    public static Vec3 schar_tochka(double r, double hhh){

        double
            ug = Basa.rand(Math.PI * 2),
            ugvert = Basa.rand(Math.PI * 2),
            h = hhh * Math.cos(ugvert);
            r = r * Math.sin(ugvert);

        return new Vec3(r * Math.sin(ug), h, r * Math.cos(ug));

    }

    public static void krug_tochka(Kastil_Part part, ServerLevel sw, Vec3 centr, double r, double ug, Dvig dvig){
            Vec3 v = dvig.kuda(centr, new Vec3(centr.x + r * Math.sin(ug), centr.y, centr.z + r * Math.cos(ug)));
            sw.sendParticles(part.part(),  centr.x + r * Math.sin(ug), centr.y, centr.z + r * Math.cos(ug), 0, v.x, v.y, v.z, dvig.skr);
    }

    public static void chast_krug(Kastil_Part part, ServerLevel sw, Vec3 centr, double r, double ug1, double ug2, int k, Dvig dvig){

        for(int i = 0; i < k; i++){
            krug_tochka(part, sw, centr, r, ug1 + (ug2 - ug1) * i / k, dvig);
        }}


    public static void osobiy_krug_tochka(ParticleOptions part, ServerLevel sw, Vec3 centr, Vec3 a, Vec3 b, int i, int k, double r, double h, Dvig dvig){
try {
    Vec3 t1 = new Vec3(a.x * (k - i) + b.x * i, (a.y * (k - i) + b.y * i), a.z * (k - i) + b.z * i);
    t1 = Basa.mnoj(t1.normalize(), r);
    t1 = new Vec3(t1.x, t1.y * h, t1.z);
    Vec3 v = dvig.kuda(centr, new Vec3(t1.x + centr.x, centr.y + t1.y, centr.z + t1.z));
//    Basa.otpr(sw, "" + t1, ChatFormatting.DARK_AQUA);
sw.sendParticles(part, t1.x + centr.x, centr.y + t1.y, centr.z + t1.z, 0, v.x, v.y, v.z, dvig.skr);
} catch (Exception e) {
//    Basa.otpr(sw, "" + e, ChatFormatting.DARK_BLUE);
//    Basa.otpr(sw, a + " " + b + " " + i + " " + k + " " + r, ChatFormatting.DARK_BLUE);
}


    }

    public static void osobiy_krug_chast(ParticleOptions part, ServerLevel sw, Vec3 centr, Vec3 a, Vec3 b, int k, double st, double fin, double h, Dvig dvig){

        double r = a.length();
        for(int i = (int) Math.round(k * st / 90); i < Math.min(k, k * fin / 90); i++) osobiy_krug_tochka(part, sw, centr, a, b, i, k, r, h, dvig);
        a = Basa.mnoj(a, -1);
        for(int i = (int) Math.max(0, Math.round(k * (st - 90) / 90)); i < Math.min(k, k * (fin - 90) / 90); i++) osobiy_krug_tochka(part, sw, centr, b, a, i, k, r, h, dvig);
        b = Basa.mnoj(b, -1);
        for(int i = (int) Math.max(0, Math.round(k * (st - 180) / 90)); i < Math.min(k, k * (fin - 180) / 90); i++) osobiy_krug_tochka(part, sw, centr, a, b, i, k, r, h, dvig);
        a = Basa.mnoj(a, -1);
        for(int i = (int) Math.max(0, Math.round(k * (st - 270) / 90)); i < Math.min(k, k * (fin - 270) / 90); i++) osobiy_krug_tochka(part, sw, centr, b, a, i, k, r, h, dvig);
    }
    public static void random_chast_krug(Kastil_Part part, ServerLevel sw, Vec3 centr, double r, double ug1, double ug2, int k, double schans, Dvig dvig){

        for(int i = 0; i < k; i++) {
            if (Basa.rand(100) < schans)
                krug_tochka(part, sw, centr, r, ug1 + (ug2 - ug1) * i / k, dvig);
        }
        }
    public static void oval(Kastil_Part part, ServerLevel sw, Vec3 centr, double rrr, int k, Dvig dvig, double vis){
        for(int i = 0; i < k; i++){

            double r = Basa.rand(rrr);
            double ug = Basa.rand(Math.PI * 2);
            double ugvert = Basa.rand(Math.PI * 2);
            double h = r * Math.cos(ugvert) * vis;
            r = r * Math.sin(ugvert);
            Vec3 v = dvig.kuda(centr, new Vec3(centr.x + r * Math.sin(ug), centr.y + h, centr.z + r * Math.cos(ug)));
            sw.sendParticles(part.part(),  centr.x + r * Math.sin(ug), centr.y + h, centr.z + r * Math.cos(ug), 0, v.x, v.y, v.z, dvig.skr);

        }
    }
    public static void oval(ParticleOptions part, ServerLevel sw, Vec3 centr, double rrr, int k, Dvig dvig, double vis){
        for(int i = 0; i < k; i++){

            double r = Basa.rand(rrr);
            double ug = Basa.rand(Math.PI * 2);
            double ugvert = Basa.rand(Math.PI * 2);
            double h = r * Math.cos(ugvert) * vis;
            r = r * Math.sin(ugvert);
            Vec3 v = dvig.kuda(centr, new Vec3(centr.x + r * Math.sin(ug), centr.y + h, centr.z + r * Math.cos(ug)));
            sw.sendParticles(part,  centr.x + r * Math.sin(ug), centr.y + h, centr.z + r * Math.cos(ug), 0, v.x, v.y, v.z, dvig.skr);

        }
    }

    public static void celinder(ParticleOptions part, ServerLevel sw, Vec3 centr, double rrr, int k, Dvig dvig, double hhh){

        for(int i = 0; i < k; i++){

            double r = Basa.rand(rrr);
            double ug = Basa.rand(Math.PI * 2);
            double ugvert = Basa.rand(Math.PI * 2);
            double h = Basa.rand(hhh);
            Vec3 v = dvig.kuda(centr, new Vec3(centr.x + r * Math.sin(ug), centr.y + h, centr.z + r * Math.cos(ug)));
            sw.sendParticles(part,  centr.x + r * Math.sin(ug), centr.y + h, centr.z + r * Math.cos(ug), 0, v.x, v.y, v.z, dvig.skr);

        }}

    public static void elda(ParticleOptions part, ServerLevel sw, Vec3 centr, double rrr, int k, Dvig dvig){
        schar(part, sw, new Vec3(centr.x - rrr * 1.2, centr.y, centr.z), rrr, k, dvig);
        schar(part, sw, new Vec3(centr.x + rrr * 1.2, centr.y, centr.z), rrr, k, dvig);
        celinder(part, sw, centr, rrr, k, dvig, rrr * 7);
}


    public static void schar_osobiy(ParticleOptions part, ServerLevel sw, Vec3 centr, double rrr, int k, Dvig dvig, Vec3 form){

        for(int i = 0; i < k; i++){

            double r = Basa.rand(rrr);
            double ug = Basa.rand(Math.PI * 2);
            double ugvert = Basa.rand(Math.PI * 2);
            double h = r * Math.cos(ugvert);
            r = r * Math.sin(ugvert);
            Vec3 v = dvig.kuda(centr, new Vec3(centr.x + r * Math.sin(ug), centr.y + h, centr.z + r * Math.cos(ug)));
            sw.sendParticles(part,
                    centr.x + r * Math.sin(ug) * form.x,
                    centr.y + h * form.y,
                    centr.z + r * Math.cos(ug) * form.z,
                    0, v.x, v.y, v.z, 1);

        }}

    public static void uragan(ParticleOptions part, ServerLevel sw, Vec3 centr, double rrr, int k, Dvig dvig, UpVec up, Vec3 form, double ug_g, double ug_y, double sk_g, double sk_y){

        for(int i = 0; i < k; i++){

            double r = Basa.rand(rrr);

            double ug = Basa.rand(Math.PI * 2);

            double ugvert = Basa.rand(Math.PI * 2);

            double h = r * Math.cos(ugvert);
            r = r * Math.sin(ugvert);

            double n = (360 / ug_g);
            Vec3 v =
                   new Dvig_sum(new ArrayList<>(Arrays.asList(dvig,
            new Dvig_spiral(Math.sqrt(Math.PI / n * Math.tan(Math.PI / n)) * 2 * r / Basa.spir * sk_g * 1.5)
            )), 1)
                    .kuda(centr, new Vec3(centr.x + r * Math.sin(ug), centr.y, centr.z + r * Math.cos(ug)));

//            Basa.otpr(Math.PI / n / (1.0 / Math.tan(Math.toRadians(180 / n))) + " " + Math.sqrt(Math.PI / n / (1.0 / Math.tan(Math.toRadians(180 / n)))) * 2 * r + " " + v.length() * n);
//            Basa.otpr("sqrt(" + Math.PI + " / " + n + " * " + Math.tan(Math.PI / n) + ") * "
//                    + 2 + " * " + r + " / " + Basa.spir + " * " + sk_g + " = " +
//                    Math.sqrt(Math.PI / n * Math.tan(Math.PI / n)) * 2 * r / Basa.spir * sk_g);


            sw.sendParticles(part,
                    centr.x + r * Math.sin(ug) * form.x,
                    centr.y + h * form.y,
                    centr.z + r * Math.cos(ug) * form.z,
                    0, v.x, v.y, v.z, 1);

        }}


}
