package com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.p095vm;

import com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.tracking.CancelHeadsUpTracking;
import com.expedia.bookingservicing.common.action.BookingServicingActionFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CancelHeadsUpVm_Factory implements InterfaceC86007c<CancelHeadsUpVm> {
    private final InterfaceC83974a<BookingServicingActionFactory> actionFactoryProvider;
    private final InterfaceC83974a<CancelHeadsUpTracking> trackingProvider;

    public CancelHeadsUpVm_Factory(InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a, InterfaceC83974a<CancelHeadsUpTracking> interfaceC83974a2) {
        this.actionFactoryProvider = interfaceC83974a;
        this.trackingProvider = interfaceC83974a2;
    }

    public static CancelHeadsUpVm_Factory create(InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a, InterfaceC83974a<CancelHeadsUpTracking> interfaceC83974a2) {
        return new CancelHeadsUpVm_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CancelHeadsUpVm newInstance(BookingServicingActionFactory bookingServicingActionFactory, CancelHeadsUpTracking cancelHeadsUpTracking) {
        return new CancelHeadsUpVm(bookingServicingActionFactory, cancelHeadsUpTracking);
    }

    @Override // xt3.InterfaceC83974a
    public CancelHeadsUpVm get() {
        return newInstance(this.actionFactoryProvider.get(), this.trackingProvider.get());
    }
}
