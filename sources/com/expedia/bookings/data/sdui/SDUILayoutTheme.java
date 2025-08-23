package com.expedia.bookings.data.sdui;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SDUILayoutTheme.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUILayoutTheme;", "", "<init>", "(Ljava/lang/String;I)V", OneKeyLoyaltyFragment.DEFAULT, "ADAPTIVE", "UNKNOWN", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUILayoutTheme {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUILayoutTheme[] $VALUES;
    public static final SDUILayoutTheme DEFAULT = new SDUILayoutTheme(OneKeyLoyaltyFragment.DEFAULT, 0);
    public static final SDUILayoutTheme ADAPTIVE = new SDUILayoutTheme("ADAPTIVE", 1);
    public static final SDUILayoutTheme UNKNOWN = new SDUILayoutTheme("UNKNOWN", 2);

    private static final /* synthetic */ SDUILayoutTheme[] $values() {
        return new SDUILayoutTheme[]{DEFAULT, ADAPTIVE, UNKNOWN};
    }

    static {
        SDUILayoutTheme[] sDUILayoutThemeArr$values = $values();
        $VALUES = sDUILayoutThemeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUILayoutThemeArr$values);
    }

    private SDUILayoutTheme(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SDUILayoutTheme> getEntries() {
        return $ENTRIES;
    }

    public static SDUILayoutTheme valueOf(String str) {
        return (SDUILayoutTheme) Enum.valueOf(SDUILayoutTheme.class, str);
    }

    public static SDUILayoutTheme[] values() {
        return (SDUILayoutTheme[]) $VALUES.clone();
    }
}
