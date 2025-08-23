package com.expedia.packages.psr.dagger;

import com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductNetworkDataSource;
import com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePSRMishopUIUpdateProductRepository$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16621xff31a26b implements InterfaceC86007c<PSRMishopUIUpdateProductRepository> {
    private final PackagesSearchResultsFragmentModule module;
    private final InterfaceC83974a<PSRMishopUIUpdateProductNetworkDataSource> networkDataSourceProvider;

    public C16621xff31a26b(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PSRMishopUIUpdateProductNetworkDataSource> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static C16621xff31a26b create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PSRMishopUIUpdateProductNetworkDataSource> interfaceC83974a) {
        return new C16621xff31a26b(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static PSRMishopUIUpdateProductRepository providePSRMishopUIUpdateProductRepository$packages_release(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, PSRMishopUIUpdateProductNetworkDataSource pSRMishopUIUpdateProductNetworkDataSource) {
        return (PSRMishopUIUpdateProductRepository) C86010f.m270122e(packagesSearchResultsFragmentModule.providePSRMishopUIUpdateProductRepository$packages_release(pSRMishopUIUpdateProductNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public PSRMishopUIUpdateProductRepository get() {
        return providePSRMishopUIUpdateProductRepository$packages_release(this.module, this.networkDataSourceProvider.get());
    }
}
