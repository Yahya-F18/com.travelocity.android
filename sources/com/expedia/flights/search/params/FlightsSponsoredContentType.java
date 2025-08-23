package com.expedia.flights.search.params;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FlightsSearchResultsData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/flights/search/params/FlightsSponsoredContentType;", "", "<init>", "(Ljava/lang/String;I)V", "BRL", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsSponsoredContentType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FlightsSponsoredContentType[] $VALUES;
    public static final FlightsSponsoredContentType BRL = new FlightsSponsoredContentType("BRL", 0);

    private static final /* synthetic */ FlightsSponsoredContentType[] $values() {
        return new FlightsSponsoredContentType[]{BRL};
    }

    static {
        FlightsSponsoredContentType[] flightsSponsoredContentTypeArr$values = $values();
        $VALUES = flightsSponsoredContentTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(flightsSponsoredContentTypeArr$values);
    }

    private FlightsSponsoredContentType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<FlightsSponsoredContentType> getEntries() {
        return $ENTRIES;
    }

    public static FlightsSponsoredContentType valueOf(String str) {
        return (FlightsSponsoredContentType) Enum.valueOf(FlightsSponsoredContentType.class, str);
    }

    public static FlightsSponsoredContentType[] values() {
        return (FlightsSponsoredContentType[]) $VALUES.clone();
    }
}
