package com.expedia.search;

import com.expedia.bookings.utils.Constants;
import com.expedia.cars.analytics.Analytics;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SearchFormLOB.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/search/SearchFormLOB;", "", "<init>", "(Ljava/lang/String;I)V", Constants.LODGING_LOB_SURVEY, "FLIGHTS", Constants.PACKAGES_LOB_SURVEY, Analytics.CARS_LOB, "ACTIVITIES", "CRUISE", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SearchFormLOB {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SearchFormLOB[] $VALUES;
    public static final SearchFormLOB LODGING = new SearchFormLOB(Constants.LODGING_LOB_SURVEY, 0);
    public static final SearchFormLOB FLIGHTS = new SearchFormLOB("FLIGHTS", 1);
    public static final SearchFormLOB PACKAGES = new SearchFormLOB(Constants.PACKAGES_LOB_SURVEY, 2);
    public static final SearchFormLOB CARS = new SearchFormLOB(Analytics.CARS_LOB, 3);
    public static final SearchFormLOB ACTIVITIES = new SearchFormLOB("ACTIVITIES", 4);
    public static final SearchFormLOB CRUISE = new SearchFormLOB("CRUISE", 5);

    private static final /* synthetic */ SearchFormLOB[] $values() {
        return new SearchFormLOB[]{LODGING, FLIGHTS, PACKAGES, CARS, ACTIVITIES, CRUISE};
    }

    static {
        SearchFormLOB[] searchFormLOBArr$values = $values();
        $VALUES = searchFormLOBArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(searchFormLOBArr$values);
    }

    private SearchFormLOB(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SearchFormLOB> getEntries() {
        return $ENTRIES;
    }

    public static SearchFormLOB valueOf(String str) {
        return (SearchFormLOB) Enum.valueOf(SearchFormLOB.class, str);
    }

    public static SearchFormLOB[] values() {
        return (SearchFormLOB[]) $VALUES.clone();
    }
}
