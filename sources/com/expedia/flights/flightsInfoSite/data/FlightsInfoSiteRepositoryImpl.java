package com.expedia.flights.flightsInfoSite.data;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.i91;
import org.jetbrains.annotations.NotNull;
import p649up.FlightsInfoSiteLoadingQuery;
import p649up.FlightsInfoSiteMessagingCardQuery;

/* compiled from: FlightsInfoSiteRepository.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteRepositoryImpl;", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteRepository;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "graphqlClient", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextProvider", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInputProvider;", Navigation.CAR_SEARCH_PARAMS, "Lma/e;", "Lup/a$b;", "fetchLoadingData", "(Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInputProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lup/b$f;", "fetchMessagingCardData", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsInfoSiteRepositoryImpl implements FlightsInfoSiteRepository {
    public static final int $stable = 8;

    @NotNull
    private final BexApiContextInputProvider contextProvider;

    @NotNull
    private final GraphQLCoroutinesClient graphqlClient;

    public FlightsInfoSiteRepositoryImpl(@NotNull GraphQLCoroutinesClient graphqlClient, @NotNull BexApiContextInputProvider contextProvider) {
        Intrinsics.checkNotNullParameter(graphqlClient, "graphqlClient");
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        this.graphqlClient = graphqlClient;
        this.contextProvider = contextProvider;
    }

    @Override // com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteRepository
    public Object fetchLoadingData(@NotNull FlightsInfoSiteQueryInputProvider flightsInfoSiteQueryInputProvider, @NotNull Continuation<? super C46469e<FlightsInfoSiteLoadingQuery.Data>> continuation) {
        FlightsInfoSiteQueryInput flightDetailsQueryInputs = FlightsInfoSiteQueryInputKt.getFlightDetailsQueryInputs(flightsInfoSiteQueryInputProvider, i91.f192829h);
        return GraphQLCoroutinesClient.DefaultImpls.query$default(this.graphqlClient, new FlightsInfoSiteLoadingQuery(this.contextProvider.getContextInput(), flightDetailsQueryInputs.getQueryState(), flightDetailsQueryInputs.getFlightsDetailCriteria(), flightDetailsQueryInputs.getFlightsDetailComponentsCriteria(), null, 16, null), null, null, continuation, 6, null);
    }

    @Override // com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteRepository
    public Object fetchMessagingCardData(@NotNull FlightsInfoSiteQueryInputProvider flightsInfoSiteQueryInputProvider, @NotNull Continuation<? super C46469e<FlightsInfoSiteMessagingCardQuery.Data>> continuation) {
        FlightsInfoSiteQueryInput flightDetailsQueryInputs = FlightsInfoSiteQueryInputKt.getFlightDetailsQueryInputs(flightsInfoSiteQueryInputProvider, i91.f192828g);
        return GraphQLCoroutinesClient.DefaultImpls.query$default(this.graphqlClient, new FlightsInfoSiteMessagingCardQuery(this.contextProvider.getContextInput(), flightDetailsQueryInputs.getQueryState(), flightDetailsQueryInputs.getFlightsDetailCriteria(), flightDetailsQueryInputs.getFlightsDetailComponentsCriteria(), AbstractC46506w0.INSTANCE.m146519c(flightsInfoSiteQueryInputProvider.getInsuranceCriteriaInput())), null, null, continuation, 6, null);
    }
}
