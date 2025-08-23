package com.expedia.search.performance;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SearchOperation.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/search/performance/SearchOperation;", "", "operation", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getOperation", "()Ljava/lang/String;", "LODGING_SEARCH", "LODGING_FOCUSED_SEARCH_ENTRY", "FLIGHT_SEARCH", "CAR_SEARCH", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SearchOperation {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SearchOperation[] $VALUES;

    @NotNull
    private final String operation;
    public static final SearchOperation LODGING_SEARCH = new SearchOperation("LODGING_SEARCH", 0, "LodgingSearchFormQuery");
    public static final SearchOperation LODGING_FOCUSED_SEARCH_ENTRY = new SearchOperation("LODGING_FOCUSED_SEARCH_ENTRY", 1, "LodgingFocusedSearchEntryQuery");
    public static final SearchOperation FLIGHT_SEARCH = new SearchOperation("FLIGHT_SEARCH", 2, "FlightSearchFormQuery");
    public static final SearchOperation CAR_SEARCH = new SearchOperation("CAR_SEARCH", 3, "CarSearchFormQuery");

    private static final /* synthetic */ SearchOperation[] $values() {
        return new SearchOperation[]{LODGING_SEARCH, LODGING_FOCUSED_SEARCH_ENTRY, FLIGHT_SEARCH, CAR_SEARCH};
    }

    static {
        SearchOperation[] searchOperationArr$values = $values();
        $VALUES = searchOperationArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(searchOperationArr$values);
    }

    private SearchOperation(String str, int i14, String str2) {
        this.operation = str2;
    }

    @NotNull
    public static EnumEntries<SearchOperation> getEntries() {
        return $ENTRIES;
    }

    public static SearchOperation valueOf(String str) {
        return (SearchOperation) Enum.valueOf(SearchOperation.class, str);
    }

    public static SearchOperation[] values() {
        return (SearchOperation[]) $VALUES.clone();
    }

    @NotNull
    public final String getOperation() {
        return this.operation;
    }
}
