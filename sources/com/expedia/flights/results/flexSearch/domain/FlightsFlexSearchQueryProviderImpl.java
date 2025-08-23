package com.expedia.flights.results.flexSearch.domain;

import com.expedia.flights.search.FlightsSearchHandler;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FlightsJourneyCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p026ap.FlightsFlexibleDiscoverySearchQuery;

/* compiled from: FlightsFlexSearchQueryProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchQueryProviderImpl;", "Lcom/expedia/flights/results/flexSearch/domain/FlexSearchQueryProvider;", "Lap/a;", "Lcom/expedia/flights/search/FlightsSearchHandler;", "flightsSearchHandler", "<init>", "(Lcom/expedia/flights/search/FlightsSearchHandler;)V", "getFlexibleDiscoverySearchQuery", "()Lap/a;", "Lcom/expedia/flights/search/FlightsSearchHandler;", "getFlightsSearchHandler", "()Lcom/expedia/flights/search/FlightsSearchHandler;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsFlexSearchQueryProviderImpl implements FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery> {
    public static final int $stable = 8;

    @NotNull
    private final FlightsSearchHandler flightsSearchHandler;

    public FlightsFlexSearchQueryProviderImpl(@NotNull FlightsSearchHandler flightsSearchHandler) {
        Intrinsics.checkNotNullParameter(flightsSearchHandler, "flightsSearchHandler");
        this.flightsSearchHandler = flightsSearchHandler;
    }

    @NotNull
    public final FlightsSearchHandler getFlightsSearchHandler() {
        return this.flightsSearchHandler;
    }

    @Override // com.expedia.flights.results.flexSearch.domain.FlexSearchQueryProvider
    @NotNull
    public FlightsFlexibleDiscoverySearchQuery getFlexibleDiscoverySearchQuery() {
        ContextInput contextInputCreateContextInput = this.flightsSearchHandler.getContextInputProvider().createContextInput(C41063f.m123527n());
        List<FlightsJourneyCriteriaInput> journeyCriteria = this.flightsSearchHandler.getFlightSearchQueryParams().getSearchParams().getJourneyCriteria();
        FlightsSearchHandler flightsSearchHandler = this.flightsSearchHandler;
        return new FlightsFlexibleDiscoverySearchQuery(contextInputCreateContextInput, journeyCriteria, flightsSearchHandler.getFlightSearchContextInput(flightsSearchHandler.getFlightSearchQueryParams().getLegNumber()), AbstractC46506w0.INSTANCE.m146519c(this.flightsSearchHandler.getFlightSearchQueryParams().getSearchParams().getSearchPreferences()));
    }
}
