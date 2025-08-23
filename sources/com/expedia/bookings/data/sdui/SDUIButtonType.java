package com.expedia.bookings.data.sdui;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SDUIButtonType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIButtonType;", "", "<init>", "(Ljava/lang/String;I)V", "PRIMARY", "SECONDARY", "TERTIARY", "OVERLAY", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIButtonType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUIButtonType[] $VALUES;
    public static final SDUIButtonType PRIMARY = new SDUIButtonType("PRIMARY", 0);
    public static final SDUIButtonType SECONDARY = new SDUIButtonType("SECONDARY", 1);
    public static final SDUIButtonType TERTIARY = new SDUIButtonType("TERTIARY", 2);
    public static final SDUIButtonType OVERLAY = new SDUIButtonType("OVERLAY", 3);

    private static final /* synthetic */ SDUIButtonType[] $values() {
        return new SDUIButtonType[]{PRIMARY, SECONDARY, TERTIARY, OVERLAY};
    }

    static {
        SDUIButtonType[] sDUIButtonTypeArr$values = $values();
        $VALUES = sDUIButtonTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUIButtonTypeArr$values);
    }

    private SDUIButtonType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SDUIButtonType> getEntries() {
        return $ENTRIES;
    }

    public static SDUIButtonType valueOf(String str) {
        return (SDUIButtonType) Enum.valueOf(SDUIButtonType.class, str);
    }

    public static SDUIButtonType[] values() {
        return (SDUIButtonType[]) $VALUES.clone();
    }
}
