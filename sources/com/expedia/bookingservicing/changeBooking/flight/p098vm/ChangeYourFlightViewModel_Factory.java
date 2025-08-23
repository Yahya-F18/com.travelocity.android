package com.expedia.bookingservicing.changeBooking.flight.p098vm;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookingservicing.changeBooking.flight.tracking.ChangeYourFlightTracking;
import com.expedia.bookingservicing.common.action.BookingServicingActionFactory;
import com.expedia.bookingservicing.ntti.BookingServicingKeyComponents;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ChangeYourFlightViewModel_Factory implements InterfaceC86007c<ChangeYourFlightViewModel> {
    private final InterfaceC83974a<BookingServicingActionFactory> actionFactoryProvider;
    private final InterfaceC83974a<BookingServicingKeyComponents> bookingServicingKeyComponentsProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<ChangeYourFlightTracking> trackingProvider;

    public ChangeYourFlightViewModel_Factory(InterfaceC83974a<ChangeYourFlightTracking> interfaceC83974a, InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4, InterfaceC83974a<BookingServicingKeyComponents> interfaceC83974a5) {
        this.trackingProvider = interfaceC83974a;
        this.actionFactoryProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
        this.rumTrackerProvider = interfaceC83974a4;
        this.bookingServicingKeyComponentsProvider = interfaceC83974a5;
    }

    public static ChangeYourFlightViewModel_Factory create(InterfaceC83974a<ChangeYourFlightTracking> interfaceC83974a, InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4, InterfaceC83974a<BookingServicingKeyComponents> interfaceC83974a5) {
        return new ChangeYourFlightViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static ChangeYourFlightViewModel newInstance(ChangeYourFlightTracking changeYourFlightTracking, BookingServicingActionFactory bookingServicingActionFactory, TnLEvaluator tnLEvaluator, InterfaceC72640c0 interfaceC72640c0, BookingServicingKeyComponents bookingServicingKeyComponents) {
        return new ChangeYourFlightViewModel(changeYourFlightTracking, bookingServicingActionFactory, tnLEvaluator, interfaceC72640c0, bookingServicingKeyComponents);
    }

    @Override // xt3.InterfaceC83974a
    public ChangeYourFlightViewModel get() {
        return newInstance(this.trackingProvider.get(), this.actionFactoryProvider.get(), this.tnLEvaluatorProvider.get(), this.rumTrackerProvider.get(), this.bookingServicingKeyComponentsProvider.get());
    }
}
