package com.expedia.packages.udp.dagger;

import com.expedia.packages.network.details.PackagesDetailNetworkDataSource;
import com.expedia.packages.network.details.PackagesDetailRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvidePackagesDetailRepositoryFactory implements InterfaceC86007c<PackagesDetailRepository> {
    private final InterfaceC83974a<PackagesDetailNetworkDataSource> detailNetworkDataSourceProvider;
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvidePackagesDetailRepositoryFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesDetailNetworkDataSource> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.detailNetworkDataSourceProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvidePackagesDetailRepositoryFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesDetailNetworkDataSource> interfaceC83974a) {
        return new PackagesUDPModule_ProvidePackagesDetailRepositoryFactory(packagesUDPModule, interfaceC83974a);
    }

    public static PackagesDetailRepository providePackagesDetailRepository(PackagesUDPModule packagesUDPModule, PackagesDetailNetworkDataSource packagesDetailNetworkDataSource) {
        return (PackagesDetailRepository) C86010f.m270122e(packagesUDPModule.providePackagesDetailRepository(packagesDetailNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesDetailRepository get() {
        return providePackagesDetailRepository(this.module, this.detailNetworkDataSourceProvider.get());
    }
}
