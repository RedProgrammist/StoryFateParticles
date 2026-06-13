package storyfate.particles.dvizenia_mizenia;

import net.minecraft.world.phys.Vec3;
import storyfate.particles.Basa;

public class UpVec {

    double mx, my, mz;
    double x, y, z;

    public UpVec(){}
    public UpVec(double x, double y, double z){
        this.x = x;
        this.y = y;
        this.z = z;

        this.mx = x;
        this.my = y;
        this.mz = z;
    }
    public UpVec(double x, double y, double z, double mx, double my, double mz){
        this.x = x;
        this.y = y;
        this.z = z;
        this.mx = mx;
        this.my = my;
        this.mz = mz;
    }

    Vec3 vek(Vec3 v){
        return new Vec3(
                v.x * (mx + Basa.rand(x - mx)),
                v.y * (my + Basa.rand(y - my)),
                v.z * (mz + Basa.rand(z - mz)));
    }
}
