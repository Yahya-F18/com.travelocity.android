package com.expedia.bookingservicing.common.p100di;

import com.expedia.bookingservicing.acceptChanges.flight.screens.review.tracking.AcceptReviewTracking;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BookingServicingModule_ProvideReviewAcceptTrackingFactory implements InterfaceC86007c<AcceptReviewTracking> {
    private final InterfaceC83974a<InterfaceC74590v> bexTrackingProvider;

    public BookingServicingModule_ProvideReviewAcceptTrackingFactory(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        this.bexTrackingProvider = interfaceC83974a;
    }

    public static BookingServicingModule_ProvideReviewAcceptTrackingFactory create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        return new BookingServicingModule_ProvideReviewAcceptTrackingFactory(interfaceC83974a);
    }

    public static AcceptReviewTracking provideReviewAcceptTracking(InterfaceC74590v interfaceC74590v) {
        return (AcceptReviewTracking) C86010f.m270122e(BookingServicingModule.INSTANCE.provideReviewAcceptTracking(interfaceC74590v));
    }

    @Override // xt3.InterfaceC83974a
    public AcceptReviewTracking get() {
        return provideReviewAcceptTracking(this.bexTrackingProvider.get());
    }
}
