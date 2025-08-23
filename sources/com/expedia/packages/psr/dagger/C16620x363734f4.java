package com.expedia.packages.psr.dagger;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePSRMishopUIUpdateProductNetworkDataSource$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16620x363734f4 implements InterfaceC86007c<PSRMishopUIUpdateProductNetworkDataSource> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16620x363734f4(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.module = packagesSearchResultsFragmentModule;
        this.clientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static C16620x363734f4 create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new C16620x363734f4(packagesSearchResultsFragmentModule, interfaceC83974a, interfaceC83974a2);
    }

    /* renamed from: providePSRMishopUIUpdateProductNetworkDataSource$packages_release */
    public static PSRMishopUIUpdateProductNetworkDataSource m44401xebb066b8(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, C43325c c43325c, BexApiContextInputProvider bexApiContextInputProvider) {
        return (PSRMishopUIUpdateProductNetworkDataSource) C86010f.m270122e(packagesSearchResultsFragmentModule.m44400xebb066b8(c43325c, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PSRMishopUIUpdateProductNetworkDataSource get() {
        return m44401xebb066b8(this.module, this.clientProvider.get(), this.contextInputProvider.get());
    }
}
