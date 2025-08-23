package com.expedia.bookings.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SearchType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/data/SearchType;", "", "<init>", "(Ljava/lang/String;I)V", "AIRPORT", "ADDRESS", "ATTRACTION", "CITY", "FREEFORM", "HOTEL", "METROCODE", "METROSTATION", "MULTICITY", "MULTIREGION", "MY_LOCATION", "NEIGHBORHOOD", "POI", "TRAINSTATION", "VISIBLE_MAP_AREA", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SearchType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SearchType[] $VALUES;
    public static final SearchType AIRPORT = new SearchType("AIRPORT", 0);
    public static final SearchType ADDRESS = new SearchType("ADDRESS", 1);
    public static final SearchType ATTRACTION = new SearchType("ATTRACTION", 2);
    public static final SearchType CITY = new SearchType("CITY", 3);
    public static final SearchType FREEFORM = new SearchType("FREEFORM", 4);
    public static final SearchType HOTEL = new SearchType("HOTEL", 5);
    public static final SearchType METROCODE = new SearchType("METROCODE", 6);
    public static final SearchType METROSTATION = new SearchType("METROSTATION", 7);
    public static final SearchType MULTICITY = new SearchType("MULTICITY", 8);
    public static final SearchType MULTIREGION = new SearchType("MULTIREGION", 9);
    public static final SearchType MY_LOCATION = new SearchType("MY_LOCATION", 10);
    public static final SearchType NEIGHBORHOOD = new SearchType("NEIGHBORHOOD", 11);
    public static final SearchType POI = new SearchType("POI", 12);
    public static final SearchType TRAINSTATION = new SearchType("TRAINSTATION", 13);
    public static final SearchType VISIBLE_MAP_AREA = new SearchType("VISIBLE_MAP_AREA", 14);

    private static final /* synthetic */ SearchType[] $values() {
        return new SearchType[]{AIRPORT, ADDRESS, ATTRACTION, CITY, FREEFORM, HOTEL, METROCODE, METROSTATION, MULTICITY, MULTIREGION, MY_LOCATION, NEIGHBORHOOD, POI, TRAINSTATION, VISIBLE_MAP_AREA};
    }

    static {
        SearchType[] searchTypeArr$values = $values();
        $VALUES = searchTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(searchTypeArr$values);
    }

    private SearchType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SearchType> getEntries() {
        return $ENTRIES;
    }

    public static SearchType valueOf(String str) {
        return (SearchType) Enum.valueOf(SearchType.class, str);
    }

    public static SearchType[] values() {
        return (SearchType[]) $VALUES.clone();
    }
}
