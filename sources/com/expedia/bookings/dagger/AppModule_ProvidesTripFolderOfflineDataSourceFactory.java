package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.tripstore.utils.TripFolderOfflineDataSource;
import com.expedia.bookings.itin.tripstore.utils.TripFolderOfflineDataSourceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesTripFolderOfflineDataSourceFactory implements InterfaceC86007c<TripFolderOfflineDataSource> {
    private final InterfaceC83974a<TripFolderOfflineDataSourceImpl> implProvider;

    public AppModule_ProvidesTripFolderOfflineDataSourceFactory(InterfaceC83974a<TripFolderOfflineDataSourceImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesTripFolderOfflineDataSourceFactory create(InterfaceC83974a<TripFolderOfflineDataSourceImpl> interfaceC83974a) {
        return new AppModule_ProvidesTripFolderOfflineDataSourceFactory(interfaceC83974a);
    }

    public static TripFolderOfflineDataSource providesTripFolderOfflineDataSource(TripFolderOfflineDataSourceImpl tripFolderOfflineDataSourceImpl) {
        return (TripFolderOfflineDataSource) C86010f.m270122e(AppModule.INSTANCE.providesTripFolderOfflineDataSource(tripFolderOfflineDataSourceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TripFolderOfflineDataSource get() {
        return providesTripFolderOfflineDataSource(this.implProvider.get());
    }
}
