package com.expedia.bookings.services.travelgraph;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TravelGraphLOBFilters.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/services/travelgraph/TravelGraphLOBFilters;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "HOTEL_SEARCH", "HOTEL_DETAIL", "FLIGHT_SEARCH", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TravelGraphLOBFilters {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TravelGraphLOBFilters[] $VALUES;

    @NotNull
    private final String stringValue;
    public static final TravelGraphLOBFilters HOTEL_SEARCH = new TravelGraphLOBFilters("HOTEL_SEARCH", 0, "HOTEL_SEARCH");
    public static final TravelGraphLOBFilters HOTEL_DETAIL = new TravelGraphLOBFilters("HOTEL_DETAIL", 1, "HOTEL_DETAIL");
    public static final TravelGraphLOBFilters FLIGHT_SEARCH = new TravelGraphLOBFilters("FLIGHT_SEARCH", 2, "FLIGHT_SEARCH");

    private static final /* synthetic */ TravelGraphLOBFilters[] $values() {
        return new TravelGraphLOBFilters[]{HOTEL_SEARCH, HOTEL_DETAIL, FLIGHT_SEARCH};
    }

    static {
        TravelGraphLOBFilters[] travelGraphLOBFiltersArr$values = $values();
        $VALUES = travelGraphLOBFiltersArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(travelGraphLOBFiltersArr$values);
    }

    private TravelGraphLOBFilters(String str, int i14, String str2) {
        this.stringValue = str2;
    }

    @NotNull
    public static EnumEntries<TravelGraphLOBFilters> getEntries() {
        return $ENTRIES;
    }

    public static TravelGraphLOBFilters valueOf(String str) {
        return (TravelGraphLOBFilters) Enum.valueOf(TravelGraphLOBFilters.class, str);
    }

    public static TravelGraphLOBFilters[] values() {
        return (TravelGraphLOBFilters[]) $VALUES.clone();
    }

    @NotNull
    public final String getStringValue() {
        return this.stringValue;
    }
}
