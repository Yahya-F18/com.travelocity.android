package com.expedia.bookings.tripplanning.searchhistory;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SearchHistoryType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/searchhistory/SearchHistoryType;", "", "<init>", "(Ljava/lang/String;I)V", "PROPERTY_DETAIL", "PROPERTY_SEARCH", "ACTIVITY_DETAIL", "ACTIVITY_SEARCH", "CAR_DETAIL", "CAR_SEARCH", "FLIGHT_DETAIL", "FLIGHT_SEARCH", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SearchHistoryType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SearchHistoryType[] $VALUES;
    public static final SearchHistoryType PROPERTY_DETAIL = new SearchHistoryType("PROPERTY_DETAIL", 0);
    public static final SearchHistoryType PROPERTY_SEARCH = new SearchHistoryType("PROPERTY_SEARCH", 1);
    public static final SearchHistoryType ACTIVITY_DETAIL = new SearchHistoryType("ACTIVITY_DETAIL", 2);
    public static final SearchHistoryType ACTIVITY_SEARCH = new SearchHistoryType("ACTIVITY_SEARCH", 3);
    public static final SearchHistoryType CAR_DETAIL = new SearchHistoryType("CAR_DETAIL", 4);
    public static final SearchHistoryType CAR_SEARCH = new SearchHistoryType("CAR_SEARCH", 5);
    public static final SearchHistoryType FLIGHT_DETAIL = new SearchHistoryType("FLIGHT_DETAIL", 6);
    public static final SearchHistoryType FLIGHT_SEARCH = new SearchHistoryType("FLIGHT_SEARCH", 7);

    private static final /* synthetic */ SearchHistoryType[] $values() {
        return new SearchHistoryType[]{PROPERTY_DETAIL, PROPERTY_SEARCH, ACTIVITY_DETAIL, ACTIVITY_SEARCH, CAR_DETAIL, CAR_SEARCH, FLIGHT_DETAIL, FLIGHT_SEARCH};
    }

    static {
        SearchHistoryType[] searchHistoryTypeArr$values = $values();
        $VALUES = searchHistoryTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(searchHistoryTypeArr$values);
    }

    private SearchHistoryType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SearchHistoryType> getEntries() {
        return $ENTRIES;
    }

    public static SearchHistoryType valueOf(String str) {
        return (SearchHistoryType) Enum.valueOf(SearchHistoryType.class, str);
    }

    public static SearchHistoryType[] values() {
        return (SearchHistoryType[]) $VALUES.clone();
    }
}
