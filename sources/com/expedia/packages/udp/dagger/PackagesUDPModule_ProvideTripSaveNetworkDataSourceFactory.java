package com.expedia.packages.udp.dagger;

import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.packages.network.save.TripSaveItemNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideTripSaveNetworkDataSourceFactory implements InterfaceC86007c<TripSaveItemNetworkDataSource> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final PackagesUDPModule module;
    private final InterfaceC83974a<Rx3ApolloSource> rx3ApolloProvider;

    public PackagesUDPModule_ProvideTripSaveNetworkDataSourceFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        this.module = packagesUDPModule;
        this.clientProvider = interfaceC83974a;
        this.rx3ApolloProvider = interfaceC83974a2;
        this.contextInputProvider = interfaceC83974a3;
    }

    public static PackagesUDPModule_ProvideTripSaveNetworkDataSourceFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        return new PackagesUDPModule_ProvideTripSaveNetworkDataSourceFactory(packagesUDPModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripSaveItemNetworkDataSource provideTripSaveNetworkDataSource(PackagesUDPModule packagesUDPModule, C43325c c43325c, Rx3ApolloSource rx3ApolloSource, BexApiContextInputProvider bexApiContextInputProvider) {
        return (TripSaveItemNetworkDataSource) C86010f.m270122e(packagesUDPModule.provideTripSaveNetworkDataSource(c43325c, rx3ApolloSource, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public TripSaveItemNetworkDataSource get() {
        return provideTripSaveNetworkDataSource(this.module, this.clientProvider.get(), this.rx3ApolloProvider.get(), this.contextInputProvider.get());
    }
}
