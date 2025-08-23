package com.expedia.bookings.dagger;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvidePSRSelectPackagesNetworkDataSource$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C11004x7dda6411 implements InterfaceC86007c<PSRSelectPackagesNetworkDataSource> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;

    public C11004x7dda6411(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.clientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static C11004x7dda6411 create(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new C11004x7dda6411(interfaceC83974a, interfaceC83974a2);
    }

    /* renamed from: providePSRSelectPackagesNetworkDataSource$project_travelocityRelease */
    public static PSRSelectPackagesNetworkDataSource m40811x74a0fd15(C43325c c43325c, BexApiContextInputProvider bexApiContextInputProvider) {
        return (PSRSelectPackagesNetworkDataSource) C86010f.m270122e(PackageModuleV2.INSTANCE.m40803x74a0fd15(c43325c, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PSRSelectPackagesNetworkDataSource get() {
        return m40811x74a0fd15(this.clientProvider.get(), this.contextInputProvider.get());
    }
}
