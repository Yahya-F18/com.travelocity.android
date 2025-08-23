package com.expedia.packages.psr.dagger;

import com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesNetworkDataSource;
import com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePSRSelectPackagesRepository$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16626x526472f4 implements InterfaceC86007c<PSRSelectPackagesRepository> {
    private final PackagesSearchResultsFragmentModule module;
    private final InterfaceC83974a<PSRSelectPackagesNetworkDataSource> networkDataSourceProvider;

    public C16626x526472f4(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PSRSelectPackagesNetworkDataSource> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static C16626x526472f4 create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PSRSelectPackagesNetworkDataSource> interfaceC83974a) {
        return new C16626x526472f4(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static PSRSelectPackagesRepository providePSRSelectPackagesRepository$packages_release(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, PSRSelectPackagesNetworkDataSource pSRSelectPackagesNetworkDataSource) {
        return (PSRSelectPackagesRepository) C86010f.m270122e(packagesSearchResultsFragmentModule.providePSRSelectPackagesRepository$packages_release(pSRSelectPackagesNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public PSRSelectPackagesRepository get() {
        return providePSRSelectPackagesRepository$packages_release(this.module, this.networkDataSourceProvider.get());
    }
}
