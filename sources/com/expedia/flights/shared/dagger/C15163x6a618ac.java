package com.expedia.flights.shared.dagger;

import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.stepIndicator.StepIndicatorNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.shared.dagger.FlightsLibSharedModule_ProvideFlightsStepIndicatorNetworkDataSourceFactory */
/* loaded from: classes5.dex */
public final class C15163x6a618ac implements InterfaceC86007c<StepIndicatorNetworkDataSource> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final FlightsLibSharedModule module;
    private final InterfaceC83974a<Rx3ApolloSource> rx3ApolloSourceProvider;

    public C15163x6a618ac(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a3) {
        this.module = flightsLibSharedModule;
        this.clientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.rx3ApolloSourceProvider = interfaceC83974a3;
    }

    public static C15163x6a618ac create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a3) {
        return new C15163x6a618ac(flightsLibSharedModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static StepIndicatorNetworkDataSource provideFlightsStepIndicatorNetworkDataSource(FlightsLibSharedModule flightsLibSharedModule, C43325c c43325c, BexApiContextInputProvider bexApiContextInputProvider, Rx3ApolloSource rx3ApolloSource) {
        return (StepIndicatorNetworkDataSource) C86010f.m270122e(flightsLibSharedModule.provideFlightsStepIndicatorNetworkDataSource(c43325c, bexApiContextInputProvider, rx3ApolloSource));
    }

    @Override // xt3.InterfaceC83974a
    public StepIndicatorNetworkDataSource get() {
        return provideFlightsStepIndicatorNetworkDataSource(this.module, this.clientProvider.get(), this.contextInputProvider.get(), this.rx3ApolloSourceProvider.get());
    }
}
