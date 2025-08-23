package com.expedia.bookings.itin.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ItinScreenNameProvider.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/ScreenView;", "", "<init>", "(Ljava/lang/String;I)V", "DETAILS", "MANAGEBOOKING", "PRICING_AND_REWARDS", "UNKNOWN", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ScreenView {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ScreenView[] $VALUES;
    public static final ScreenView DETAILS = new ScreenView("DETAILS", 0);
    public static final ScreenView MANAGEBOOKING = new ScreenView("MANAGEBOOKING", 1);
    public static final ScreenView PRICING_AND_REWARDS = new ScreenView("PRICING_AND_REWARDS", 2);
    public static final ScreenView UNKNOWN = new ScreenView("UNKNOWN", 3);

    private static final /* synthetic */ ScreenView[] $values() {
        return new ScreenView[]{DETAILS, MANAGEBOOKING, PRICING_AND_REWARDS, UNKNOWN};
    }

    static {
        ScreenView[] screenViewArr$values = $values();
        $VALUES = screenViewArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(screenViewArr$values);
    }

    private ScreenView(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ScreenView> getEntries() {
        return $ENTRIES;
    }

    public static ScreenView valueOf(String str) {
        return (ScreenView) Enum.valueOf(ScreenView.class, str);
    }

    public static ScreenView[] values() {
        return (ScreenView[]) $VALUES.clone();
    }
}
