package com.expedia.flights.search.params;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSearchResultsData.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/flights/search/params/FlightsSearchResult;", "", "<init>", "()V", "SearchSuccessResult", "SearchErrorResult", "Lcom/expedia/flights/search/params/FlightsSearchResult$SearchErrorResult;", "Lcom/expedia/flights/search/params/FlightsSearchResult$SearchSuccessResult;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class FlightsSearchResult {
    public static final int $stable = 0;

    /* compiled from: FlightsSearchResultsData.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/search/params/FlightsSearchResult$SearchErrorResult;", "Lcom/expedia/flights/search/params/FlightsSearchResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SearchErrorResult extends FlightsSearchResult {
        public static final int $stable = 0;

        @NotNull
        public static final SearchErrorResult INSTANCE = new SearchErrorResult();

        private SearchErrorResult() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SearchErrorResult);
        }

        public int hashCode() {
            return -446842173;
        }

        @NotNull
        public String toString() {
            return "SearchErrorResult";
        }
    }

    /* compiled from: FlightsSearchResultsData.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/flights/search/params/FlightsSearchResult$SearchSuccessResult;", "Lcom/expedia/flights/search/params/FlightsSearchResult;", "searchResult", "Lcom/expedia/flights/search/params/FlightsSearch;", "<init>", "(Lcom/expedia/flights/search/params/FlightsSearch;)V", "getSearchResult", "()Lcom/expedia/flights/search/params/FlightsSearch;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SearchSuccessResult extends FlightsSearchResult {
        public static final int $stable = 8;

        @NotNull
        private final FlightsSearch searchResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SearchSuccessResult(@NotNull FlightsSearch searchResult) {
            super(null);
            Intrinsics.checkNotNullParameter(searchResult, "searchResult");
            this.searchResult = searchResult;
        }

        public static /* synthetic */ SearchSuccessResult copy$default(SearchSuccessResult searchSuccessResult, FlightsSearch flightsSearch, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                flightsSearch = searchSuccessResult.searchResult;
            }
            return searchSuccessResult.copy(flightsSearch);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final FlightsSearch getSearchResult() {
            return this.searchResult;
        }

        @NotNull
        public final SearchSuccessResult copy(@NotNull FlightsSearch searchResult) {
            Intrinsics.checkNotNullParameter(searchResult, "searchResult");
            return new SearchSuccessResult(searchResult);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SearchSuccessResult) && Intrinsics.m123810e(this.searchResult, ((SearchSuccessResult) other).searchResult);
        }

        @NotNull
        public final FlightsSearch getSearchResult() {
            return this.searchResult;
        }

        public int hashCode() {
            return this.searchResult.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchSuccessResult(searchResult=" + this.searchResult + ")";
        }
    }

    public /* synthetic */ FlightsSearchResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private FlightsSearchResult() {
    }
}
