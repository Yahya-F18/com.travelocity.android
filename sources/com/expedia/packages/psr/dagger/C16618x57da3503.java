package com.expedia.packages.psr.dagger;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.packages.psr.network.details.PSRDetailsPageNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePSRDetailsPageNetworkDataSource$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16618x57da3503 implements InterfaceC86007c<PSRDetailsPageNetworkDataSource> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16618x57da3503(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.module = packagesSearchResultsFragmentModule;
        this.clientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static C16618x57da3503 create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new C16618x57da3503(packagesSearchResultsFragmentModule, interfaceC83974a, interfaceC83974a2);
    }

    public static PSRDetailsPageNetworkDataSource providePSRDetailsPageNetworkDataSource$packages_release(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, C43325c c43325c, BexApiContextInputProvider bexApiContextInputProvider) {
        return (PSRDetailsPageNetworkDataSource) C86010f.m270122e(packagesSearchResultsFragmentModule.providePSRDetailsPageNetworkDataSource$packages_release(c43325c, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PSRDetailsPageNetworkDataSource get() {
        return providePSRDetailsPageNetworkDataSource$packages_release(this.module, this.clientProvider.get(), this.contextInputProvider.get());
    }
}
