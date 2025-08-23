package com.expedia.android.maps.extensions.style;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MapThemeConfig.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/android/maps/extensions/style/MapThemeConfig;", "", "<init>", "(Ljava/lang/String;I)V", "AUTO", "LIGHT", "DARK", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MapThemeConfig {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MapThemeConfig[] $VALUES;
    public static final MapThemeConfig AUTO = new MapThemeConfig("AUTO", 0);
    public static final MapThemeConfig LIGHT = new MapThemeConfig("LIGHT", 1);
    public static final MapThemeConfig DARK = new MapThemeConfig("DARK", 2);

    private static final /* synthetic */ MapThemeConfig[] $values() {
        return new MapThemeConfig[]{AUTO, LIGHT, DARK};
    }

    static {
        MapThemeConfig[] mapThemeConfigArr$values = $values();
        $VALUES = mapThemeConfigArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(mapThemeConfigArr$values);
    }

    private MapThemeConfig(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<MapThemeConfig> getEntries() {
        return $ENTRIES;
    }

    public static MapThemeConfig valueOf(String str) {
        return (MapThemeConfig) Enum.valueOf(MapThemeConfig.class, str);
    }

    public static MapThemeConfig[] values() {
        return (MapThemeConfig[]) $VALUES.clone();
    }
}
