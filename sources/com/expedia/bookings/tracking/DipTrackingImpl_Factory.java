package com.expedia.bookings.tracking;

import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DipTrackingImpl_Factory implements InterfaceC86007c<DipTrackingImpl> {
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public DipTrackingImpl_Factory(InterfaceC83974a<UISPrimeTracking> interfaceC83974a) {
        this.uisPrimeTrackingProvider = interfaceC83974a;
    }

    public static DipTrackingImpl_Factory create(InterfaceC83974a<UISPrimeTracking> interfaceC83974a) {
        return new DipTrackingImpl_Factory(interfaceC83974a);
    }

    public static DipTrackingImpl newInstance(UISPrimeTracking uISPrimeTracking) {
        return new DipTrackingImpl(uISPrimeTracking);
    }

    @Override // xt3.InterfaceC83974a
    public DipTrackingImpl get() {
        return newInstance(this.uisPrimeTrackingProvider.get());
    }
}
