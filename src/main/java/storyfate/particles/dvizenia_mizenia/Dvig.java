package storyfate.particles.dvizenia_mizenia;

import net.minecraft.world.phys.Vec3;

public class Dvig {
    public UpVec vec = new UpVec();
    public double skr = 0;
    public Dvig(){}
    public Dvig(double skr){
        this.skr = skr;
        this.vec = new UpVec(1, 1, 1);
    }
    public Dvig(double skr, UpVec vec){
        this.skr = skr;
        this.vec = vec;
    }


    public Dvig(UpVec vec){
        this.vec = vec;
        this.skr = 1;
    }


    public Vec3 kuda(Vec3 centr, Vec3 mesto){
        return new Vec3(0, 0, 0);
    }
}
