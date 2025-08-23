package com.expedia.bookingservicing.genericBooking.review.p102vm;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookingservicing.common.action.BookingServicingActionFactory;
import com.expedia.bookingservicing.ntti.BookingServicingKeyComponents;
import tj0.InterfaceC72640c0;
import tz2.InterfaceC74590v;
import xl1.C83214c;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ReviewVm_Factory implements InterfaceC86007c<ReviewVm> {
    private final InterfaceC83974a<BookingServicingActionFactory> actionFactoryProvider;
    private final InterfaceC83974a<BookingServicingKeyComponents> bookingServicingKeyComponentsProvider;
    private final InterfaceC83974a<C83214c> getBookingServicingReviewUseCaseProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<InterfaceC74590v> trackingProvider;

    public ReviewVm_Factory(InterfaceC83974a<C83214c> interfaceC83974a, InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a2, InterfaceC83974a<InterfaceC74590v> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a5, InterfaceC83974a<BookingServicingKeyComponents> interfaceC83974a6) {
        this.getBookingServicingReviewUseCaseProvider = interfaceC83974a;
        this.actionFactoryProvider = interfaceC83974a2;
        this.trackingProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
        this.rumTrackerProvider = interfaceC83974a5;
        this.bookingServicingKeyComponentsProvider = interfaceC83974a6;
    }

    public static ReviewVm_Factory create(InterfaceC83974a<C83214c> interfaceC83974a, InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a2, InterfaceC83974a<InterfaceC74590v> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a5, InterfaceC83974a<BookingServicingKeyComponents> interfaceC83974a6) {
        return new ReviewVm_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static ReviewVm newInstance(C83214c c83214c, BookingServicingActionFactory bookingServicingActionFactory, InterfaceC74590v interfaceC74590v, TnLEvaluator tnLEvaluator, InterfaceC72640c0 interfaceC72640c0, BookingServicingKeyComponents bookingServicingKeyComponents) {
        return new ReviewVm(c83214c, bookingServicingActionFactory, interfaceC74590v, tnLEvaluator, interfaceC72640c0, bookingServicingKeyComponents);
    }

    @Override // xt3.InterfaceC83974a
    public ReviewVm get() {
        return newInstance(this.getBookingServicingReviewUseCaseProvider.get(), this.actionFactoryProvider.get(), this.trackingProvider.get(), this.tnLEvaluatorProvider.get(), this.rumTrackerProvider.get(), this.bookingServicingKeyComponentsProvider.get());
    }
}
