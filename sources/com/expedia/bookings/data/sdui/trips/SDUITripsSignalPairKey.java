package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SDUITripsEmitSignal.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalPairKey;", "", "<init>", "(Ljava/lang/String;I)V", "PRIMARY", "SECONDARY", "STATUS", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsSignalPairKey {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUITripsSignalPairKey[] $VALUES;
    public static final SDUITripsSignalPairKey PRIMARY = new SDUITripsSignalPairKey("PRIMARY", 0);
    public static final SDUITripsSignalPairKey SECONDARY = new SDUITripsSignalPairKey("SECONDARY", 1);
    public static final SDUITripsSignalPairKey STATUS = new SDUITripsSignalPairKey("STATUS", 2);

    private static final /* synthetic */ SDUITripsSignalPairKey[] $values() {
        return new SDUITripsSignalPairKey[]{PRIMARY, SECONDARY, STATUS};
    }

    static {
        SDUITripsSignalPairKey[] sDUITripsSignalPairKeyArr$values = $values();
        $VALUES = sDUITripsSignalPairKeyArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUITripsSignalPairKeyArr$values);
    }

    private SDUITripsSignalPairKey(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SDUITripsSignalPairKey> getEntries() {
        return $ENTRIES;
    }

    public static SDUITripsSignalPairKey valueOf(String str) {
        return (SDUITripsSignalPairKey) Enum.valueOf(SDUITripsSignalPairKey.class, str);
    }

    public static SDUITripsSignalPairKey[] values() {
        return (SDUITripsSignalPairKey[]) $VALUES.clone();
    }
}
