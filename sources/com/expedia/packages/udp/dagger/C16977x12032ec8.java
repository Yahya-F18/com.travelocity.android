package com.expedia.packages.udp.dagger;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.packages.psr.network.removeProduct.PackagesRemoveProductNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.udp.dagger.PackagesUDPModule_ProvidePackagesRemoveProductNetworkDataSource$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16977x12032ec8 implements InterfaceC86007c<PackagesRemoveProductNetworkDataSource> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final PackagesUDPModule module;

    public C16977x12032ec8(PackagesUDPModule packagesUDPModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.module = packagesUDPModule;
        this.clientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static C16977x12032ec8 create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new C16977x12032ec8(packagesUDPModule, interfaceC83974a, interfaceC83974a2);
    }

    public static PackagesRemoveProductNetworkDataSource providePackagesRemoveProductNetworkDataSource$packages_release(PackagesUDPModule packagesUDPModule, C43325c c43325c, BexApiContextInputProvider bexApiContextInputProvider) {
        return (PackagesRemoveProductNetworkDataSource) C86010f.m270122e(packagesUDPModule.providePackagesRemoveProductNetworkDataSource$packages_release(c43325c, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesRemoveProductNetworkDataSource get() {
        return providePackagesRemoveProductNetworkDataSource$packages_release(this.module, this.clientProvider.get(), this.contextInputProvider.get());
    }
}
