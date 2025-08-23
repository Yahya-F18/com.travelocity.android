package com.expedia.packages.udp.dagger;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.udp.dagger.PackagesUDPModule_ProvidePSRMishopUIUpdateProductNetworkDataSource$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16968xed215db1 implements InterfaceC86007c<PSRMishopUIUpdateProductNetworkDataSource> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final PackagesUDPModule module;

    public C16968xed215db1(PackagesUDPModule packagesUDPModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.module = packagesUDPModule;
        this.clientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static C16968xed215db1 create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new C16968xed215db1(packagesUDPModule, interfaceC83974a, interfaceC83974a2);
    }

    /* renamed from: providePSRMishopUIUpdateProductNetworkDataSource$packages_release */
    public static PSRMishopUIUpdateProductNetworkDataSource m44660xebb066b8(PackagesUDPModule packagesUDPModule, C43325c c43325c, BexApiContextInputProvider bexApiContextInputProvider) {
        return (PSRMishopUIUpdateProductNetworkDataSource) C86010f.m270122e(packagesUDPModule.m44659xebb066b8(c43325c, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PSRMishopUIUpdateProductNetworkDataSource get() {
        return m44660xebb066b8(this.module, this.clientProvider.get(), this.contextInputProvider.get());
    }
}
