package com.expedia.bookingservicing.common.p100di;

import com.expedia.bookingservicing.changeBooking.lodging.tracking.ChangeLandingTracking;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BookingServicingModule_ProvideChangeLandingTrackingFactory implements InterfaceC86007c<ChangeLandingTracking> {
    private final InterfaceC83974a<InterfaceC74590v> bexTrackingProvider;

    public BookingServicingModule_ProvideChangeLandingTrackingFactory(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        this.bexTrackingProvider = interfaceC83974a;
    }

    public static BookingServicingModule_ProvideChangeLandingTrackingFactory create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        return new BookingServicingModule_ProvideChangeLandingTrackingFactory(interfaceC83974a);
    }

    public static ChangeLandingTracking provideChangeLandingTracking(InterfaceC74590v interfaceC74590v) {
        return (ChangeLandingTracking) C86010f.m270122e(BookingServicingModule.INSTANCE.provideChangeLandingTracking(interfaceC74590v));
    }

    @Override // xt3.InterfaceC83974a
    public ChangeLandingTracking get() {
        return provideChangeLandingTracking(this.bexTrackingProvider.get());
    }
}
