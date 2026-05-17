package com.uslayout.raaltimemod;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {

    public static final ModConfigSpec.Builder BUILDER =
        new ModConfigSpec.Builder();
    public static final ModConfigSpec SPEC;

    // タイムゾーン設定（例: "Asia/Tokyo", "UTC", "America/New_York"）
    public static final ModConfigSpec.ConfigValue<String> TIMEZONE;

    static {
        BUILDER.push("realtimemod");

        TIMEZONE = BUILDER.comment(
            "タイムゾーンを指定してください (例: Asia/Tokyo, UTC, America/New_York)"
        ).define("timezone", "Asia/Tokyo");

        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
