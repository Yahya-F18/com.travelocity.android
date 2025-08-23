package com.expedia.bookings.data.sdui;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SDUIIconTheme.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIIconTheme;", "", "<init>", "(Ljava/lang/String;I)V", OneKeyLoyaltyFragment.DEFAULT, "EMPHASIS", "NEGATIVE", "POSITIVE", "UNKNOWN", "INVERSE", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIIconTheme {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUIIconTheme[] $VALUES;
    public static final SDUIIconTheme DEFAULT = new SDUIIconTheme(OneKeyLoyaltyFragment.DEFAULT, 0);
    public static final SDUIIconTheme EMPHASIS = new SDUIIconTheme("EMPHASIS", 1);
    public static final SDUIIconTheme NEGATIVE = new SDUIIconTheme("NEGATIVE", 2);
    public static final SDUIIconTheme POSITIVE = new SDUIIconTheme("POSITIVE", 3);
    public static final SDUIIconTheme UNKNOWN = new SDUIIconTheme("UNKNOWN", 4);
    public static final SDUIIconTheme INVERSE = new SDUIIconTheme("INVERSE", 5);

    private static final /* synthetic */ SDUIIconTheme[] $values() {
        return new SDUIIconTheme[]{DEFAULT, EMPHASIS, NEGATIVE, POSITIVE, UNKNOWN, INVERSE};
    }

    static {
        SDUIIconTheme[] sDUIIconThemeArr$values = $values();
        $VALUES = sDUIIconThemeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUIIconThemeArr$values);
    }

    private SDUIIconTheme(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SDUIIconTheme> getEntries() {
        return $ENTRIES;
    }

    public static SDUIIconTheme valueOf(String str) {
        return (SDUIIconTheme) Enum.valueOf(SDUIIconTheme.class, str);
    }

    public static SDUIIconTheme[] values() {
        return (SDUIIconTheme[]) $VALUES.clone();
    }
}
