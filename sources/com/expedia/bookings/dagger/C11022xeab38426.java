package com.expedia.bookings.dagger;

import com.expedia.packages.network.changeSelectedProduct.MishopUIChangeSelectedProductNetworkDataSource;
import com.expedia.packages.network.changeSelectedProduct.MishopUIChangeSelectedProductRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvideUDPMishopUIChangeSelectedProductRepositoryFactory */
/* loaded from: classes4.dex */
public final class C11022xeab38426 implements InterfaceC86007c<MishopUIChangeSelectedProductRepository> {
    private final InterfaceC83974a<MishopUIChangeSelectedProductNetworkDataSource> networkDataSourceProvider;

    public C11022xeab38426(InterfaceC83974a<MishopUIChangeSelectedProductNetworkDataSource> interfaceC83974a) {
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static C11022xeab38426 create(InterfaceC83974a<MishopUIChangeSelectedProductNetworkDataSource> interfaceC83974a) {
        return new C11022xeab38426(interfaceC83974a);
    }

    public static MishopUIChangeSelectedProductRepository provideUDPMishopUIChangeSelectedProductRepository(MishopUIChangeSelectedProductNetworkDataSource mishopUIChangeSelectedProductNetworkDataSource) {
        return (MishopUIChangeSelectedProductRepository) C86010f.m270122e(PackageModuleV2.INSTANCE.provideUDPMishopUIChangeSelectedProductRepository(mishopUIChangeSelectedProductNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public MishopUIChangeSelectedProductRepository get() {
        return provideUDPMishopUIChangeSelectedProductRepository(this.networkDataSourceProvider.get());
    }
}
