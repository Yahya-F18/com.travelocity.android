package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.tripstore.utils.TripSyncStateModel;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesTripSyncStateModelFactory implements InterfaceC86007c<TripSyncStateModel> {

    public static final class InstanceHolder {
        private static final AppModule_ProvidesTripSyncStateModelFactory INSTANCE = new AppModule_ProvidesTripSyncStateModelFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvidesTripSyncStateModelFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripSyncStateModel providesTripSyncStateModel() {
        return (TripSyncStateModel) C86010f.m270122e(AppModule.INSTANCE.providesTripSyncStateModel());
    }

    @Override // xt3.InterfaceC83974a
    public TripSyncStateModel get() {
        return providesTripSyncStateModel();
    }
}
