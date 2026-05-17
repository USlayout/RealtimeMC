package com.uslayout.raaltimemod;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

@Mod(RealtimeMod.MOD_ID)
public class RealtimeMod {

    public static final String MOD_ID = "realtimemod";
    private static final int SYNC_INTERVAL_TICKS = 1200;
    private int tickCounter = 0;

    // ★ コンストラクタの引数が変わる
    // IEventBus → modバス（Mod固有イベント用）
    // ModContainer → Config登録などに使う
    public RealtimeMod(IEventBus modEventBus, ModContainer container) {
        // ★ Config登録: ModLoadingContext.get() ではなく container を使う
        container.registerConfig(
            ModConfig.Type.SERVER,
            Config.SPEC,
            "realtimemod-server.toml"
        );

        // ★ ゲームイベント(Tick等)はNeoForge.EVENT_BUSに addListener で登録
        NeoForge.EVENT_BUS.addListener(this::onServerTick);
    }

    // ★ イベントの型が ServerTickEvent.Post に変わる（phaseチェック不要になる）
    private void onServerTick(ServerTickEvent.Post event) {
        tickCounter++;
        if (tickCounter >= SYNC_INTERVAL_TICKS) {
            tickCounter = 0;
            TimeManager.syncTime(event.getServer());
        }
    }
}
