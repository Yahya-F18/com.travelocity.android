package com.expedia.packages.psr.dagger;

import com.expedia.packages.psr.network.primers.PSRPrimersNetworkDataSource;
import com.expedia.packages.psr.network.primers.PSRPrimersRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidesPSRPrimersRepository$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16642x4a878e20 implements InterfaceC86007c<PSRPrimersRepository> {
    private final PackagesSearchResultsFragmentModule module;
    private final InterfaceC83974a<PSRPrimersNetworkDataSource> networkDataSourceProvider;

    public C16642x4a878e20(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PSRPrimersNetworkDataSource> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static C16642x4a878e20 create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PSRPrimersNetworkDataSource> interfaceC83974a) {
        return new C16642x4a878e20(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static PSRPrimersRepository providesPSRPrimersRepository$packages_release(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, PSRPrimersNetworkDataSource pSRPrimersNetworkDataSource) {
        return (PSRPrimersRepository) C86010f.m270122e(packagesSearchResultsFragmentModule.providesPSRPrimersRepository$packages_release(pSRPrimersNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public PSRPrimersRepository get() {
        return providesPSRPrimersRepository$packages_release(this.module, this.networkDataSourceProvider.get());
    }
}
