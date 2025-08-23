package com.expedia.flights.searchresults.domain;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FlightSearchComponentIdentifier.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/flights/searchresults/domain/FlightSearchComponentIdentifier;", "", "componentIdentifier", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "SEARCH_PLAYBACK_SECTION", "SEARCH_PLAYBACK", "SORT_FILTER_SECTION", "FLEX_GRID_SECTION", "FLEX_GRID", "SORT_FILTER", "RESULT_CONTAINER", "ONE_KEY_BANNER", "PRICE_INSIGHTS", "CUSTOMER_NOTIFICATION", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightSearchComponentIdentifier {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FlightSearchComponentIdentifier[] $VALUES;
    public static final FlightSearchComponentIdentifier SEARCH_PLAYBACK_SECTION = new FlightSearchComponentIdentifier("SEARCH_PLAYBACK_SECTION", 0, "search_playback_section");
    public static final FlightSearchComponentIdentifier SEARCH_PLAYBACK = new FlightSearchComponentIdentifier("SEARCH_PLAYBACK", 1, "search_playback");
    public static final FlightSearchComponentIdentifier SORT_FILTER_SECTION = new FlightSearchComponentIdentifier("SORT_FILTER_SECTION", 2, "sort_filters_section");
    public static final FlightSearchComponentIdentifier FLEX_GRID_SECTION = new FlightSearchComponentIdentifier("FLEX_GRID_SECTION", 3, "flight_flex_grid_section");
    public static final FlightSearchComponentIdentifier FLEX_GRID = new FlightSearchComponentIdentifier("FLEX_GRID", 4, "flight_flex_grid");
    public static final FlightSearchComponentIdentifier SORT_FILTER = new FlightSearchComponentIdentifier("SORT_FILTER", 5, "sort_filters");
    public static final FlightSearchComponentIdentifier RESULT_CONTAINER = new FlightSearchComponentIdentifier("RESULT_CONTAINER", 6, "main_section");
    public static final FlightSearchComponentIdentifier ONE_KEY_BANNER = new FlightSearchComponentIdentifier("ONE_KEY_BANNER", 7, "one_key_loyalty_banner");
    public static final FlightSearchComponentIdentifier PRICE_INSIGHTS = new FlightSearchComponentIdentifier("PRICE_INSIGHTS", 8, "price_insights_summary");
    public static final FlightSearchComponentIdentifier CUSTOMER_NOTIFICATION = new FlightSearchComponentIdentifier("CUSTOMER_NOTIFICATION", 9, "customer_notification");

    private static final /* synthetic */ FlightSearchComponentIdentifier[] $values() {
        return new FlightSearchComponentIdentifier[]{SEARCH_PLAYBACK_SECTION, SEARCH_PLAYBACK, SORT_FILTER_SECTION, FLEX_GRID_SECTION, FLEX_GRID, SORT_FILTER, RESULT_CONTAINER, ONE_KEY_BANNER, PRICE_INSIGHTS, CUSTOMER_NOTIFICATION};
    }

    static {
        FlightSearchComponentIdentifier[] flightSearchComponentIdentifierArr$values = $values();
        $VALUES = flightSearchComponentIdentifierArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(flightSearchComponentIdentifierArr$values);
    }

    private FlightSearchComponentIdentifier(String str, int i14, String str2) {
    }

    @NotNull
    public static EnumEntries<FlightSearchComponentIdentifier> getEntries() {
        return $ENTRIES;
    }

    public static FlightSearchComponentIdentifier valueOf(String str) {
        return (FlightSearchComponentIdentifier) Enum.valueOf(FlightSearchComponentIdentifier.class, str);
    }

    public static FlightSearchComponentIdentifier[] values() {
        return (FlightSearchComponentIdentifier[]) $VALUES.clone();
    }
}
