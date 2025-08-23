package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.trips.TripsClickStreamTracking;
import com.expedia.bookings.tracking.TripsTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideTripsTrackingFactory implements InterfaceC86007c<TripsClickStreamTracking> {
    private final InterfaceC83974a<TripsTrackingImpl> tripsTrackingProvider;

    public AppModule_ProvideTripsTrackingFactory(InterfaceC83974a<TripsTrackingImpl> interfaceC83974a) {
        this.tripsTrackingProvider = interfaceC83974a;
    }

    public static AppModule_ProvideTripsTrackingFactory create(InterfaceC83974a<TripsTrackingImpl> interfaceC83974a) {
        return new AppModule_ProvideTripsTrackingFactory(interfaceC83974a);
    }

    public static TripsClickStreamTracking provideTripsTracking(TripsTrackingImpl tripsTrackingImpl) {
        return (TripsClickStreamTracking) C86010f.m270122e(AppModule.INSTANCE.provideTripsTracking(tripsTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TripsClickStreamTracking get() {
        return provideTripsTracking(this.tripsTrackingProvider.get());
    }
}
