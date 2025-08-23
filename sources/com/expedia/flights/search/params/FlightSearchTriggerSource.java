package com.expedia.flights.search.params;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FlightSearchTriggerSource.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/flights/search/params/FlightSearchTriggerSource;", "", "<init>", "(Ljava/lang/String;I)V", "INITIAL_SEARCH", "SUBSEQUENT_SEARCH", "FLEX_SEARCH", "NEARBY_AIRPORT_SEARCH", "SORT_OR_FILTER", "UNSPECIFIED", "LOGIN", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightSearchTriggerSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FlightSearchTriggerSource[] $VALUES;
    public static final FlightSearchTriggerSource INITIAL_SEARCH = new FlightSearchTriggerSource("INITIAL_SEARCH", 0);
    public static final FlightSearchTriggerSource SUBSEQUENT_SEARCH = new FlightSearchTriggerSource("SUBSEQUENT_SEARCH", 1);
    public static final FlightSearchTriggerSource FLEX_SEARCH = new FlightSearchTriggerSource("FLEX_SEARCH", 2);
    public static final FlightSearchTriggerSource NEARBY_AIRPORT_SEARCH = new FlightSearchTriggerSource("NEARBY_AIRPORT_SEARCH", 3);
    public static final FlightSearchTriggerSource SORT_OR_FILTER = new FlightSearchTriggerSource("SORT_OR_FILTER", 4);
    public static final FlightSearchTriggerSource UNSPECIFIED = new FlightSearchTriggerSource("UNSPECIFIED", 5);
    public static final FlightSearchTriggerSource LOGIN = new FlightSearchTriggerSource("LOGIN", 6);

    private static final /* synthetic */ FlightSearchTriggerSource[] $values() {
        return new FlightSearchTriggerSource[]{INITIAL_SEARCH, SUBSEQUENT_SEARCH, FLEX_SEARCH, NEARBY_AIRPORT_SEARCH, SORT_OR_FILTER, UNSPECIFIED, LOGIN};
    }

    static {
        FlightSearchTriggerSource[] flightSearchTriggerSourceArr$values = $values();
        $VALUES = flightSearchTriggerSourceArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(flightSearchTriggerSourceArr$values);
    }

    private FlightSearchTriggerSource(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<FlightSearchTriggerSource> getEntries() {
        return $ENTRIES;
    }

    public static FlightSearchTriggerSource valueOf(String str) {
        return (FlightSearchTriggerSource) Enum.valueOf(FlightSearchTriggerSource.class, str);
    }

    public static FlightSearchTriggerSource[] values() {
        return (FlightSearchTriggerSource[]) $VALUES.clone();
    }
}
