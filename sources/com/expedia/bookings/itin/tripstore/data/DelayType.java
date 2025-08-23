package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripFolder.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/DelayType;", "", "<init>", "(Ljava/lang/String;I)V", "SEVERE", "MEDIUM", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DelayType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DelayType[] $VALUES;
    public static final DelayType SEVERE = new DelayType("SEVERE", 0);
    public static final DelayType MEDIUM = new DelayType("MEDIUM", 1);

    private static final /* synthetic */ DelayType[] $values() {
        return new DelayType[]{SEVERE, MEDIUM};
    }

    static {
        DelayType[] delayTypeArr$values = $values();
        $VALUES = delayTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(delayTypeArr$values);
    }

    private DelayType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<DelayType> getEntries() {
        return $ENTRIES;
    }

    public static DelayType valueOf(String str) {
        return (DelayType) Enum.valueOf(DelayType.class, str);
    }

    public static DelayType[] values() {
        return (DelayType[]) $VALUES.clone();
    }
}
