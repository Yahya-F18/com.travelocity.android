package com.expedia.bookingservicing.common.p100di;

import com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.tracking.CancelHeadsUpTracking;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BookingServicingModule_ProvideCancelHeadsUpTrackingFactory implements InterfaceC86007c<CancelHeadsUpTracking> {
    private final InterfaceC83974a<InterfaceC74590v> bexTrackingProvider;

    public BookingServicingModule_ProvideCancelHeadsUpTrackingFactory(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        this.bexTrackingProvider = interfaceC83974a;
    }

    public static BookingServicingModule_ProvideCancelHeadsUpTrackingFactory create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        return new BookingServicingModule_ProvideCancelHeadsUpTrackingFactory(interfaceC83974a);
    }

    public static CancelHeadsUpTracking provideCancelHeadsUpTracking(InterfaceC74590v interfaceC74590v) {
        return (CancelHeadsUpTracking) C86010f.m270122e(BookingServicingModule.INSTANCE.provideCancelHeadsUpTracking(interfaceC74590v));
    }

    @Override // xt3.InterfaceC83974a
    public CancelHeadsUpTracking get() {
        return provideCancelHeadsUpTracking(this.bexTrackingProvider.get());
    }
}
