package com.expedia.flights.searchresults.domain.action;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchResultsAction.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/flights/searchresults/domain/action/FlightSearchResultsAction;", "", "ToggleLoadingIndicator", "Lcom/expedia/flights/searchresults/domain/action/FlightSearchResultsAction$ToggleLoadingIndicator;", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightSearchResultsAction {

    /* compiled from: FlightSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/flights/searchresults/domain/action/FlightSearchResultsAction$ToggleLoadingIndicator;", "Lcom/expedia/flights/searchresults/domain/action/FlightSearchResultsAction;", "isLoading", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ToggleLoadingIndicator implements FlightSearchResultsAction {
        public static final int $stable = 0;
        private final boolean isLoading;

        public ToggleLoadingIndicator(boolean z14) {
            this.isLoading = z14;
        }

        public static /* synthetic */ ToggleLoadingIndicator copy$default(ToggleLoadingIndicator toggleLoadingIndicator, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = toggleLoadingIndicator.isLoading;
            }
            return toggleLoadingIndicator.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }

        @NotNull
        public final ToggleLoadingIndicator copy(boolean isLoading) {
            return new ToggleLoadingIndicator(isLoading);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ToggleLoadingIndicator) && this.isLoading == ((ToggleLoadingIndicator) other).isLoading;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isLoading);
        }

        public final boolean isLoading() {
            return this.isLoading;
        }

        @NotNull
        public String toString() {
            return "ToggleLoadingIndicator(isLoading=" + this.isLoading + ")";
        }
    }
}
