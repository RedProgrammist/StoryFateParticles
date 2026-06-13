package storyfate;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.ServerChatEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;
@Mod.EventBusSubscriber(modid = SFparticles.MODID)
public class ChatMyNick {



    @SubscribeEvent
    public static void onServerChat(ServerChatEvent.Submitted event) {
        event.setCanceled(true);
        ServerPlayer player = event.getPlayer();
        String username = event.getUsername();
        String message = event.getMessage().getString();
        Component m = Component.literal(message).setStyle(Style.EMPTY.withColor(ChatFormatting.WHITE));
        List<ServerPlayer> pls = player.getServer().getPlayerList().getPlayers();
        Component component = Component.literal("[Филл] ").setStyle(Style.EMPTY.withColor(TextColor.fromRgb(0xFC3003))).copy().append(m);
        for(ServerPlayer p : pls){
            p.sendSystemMessage(component);
        }

    }

}