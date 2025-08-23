package com.expedia.bookings.dagger;

import com.expedia.bookings.data.AppDatabase;
import com.expedia.legacy.search.data.PackageRecentSearchDAO;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DbModule_ProvidePackageRecentSearchDAOFactory implements InterfaceC86007c<PackageRecentSearchDAO> {
    private final InterfaceC83974a<AppDatabase> appDBProvider;

    public DbModule_ProvidePackageRecentSearchDAOFactory(InterfaceC83974a<AppDatabase> interfaceC83974a) {
        this.appDBProvider = interfaceC83974a;
    }

    public static DbModule_ProvidePackageRecentSearchDAOFactory create(InterfaceC83974a<AppDatabase> interfaceC83974a) {
        return new DbModule_ProvidePackageRecentSearchDAOFactory(interfaceC83974a);
    }

    public static PackageRecentSearchDAO providePackageRecentSearchDAO(AppDatabase appDatabase) {
        return (PackageRecentSearchDAO) C86010f.m270122e(DbModule.INSTANCE.providePackageRecentSearchDAO(appDatabase));
    }

    @Override // xt3.InterfaceC83974a
    public PackageRecentSearchDAO get() {
        return providePackageRecentSearchDAO(this.appDBProvider.get());
    }
}
