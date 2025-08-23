package com.expedia.bookingservicing.cancelBooking.flight.screens.review.p096vm;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookingservicing.cancelBooking.flight.screens.review.tracking.CancelReviewTracking;
import com.expedia.bookingservicing.common.action.BookingServicingActionFactory;
import com.expedia.bookingservicing.ntti.BookingServicingKeyComponents;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CancelReviewVm_Factory implements InterfaceC86007c<CancelReviewVm> {
    private final InterfaceC83974a<BookingServicingActionFactory> actionFactoryProvider;
    private final InterfaceC83974a<BookingServicingKeyComponents> bookingServicingKeyComponentsProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<CancelReviewTracking> trackingProvider;

    public CancelReviewVm_Factory(InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a, InterfaceC83974a<CancelReviewTracking> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4, InterfaceC83974a<BookingServicingKeyComponents> interfaceC83974a5) {
        this.actionFactoryProvider = interfaceC83974a;
        this.trackingProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
        this.rumTrackerProvider = interfaceC83974a4;
        this.bookingServicingKeyComponentsProvider = interfaceC83974a5;
    }

    public static CancelReviewVm_Factory create(InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a, InterfaceC83974a<CancelReviewTracking> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4, InterfaceC83974a<BookingServicingKeyComponents> interfaceC83974a5) {
        return new CancelReviewVm_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static CancelReviewVm newInstance(BookingServicingActionFactory bookingServicingActionFactory, CancelReviewTracking cancelReviewTracking, TnLEvaluator tnLEvaluator, InterfaceC72640c0 interfaceC72640c0, BookingServicingKeyComponents bookingServicingKeyComponents) {
        return new CancelReviewVm(bookingServicingActionFactory, cancelReviewTracking, tnLEvaluator, interfaceC72640c0, bookingServicingKeyComponents);
    }

    @Override // xt3.InterfaceC83974a
    public CancelReviewVm get() {
        return newInstance(this.actionFactoryProvider.get(), this.trackingProvider.get(), this.tnLEvaluatorProvider.get(), this.rumTrackerProvider.get(), this.bookingServicingKeyComponentsProvider.get());
    }
}
