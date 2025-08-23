package com.expedia.packages.udp.dagger;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.packages.psr.network.addProduct.PackagesAddProductNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.udp.dagger.PackagesUDPModule_ProvidePackagesAddProductNetworkDataSource$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16972xcc30a2e7 implements InterfaceC86007c<PackagesAddProductNetworkDataSource> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final PackagesUDPModule module;

    public C16972xcc30a2e7(PackagesUDPModule packagesUDPModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.module = packagesUDPModule;
        this.clientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static C16972xcc30a2e7 create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new C16972xcc30a2e7(packagesUDPModule, interfaceC83974a, interfaceC83974a2);
    }

    public static PackagesAddProductNetworkDataSource providePackagesAddProductNetworkDataSource$packages_release(PackagesUDPModule packagesUDPModule, C43325c c43325c, BexApiContextInputProvider bexApiContextInputProvider) {
        return (PackagesAddProductNetworkDataSource) C86010f.m270122e(packagesUDPModule.providePackagesAddProductNetworkDataSource$packages_release(c43325c, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesAddProductNetworkDataSource get() {
        return providePackagesAddProductNetworkDataSource$packages_release(this.module, this.clientProvider.get(), this.contextInputProvider.get());
    }
}
