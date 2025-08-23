package com.expedia.packages.udp.dagger;

import com.expedia.packages.network.save.TripSaveItemNetworkDataSource;
import com.expedia.packages.network.save.TripSaveItemRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideTripSaveItemRepositoryFactory implements InterfaceC86007c<TripSaveItemRepository> {
    private final InterfaceC83974a<TripSaveItemNetworkDataSource> detailNetworkDataSourceProvider;
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideTripSaveItemRepositoryFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<TripSaveItemNetworkDataSource> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.detailNetworkDataSourceProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvideTripSaveItemRepositoryFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<TripSaveItemNetworkDataSource> interfaceC83974a) {
        return new PackagesUDPModule_ProvideTripSaveItemRepositoryFactory(packagesUDPModule, interfaceC83974a);
    }

    public static TripSaveItemRepository provideTripSaveItemRepository(PackagesUDPModule packagesUDPModule, TripSaveItemNetworkDataSource tripSaveItemNetworkDataSource) {
        return (TripSaveItemRepository) C86010f.m270122e(packagesUDPModule.provideTripSaveItemRepository(tripSaveItemNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public TripSaveItemRepository get() {
        return provideTripSaveItemRepository(this.module, this.detailNetworkDataSourceProvider.get());
    }
}
