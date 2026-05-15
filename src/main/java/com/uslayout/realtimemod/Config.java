package com.uslayout.realtimemod;

import net.minecraftforge.common.ForgeConfigSpec;

public class Config {

    public static final ForgeConfigSpec.Builder BUILDER =
        new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    // タイムゾーン設定（例: "Asia/Tokyo", "UTC", "America/New_York"）
    public static final ForgeConfigSpec.ConfigValue<String> TIMEZONE;

    static {
        BUILDER.push("realtimemod");

        TIMEZONE = BUILDER.comment(
            "タイムゾーンを指定してください (例: Asia/Tokyo, UTC, America/New_York)"
        ).define("timezone", "Asia/Tokyo");

        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
