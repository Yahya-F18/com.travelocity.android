package com.expedia.bookings.tracking;

import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TravelStoryTrackingImpl_Factory implements InterfaceC86007c<TravelStoryTrackingImpl> {
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public TravelStoryTrackingImpl_Factory(InterfaceC83974a<UISPrimeTracking> interfaceC83974a) {
        this.uisPrimeTrackingProvider = interfaceC83974a;
    }

    public static TravelStoryTrackingImpl_Factory create(InterfaceC83974a<UISPrimeTracking> interfaceC83974a) {
        return new TravelStoryTrackingImpl_Factory(interfaceC83974a);
    }

    public static TravelStoryTrackingImpl newInstance(UISPrimeTracking uISPrimeTracking) {
        return new TravelStoryTrackingImpl(uISPrimeTracking);
    }

    @Override // xt3.InterfaceC83974a
    public TravelStoryTrackingImpl get() {
        return newInstance(this.uisPrimeTrackingProvider.get());
    }
}
