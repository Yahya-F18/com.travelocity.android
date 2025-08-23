package com.expedia.packages.cars.results.dagger;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.packages.network.changeSelectedProduct.MishopUIChangeSelectedProductNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.cars.results.dagger.PackagesCarResultsModule_ProvidePackagesChangeSelectedProductNetworkDataSource$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16396x41d8d32a implements InterfaceC86007c<MishopUIChangeSelectedProductNetworkDataSource> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final PackagesCarResultsModule module;

    public C16396x41d8d32a(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.module = packagesCarResultsModule;
        this.clientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static C16396x41d8d32a create(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new C16396x41d8d32a(packagesCarResultsModule, interfaceC83974a, interfaceC83974a2);
    }

    /* renamed from: providePackagesChangeSelectedProductNetworkDataSource$packages_release */
    public static MishopUIChangeSelectedProductNetworkDataSource m44283x75e2569c(PackagesCarResultsModule packagesCarResultsModule, C43325c c43325c, BexApiContextInputProvider bexApiContextInputProvider) {
        return (MishopUIChangeSelectedProductNetworkDataSource) C86010f.m270122e(packagesCarResultsModule.m44282x75e2569c(c43325c, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public MishopUIChangeSelectedProductNetworkDataSource get() {
        return m44283x75e2569c(this.module, this.clientProvider.get(), this.contextInputProvider.get());
    }
}
