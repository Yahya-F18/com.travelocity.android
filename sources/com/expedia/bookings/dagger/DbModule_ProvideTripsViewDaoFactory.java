package com.expedia.bookings.dagger;

import com.expedia.bookings.data.AppDatabase;
import com.expedia.bookings.sdui.p087db.dao.TripsViewDao;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DbModule_ProvideTripsViewDaoFactory implements InterfaceC86007c<TripsViewDao> {
    private final InterfaceC83974a<AppDatabase> dbProvider;

    public DbModule_ProvideTripsViewDaoFactory(InterfaceC83974a<AppDatabase> interfaceC83974a) {
        this.dbProvider = interfaceC83974a;
    }

    public static DbModule_ProvideTripsViewDaoFactory create(InterfaceC83974a<AppDatabase> interfaceC83974a) {
        return new DbModule_ProvideTripsViewDaoFactory(interfaceC83974a);
    }

    public static TripsViewDao provideTripsViewDao(AppDatabase appDatabase) {
        return (TripsViewDao) C86010f.m270122e(DbModule.INSTANCE.provideTripsViewDao(appDatabase));
    }

    @Override // xt3.InterfaceC83974a
    public TripsViewDao get() {
        return provideTripsViewDao(this.dbProvider.get());
    }
}
