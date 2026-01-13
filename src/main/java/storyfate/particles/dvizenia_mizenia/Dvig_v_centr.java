package storyfate.particles.dvizenia_mizenia;

import net.minecraft.world.phys.Vec3;
import storyfate.particles.Basa;

public class Dvig_v_centr extends Dvig{

    public Dvig_v_centr(){super();}
    public Dvig_v_centr(double skr) {
        super(skr);
    }
    public Dvig_v_centr(double skr, UpVec vec){super(skr, vec);}
    public Dvig_v_centr(UpVec vec){super(vec);}
    @Override
    public Vec3 kuda(Vec3 centr, Vec3 mesto){
        return this.vec.vek(Basa.dvig_zu(centr, mesto, skr));
    }
}
