package com.expedia.bookingservicing.acceptChanges.flight.screens.headsUp.p092vm;

import com.expedia.bookingservicing.acceptChanges.flight.screens.headsUp.tracking.AcceptHeadsUpTracking;
import com.expedia.bookingservicing.common.action.BookingServicingActionFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AcceptHeadsUpVm_Factory implements InterfaceC86007c<AcceptHeadsUpVm> {
    private final InterfaceC83974a<BookingServicingActionFactory> actionFactoryProvider;
    private final InterfaceC83974a<AcceptHeadsUpTracking> trackingProvider;

    public AcceptHeadsUpVm_Factory(InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a, InterfaceC83974a<AcceptHeadsUpTracking> interfaceC83974a2) {
        this.actionFactoryProvider = interfaceC83974a;
        this.trackingProvider = interfaceC83974a2;
    }

    public static AcceptHeadsUpVm_Factory create(InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a, InterfaceC83974a<AcceptHeadsUpTracking> interfaceC83974a2) {
        return new AcceptHeadsUpVm_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static AcceptHeadsUpVm newInstance(BookingServicingActionFactory bookingServicingActionFactory, AcceptHeadsUpTracking acceptHeadsUpTracking) {
        return new AcceptHeadsUpVm(bookingServicingActionFactory, acceptHeadsUpTracking);
    }

    @Override // xt3.InterfaceC83974a
    public AcceptHeadsUpVm get() {
        return newInstance(this.actionFactoryProvider.get(), this.trackingProvider.get());
    }
}
