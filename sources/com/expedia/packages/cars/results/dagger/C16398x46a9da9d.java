package com.expedia.packages.cars.results.dagger;

import com.expedia.packages.network.checkout.PackagesPrepareCheckoutNetworkDataSource;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.cars.results.dagger.PackagesCarResultsModule_ProvidePackagesPrepareCheckoutRepositoryFactory */
/* loaded from: classes6.dex */
public final class C16398x46a9da9d implements InterfaceC86007c<PackagesPrepareCheckoutRepository> {
    private final PackagesCarResultsModule module;
    private final InterfaceC83974a<PackagesPrepareCheckoutNetworkDataSource> networkDataSourceProvider;

    public C16398x46a9da9d(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<PackagesPrepareCheckoutNetworkDataSource> interfaceC83974a) {
        this.module = packagesCarResultsModule;
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static C16398x46a9da9d create(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<PackagesPrepareCheckoutNetworkDataSource> interfaceC83974a) {
        return new C16398x46a9da9d(packagesCarResultsModule, interfaceC83974a);
    }

    public static PackagesPrepareCheckoutRepository providePackagesPrepareCheckoutRepository(PackagesCarResultsModule packagesCarResultsModule, PackagesPrepareCheckoutNetworkDataSource packagesPrepareCheckoutNetworkDataSource) {
        return (PackagesPrepareCheckoutRepository) C86010f.m270122e(packagesCarResultsModule.providePackagesPrepareCheckoutRepository(packagesPrepareCheckoutNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesPrepareCheckoutRepository get() {
        return providePackagesPrepareCheckoutRepository(this.module, this.networkDataSourceProvider.get());
    }
}
