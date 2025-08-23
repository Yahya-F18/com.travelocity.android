package com.expedia.bookingservicing.acceptChanges.flight.screens.confirm.p091vm;

import com.expedia.bookingservicing.acceptChanges.flight.screens.confirm.tracking.AcceptConfirmationTracking;
import com.expedia.bookingservicing.common.action.BookingServicingActionFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AcceptConfirmationVm_Factory implements InterfaceC86007c<AcceptConfirmationVm> {
    private final InterfaceC83974a<BookingServicingActionFactory> actionFactoryProvider;
    private final InterfaceC83974a<AcceptConfirmationTracking> trackingProvider;

    public AcceptConfirmationVm_Factory(InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a, InterfaceC83974a<AcceptConfirmationTracking> interfaceC83974a2) {
        this.actionFactoryProvider = interfaceC83974a;
        this.trackingProvider = interfaceC83974a2;
    }

    public static AcceptConfirmationVm_Factory create(InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a, InterfaceC83974a<AcceptConfirmationTracking> interfaceC83974a2) {
        return new AcceptConfirmationVm_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static AcceptConfirmationVm newInstance(BookingServicingActionFactory bookingServicingActionFactory, AcceptConfirmationTracking acceptConfirmationTracking) {
        return new AcceptConfirmationVm(bookingServicingActionFactory, acceptConfirmationTracking);
    }

    @Override // xt3.InterfaceC83974a
    public AcceptConfirmationVm get() {
        return newInstance(this.actionFactoryProvider.get(), this.trackingProvider.get());
    }
}
