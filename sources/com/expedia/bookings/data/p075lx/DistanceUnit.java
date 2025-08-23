package com.expedia.bookings.data.p075lx;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LXDistanceInfo.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/data/lx/DistanceUnit;", "", "<init>", "(Ljava/lang/String;I)V", "MILES", "KILOMETERS", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DistanceUnit {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DistanceUnit[] $VALUES;
    public static final DistanceUnit MILES = new DistanceUnit("MILES", 0);
    public static final DistanceUnit KILOMETERS = new DistanceUnit("KILOMETERS", 1);

    private static final /* synthetic */ DistanceUnit[] $values() {
        return new DistanceUnit[]{MILES, KILOMETERS};
    }

    static {
        DistanceUnit[] distanceUnitArr$values = $values();
        $VALUES = distanceUnitArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(distanceUnitArr$values);
    }

    private DistanceUnit(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<DistanceUnit> getEntries() {
        return $ENTRIES;
    }

    public static DistanceUnit valueOf(String str) {
        return (DistanceUnit) Enum.valueOf(DistanceUnit.class, str);
    }

    public static DistanceUnit[] values() {
        return (DistanceUnit[]) $VALUES.clone();
    }
}
