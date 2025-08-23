package com.expedia.packages.cars.results.dagger;

import com.expedia.packages.network.changeSelectedProduct.MishopUIChangeSelectedProductNetworkDataSource;
import com.expedia.packages.network.changeSelectedProduct.MishopUIChangeSelectedProductRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.cars.results.dagger.PackagesCarResultsModule_ProvideChangeSelectedProductRepositoryFactory */
/* loaded from: classes6.dex */
public final class C16392x41bb1519 implements InterfaceC86007c<MishopUIChangeSelectedProductRepository> {
    private final PackagesCarResultsModule module;
    private final InterfaceC83974a<MishopUIChangeSelectedProductNetworkDataSource> networkDataSourceProvider;

    public C16392x41bb1519(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<MishopUIChangeSelectedProductNetworkDataSource> interfaceC83974a) {
        this.module = packagesCarResultsModule;
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static C16392x41bb1519 create(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<MishopUIChangeSelectedProductNetworkDataSource> interfaceC83974a) {
        return new C16392x41bb1519(packagesCarResultsModule, interfaceC83974a);
    }

    public static MishopUIChangeSelectedProductRepository provideChangeSelectedProductRepository(PackagesCarResultsModule packagesCarResultsModule, MishopUIChangeSelectedProductNetworkDataSource mishopUIChangeSelectedProductNetworkDataSource) {
        return (MishopUIChangeSelectedProductRepository) C86010f.m270122e(packagesCarResultsModule.provideChangeSelectedProductRepository(mishopUIChangeSelectedProductNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public MishopUIChangeSelectedProductRepository get() {
        return provideChangeSelectedProductRepository(this.module, this.networkDataSourceProvider.get());
    }
}
