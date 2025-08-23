package com.expedia.bookings.dagger;

import com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource;
import com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideTripsViewOfflineDataSourceFactory implements InterfaceC86007c<TripsViewOfflineDataSource> {
    private final InterfaceC83974a<TripsViewOfflineDataSourceImpl> implProvider;

    public AppModule_ProvideTripsViewOfflineDataSourceFactory(InterfaceC83974a<TripsViewOfflineDataSourceImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideTripsViewOfflineDataSourceFactory create(InterfaceC83974a<TripsViewOfflineDataSourceImpl> interfaceC83974a) {
        return new AppModule_ProvideTripsViewOfflineDataSourceFactory(interfaceC83974a);
    }

    public static TripsViewOfflineDataSource provideTripsViewOfflineDataSource(TripsViewOfflineDataSourceImpl tripsViewOfflineDataSourceImpl) {
        return (TripsViewOfflineDataSource) C86010f.m270122e(AppModule.INSTANCE.provideTripsViewOfflineDataSource(tripsViewOfflineDataSourceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TripsViewOfflineDataSource get() {
        return provideTripsViewOfflineDataSource(this.implProvider.get());
    }
}
