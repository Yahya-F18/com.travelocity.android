package com.expedia.shopping.flights.dagger;

import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.stepIndicator.StepIndicatorNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightsStepIndicatorNetworkDataSourceFactory */
/* loaded from: classes6.dex */
public final class C17900xf2e1142 implements InterfaceC86007c<StepIndicatorNetworkDataSource> {
    private final InterfaceC83974a<BexApiContextInputProvider> bexApiContextInputProvider;
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<Rx3ApolloSource> rx3ApolloSourceProvider;

    public C17900xf2e1142(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        this.clientProvider = interfaceC83974a;
        this.rx3ApolloSourceProvider = interfaceC83974a2;
        this.bexApiContextInputProvider = interfaceC83974a3;
    }

    public static C17900xf2e1142 create(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        return new C17900xf2e1142(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static StepIndicatorNetworkDataSource provideFlightsStepIndicatorNetworkDataSource(C43325c c43325c, Rx3ApolloSource rx3ApolloSource, BexApiContextInputProvider bexApiContextInputProvider) {
        return (StepIndicatorNetworkDataSource) C86010f.m270122e(FlightModule.INSTANCE.provideFlightsStepIndicatorNetworkDataSource(c43325c, rx3ApolloSource, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public StepIndicatorNetworkDataSource get() {
        return provideFlightsStepIndicatorNetworkDataSource(this.clientProvider.get(), this.rx3ApolloSourceProvider.get(), this.bexApiContextInputProvider.get());
    }
}
