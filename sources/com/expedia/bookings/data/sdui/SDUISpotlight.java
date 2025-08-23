package com.expedia.bookings.data.sdui;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SDUISpotlight.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUISpotlight;", "", "<init>", "(Ljava/lang/String;I)V", "INFO", "POSITIVE", "STANDARD", "WARNING", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUISpotlight {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUISpotlight[] $VALUES;
    public static final SDUISpotlight INFO = new SDUISpotlight("INFO", 0);
    public static final SDUISpotlight POSITIVE = new SDUISpotlight("POSITIVE", 1);
    public static final SDUISpotlight STANDARD = new SDUISpotlight("STANDARD", 2);
    public static final SDUISpotlight WARNING = new SDUISpotlight("WARNING", 3);

    private static final /* synthetic */ SDUISpotlight[] $values() {
        return new SDUISpotlight[]{INFO, POSITIVE, STANDARD, WARNING};
    }

    static {
        SDUISpotlight[] sDUISpotlightArr$values = $values();
        $VALUES = sDUISpotlightArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUISpotlightArr$values);
    }

    private SDUISpotlight(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SDUISpotlight> getEntries() {
        return $ENTRIES;
    }

    public static SDUISpotlight valueOf(String str) {
        return (SDUISpotlight) Enum.valueOf(SDUISpotlight.class, str);
    }

    public static SDUISpotlight[] values() {
        return (SDUISpotlight[]) $VALUES.clone();
    }
}
