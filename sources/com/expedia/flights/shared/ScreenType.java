package com.expedia.flights.shared;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ToolbarDataProvider.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/flights/shared/ScreenType;", "", "<init>", "(Ljava/lang/String;I)V", "RESULTS", "ERROR_ON_RESULTS", "DETAILS", "ERROR_ON_DETAILS", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ScreenType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ScreenType[] $VALUES;
    public static final ScreenType RESULTS = new ScreenType("RESULTS", 0);
    public static final ScreenType ERROR_ON_RESULTS = new ScreenType("ERROR_ON_RESULTS", 1);
    public static final ScreenType DETAILS = new ScreenType("DETAILS", 2);
    public static final ScreenType ERROR_ON_DETAILS = new ScreenType("ERROR_ON_DETAILS", 3);

    private static final /* synthetic */ ScreenType[] $values() {
        return new ScreenType[]{RESULTS, ERROR_ON_RESULTS, DETAILS, ERROR_ON_DETAILS};
    }

    static {
        ScreenType[] screenTypeArr$values = $values();
        $VALUES = screenTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(screenTypeArr$values);
    }

    private ScreenType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ScreenType> getEntries() {
        return $ENTRIES;
    }

    public static ScreenType valueOf(String str) {
        return (ScreenType) Enum.valueOf(ScreenType.class, str);
    }

    public static ScreenType[] values() {
        return (ScreenType[]) $VALUES.clone();
    }
}
