package com.expedia.bookingservicing.genericBooking.headsUp.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BookingServicingHeadsUpTracking_Factory implements InterfaceC86007c<BookingServicingHeadsUpTracking> {
    private final InterfaceC83974a<InterfaceC74590v> bexTrackingProvider;
    private final InterfaceC83974a<UISPrimeData.PageIdentity> pageIdentityProvider;

    public BookingServicingHeadsUpTracking_Factory(InterfaceC83974a<InterfaceC74590v> interfaceC83974a, InterfaceC83974a<UISPrimeData.PageIdentity> interfaceC83974a2) {
        this.bexTrackingProvider = interfaceC83974a;
        this.pageIdentityProvider = interfaceC83974a2;
    }

    public static BookingServicingHeadsUpTracking_Factory create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a, InterfaceC83974a<UISPrimeData.PageIdentity> interfaceC83974a2) {
        return new BookingServicingHeadsUpTracking_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static BookingServicingHeadsUpTracking newInstance(InterfaceC74590v interfaceC74590v, UISPrimeData.PageIdentity pageIdentity) {
        return new BookingServicingHeadsUpTracking(interfaceC74590v, pageIdentity);
    }

    @Override // xt3.InterfaceC83974a
    public BookingServicingHeadsUpTracking get() {
        return newInstance(this.bexTrackingProvider.get(), this.pageIdentityProvider.get());
    }
}
