package com.expedia.bookings.itin.confirmation.earnedmessaging;

import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.tripstore.data.Itin;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationEarnedMessagingViewModelImpl_Factory implements InterfaceC86007c<ItinConfirmationEarnedMessagingViewModelImpl> {
    private final InterfaceC83974a<ItinConfirmationTracking> itinConfirmationTrackingProvider;
    private final InterfaceC83974a<Itin> itinProvider;

    public ItinConfirmationEarnedMessagingViewModelImpl_Factory(InterfaceC83974a<Itin> interfaceC83974a, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a2) {
        this.itinProvider = interfaceC83974a;
        this.itinConfirmationTrackingProvider = interfaceC83974a2;
    }

    public static ItinConfirmationEarnedMessagingViewModelImpl_Factory create(InterfaceC83974a<Itin> interfaceC83974a, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a2) {
        return new ItinConfirmationEarnedMessagingViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ItinConfirmationEarnedMessagingViewModelImpl newInstance(Itin itin, ItinConfirmationTracking itinConfirmationTracking) {
        return new ItinConfirmationEarnedMessagingViewModelImpl(itin, itinConfirmationTracking);
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationEarnedMessagingViewModelImpl get() {
        return newInstance(this.itinProvider.get(), this.itinConfirmationTrackingProvider.get());
    }
}
