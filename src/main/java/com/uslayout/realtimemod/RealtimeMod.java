package com.uslayout.realtimemod;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(RealtimeMod.MOD_ID)
public class RealtimeMod {

    public static final String MOD_ID = "realtimemod";

    // 何tickごとに時刻を同期するか
    // 20ticks = 1秒。60秒ごとに同期 = 20 * 60 = 1200
    // あまり頻繁にするとsetDayTime()の呼び出しが多くなるが、
    // 1200ticksだと1分に1回なので負荷はほぼゼロ
    private static final int SYNC_INTERVAL_TICKS = 1200;
    private int tickCounter = 0;

    public RealtimeMod() {
        // Configを登録
        ModLoadingContext.get().registerConfig(
            ModConfig.Type.SERVER,
            Config.SPEC,
            "realtimemod-server.toml"
        );

        // セットアップイベントを登録
        FMLJavaModLoadingContext.get()
            .getModEventBus()
            .addListener(this::setup);

        // Forgeのイベントバスにこのクラスのイベントハンドラを登録
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void setup(final FMLCommonSetupEvent event) {
        // 現時点では特別な初期化処理は不要
    }

    /**
     * サーバーのtickごとに呼ばれる
     * SYNC_INTERVAL_TICKS ごとに TimeManager.syncTime() を呼んでリアル時刻に同期する
     */
    @SubscribeEvent
    public void onServerTick(TickEvent.ServerTickEvent event) {
        // END フェーズのみ処理 (START と END で2回呼ばれるため)
        if (event.phase != TickEvent.Phase.END) return;

        tickCounter++;
            if (tickCounter >= SYNC_INTERVAL_TICKS) {
            tickCounter = 0;
            TimeManager.syncTime(event.getServer());
        }
    }
}
