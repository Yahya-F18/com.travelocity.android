package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SDUITripsFlexContainer.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIFlexAlignItems;", "", "<init>", "(Ljava/lang/String;I)V", "CENTER", "END", "START", "STRETCH", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIFlexAlignItems {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUIFlexAlignItems[] $VALUES;
    public static final SDUIFlexAlignItems CENTER = new SDUIFlexAlignItems("CENTER", 0);
    public static final SDUIFlexAlignItems END = new SDUIFlexAlignItems("END", 1);
    public static final SDUIFlexAlignItems START = new SDUIFlexAlignItems("START", 2);
    public static final SDUIFlexAlignItems STRETCH = new SDUIFlexAlignItems("STRETCH", 3);

    private static final /* synthetic */ SDUIFlexAlignItems[] $values() {
        return new SDUIFlexAlignItems[]{CENTER, END, START, STRETCH};
    }

    static {
        SDUIFlexAlignItems[] sDUIFlexAlignItemsArr$values = $values();
        $VALUES = sDUIFlexAlignItemsArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUIFlexAlignItemsArr$values);
    }

    private SDUIFlexAlignItems(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SDUIFlexAlignItems> getEntries() {
        return $ENTRIES;
    }

    public static SDUIFlexAlignItems valueOf(String str) {
        return (SDUIFlexAlignItems) Enum.valueOf(SDUIFlexAlignItems.class, str);
    }

    public static SDUIFlexAlignItems[] values() {
        return (SDUIFlexAlignItems[]) $VALUES.clone();
    }
}
