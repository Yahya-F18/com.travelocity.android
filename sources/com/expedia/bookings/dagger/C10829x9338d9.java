package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.car.onlineCheckin.CarOnlineCheckinViewModel;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationViewItineraryRouter;
import kotlin.jvm.functions.Function0;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideCarOnlineCheckinViewModel$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10829x9338d9 implements InterfaceC86007c<Function0<CarOnlineCheckinViewModel>> {
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<ItinConfirmationTracking> trackingProvider;
    private final InterfaceC83974a<ItinConfirmationViewItineraryRouter> viewItineraryRouterProvider;

    public C10829x9338d9(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a, InterfaceC83974a<ItinConfirmationViewItineraryRouter> interfaceC83974a2) {
        this.module = itinConfirmationScreenModule;
        this.trackingProvider = interfaceC83974a;
        this.viewItineraryRouterProvider = interfaceC83974a2;
    }

    public static C10829x9338d9 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a, InterfaceC83974a<ItinConfirmationViewItineraryRouter> interfaceC83974a2) {
        return new C10829x9338d9(itinConfirmationScreenModule, interfaceC83974a, interfaceC83974a2);
    }

    public static Function0<CarOnlineCheckinViewModel> provideCarOnlineCheckinViewModel$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinConfirmationTracking itinConfirmationTracking, ItinConfirmationViewItineraryRouter itinConfirmationViewItineraryRouter) {
        return (Function0) C86010f.m270122e(itinConfirmationScreenModule.provideCarOnlineCheckinViewModel$trips_release(itinConfirmationTracking, itinConfirmationViewItineraryRouter));
    }

    @Override // xt3.InterfaceC83974a
    public Function0<CarOnlineCheckinViewModel> get() {
        return provideCarOnlineCheckinViewModel$trips_release(this.module, this.trackingProvider.get(), this.viewItineraryRouterProvider.get());
    }
}
