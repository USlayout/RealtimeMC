package com.uslayout.realtimemod;

import net.minecraft.stats.Stats;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.level.SleepFinishedTimeEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = RealtimeMod.MOD_ID)
public class SleepManager {

    /**
     * プレイヤーが朝まで寝たとき(skip night)に呼ばれるイベント
     * → 時間スキップをキャンセルし、ファントム対策だけ付与する
     */
    @SubscribeEvent
    public static void onSleepFinished(SleepFinishedTimeEvent event) {
        // 時間を変更させない
        // SleepFinishedTimeEvent はデフォルトで朝(0)にセットしようとするが、
        // newTime を現在の時間のまま返すことでスキップを無効化できる
        if (!(event.getLevel() instanceof ServerLevel level)) return;

        event.setTimeAddition(0); // 時間加算を0にする = 時間スキップしない

        // ファントム対策: 全プレイヤーの「寝てない日数」カウンターをリセット
        // Minecraftは Stats.CUSTOM / Stats.TIME_SINCE_REST でファントムの出現を管理している
        level.players().forEach(player -> {
            Player p = (Player) player;
            p.resetStat(Stats.CUSTOM.get(Stats.TIME_SINCE_REST));
        });
    }
}
