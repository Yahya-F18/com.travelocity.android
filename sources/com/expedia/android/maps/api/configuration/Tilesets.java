package com.expedia.android.maps.api.configuration;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGMapTileServerConfiguration.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/android/maps/api/configuration/Tilesets;", "", "<init>", "(Ljava/lang/String;I)V", "BASIC", "MAB", "POIS", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class Tilesets {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Tilesets[] $VALUES;
    public static final Tilesets BASIC = new Tilesets("BASIC", 0);
    public static final Tilesets MAB = new Tilesets("MAB", 1);
    public static final Tilesets POIS = new Tilesets("POIS", 2);

    private static final /* synthetic */ Tilesets[] $values() {
        return new Tilesets[]{BASIC, MAB, POIS};
    }

    static {
        Tilesets[] tilesetsArr$values = $values();
        $VALUES = tilesetsArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(tilesetsArr$values);
    }

    private Tilesets(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<Tilesets> getEntries() {
        return $ENTRIES;
    }

    public static Tilesets valueOf(String str) {
        return (Tilesets) Enum.valueOf(Tilesets.class, str);
    }

    public static Tilesets[] values() {
        return (Tilesets[]) $VALUES.clone();
    }
}
