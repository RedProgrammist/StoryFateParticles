package storyfate;


import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.CompoundTagArgument;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import storyfate.particles.Basa;
import storyfate.particles.Figura;
import storyfate.particles.dvizenia_mizenia.*;
import storyfate.particles.opt.ColorOptions;

import java.util.ArrayList;

import static storyfate.particles.Basa.rg;
import static storyfate.particles.Basa.rgint;

@Mod.EventBusSubscriber
public class CommandRegistration {

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(
                Commands.literal("ichsauge")
                        .then(Commands.argument("alles", CompoundTagArgument.compoundTag())
                        .then(Commands.argument("x", DoubleArgumentType.doubleArg())
                        .then(Commands.argument("y", DoubleArgumentType.doubleArg())
                        .then(Commands.argument("z", DoubleArgumentType.doubleArg())
                        .then(Commands.argument("rr", DoubleArgumentType.doubleArg())
                        .then(Commands.argument("k", IntegerArgumentType.integer())
                        .then(Commands.argument("mpar", CompoundTagArgument.compoundTag())
                                .executes(CommandRegistration::oblako))))))))
        );


        event.getDispatcher().register(
                Commands.literal("helfmirsaugen")
                        .executes(CommandRegistration::helf));


    }



    // Метод для команды с одним аргументом
    private static int oblako(CommandContext<CommandSourceStack> context) {

//        float r = 1, g = 1, b = 1, s = 0.1f;

        float msx, msy, msz;
        float sx = 0, sy = 0, sz = 0;

        float mcx, mcy, mcz;
        float cx = 0, cy = 0, cz = 0;

        float mrx, mry, mrz;
        float rx = 0, ry = 0, rz = 0;

        float mresx, mresy, mresz;
        float resx = 0, resy = 0, resz = 0;

        float mspx, mspy, mspz;
        float spx, spy, spz;


        Vec3 form;

        CompoundTag root = CompoundTagArgument.getCompoundTag(context, "mpar");
//         = rg(root, "");

//        r = rg(root, "r", 1);
//        g = rg(root, "g", 1);
//        b = rg(root, "b", 1);
//        s = rg(root, "s", 0.1f);


        sx = rg(root, "sx");
        sy = rg(root, "sy");
        sz = rg(root, "sz");

        msx = rg(root, "msx", sx);
        msy = rg(root, "msy", sy);
        msz = rg(root, "msz", sz);


        cx = rg(root, "cx");
        cy = rg(root, "cy");
        cz = rg(root, "cz");

        mcx = rg(root, "mcx", cx);
        mcy = rg(root, "mcy", cy);
        mcz = rg(root, "mcz", cz);


        spx = rg(root, "spx");
        spy = rg(root, "spy");
        spz = rg(root, "spz");

        mspx = rg(root, "mspx", spx);
        mspy = rg(root, "mspy", spy);
        mspz = rg(root, "mspz", spz);

        rx = rg(root, "rx");
        ry = rg(root, "ry");
        rz = rg(root, "rz");

        mrx = rg(root, "mrx", rx);
        mry = rg(root, "mry", ry);
        mrz = rg(root, "mrz", rz);


        resx = rg(root, "resx", 1);
        resy = rg(root, "resy", 1);
        resz = rg(root, "resz", 1);

        mresx = rg(root, "mresx", resx);
        mresy = rg(root, "mresy", resy);
        mresz = rg(root, "mresz", resz);

        form = new Vec3(rg(root, "formx", 1), rg(root, "formy", 1), rg(root, "formz", 1));

        ArrayList<Dvig> dvigs = new ArrayList<>();
        dvigs.add(new Dvig_v_storonu(new UpVec(sx, sy, sz, msx, msy, msz)));
        dvigs.add(new Dvig_v_centr(new UpVec(cx, cy, cz, mcx, mcy, mcz)));
        dvigs.add(new Dvig_v_random(new UpVec(rx, ry, rz, mrx, mry, mrz)));
        dvigs.add(new Dvig_spiral(new UpVec(spx, spy, spz, mspx, mspy, mspz)));

        int var = rgint(root, "var");


if(var == 0)Figura.schar_osobiy(
new ColorOptions(
        CompoundTagArgument.getCompoundTag(context, "alles")),
        context.getSource().getLevel(), new Vec3(
        DoubleArgumentType.getDouble(context, "x"),
        DoubleArgumentType.getDouble(context, "y"),
        DoubleArgumentType.getDouble(context, "z")),
        DoubleArgumentType.getDouble(context, "rr"), IntegerArgumentType.getInteger(context, "k"),
        new Dvig_sum(dvigs, new UpVec(resx, resy, resz, mresx, mresy, mresz)), form
);

else {
    CompoundTag alles = CompoundTagArgument.getCompoundTag(context, "alles");
    CompoundTag part = alles;
    float pow_g = Basa.rg(part, "pow_g"), pow_y = Basa.rg(part, "pow_y");
    float sk_g = Basa.rg(root, "sk_g", 1), sk_y = Basa.rg(root, "sk_y", 1);
    int pow_ch = Basa.rgint(part, "pow_ch", 1);

    Figura.uragan(
            new ColorOptions(alles),
            context.getSource().getLevel(), new Vec3(
                    DoubleArgumentType.getDouble(context, "x"),
                    DoubleArgumentType.getDouble(context, "y"),
                    DoubleArgumentType.getDouble(context, "z")),
            DoubleArgumentType.getDouble(context, "rr"), IntegerArgumentType.getInteger(context, "k"),
            new Dvig_sum(dvigs, 1), new UpVec(resx, resy, resz, mresx, mresy, mresz), form,
            Basa.rg(root, "ug_g", pow_g), Basa.rg(root, "ug_y", pow_y),
            sk_g / pow_ch, sk_y
    );

}


        return Command.SINGLE_SUCCESS;
    }






    private static int helf(CommandContext<CommandSourceStack> context) {

        JsonObject root = new JsonObject();
        root.addProperty("r", 1);
        root.addProperty("g", 1);
        root.addProperty("b", 1);
        root.addProperty("s", 0.1f);

        Basa.otpr(root.toString());


        return Command.SINGLE_SUCCESS;
    }



}