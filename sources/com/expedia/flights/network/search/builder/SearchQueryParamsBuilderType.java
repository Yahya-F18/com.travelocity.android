package com.expedia.flights.network.search.builder;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FlightsSearchParamsBuilder.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilderType;", "", "<init>", "(Ljava/lang/String;I)V", "FlightsSearch", "CodeShare", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SearchQueryParamsBuilderType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SearchQueryParamsBuilderType[] $VALUES;
    public static final SearchQueryParamsBuilderType FlightsSearch = new SearchQueryParamsBuilderType("FlightsSearch", 0);
    public static final SearchQueryParamsBuilderType CodeShare = new SearchQueryParamsBuilderType("CodeShare", 1);

    private static final /* synthetic */ SearchQueryParamsBuilderType[] $values() {
        return new SearchQueryParamsBuilderType[]{FlightsSearch, CodeShare};
    }

    static {
        SearchQueryParamsBuilderType[] searchQueryParamsBuilderTypeArr$values = $values();
        $VALUES = searchQueryParamsBuilderTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(searchQueryParamsBuilderTypeArr$values);
    }

    private SearchQueryParamsBuilderType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SearchQueryParamsBuilderType> getEntries() {
        return $ENTRIES;
    }

    public static SearchQueryParamsBuilderType valueOf(String str) {
        return (SearchQueryParamsBuilderType) Enum.valueOf(SearchQueryParamsBuilderType.class, str);
    }

    public static SearchQueryParamsBuilderType[] values() {
        return (SearchQueryParamsBuilderType[]) $VALUES.clone();
    }
}
