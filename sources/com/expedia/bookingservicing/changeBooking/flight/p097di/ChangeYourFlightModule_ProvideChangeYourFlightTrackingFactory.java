package com.expedia.bookingservicing.changeBooking.flight.p097di;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.bookingservicing.changeBooking.flight.tracking.ChangeYourFlightTracking;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ChangeYourFlightModule_ProvideChangeYourFlightTrackingFactory implements InterfaceC86007c<ChangeYourFlightTracking> {
    private final InterfaceC83974a<InterfaceC74590v> bexTrackingProvider;
    private final InterfaceC83974a<UISPrimeData.PageIdentity> pageIdentityProvider;

    public ChangeYourFlightModule_ProvideChangeYourFlightTrackingFactory(InterfaceC83974a<InterfaceC74590v> interfaceC83974a, InterfaceC83974a<UISPrimeData.PageIdentity> interfaceC83974a2) {
        this.bexTrackingProvider = interfaceC83974a;
        this.pageIdentityProvider = interfaceC83974a2;
    }

    public static ChangeYourFlightModule_ProvideChangeYourFlightTrackingFactory create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a, InterfaceC83974a<UISPrimeData.PageIdentity> interfaceC83974a2) {
        return new ChangeYourFlightModule_ProvideChangeYourFlightTrackingFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static ChangeYourFlightTracking provideChangeYourFlightTracking(InterfaceC74590v interfaceC74590v, UISPrimeData.PageIdentity pageIdentity) {
        return (ChangeYourFlightTracking) C86010f.m270122e(ChangeYourFlightModule.INSTANCE.provideChangeYourFlightTracking(interfaceC74590v, pageIdentity));
    }

    @Override // xt3.InterfaceC83974a
    public ChangeYourFlightTracking get() {
        return provideChangeYourFlightTracking(this.bexTrackingProvider.get(), this.pageIdentityProvider.get());
    }
}
