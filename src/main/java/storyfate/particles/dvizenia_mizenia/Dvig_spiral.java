package storyfate.particles.dvizenia_mizenia;

import net.minecraft.world.phys.Vec3;
import storyfate.particles.Basa;

public class Dvig_spiral extends Dvig{

    public Dvig_spiral(){super();}
    public Dvig_spiral(double skr) {
        super(skr);
    }
    public Dvig_spiral(double skr, UpVec vec){super(skr, vec);}
    public Dvig_spiral(UpVec vec){super(vec);}
    @Override
    public Vec3 kuda(Vec3 centr, Vec3 mesto) {
//
//        double r = centr.distanceTo(mesto);
//        double ug = Math.asin((mesto.x - centr.x) / r);
//        double startR = r;
//        double startH = (double) (mesto.y - centr.y);
//        double h = centr.y;
//        if (mesto.z - centr.z <= 0) {
//            if (mesto.x - centr.x <= 0) {
//                ug = Math.PI * 2 - Math.acos((mesto.z - centr.z) / r);
//            } else {
//                ug = Math.acos((mesto.z - centr.z) / r);
//            }
//        }
//
//
//
//        double y = h + startH * (r / startR);
//
//        double x2 = Math.sin(ug + 0.3) - Math.sin(ug);
//
//        double z2 = Math.cos(ug + 0.3) - Math.cos(ug);
//
//        return this.vec.vek(Basa.mnoj(new Vec3(x2, 0, z2), skr));

        double ug = Math.atan2(mesto.x - centr.x, mesto.z - centr.z);
        double tangentX = Math.cos(ug);
        double tangentZ = -Math.sin(ug);
        return this.vec.vek(Basa.mnoj(new Vec3(tangentX, 0, tangentZ).normalize(), skr));
    }
}
