package com.atomy.client;

import com.atomy.Atomy;
import com.atomy.cheat.SingleplayerCheats;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Atomy.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class CheatClientEvents {
    private CheatClientEvents() {}

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft minecraft = Minecraft.getInstance();

        while (CheatKeyRegistration.OPEN_CHEAT_MENU.get().consumeClick()) {
            if (minecraft.getSingleplayerServer() != null && minecraft.player != null) {
                minecraft.setScreen(new CheatMenuScreen());
            } else if (minecraft.player != null) {
                minecraft.player.displayClientMessage(
                        Component.translatable("message.atomy.cheats_singleplayer_only"), true);
            }
        }

        SingleplayerCheats.tickSingleplayer();
    }

    @SubscribeEvent
    public static void onLogout(ClientPlayerNetworkEvent.LoggingOut event) {
        SingleplayerCheats.resetLocalState();
    }
}
