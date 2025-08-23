package com.expedia.bookings.dagger;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.packages.network.changeSelectedProduct.MishopUIChangeSelectedProductNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvideUDPMishopUIChangeSelectedProductNetworkDataSource$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C11021xfe3afe12 implements InterfaceC86007c<MishopUIChangeSelectedProductNetworkDataSource> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;

    public C11021xfe3afe12(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.clientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static C11021xfe3afe12 create(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new C11021xfe3afe12(interfaceC83974a, interfaceC83974a2);
    }

    /* renamed from: provideUDPMishopUIChangeSelectedProductNetworkDataSource$project_travelocityRelease */
    public static MishopUIChangeSelectedProductNetworkDataSource m40822xb80cd9fc(C43325c c43325c, BexApiContextInputProvider bexApiContextInputProvider) {
        return (MishopUIChangeSelectedProductNetworkDataSource) C86010f.m270122e(PackageModuleV2.INSTANCE.m40808xb80cd9fc(c43325c, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public MishopUIChangeSelectedProductNetworkDataSource get() {
        return m40822xb80cd9fc(this.clientProvider.get(), this.contextInputProvider.get());
    }
}
