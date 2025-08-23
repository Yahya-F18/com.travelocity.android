package com.expedia.packages.udp.dagger;

import com.expedia.packages.psr.network.addProduct.PackagesAddProductNetworkDataSource;
import com.expedia.packages.psr.network.addProduct.PackagesAddProductRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideAddProductRepositoryFactory implements InterfaceC86007c<PackagesAddProductRepository> {
    private final PackagesUDPModule module;
    private final InterfaceC83974a<PackagesAddProductNetworkDataSource> networkDataSourceProvider;

    public PackagesUDPModule_ProvideAddProductRepositoryFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesAddProductNetworkDataSource> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvideAddProductRepositoryFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesAddProductNetworkDataSource> interfaceC83974a) {
        return new PackagesUDPModule_ProvideAddProductRepositoryFactory(packagesUDPModule, interfaceC83974a);
    }

    public static PackagesAddProductRepository provideAddProductRepository(PackagesUDPModule packagesUDPModule, PackagesAddProductNetworkDataSource packagesAddProductNetworkDataSource) {
        return (PackagesAddProductRepository) C86010f.m270122e(packagesUDPModule.provideAddProductRepository(packagesAddProductNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesAddProductRepository get() {
        return provideAddProductRepository(this.module, this.networkDataSourceProvider.get());
    }
}
