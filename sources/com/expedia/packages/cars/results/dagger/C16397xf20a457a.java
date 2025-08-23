package com.expedia.packages.cars.results.dagger;

import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.cars.results.dagger.PackagesCarResultsModule_ProvidePackagesPrepareCheckoutNetworkDataSourceFactory */
/* loaded from: classes6.dex */
public final class C16397xf20a457a implements InterfaceC86007c<PackagesPrepareCheckoutNetworkDataSource> {
    private final InterfaceC83974a<C43325c> apolloClientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final PackagesCarResultsModule module;
    private final InterfaceC83974a<Rx3ApolloSource> rx3ApolloSourceProvider;

    public C16397xf20a457a(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        this.module = packagesCarResultsModule;
        this.apolloClientProvider = interfaceC83974a;
        this.rx3ApolloSourceProvider = interfaceC83974a2;
        this.contextInputProvider = interfaceC83974a3;
    }

    public static C16397xf20a457a create(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        return new C16397xf20a457a(packagesCarResultsModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static PackagesPrepareCheckoutNetworkDataSource providePackagesPrepareCheckoutNetworkDataSource(PackagesCarResultsModule packagesCarResultsModule, C43325c c43325c, Rx3ApolloSource rx3ApolloSource, BexApiContextInputProvider bexApiContextInputProvider) {
        return (PackagesPrepareCheckoutNetworkDataSource) C86010f.m270122e(packagesCarResultsModule.providePackagesPrepareCheckoutNetworkDataSource(c43325c, rx3ApolloSource, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesPrepareCheckoutNetworkDataSource get() {
        return providePackagesPrepareCheckoutNetworkDataSource(this.module, this.apolloClientProvider.get(), this.rx3ApolloSourceProvider.get(), this.contextInputProvider.get());
    }
}
