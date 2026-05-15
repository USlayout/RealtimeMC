package com.uslayout.realtimemod;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.GameRules;

public class TimeManager {

    /**
     * リアル時刻 → マイクラticks に変換して、全ワールドに適用する
     *
     * マイクラの時間対応:
     *   0     = 6:00  (日の出)
     *   6000  = 12:00 (昼)
     *   12000 = 18:00 (夕方)
     *   18000 = 0:00  (深夜)
     *   24000 = 6:00  (翌日の日の出) ※0と同じ
     */
    public static void syncTime(MinecraftServer server) {
        // Configからタイムゾーン取得
        String tzId = Config.TIMEZONE.get();
        ZoneId zone;
        try {
            zone = ZoneId.of(tzId);
        } catch (Exception e) {
            zone = ZoneId.of("UTC"); // 不正な値ならUTCにフォールバック
        }

        ZonedDateTime now = ZonedDateTime.now(zone);

        // 現在時刻を「今日の0:00からの秒数」に変換
        int hour = now.getHour();
        int minute = now.getMinute();
        int second = now.getSecond();
        int totalSeconds = hour * 3600 + minute * 60 + second;
        // 1日 = 86400秒

        // リアル時刻 → マイクラticks の計算
        // マイクラの0tick = 6:00 なので、6時間分(21600秒)ずらす
        // ticks = ((totalSeconds - 21600 + 86400) % 86400) * 24000 / 86400
        long offsetSeconds = (totalSeconds - 21600 + 86400) % 86400;
        long minecraftTicks = (offsetSeconds * 24000L) / 86400L;

        // 全ディメンション(overworld, nether, endなど)に適用
        for (ServerLevel level : server.getAllLevels()) {
            // 自動昼夜サイクルを止める (これをしないとMinecraftが勝手に時間を進める)
            level
                .getGameRules()
                .getRule(GameRules.RULE_DAYLIGHT)
                .set(false, server);

            // 時間をセット
            // setDayTime() は0〜Long.MAX_VALUEを受け取り、24000で割った余りが表示時刻になる
            // ただし「日数カウント」を維持するため、現在の日数に今日のtickを足す
            long currentDay = level.getDayTime() / 24000L; // 現在の経過日数
            level.setDayTime(currentDay * 24000L + minecraftTicks);
        }
    }
}
