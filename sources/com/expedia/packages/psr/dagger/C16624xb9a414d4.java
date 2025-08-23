package com.expedia.packages.psr.dagger;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.packages.psr.network.primers.PSRPrimersNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePSRPrimersNetworkDataSource$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16624xb9a414d4 implements InterfaceC86007c<PSRPrimersNetworkDataSource> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16624xb9a414d4(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.module = packagesSearchResultsFragmentModule;
        this.clientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static C16624xb9a414d4 create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new C16624xb9a414d4(packagesSearchResultsFragmentModule, interfaceC83974a, interfaceC83974a2);
    }

    public static PSRPrimersNetworkDataSource providePSRPrimersNetworkDataSource$packages_release(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, C43325c c43325c, BexApiContextInputProvider bexApiContextInputProvider) {
        return (PSRPrimersNetworkDataSource) C86010f.m270122e(packagesSearchResultsFragmentModule.providePSRPrimersNetworkDataSource$packages_release(c43325c, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PSRPrimersNetworkDataSource get() {
        return providePSRPrimersNetworkDataSource$packages_release(this.module, this.clientProvider.get(), this.contextInputProvider.get());
    }
}
