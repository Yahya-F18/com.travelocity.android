package com.expedia.packages.udp.dagger;

import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.udp.dagger.PackagesUDPModule_ProvidePackagesPrepareCheckoutNetworkDataSourceFactory */
/* loaded from: classes6.dex */
public final class C16973x61354295 implements InterfaceC86007c<PackagesPrepareCheckoutNetworkDataSource> {
    private final InterfaceC83974a<C43325c> apolloClientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final PackagesUDPModule module;
    private final InterfaceC83974a<Rx3ApolloSource> rx3ApolloSourceProvider;

    public C16973x61354295(PackagesUDPModule packagesUDPModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        this.module = packagesUDPModule;
        this.apolloClientProvider = interfaceC83974a;
        this.rx3ApolloSourceProvider = interfaceC83974a2;
        this.contextInputProvider = interfaceC83974a3;
    }

    public static C16973x61354295 create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        return new C16973x61354295(packagesUDPModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static PackagesPrepareCheckoutNetworkDataSource providePackagesPrepareCheckoutNetworkDataSource(PackagesUDPModule packagesUDPModule, C43325c c43325c, Rx3ApolloSource rx3ApolloSource, BexApiContextInputProvider bexApiContextInputProvider) {
        return (PackagesPrepareCheckoutNetworkDataSource) C86010f.m270122e(packagesUDPModule.providePackagesPrepareCheckoutNetworkDataSource(c43325c, rx3ApolloSource, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesPrepareCheckoutNetworkDataSource get() {
        return providePackagesPrepareCheckoutNetworkDataSource(this.module, this.apolloClientProvider.get(), this.rx3ApolloSourceProvider.get(), this.contextInputProvider.get());
    }
}
