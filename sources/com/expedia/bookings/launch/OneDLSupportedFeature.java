package com.expedia.bookings.launch;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OneDLSupportedFeature.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/launch/OneDLSupportedFeature;", "", "<init>", "(Ljava/lang/String;I)V", "LAST_MINUTE_WEEKEND_IN", "HOTEL_OF_THE_YEAR", "BLACK_FRIDAY_LTO_HOME", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class OneDLSupportedFeature {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OneDLSupportedFeature[] $VALUES;
    public static final OneDLSupportedFeature LAST_MINUTE_WEEKEND_IN = new OneDLSupportedFeature("LAST_MINUTE_WEEKEND_IN", 0);
    public static final OneDLSupportedFeature HOTEL_OF_THE_YEAR = new OneDLSupportedFeature("HOTEL_OF_THE_YEAR", 1);
    public static final OneDLSupportedFeature BLACK_FRIDAY_LTO_HOME = new OneDLSupportedFeature("BLACK_FRIDAY_LTO_HOME", 2);

    private static final /* synthetic */ OneDLSupportedFeature[] $values() {
        return new OneDLSupportedFeature[]{LAST_MINUTE_WEEKEND_IN, HOTEL_OF_THE_YEAR, BLACK_FRIDAY_LTO_HOME};
    }

    static {
        OneDLSupportedFeature[] oneDLSupportedFeatureArr$values = $values();
        $VALUES = oneDLSupportedFeatureArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(oneDLSupportedFeatureArr$values);
    }

    private OneDLSupportedFeature(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<OneDLSupportedFeature> getEntries() {
        return $ENTRIES;
    }

    public static OneDLSupportedFeature valueOf(String str) {
        return (OneDLSupportedFeature) Enum.valueOf(OneDLSupportedFeature.class, str);
    }

    public static OneDLSupportedFeature[] values() {
        return (OneDLSupportedFeature[]) $VALUES.clone();
    }
}
