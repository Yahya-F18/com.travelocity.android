package com.expedia.bookingservicing.common.p100di;

import com.expedia.bookingservicing.cancelBooking.flight.screens.review.tracking.CancelReviewTracking;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BookingServicingModule_ProvideReviewCancelTrackingFactory implements InterfaceC86007c<CancelReviewTracking> {
    private final InterfaceC83974a<InterfaceC74590v> bexTrackingProvider;

    public BookingServicingModule_ProvideReviewCancelTrackingFactory(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        this.bexTrackingProvider = interfaceC83974a;
    }

    public static BookingServicingModule_ProvideReviewCancelTrackingFactory create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        return new BookingServicingModule_ProvideReviewCancelTrackingFactory(interfaceC83974a);
    }

    public static CancelReviewTracking provideReviewCancelTracking(InterfaceC74590v interfaceC74590v) {
        return (CancelReviewTracking) C86010f.m270122e(BookingServicingModule.INSTANCE.provideReviewCancelTracking(interfaceC74590v));
    }

    @Override // xt3.InterfaceC83974a
    public CancelReviewTracking get() {
        return provideReviewCancelTracking(this.bexTrackingProvider.get());
    }
}
