package com.expedia.flights.flightsInfoSite.data;

import aw3.InterfaceC5604i;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphqlClient;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.FlightsDetailCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p573rf.FlightsDetailsJourneySearchCriteriaQuery;

/* compiled from: FlightsMetaDeeplinkResolveRepository.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/data/FlightsMetaDeeplinkResolveRepositoryImpl;", "Lcom/expedia/flights/flightsInfoSite/data/FlightsMetaDeeplinkResolveRepository;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "graphqlClient", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextProvider", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphqlClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "", "journeyContinuationId", "Law3/i;", "Lma/e;", "Lrf/e$c;", "fetchFlightsMetaDeeplinkData", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsMetaDeeplinkResolveRepositoryImpl implements FlightsMetaDeeplinkResolveRepository {
    public static final int $stable = 8;

    @NotNull
    private final BexApiContextInputProvider contextProvider;

    @NotNull
    private final GraphqlClient graphqlClient;

    public FlightsMetaDeeplinkResolveRepositoryImpl(@NotNull GraphqlClient graphqlClient, @NotNull BexApiContextInputProvider contextProvider) {
        Intrinsics.checkNotNullParameter(graphqlClient, "graphqlClient");
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        this.graphqlClient = graphqlClient;
        this.contextProvider = contextProvider;
    }

    @Override // com.expedia.flights.flightsInfoSite.data.FlightsMetaDeeplinkResolveRepository
    public Object fetchFlightsMetaDeeplinkData(@NotNull String str, @NotNull Continuation<? super InterfaceC5604i<C46469e<FlightsDetailsJourneySearchCriteriaQuery.Data>>> continuation) {
        AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(new FlightsDetailCriteriaInput(null, null, null, null, null, str, null, null, null, null, 991, null));
        AbstractC46506w0 abstractC46506w0 = null;
        return GraphqlClient.DefaultImpls.query$default(this.graphqlClient, new FlightsDetailsJourneySearchCriteriaQuery(this.contextProvider.getContextInput(), null, abstractC46506w0M146519c, null, abstractC46506w0, 26, null), null, null, 6, null);
    }
}
