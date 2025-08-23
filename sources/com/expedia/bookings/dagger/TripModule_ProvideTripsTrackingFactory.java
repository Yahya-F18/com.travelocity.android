package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.tracking.TripsTracking;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripModule_ProvideTripsTrackingFactory implements InterfaceC86007c<ITripsTracking> {
    private final InterfaceC83974a<TripsTracking> implProvider;
    private final TripModule module;

    public TripModule_ProvideTripsTrackingFactory(TripModule tripModule, InterfaceC83974a<TripsTracking> interfaceC83974a) {
        this.module = tripModule;
        this.implProvider = interfaceC83974a;
    }

    public static TripModule_ProvideTripsTrackingFactory create(TripModule tripModule, InterfaceC83974a<TripsTracking> interfaceC83974a) {
        return new TripModule_ProvideTripsTrackingFactory(tripModule, interfaceC83974a);
    }

    public static ITripsTracking provideTripsTracking(TripModule tripModule, TripsTracking tripsTracking) {
        return (ITripsTracking) C86010f.m270122e(tripModule.provideTripsTracking(tripsTracking));
    }

    @Override // xt3.InterfaceC83974a
    public ITripsTracking get() {
        return provideTripsTracking(this.module, this.implProvider.get());
    }
}
