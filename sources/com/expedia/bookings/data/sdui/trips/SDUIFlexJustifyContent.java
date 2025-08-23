package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SDUITripsFlexContainer.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIFlexJustifyContent;", "", "<init>", "(Ljava/lang/String;I)V", "CENTER", "END", "SPACE_AROUND", "SPACE_BETWEEN", "START", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIFlexJustifyContent {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUIFlexJustifyContent[] $VALUES;
    public static final SDUIFlexJustifyContent CENTER = new SDUIFlexJustifyContent("CENTER", 0);
    public static final SDUIFlexJustifyContent END = new SDUIFlexJustifyContent("END", 1);
    public static final SDUIFlexJustifyContent SPACE_AROUND = new SDUIFlexJustifyContent("SPACE_AROUND", 2);
    public static final SDUIFlexJustifyContent SPACE_BETWEEN = new SDUIFlexJustifyContent("SPACE_BETWEEN", 3);
    public static final SDUIFlexJustifyContent START = new SDUIFlexJustifyContent("START", 4);

    private static final /* synthetic */ SDUIFlexJustifyContent[] $values() {
        return new SDUIFlexJustifyContent[]{CENTER, END, SPACE_AROUND, SPACE_BETWEEN, START};
    }

    static {
        SDUIFlexJustifyContent[] sDUIFlexJustifyContentArr$values = $values();
        $VALUES = sDUIFlexJustifyContentArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUIFlexJustifyContentArr$values);
    }

    private SDUIFlexJustifyContent(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SDUIFlexJustifyContent> getEntries() {
        return $ENTRIES;
    }

    public static SDUIFlexJustifyContent valueOf(String str) {
        return (SDUIFlexJustifyContent) Enum.valueOf(SDUIFlexJustifyContent.class, str);
    }

    public static SDUIFlexJustifyContent[] values() {
        return (SDUIFlexJustifyContent[]) $VALUES.clone();
    }
}
