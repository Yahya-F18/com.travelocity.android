package com.expedia.bookings.services.stepIndicator;

import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import la.C43325c;
import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class StepIndicatorNetworkDataSource_Factory implements InterfaceC86007c<StepIndicatorNetworkDataSource> {
    private final InterfaceC83974a<C43325c> apolloClientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<AbstractC80857y> observeOnProvider;
    private final InterfaceC83974a<Rx3ApolloSource> rx3ApolloSourceProvider;
    private final InterfaceC83974a<AbstractC80857y> subscribeOnProvider;

    public StepIndicatorNetworkDataSource_Factory(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<AbstractC80857y> interfaceC83974a2, InterfaceC83974a<AbstractC80857y> interfaceC83974a3, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a4, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a5) {
        this.apolloClientProvider = interfaceC83974a;
        this.observeOnProvider = interfaceC83974a2;
        this.subscribeOnProvider = interfaceC83974a3;
        this.rx3ApolloSourceProvider = interfaceC83974a4;
        this.contextInputProvider = interfaceC83974a5;
    }

    public static StepIndicatorNetworkDataSource_Factory create(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<AbstractC80857y> interfaceC83974a2, InterfaceC83974a<AbstractC80857y> interfaceC83974a3, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a4, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a5) {
        return new StepIndicatorNetworkDataSource_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static StepIndicatorNetworkDataSource newInstance(C43325c c43325c, AbstractC80857y abstractC80857y, AbstractC80857y abstractC80857y2, Rx3ApolloSource rx3ApolloSource, BexApiContextInputProvider bexApiContextInputProvider) {
        return new StepIndicatorNetworkDataSource(c43325c, abstractC80857y, abstractC80857y2, rx3ApolloSource, bexApiContextInputProvider);
    }

    @Override // xt3.InterfaceC83974a
    public StepIndicatorNetworkDataSource get() {
        return newInstance(this.apolloClientProvider.get(), this.observeOnProvider.get(), this.subscribeOnProvider.get(), this.rx3ApolloSourceProvider.get(), this.contextInputProvider.get());
    }
}
