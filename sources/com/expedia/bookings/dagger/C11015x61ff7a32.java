package com.expedia.bookings.dagger;

import com.expedia.packages.network.selectProducts.PackagesSelectProductsNetworkDataSource;
import com.expedia.packages.network.selectProducts.PackagesSelectProductsRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvidePkgSelectProductsRepository$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C11015x61ff7a32 implements InterfaceC86007c<PackagesSelectProductsRepository> {
    private final InterfaceC83974a<PackagesSelectProductsNetworkDataSource> networkDataSourceProvider;

    public C11015x61ff7a32(InterfaceC83974a<PackagesSelectProductsNetworkDataSource> interfaceC83974a) {
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static C11015x61ff7a32 create(InterfaceC83974a<PackagesSelectProductsNetworkDataSource> interfaceC83974a) {
        return new C11015x61ff7a32(interfaceC83974a);
    }

    public static PackagesSelectProductsRepository providePkgSelectProductsRepository$project_travelocityRelease(PackagesSelectProductsNetworkDataSource packagesSelectProductsNetworkDataSource) {
        return (PackagesSelectProductsRepository) C86010f.m270122e(PackageModuleV2.INSTANCE.providePkgSelectProductsRepository$project_travelocityRelease(packagesSelectProductsNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesSelectProductsRepository get() {
        return providePkgSelectProductsRepository$project_travelocityRelease(this.networkDataSourceProvider.get());
    }
}
