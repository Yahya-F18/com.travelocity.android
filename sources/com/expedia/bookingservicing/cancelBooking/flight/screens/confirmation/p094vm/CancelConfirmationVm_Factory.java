package com.expedia.bookingservicing.cancelBooking.flight.screens.confirmation.p094vm;

import com.expedia.bookingservicing.cancelBooking.flight.screens.confirmation.tracking.CancelConfirmationTracking;
import com.expedia.bookingservicing.common.action.BookingServicingActionFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CancelConfirmationVm_Factory implements InterfaceC86007c<CancelConfirmationVm> {
    private final InterfaceC83974a<BookingServicingActionFactory> actionFactoryProvider;
    private final InterfaceC83974a<CancelConfirmationTracking> trackingProvider;

    public CancelConfirmationVm_Factory(InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a, InterfaceC83974a<CancelConfirmationTracking> interfaceC83974a2) {
        this.actionFactoryProvider = interfaceC83974a;
        this.trackingProvider = interfaceC83974a2;
    }

    public static CancelConfirmationVm_Factory create(InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a, InterfaceC83974a<CancelConfirmationTracking> interfaceC83974a2) {
        return new CancelConfirmationVm_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CancelConfirmationVm newInstance(BookingServicingActionFactory bookingServicingActionFactory, CancelConfirmationTracking cancelConfirmationTracking) {
        return new CancelConfirmationVm(bookingServicingActionFactory, cancelConfirmationTracking);
    }

    @Override // xt3.InterfaceC83974a
    public CancelConfirmationVm get() {
        return newInstance(this.actionFactoryProvider.get(), this.trackingProvider.get());
    }
}
