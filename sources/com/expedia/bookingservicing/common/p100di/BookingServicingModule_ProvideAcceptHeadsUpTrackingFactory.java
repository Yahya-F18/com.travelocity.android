package com.expedia.bookingservicing.common.p100di;

import com.expedia.bookingservicing.acceptChanges.flight.screens.headsUp.tracking.AcceptHeadsUpTracking;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BookingServicingModule_ProvideAcceptHeadsUpTrackingFactory implements InterfaceC86007c<AcceptHeadsUpTracking> {
    private final InterfaceC83974a<InterfaceC74590v> bexTrackingProvider;

    public BookingServicingModule_ProvideAcceptHeadsUpTrackingFactory(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        this.bexTrackingProvider = interfaceC83974a;
    }

    public static BookingServicingModule_ProvideAcceptHeadsUpTrackingFactory create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        return new BookingServicingModule_ProvideAcceptHeadsUpTrackingFactory(interfaceC83974a);
    }

    public static AcceptHeadsUpTracking provideAcceptHeadsUpTracking(InterfaceC74590v interfaceC74590v) {
        return (AcceptHeadsUpTracking) C86010f.m270122e(BookingServicingModule.INSTANCE.provideAcceptHeadsUpTracking(interfaceC74590v));
    }

    @Override // xt3.InterfaceC83974a
    public AcceptHeadsUpTracking get() {
        return provideAcceptHeadsUpTracking(this.bexTrackingProvider.get());
    }
}
