package com.expedia.bookingservicing.acceptChanges.flight.screens.review.p093vm;

import com.expedia.bookingservicing.acceptChanges.flight.screens.review.tracking.AcceptReviewTracking;
import com.expedia.bookingservicing.common.action.BookingServicingActionFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AcceptReviewVm_Factory implements InterfaceC86007c<AcceptReviewVm> {
    private final InterfaceC83974a<BookingServicingActionFactory> actionFactoryProvider;
    private final InterfaceC83974a<AcceptReviewTracking> trackingProvider;

    public AcceptReviewVm_Factory(InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a, InterfaceC83974a<AcceptReviewTracking> interfaceC83974a2) {
        this.actionFactoryProvider = interfaceC83974a;
        this.trackingProvider = interfaceC83974a2;
    }

    public static AcceptReviewVm_Factory create(InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a, InterfaceC83974a<AcceptReviewTracking> interfaceC83974a2) {
        return new AcceptReviewVm_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static AcceptReviewVm newInstance(BookingServicingActionFactory bookingServicingActionFactory, AcceptReviewTracking acceptReviewTracking) {
        return new AcceptReviewVm(bookingServicingActionFactory, acceptReviewTracking);
    }

    @Override // xt3.InterfaceC83974a
    public AcceptReviewVm get() {
        return newInstance(this.actionFactoryProvider.get(), this.trackingProvider.get());
    }
}
