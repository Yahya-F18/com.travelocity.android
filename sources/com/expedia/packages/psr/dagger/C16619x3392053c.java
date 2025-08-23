package com.expedia.packages.psr.dagger;

import com.expedia.packages.psr.network.details.PSRDetailsPageNetworkDataSource;
import com.expedia.packages.psr.network.details.PSRDetailsPageRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePSRDetailsPageRepository$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16619x3392053c implements InterfaceC86007c<PSRDetailsPageRepository> {
    private final PackagesSearchResultsFragmentModule module;
    private final InterfaceC83974a<PSRDetailsPageNetworkDataSource> networkDataSourceProvider;

    public C16619x3392053c(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PSRDetailsPageNetworkDataSource> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static C16619x3392053c create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PSRDetailsPageNetworkDataSource> interfaceC83974a) {
        return new C16619x3392053c(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static PSRDetailsPageRepository providePSRDetailsPageRepository$packages_release(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, PSRDetailsPageNetworkDataSource pSRDetailsPageNetworkDataSource) {
        return (PSRDetailsPageRepository) C86010f.m270122e(packagesSearchResultsFragmentModule.providePSRDetailsPageRepository$packages_release(pSRDetailsPageNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public PSRDetailsPageRepository get() {
        return providePSRDetailsPageRepository$packages_release(this.module, this.networkDataSourceProvider.get());
    }
}
