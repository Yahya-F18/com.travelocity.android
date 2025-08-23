package com.expedia.flights.searchresults.domain;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchResultState.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/flights/searchresults/domain/FlightSearchResultState;", "", "Loading", "Loaded", "Error", "Lcom/expedia/flights/searchresults/domain/FlightSearchResultState$Error;", "Lcom/expedia/flights/searchresults/domain/FlightSearchResultState$Loaded;", "Lcom/expedia/flights/searchresults/domain/FlightSearchResultState$Loading;", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightSearchResultState {

    /* compiled from: FlightSearchResultState.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/searchresults/domain/FlightSearchResultState$Error;", "Lcom/expedia/flights/searchresults/domain/FlightSearchResultState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Error implements FlightSearchResultState {
        public static final int $stable = 0;

        @NotNull
        public static final Error INSTANCE = new Error();

        private Error() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Error);
        }

        public int hashCode() {
            return -1194831522;
        }

        @NotNull
        public String toString() {
            return "Error";
        }
    }

    /* compiled from: FlightSearchResultState.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/searchresults/domain/FlightSearchResultState$Loaded;", "Lcom/expedia/flights/searchresults/domain/FlightSearchResultState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Loaded implements FlightSearchResultState {
        public static final int $stable = 0;

        @NotNull
        public static final Loaded INSTANCE = new Loaded();

        private Loaded() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Loaded);
        }

        public int hashCode() {
            return 1812044655;
        }

        @NotNull
        public String toString() {
            return "Loaded";
        }
    }

    /* compiled from: FlightSearchResultState.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/searchresults/domain/FlightSearchResultState$Loading;", "Lcom/expedia/flights/searchresults/domain/FlightSearchResultState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Loading implements FlightSearchResultState {
        public static final int $stable = 0;

        @NotNull
        public static final Loading INSTANCE = new Loading();

        private Loading() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Loading);
        }

        public int hashCode() {
            return 338813714;
        }

        @NotNull
        public String toString() {
            return "Loading";
        }
    }
}
