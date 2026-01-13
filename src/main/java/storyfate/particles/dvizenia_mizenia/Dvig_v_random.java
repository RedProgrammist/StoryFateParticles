package storyfate.particles.dvizenia_mizenia;

import net.minecraft.world.phys.Vec3;
import storyfate.particles.Basa;

public class Dvig_v_random extends Dvig{

    public Dvig_v_random(){super();}
    public Dvig_v_random(double skr) {
        super(skr);
    }
    public Dvig_v_random(double skr, UpVec vec){super(skr, vec);}
    public Dvig_v_random(UpVec vec){super(vec);}
    @Override
    public Vec3 kuda(Vec3 centr, Vec3 mesto){
        return this.vec.vek(new Vec3(Basa.rand(skr), Basa.rand(skr), Basa.rand(skr)));
    }
}
