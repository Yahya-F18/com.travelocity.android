package com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CancelHeadsUpTracking_Factory implements InterfaceC86007c<CancelHeadsUpTracking> {
    private final InterfaceC83974a<InterfaceC74590v> bexTrackingProvider;
    private final InterfaceC83974a<UISPrimeData.PageIdentity> pageIdentityProvider;

    public CancelHeadsUpTracking_Factory(InterfaceC83974a<InterfaceC74590v> interfaceC83974a, InterfaceC83974a<UISPrimeData.PageIdentity> interfaceC83974a2) {
        this.bexTrackingProvider = interfaceC83974a;
        this.pageIdentityProvider = interfaceC83974a2;
    }

    public static CancelHeadsUpTracking_Factory create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a, InterfaceC83974a<UISPrimeData.PageIdentity> interfaceC83974a2) {
        return new CancelHeadsUpTracking_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CancelHeadsUpTracking newInstance(InterfaceC74590v interfaceC74590v, UISPrimeData.PageIdentity pageIdentity) {
        return new CancelHeadsUpTracking(interfaceC74590v, pageIdentity);
    }

    @Override // xt3.InterfaceC83974a
    public CancelHeadsUpTracking get() {
        return newInstance(this.bexTrackingProvider.get(), this.pageIdentityProvider.get());
    }
}
