package com.expedia.packages.udp.dagger;

import com.expedia.packages.network.checkout.PackagesPrepareCheckoutNetworkDataSource;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.udp.dagger.PackagesUDPModule_ProvidePackagesPrepareCheckoutRepositoryFactory */
/* loaded from: classes6.dex */
public final class C16974xc65795e2 implements InterfaceC86007c<PackagesPrepareCheckoutRepository> {
    private final PackagesUDPModule module;
    private final InterfaceC83974a<PackagesPrepareCheckoutNetworkDataSource> networkDataSourceProvider;

    public C16974xc65795e2(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesPrepareCheckoutNetworkDataSource> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static C16974xc65795e2 create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesPrepareCheckoutNetworkDataSource> interfaceC83974a) {
        return new C16974xc65795e2(packagesUDPModule, interfaceC83974a);
    }

    public static PackagesPrepareCheckoutRepository providePackagesPrepareCheckoutRepository(PackagesUDPModule packagesUDPModule, PackagesPrepareCheckoutNetworkDataSource packagesPrepareCheckoutNetworkDataSource) {
        return (PackagesPrepareCheckoutRepository) C86010f.m270122e(packagesUDPModule.providePackagesPrepareCheckoutRepository(packagesPrepareCheckoutNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesPrepareCheckoutRepository get() {
        return providePackagesPrepareCheckoutRepository(this.module, this.networkDataSourceProvider.get());
    }
}
