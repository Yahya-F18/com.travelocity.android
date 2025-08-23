package com.expedia.flights.rateDetails.dagger;

import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.flights.search.IFlightsJourneyContinuationIdGraphqlRepo;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsModule_ProvidesFlightsJourneyContinuationIdGraphqlRepoFactory */
/* loaded from: classes5.dex */
public final class C14736xbe3e8204 implements InterfaceC86007c<IFlightsJourneyContinuationIdGraphqlRepo> {
    private final InterfaceC83974a<C43325c> apolloClientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final FlightsRateDetailsModule module;
    private final InterfaceC83974a<Rx3ApolloSource> rx3ApolloSourceProvider;

    public C14736xbe3e8204(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        this.module = flightsRateDetailsModule;
        this.apolloClientProvider = interfaceC83974a;
        this.rx3ApolloSourceProvider = interfaceC83974a2;
        this.contextInputProvider = interfaceC83974a3;
    }

    public static C14736xbe3e8204 create(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        return new C14736xbe3e8204(flightsRateDetailsModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static IFlightsJourneyContinuationIdGraphqlRepo providesFlightsJourneyContinuationIdGraphqlRepo(FlightsRateDetailsModule flightsRateDetailsModule, C43325c c43325c, Rx3ApolloSource rx3ApolloSource, BexApiContextInputProvider bexApiContextInputProvider) {
        return (IFlightsJourneyContinuationIdGraphqlRepo) C86010f.m270122e(flightsRateDetailsModule.providesFlightsJourneyContinuationIdGraphqlRepo(c43325c, rx3ApolloSource, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public IFlightsJourneyContinuationIdGraphqlRepo get() {
        return providesFlightsJourneyContinuationIdGraphqlRepo(this.module, this.apolloClientProvider.get(), this.rx3ApolloSourceProvider.get(), this.contextInputProvider.get());
    }
}
