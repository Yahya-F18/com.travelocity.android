package com.expedia.bookings.dagger;

import com.expedia.packages.network.primers.PackagesPrimersNetworkDataSource;
import com.expedia.packages.network.primers.PackagesPrimersRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvidePackagesSelectProductsPrimersRepositoryFactory */
/* loaded from: classes4.dex */
public final class C11012x14b1430a implements InterfaceC86007c<PackagesPrimersRepository> {
    private final InterfaceC83974a<PackagesPrimersNetworkDataSource> networkDataSourceProvider;

    public C11012x14b1430a(InterfaceC83974a<PackagesPrimersNetworkDataSource> interfaceC83974a) {
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static C11012x14b1430a create(InterfaceC83974a<PackagesPrimersNetworkDataSource> interfaceC83974a) {
        return new C11012x14b1430a(interfaceC83974a);
    }

    public static PackagesPrimersRepository providePackagesSelectProductsPrimersRepository(PackagesPrimersNetworkDataSource packagesPrimersNetworkDataSource) {
        return (PackagesPrimersRepository) C86010f.m270122e(PackageModuleV2.INSTANCE.providePackagesSelectProductsPrimersRepository(packagesPrimersNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesPrimersRepository get() {
        return providePackagesSelectProductsPrimersRepository(this.networkDataSourceProvider.get());
    }
}
