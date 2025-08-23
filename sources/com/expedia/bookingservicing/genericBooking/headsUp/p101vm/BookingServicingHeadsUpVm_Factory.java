package com.expedia.bookingservicing.genericBooking.headsUp.p101vm;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookingservicing.common.action.BookingServicingActionFactory;
import com.expedia.bookingservicing.ntti.BookingServicingKeyComponents;
import tj0.InterfaceC72640c0;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BookingServicingHeadsUpVm_Factory implements InterfaceC86007c<BookingServicingHeadsUpVm> {
    private final InterfaceC83974a<BookingServicingActionFactory> actionFactoryProvider;
    private final InterfaceC83974a<InterfaceC74590v> bexTrackingProvider;
    private final InterfaceC83974a<BookingServicingKeyComponents> bookingServicingKeyComponentsProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public BookingServicingHeadsUpVm_Factory(InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a, InterfaceC83974a<InterfaceC74590v> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4, InterfaceC83974a<BookingServicingKeyComponents> interfaceC83974a5) {
        this.actionFactoryProvider = interfaceC83974a;
        this.bexTrackingProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
        this.rumTrackerProvider = interfaceC83974a4;
        this.bookingServicingKeyComponentsProvider = interfaceC83974a5;
    }

    public static BookingServicingHeadsUpVm_Factory create(InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a, InterfaceC83974a<InterfaceC74590v> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4, InterfaceC83974a<BookingServicingKeyComponents> interfaceC83974a5) {
        return new BookingServicingHeadsUpVm_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static BookingServicingHeadsUpVm newInstance(BookingServicingActionFactory bookingServicingActionFactory, InterfaceC74590v interfaceC74590v, TnLEvaluator tnLEvaluator, InterfaceC72640c0 interfaceC72640c0, BookingServicingKeyComponents bookingServicingKeyComponents) {
        return new BookingServicingHeadsUpVm(bookingServicingActionFactory, interfaceC74590v, tnLEvaluator, interfaceC72640c0, bookingServicingKeyComponents);
    }

    @Override // xt3.InterfaceC83974a
    public BookingServicingHeadsUpVm get() {
        return newInstance(this.actionFactoryProvider.get(), this.bexTrackingProvider.get(), this.tnLEvaluatorProvider.get(), this.rumTrackerProvider.get(), this.bookingServicingKeyComponentsProvider.get());
    }
}
