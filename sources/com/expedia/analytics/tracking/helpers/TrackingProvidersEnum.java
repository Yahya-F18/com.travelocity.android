package com.expedia.analytics.tracking.helpers;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TrackingProvidersEnum.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/analytics/tracking/helpers/TrackingProvidersEnum;", "", "<init>", "(Ljava/lang/String;I)V", "UISPrime", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TrackingProvidersEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TrackingProvidersEnum[] $VALUES;
    public static final TrackingProvidersEnum UISPrime = new TrackingProvidersEnum("UISPrime", 0);

    private static final /* synthetic */ TrackingProvidersEnum[] $values() {
        return new TrackingProvidersEnum[]{UISPrime};
    }

    static {
        TrackingProvidersEnum[] trackingProvidersEnumArr$values = $values();
        $VALUES = trackingProvidersEnumArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(trackingProvidersEnumArr$values);
    }

    private TrackingProvidersEnum(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<TrackingProvidersEnum> getEntries() {
        return $ENTRIES;
    }

    public static TrackingProvidersEnum valueOf(String str) {
        return (TrackingProvidersEnum) Enum.valueOf(TrackingProvidersEnum.class, str);
    }

    public static TrackingProvidersEnum[] values() {
        return (TrackingProvidersEnum[]) $VALUES.clone();
    }
}
