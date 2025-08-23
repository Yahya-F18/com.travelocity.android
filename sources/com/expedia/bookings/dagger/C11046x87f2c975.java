package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.tripstore.TripsStorageManager;
import com.expedia.bookings.itin.tripstore.TripsStorageManagerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.TripRepositoryModule_ProvideTripsStorageManager$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C11046x87f2c975 implements InterfaceC86007c<TripsStorageManager> {
    private final InterfaceC83974a<TripsStorageManagerImpl> implProvider;
    private final TripRepositoryModule module;

    public C11046x87f2c975(TripRepositoryModule tripRepositoryModule, InterfaceC83974a<TripsStorageManagerImpl> interfaceC83974a) {
        this.module = tripRepositoryModule;
        this.implProvider = interfaceC83974a;
    }

    public static C11046x87f2c975 create(TripRepositoryModule tripRepositoryModule, InterfaceC83974a<TripsStorageManagerImpl> interfaceC83974a) {
        return new C11046x87f2c975(tripRepositoryModule, interfaceC83974a);
    }

    public static TripsStorageManager provideTripsStorageManager$trips_release(TripRepositoryModule tripRepositoryModule, TripsStorageManagerImpl tripsStorageManagerImpl) {
        return (TripsStorageManager) C86010f.m270122e(tripRepositoryModule.provideTripsStorageManager$trips_release(tripsStorageManagerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TripsStorageManager get() {
        return provideTripsStorageManager$trips_release(this.module, this.implProvider.get());
    }
}
