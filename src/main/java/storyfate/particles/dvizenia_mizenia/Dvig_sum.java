package storyfate.particles.dvizenia_mizenia;

import net.minecraft.world.phys.Vec3;
import storyfate.particles.Basa;

import java.util.ArrayList;

public class Dvig_sum extends Dvig{

    ArrayList<Dvig> dvigs = new ArrayList<>();

    public Dvig_sum(ArrayList<Dvig> dvigs) {
        super();
        this.dvigs = dvigs;
    }
    public Dvig_sum(ArrayList<Dvig> dvigs, double skr) {
        super(skr);
        this.dvigs = dvigs;
    }
    public Dvig_sum(ArrayList<Dvig> dvigs, double skr, UpVec vec){
        super(skr, vec);
        this.dvigs = dvigs;
    }
    public Dvig_sum(ArrayList<Dvig> dvigs, UpVec vec){
        super(vec);
        this.dvigs = dvigs;
    }
    @Override
    public Vec3 kuda(Vec3 centr, Vec3 mesto){

        double x = 0, y = 0, z = 0;
        for(Dvig dv : dvigs){
            Vec3 res = dv.kuda(centr, mesto);
            x += res.x;
            y += res.y;
            z += res.z;
        }

        return vec.vek(Basa.mnoj(new Vec3(x, y, z), skr));
    }
}
