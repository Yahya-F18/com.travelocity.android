package com.expedia.bookings.itin.tracking;

import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripsTracking_Factory implements InterfaceC86007c<TripsTracking> {
    private final InterfaceC83974a<TripTrackingUtils> tripsTrackingUtilsProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public TripsTracking_Factory(InterfaceC83974a<TripTrackingUtils> interfaceC83974a, InterfaceC83974a<UISPrimeTracking> interfaceC83974a2) {
        this.tripsTrackingUtilsProvider = interfaceC83974a;
        this.uisPrimeTrackingProvider = interfaceC83974a2;
    }

    public static TripsTracking_Factory create(InterfaceC83974a<TripTrackingUtils> interfaceC83974a, InterfaceC83974a<UISPrimeTracking> interfaceC83974a2) {
        return new TripsTracking_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsTracking newInstance(TripTrackingUtils tripTrackingUtils, UISPrimeTracking uISPrimeTracking) {
        return new TripsTracking(tripTrackingUtils, uISPrimeTracking);
    }

    @Override // xt3.InterfaceC83974a
    public TripsTracking get() {
        return newInstance(this.tripsTrackingUtilsProvider.get(), this.uisPrimeTrackingProvider.get());
    }
}
