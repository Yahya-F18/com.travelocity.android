package com.expedia.bookings.data.sdui;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SDUIContainerTheme.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIContainerTheme;", "", "<init>", "(Ljava/lang/String;I)V", OneKeyLoyaltyFragment.DEFAULT, "IMPORTANT", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIContainerTheme {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUIContainerTheme[] $VALUES;
    public static final SDUIContainerTheme DEFAULT = new SDUIContainerTheme(OneKeyLoyaltyFragment.DEFAULT, 0);
    public static final SDUIContainerTheme IMPORTANT = new SDUIContainerTheme("IMPORTANT", 1);

    private static final /* synthetic */ SDUIContainerTheme[] $values() {
        return new SDUIContainerTheme[]{DEFAULT, IMPORTANT};
    }

    static {
        SDUIContainerTheme[] sDUIContainerThemeArr$values = $values();
        $VALUES = sDUIContainerThemeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUIContainerThemeArr$values);
    }

    private SDUIContainerTheme(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SDUIContainerTheme> getEntries() {
        return $ENTRIES;
    }

    public static SDUIContainerTheme valueOf(String str) {
        return (SDUIContainerTheme) Enum.valueOf(SDUIContainerTheme.class, str);
    }

    public static SDUIContainerTheme[] values() {
        return (SDUIContainerTheme[]) $VALUES.clone();
    }
}
