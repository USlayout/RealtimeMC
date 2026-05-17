package com.uslayout.raaltimemod;

import net.minecraft.stats.Stats;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.level.SleepFinishedTimeEvent;

// ★ bus指定を消す（自動判別されるので不要）
@EventBusSubscriber(modid = RealtimeMod.MOD_ID)
public class SleepManager {

    @SubscribeEvent
    public static void onSleepFinished(SleepFinishedTimeEvent event) {
        event.setTimeAddition(0);

        event
            .getLevel()
            .players()
            .forEach(player -> {
                if (player instanceof Player p) {
                    p.resetStat(Stats.CUSTOM.get(Stats.TIME_SINCE_REST));
                }
            });
    }
}
