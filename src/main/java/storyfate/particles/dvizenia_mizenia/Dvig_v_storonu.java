package storyfate.particles.dvizenia_mizenia;

import net.minecraft.world.phys.Vec3;

public class Dvig_v_storonu  extends Dvig{

    public Dvig_v_storonu(){super();}
    public Dvig_v_storonu(double skr) {
        super(skr);
    }
    public Dvig_v_storonu(double skr, UpVec vec){super(skr, vec);}
    public Dvig_v_storonu(UpVec vec){super(vec);}
    @Override
    public Vec3 kuda(Vec3 centr, Vec3 mesto){
        return vec.vek(new Vec3(skr, skr, skr));
    }
}

