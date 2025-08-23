package com.expedia.bookingservicing.changeBooking.lodging.p099vm;

import com.expedia.bookingservicing.changeBooking.lodging.tracking.ChangeLandingTracking;
import com.expedia.bookingservicing.common.action.BookingServicingActionFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ChangeLandingVm_Factory implements InterfaceC86007c<ChangeLandingVm> {
    private final InterfaceC83974a<BookingServicingActionFactory> actionFactoryProvider;
    private final InterfaceC83974a<ChangeLandingTracking> trackingProvider;

    public ChangeLandingVm_Factory(InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a, InterfaceC83974a<ChangeLandingTracking> interfaceC83974a2) {
        this.actionFactoryProvider = interfaceC83974a;
        this.trackingProvider = interfaceC83974a2;
    }

    public static ChangeLandingVm_Factory create(InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a, InterfaceC83974a<ChangeLandingTracking> interfaceC83974a2) {
        return new ChangeLandingVm_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ChangeLandingVm newInstance(BookingServicingActionFactory bookingServicingActionFactory, ChangeLandingTracking changeLandingTracking) {
        return new ChangeLandingVm(bookingServicingActionFactory, changeLandingTracking);
    }

    @Override // xt3.InterfaceC83974a
    public ChangeLandingVm get() {
        return newInstance(this.actionFactoryProvider.get(), this.trackingProvider.get());
    }
}
