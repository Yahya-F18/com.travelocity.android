package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.tripstore.utils.TripsRepository;
import com.expedia.bookings.itin.tripstore.utils.TripsRepositoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripRepositoryModule_ProvideTripsRepository$trips_releaseFactory implements InterfaceC86007c<TripsRepository> {
    private final InterfaceC83974a<TripsRepositoryImpl> implProvider;
    private final TripRepositoryModule module;

    public TripRepositoryModule_ProvideTripsRepository$trips_releaseFactory(TripRepositoryModule tripRepositoryModule, InterfaceC83974a<TripsRepositoryImpl> interfaceC83974a) {
        this.module = tripRepositoryModule;
        this.implProvider = interfaceC83974a;
    }

    public static TripRepositoryModule_ProvideTripsRepository$trips_releaseFactory create(TripRepositoryModule tripRepositoryModule, InterfaceC83974a<TripsRepositoryImpl> interfaceC83974a) {
        return new TripRepositoryModule_ProvideTripsRepository$trips_releaseFactory(tripRepositoryModule, interfaceC83974a);
    }

    public static TripsRepository provideTripsRepository$trips_release(TripRepositoryModule tripRepositoryModule, TripsRepositoryImpl tripsRepositoryImpl) {
        return (TripsRepository) C86010f.m270122e(tripRepositoryModule.provideTripsRepository$trips_release(tripsRepositoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TripsRepository get() {
        return provideTripsRepository$trips_release(this.module, this.implProvider.get());
    }
}
