package com.expedia.bookings.shared.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ViewTypes.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/shared/data/ViewTypes;", "", "<init>", "(Ljava/lang/String;I)V", "FLEX_OW_VIEW", "COVID_ADVISORY_BANNER", "HAWAII_MESSAGING_BANNER", "PRICING_STRUCTURE_HEADER_VIEW", "ALL_FLIGHTS_HEADER_VIEW", "LOADING_FLIGHTS_VIEW", "LOADING_FLIGHTS_HEADER_VIEW", "BEST_FLIGHT_VIEW", "FLIGHT_CELL_VIEW", "NO_CHANGE_FEES_CARD", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ViewTypes {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ViewTypes[] $VALUES;
    public static final ViewTypes FLEX_OW_VIEW = new ViewTypes("FLEX_OW_VIEW", 0);
    public static final ViewTypes COVID_ADVISORY_BANNER = new ViewTypes("COVID_ADVISORY_BANNER", 1);
    public static final ViewTypes HAWAII_MESSAGING_BANNER = new ViewTypes("HAWAII_MESSAGING_BANNER", 2);
    public static final ViewTypes PRICING_STRUCTURE_HEADER_VIEW = new ViewTypes("PRICING_STRUCTURE_HEADER_VIEW", 3);
    public static final ViewTypes ALL_FLIGHTS_HEADER_VIEW = new ViewTypes("ALL_FLIGHTS_HEADER_VIEW", 4);
    public static final ViewTypes LOADING_FLIGHTS_VIEW = new ViewTypes("LOADING_FLIGHTS_VIEW", 5);
    public static final ViewTypes LOADING_FLIGHTS_HEADER_VIEW = new ViewTypes("LOADING_FLIGHTS_HEADER_VIEW", 6);
    public static final ViewTypes BEST_FLIGHT_VIEW = new ViewTypes("BEST_FLIGHT_VIEW", 7);
    public static final ViewTypes FLIGHT_CELL_VIEW = new ViewTypes("FLIGHT_CELL_VIEW", 8);
    public static final ViewTypes NO_CHANGE_FEES_CARD = new ViewTypes("NO_CHANGE_FEES_CARD", 9);

    private static final /* synthetic */ ViewTypes[] $values() {
        return new ViewTypes[]{FLEX_OW_VIEW, COVID_ADVISORY_BANNER, HAWAII_MESSAGING_BANNER, PRICING_STRUCTURE_HEADER_VIEW, ALL_FLIGHTS_HEADER_VIEW, LOADING_FLIGHTS_VIEW, LOADING_FLIGHTS_HEADER_VIEW, BEST_FLIGHT_VIEW, FLIGHT_CELL_VIEW, NO_CHANGE_FEES_CARD};
    }

    static {
        ViewTypes[] viewTypesArr$values = $values();
        $VALUES = viewTypesArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(viewTypesArr$values);
    }

    private ViewTypes(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ViewTypes> getEntries() {
        return $ENTRIES;
    }

    public static ViewTypes valueOf(String str) {
        return (ViewTypes) Enum.valueOf(ViewTypes.class, str);
    }

    public static ViewTypes[] values() {
        return (ViewTypes[]) $VALUES.clone();
    }
}
