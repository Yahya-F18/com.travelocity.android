package com.expedia.packages.udp.dagger;

import com.expedia.packages.psr.network.removeProduct.PackagesRemoveProductNetworkDataSource;
import com.expedia.packages.psr.network.removeProduct.PackagesRemoveProductRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideRemoveProductRepositoryFactory implements InterfaceC86007c<PackagesRemoveProductRepository> {
    private final PackagesUDPModule module;
    private final InterfaceC83974a<PackagesRemoveProductNetworkDataSource> networkDataSourceProvider;

    public PackagesUDPModule_ProvideRemoveProductRepositoryFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesRemoveProductNetworkDataSource> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvideRemoveProductRepositoryFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesRemoveProductNetworkDataSource> interfaceC83974a) {
        return new PackagesUDPModule_ProvideRemoveProductRepositoryFactory(packagesUDPModule, interfaceC83974a);
    }

    public static PackagesRemoveProductRepository provideRemoveProductRepository(PackagesUDPModule packagesUDPModule, PackagesRemoveProductNetworkDataSource packagesRemoveProductNetworkDataSource) {
        return (PackagesRemoveProductRepository) C86010f.m270122e(packagesUDPModule.provideRemoveProductRepository(packagesRemoveProductNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesRemoveProductRepository get() {
        return provideRemoveProductRepository(this.module, this.networkDataSourceProvider.get());
    }
}
