package com.expedia.bookings.itin.confirmation.car.onlineCheckin;

import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationViewItineraryRouter;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CarOnlineCheckinViewModelImpl_Factory implements InterfaceC86007c<CarOnlineCheckinViewModelImpl> {
    private final InterfaceC83974a<ItinConfirmationTracking> itinConfirmationTrackingProvider;
    private final InterfaceC83974a<ItinConfirmationViewItineraryRouter> viewItineraryRouterProvider;

    public CarOnlineCheckinViewModelImpl_Factory(InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a, InterfaceC83974a<ItinConfirmationViewItineraryRouter> interfaceC83974a2) {
        this.itinConfirmationTrackingProvider = interfaceC83974a;
        this.viewItineraryRouterProvider = interfaceC83974a2;
    }

    public static CarOnlineCheckinViewModelImpl_Factory create(InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a, InterfaceC83974a<ItinConfirmationViewItineraryRouter> interfaceC83974a2) {
        return new CarOnlineCheckinViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CarOnlineCheckinViewModelImpl newInstance(ItinConfirmationTracking itinConfirmationTracking, ItinConfirmationViewItineraryRouter itinConfirmationViewItineraryRouter) {
        return new CarOnlineCheckinViewModelImpl(itinConfirmationTracking, itinConfirmationViewItineraryRouter);
    }

    @Override // xt3.InterfaceC83974a
    public CarOnlineCheckinViewModelImpl get() {
        return newInstance(this.itinConfirmationTrackingProvider.get(), this.viewItineraryRouterProvider.get());
    }
}
