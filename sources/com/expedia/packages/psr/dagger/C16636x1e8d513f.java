package com.expedia.packages.psr.dagger;

import com.expedia.packages.network.checkout.PackagesPrepareCheckoutNetworkDataSource;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePackagesPrepareCheckoutRepositoryFactory */
/* loaded from: classes6.dex */
public final class C16636x1e8d513f implements InterfaceC86007c<PackagesPrepareCheckoutRepository> {
    private final PackagesSearchResultsFragmentModule module;
    private final InterfaceC83974a<PackagesPrepareCheckoutNetworkDataSource> networkDataSourceProvider;

    public C16636x1e8d513f(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PackagesPrepareCheckoutNetworkDataSource> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static C16636x1e8d513f create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PackagesPrepareCheckoutNetworkDataSource> interfaceC83974a) {
        return new C16636x1e8d513f(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static PackagesPrepareCheckoutRepository providePackagesPrepareCheckoutRepository(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, PackagesPrepareCheckoutNetworkDataSource packagesPrepareCheckoutNetworkDataSource) {
        return (PackagesPrepareCheckoutRepository) C86010f.m270122e(packagesSearchResultsFragmentModule.providePackagesPrepareCheckoutRepository(packagesPrepareCheckoutNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesPrepareCheckoutRepository get() {
        return providePackagesPrepareCheckoutRepository(this.module, this.networkDataSourceProvider.get());
    }
}
