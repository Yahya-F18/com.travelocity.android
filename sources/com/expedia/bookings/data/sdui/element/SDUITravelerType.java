package com.expedia.bookings.data.sdui.element;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SDUITravelerSelector.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/element/SDUITravelerType;", "", "<init>", "(Ljava/lang/String;I)V", "ADULT", "CHILD", "INFANT", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITravelerType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUITravelerType[] $VALUES;
    public static final SDUITravelerType ADULT = new SDUITravelerType("ADULT", 0);
    public static final SDUITravelerType CHILD = new SDUITravelerType("CHILD", 1);
    public static final SDUITravelerType INFANT = new SDUITravelerType("INFANT", 2);

    private static final /* synthetic */ SDUITravelerType[] $values() {
        return new SDUITravelerType[]{ADULT, CHILD, INFANT};
    }

    static {
        SDUITravelerType[] sDUITravelerTypeArr$values = $values();
        $VALUES = sDUITravelerTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUITravelerTypeArr$values);
    }

    private SDUITravelerType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SDUITravelerType> getEntries() {
        return $ENTRIES;
    }

    public static SDUITravelerType valueOf(String str) {
        return (SDUITravelerType) Enum.valueOf(SDUITravelerType.class, str);
    }

    public static SDUITravelerType[] values() {
        return (SDUITravelerType[]) $VALUES.clone();
    }
}
