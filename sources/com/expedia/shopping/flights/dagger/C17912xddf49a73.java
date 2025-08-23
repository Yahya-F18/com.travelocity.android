package com.expedia.shopping.flights.dagger;

import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.flights.search.IFlightsJourneyContinuationIdGraphqlRepo;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_ProvidesFlightsJourneyContinuationIdGraphqlRepoFactory */
/* loaded from: classes6.dex */
public final class C17912xddf49a73 implements InterfaceC86007c<IFlightsJourneyContinuationIdGraphqlRepo> {
    private final InterfaceC83974a<C43325c> apolloClientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final FlightModule module;
    private final InterfaceC83974a<Rx3ApolloSource> rx3ApolloSourceProvider;

    public C17912xddf49a73(FlightModule flightModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        this.module = flightModule;
        this.apolloClientProvider = interfaceC83974a;
        this.rx3ApolloSourceProvider = interfaceC83974a2;
        this.contextInputProvider = interfaceC83974a3;
    }

    public static C17912xddf49a73 create(FlightModule flightModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        return new C17912xddf49a73(flightModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static IFlightsJourneyContinuationIdGraphqlRepo providesFlightsJourneyContinuationIdGraphqlRepo(FlightModule flightModule, C43325c c43325c, Rx3ApolloSource rx3ApolloSource, BexApiContextInputProvider bexApiContextInputProvider) {
        return (IFlightsJourneyContinuationIdGraphqlRepo) C86010f.m270122e(flightModule.providesFlightsJourneyContinuationIdGraphqlRepo(c43325c, rx3ApolloSource, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public IFlightsJourneyContinuationIdGraphqlRepo get() {
        return providesFlightsJourneyContinuationIdGraphqlRepo(this.module, this.apolloClientProvider.get(), this.rx3ApolloSourceProvider.get(), this.contextInputProvider.get());
    }
}
