package com.expedia.bookingservicing.common.p100di;

import com.expedia.bookingservicing.cancelBooking.flight.screens.confirmation.tracking.CancelConfirmationTracking;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BookingServicingModule_ProvideCancelConfirmationTrackingFactory implements InterfaceC86007c<CancelConfirmationTracking> {
    private final InterfaceC83974a<InterfaceC74590v> bexTrackingProvider;

    public BookingServicingModule_ProvideCancelConfirmationTrackingFactory(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        this.bexTrackingProvider = interfaceC83974a;
    }

    public static BookingServicingModule_ProvideCancelConfirmationTrackingFactory create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        return new BookingServicingModule_ProvideCancelConfirmationTrackingFactory(interfaceC83974a);
    }

    public static CancelConfirmationTracking provideCancelConfirmationTracking(InterfaceC74590v interfaceC74590v) {
        return (CancelConfirmationTracking) C86010f.m270122e(BookingServicingModule.INSTANCE.provideCancelConfirmationTracking(interfaceC74590v));
    }

    @Override // xt3.InterfaceC83974a
    public CancelConfirmationTracking get() {
        return provideCancelConfirmationTracking(this.bexTrackingProvider.get());
    }
}
