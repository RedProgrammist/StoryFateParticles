package storyfate.particles;

import com.google.gson.JsonObject;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import storyfate.particles.dvizenia_mizenia.Dvig_spiral;
import storyfate.particles.dvizenia_mizenia.UpVec;

import java.util.ArrayList;
import java.util.List;

public class Basa {

    public static double spir = new Dvig_spiral(new UpVec(1, 1, 1)).kuda(new Vec3(0, 0, 0), new Vec3(1, 0, 0)).length();

    public static float getMiningSpeed(Player player, BlockState blockState, ItemStack tool) {
        float speed = tool.getDestroySpeed(blockState);

        // Учитываем зачарования
        int efficiencyLevel = EnchantmentHelper.getItemEnchantmentLevel(Enchantments.BLOCK_EFFICIENCY, tool);
        if (efficiencyLevel > 0) {
            speed += efficiencyLevel * efficiencyLevel + 1;
        }

        // Учитываем эффекты зелий
        if (player.hasEffect(MobEffects.DIG_SPEED)) {
            int hasteLevel = player.getEffect(MobEffects.DIG_SPEED).getAmplifier();
            speed *= 1.0F + (hasteLevel + 1) * 0.2F;
        }
        if (player.hasEffect(MobEffects.DIG_SLOWDOWN)) {
            int fatigueLevel = player.getEffect(MobEffects.DIG_SLOWDOWN).getAmplifier();
            float fatiguePenalty = switch (fatigueLevel) {
                case 0 -> 0.3F;
                case 1 -> 0.09F;
                case 2 -> 0.0027F;
                default -> 0.00081F;
            };
            speed *= fatiguePenalty;
        }

        // Учитываем условия окружающей среды
        if (!player.isOnGround() && !EnchantmentHelper.hasAquaAffinity(player)) {
            speed /= 5.0F;
        }

        return speed;
    }

    public static boolean ravno(BlockPos p1, BlockPos p2){
        return p1 != null && p2 != null && p1.getX() == p2.getX() && p1.getY() == p2.getY() && p1.getZ() == p2.getZ();
    }

        public static Vec3 dvig_zu(Vec3 centr, Vec3 mesto, double sk){
            return mnoj(new Vec3(centr.x - mesto.x, centr.y - mesto.y, centr.z - mesto.z).normalize(), sk);
        }
        public static Vec3 tolk(Vec3 centr, Vec3 mesto, double sk, Vec3 move){
            return dvig_zu(centr, mesto, sk).add(move);
        }

        static double dist(BlockPos b1, BlockPos b2) {
            Vec3 p1 = new Vec3(b1.getX(), (double)b1.getY(), (double)b1.getZ());
            Vec3 p2 = new Vec3(b1.getX(), (double)b1.getY(), (double)b1.getZ());
            return p1.distanceTo(p2);
        }

        public static Vec3 konwert(BlockPos bl){
            return new Vec3(bl.getX(), bl.getY(), bl.getZ());
        }

        public static BlockPos konwert(Vec3 bl){
            return new BlockPos(Math.ceil(bl.x), Math.ceil(bl.y), Math.ceil(bl.z));
        }
        public Basa() {
        }

        public static double rand(double a) {

            return Math.random() * a;
        }

        public static int intrand(int a) {

            return (int) Math.round(Math.random() * a);
        }
        public static void otpr(ServerLevel s, String mess, ChatFormatting ch){
            List<ServerPlayer> pls = s.getServer().getPlayerList().getPlayers();
            Component m = Component.literal(mess).setStyle(Style.EMPTY.withColor(ch));
            for(ServerPlayer p : pls){
                p.sendSystemMessage(m);
            }
        }

        public static void otpr(ServerLevel s, String mess, ChatFormatting ch, boolean bul){
            List<ServerPlayer> pls = s.getServer().getPlayerList().getPlayers();
            Component m = Component.literal(mess).setStyle(Style.EMPTY.withColor(ch));
            for(ServerPlayer p : pls){
                p.sendSystemMessage(m, bul);
            }
        }
    public static void otpr(String mess){
        if(Minecraft.getInstance().player == null) return;
        Minecraft.getInstance().player.sendSystemMessage(Component.literal(mess).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(intrand(16777215)))));
    }
    public static void otpr(String mess, ChatFormatting ch){
        if(Minecraft.getInstance().player == null) return;
        Minecraft.getInstance().player.sendSystemMessage(Component.literal(mess).withStyle(ch));
    }

        public static void createGlowTeam(ServerLevel serverLevel, String teamName, ChatFormatting color) {
            Scoreboard scoreboard = serverLevel.getScoreboard();
            PlayerTeam team = scoreboard.getPlayerTeam(teamName);

            if (team == null) {
                team = scoreboard.addPlayerTeam(teamName);
                team.setColor(color);
            }
        }


        public static void pochinu(Player pl){
            NonNullList<ItemStack> arm = (NonNullList<ItemStack>) pl.getArmorSlots();
            for(ItemStack a : arm){
                if (a.isDamageableItem()) {
                    a.setDamageValue(0);
                }
            }
        }

        public static double grani(double min, double max, double ch){
            return Math.max(min, Math.min(max, ch));
        }
    public static float grani(double min, double max, float ch){
        return (float) Math.max(min, Math.min(max, ch));
    }
        public static Vec3 mnoj(Vec3 napr, double sk) {
            return new Vec3(napr.x * sk, napr.y * sk, napr.z * sk);
        }

        public static ArrayList<ServerPlayer> near(Vec3 v, ServerLevel serv, double r){
            List<ServerPlayer> pls = serv.players();

            ArrayList<ServerPlayer> res = new ArrayList<>();
            for(ServerPlayer p : pls){
                if(p.position().distanceTo(v) <= r) res.add(p);
            }

            return res;
        }


        public static void summonLightning(ServerLevel world, Vec3 pos) {
            // Создаем объект молнии
            LightningBolt lightning = EntityType.LIGHTNING_BOLT.create(world);

            // Устанавливаем позицию молнии
            if (lightning != null) {
                lightning.moveTo(pos.x, pos.y, pos.z);

                // Спавним молнию в мире
                world.addFreshEntity(lightning);
            }
        }

        public static boolean estlipidor(ArrayList<ServerPlayer> pls, ServerPlayer pidor) {
            for(ServerPlayer p : pls){
                if(p.getUUID() == pidor.getUUID()){
                    return true;
                }
            }
            return false;
        }

        public static double plosk_dist(Vec3 v1, Vec3 v2){
            return new Vec3(v2.x, v1.y, v2.z).distanceTo(v1);
        }


    public static Vec3 plus(Vec3 a, Vec3 b) {
        return new Vec3(a.x + b.x, a.y + b.y, a.z + b.z);
    }

    public static Vec3 vek_round(Vec3 a, double k) {
        return new Vec3(Math.round(a.x * k) / k,Math.round(a.y * k) / k, Math.round(a.z * k) / k);
    }

    public static int isnull(double a) {
        if(a == 0) return 1;
        return 0;
    }

    public static Vec3 perpendikular(Vec3 a, double r) {
        int takt = isnull(a.x) + isnull(a.y) + isnull(a.z);
        if(takt >= 3) return new Vec3(0, 0, 0);
        Vec3 res;
        int randv = intrand(3);
        double v1 = rand(1),
                v2 = rand(1);

        if(takt > 1){
            if(a.x != 0)res = new Vec3(0, v1, v2);
            else if(a.y != 0)res = new Vec3(v1, 0, v2);
            res = new Vec3(v1, v2, 0);
            return mnoj(res.normalize(), r);
        }


        if(randv == 1) res = new Vec3(v1, v2, -(v1 * a.x + v2 * a.y) / a.z);
        else if(randv == 2) res = new Vec3(v1, -(v1 * a.x + v2 * a.z) / a.y, v2);
        else res = new Vec3(-(v1 * a.z + v2 * a.y) / a.x, v1, v2);

        return mnoj(res.normalize(), r);
    }

    public static float rg(JsonObject root, String name){
        return rg(root, name, 0);
    }
    public static float rg(CompoundTag root, String name){
        return rg(root, name, 0);
    }

    public static float rg(JsonObject root, String name, float def){
        if(root.has(name)) return root.get(name).getAsFloat();
        return def;
    }
    public static float rg(CompoundTag root, String name, float def){
        if(root.contains(name)) return root.getFloat(name);
        return def;
    }
    public static boolean rgbool(JsonObject root, String name, boolean def){
        if(root.has(name)) return root.get(name).getAsBoolean();
        return def;
    }
    public static boolean rgbool(CompoundTag root, String name, boolean def){
        if(root.contains(name)) return root.getBoolean(name);
        return def;
    }
    public static boolean rgbool(JsonObject root, String name){
        return rgbool(root, name, false);
    }
    public static int rgint(JsonObject root, String name){
        return rgint(root, name, 0);
    }
    public static int rgint(JsonObject root, String name, int def){
        if(root.has(name)) return root.get(name).getAsInt();
        return def;
    }
    public static int rgint(CompoundTag root, String name){
        return rgint(root, name, 0);
    }
    public static int rgint(CompoundTag root, String name, int def){
        if(root.contains(name)) return root.getInt(name);
        return def;
    }

    public static Vec3 okrvek(Vec3 vec, double n){
        return new Vec3(Math.round(vec.x * n) / n, Math.round(vec.y * n) / n, Math.round(vec.z * n) / n);
    }
    public static double okr(double x, double n){
        return Math.round(x * n) / n;
    }
}
