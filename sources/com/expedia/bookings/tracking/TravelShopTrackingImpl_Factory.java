package com.expedia.bookings.tracking;

import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TravelShopTrackingImpl_Factory implements InterfaceC86007c<TravelShopTrackingImpl> {
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public TravelShopTrackingImpl_Factory(InterfaceC83974a<UISPrimeTracking> interfaceC83974a) {
        this.uisPrimeTrackingProvider = interfaceC83974a;
    }

    public static TravelShopTrackingImpl_Factory create(InterfaceC83974a<UISPrimeTracking> interfaceC83974a) {
        return new TravelShopTrackingImpl_Factory(interfaceC83974a);
    }

    public static TravelShopTrackingImpl newInstance(UISPrimeTracking uISPrimeTracking) {
        return new TravelShopTrackingImpl(uISPrimeTracking);
    }

    @Override // xt3.InterfaceC83974a
    public TravelShopTrackingImpl get() {
        return newInstance(this.uisPrimeTrackingProvider.get());
    }
}
