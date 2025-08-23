package com.expedia.packages.psr.dagger;

import com.expedia.packages.psr.network.sortAndFilter.PSRSortAndFilterNetworkDataSource;
import com.expedia.packages.psr.network.sortAndFilter.PSRSortAndFilterRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePSRSortAndFilterRepository$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16628x1a25a17c implements InterfaceC86007c<PSRSortAndFilterRepository> {
    private final PackagesSearchResultsFragmentModule module;
    private final InterfaceC83974a<PSRSortAndFilterNetworkDataSource> networkDataSourceProvider;

    public C16628x1a25a17c(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PSRSortAndFilterNetworkDataSource> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static C16628x1a25a17c create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PSRSortAndFilterNetworkDataSource> interfaceC83974a) {
        return new C16628x1a25a17c(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static PSRSortAndFilterRepository providePSRSortAndFilterRepository$packages_release(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, PSRSortAndFilterNetworkDataSource pSRSortAndFilterNetworkDataSource) {
        return (PSRSortAndFilterRepository) C86010f.m270122e(packagesSearchResultsFragmentModule.providePSRSortAndFilterRepository$packages_release(pSRSortAndFilterNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public PSRSortAndFilterRepository get() {
        return providePSRSortAndFilterRepository$packages_release(this.module, this.networkDataSourceProvider.get());
    }
}
