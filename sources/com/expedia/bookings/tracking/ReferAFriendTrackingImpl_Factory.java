package com.expedia.bookings.tracking;

import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ReferAFriendTrackingImpl_Factory implements InterfaceC86007c<ReferAFriendTrackingImpl> {
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public ReferAFriendTrackingImpl_Factory(InterfaceC83974a<UISPrimeTracking> interfaceC83974a) {
        this.uisPrimeTrackingProvider = interfaceC83974a;
    }

    public static ReferAFriendTrackingImpl_Factory create(InterfaceC83974a<UISPrimeTracking> interfaceC83974a) {
        return new ReferAFriendTrackingImpl_Factory(interfaceC83974a);
    }

    public static ReferAFriendTrackingImpl newInstance(UISPrimeTracking uISPrimeTracking) {
        return new ReferAFriendTrackingImpl(uISPrimeTracking);
    }

    @Override // xt3.InterfaceC83974a
    public ReferAFriendTrackingImpl get() {
        return newInstance(this.uisPrimeTrackingProvider.get());
    }
}
