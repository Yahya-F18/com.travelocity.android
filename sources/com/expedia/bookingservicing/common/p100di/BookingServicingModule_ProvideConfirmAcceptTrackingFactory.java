package com.expedia.bookingservicing.common.p100di;

import com.expedia.bookingservicing.acceptChanges.flight.screens.confirm.tracking.AcceptConfirmationTracking;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BookingServicingModule_ProvideConfirmAcceptTrackingFactory implements InterfaceC86007c<AcceptConfirmationTracking> {
    private final InterfaceC83974a<InterfaceC74590v> bexTrackingProvider;

    public BookingServicingModule_ProvideConfirmAcceptTrackingFactory(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        this.bexTrackingProvider = interfaceC83974a;
    }

    public static BookingServicingModule_ProvideConfirmAcceptTrackingFactory create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        return new BookingServicingModule_ProvideConfirmAcceptTrackingFactory(interfaceC83974a);
    }

    public static AcceptConfirmationTracking provideConfirmAcceptTracking(InterfaceC74590v interfaceC74590v) {
        return (AcceptConfirmationTracking) C86010f.m270122e(BookingServicingModule.INSTANCE.provideConfirmAcceptTracking(interfaceC74590v));
    }

    @Override // xt3.InterfaceC83974a
    public AcceptConfirmationTracking get() {
        return provideConfirmAcceptTracking(this.bexTrackingProvider.get());
    }
}
