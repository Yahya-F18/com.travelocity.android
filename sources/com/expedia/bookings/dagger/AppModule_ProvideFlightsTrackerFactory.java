package com.expedia.bookings.dagger;

import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideFlightsTrackerFactory implements InterfaceC86007c<UISPrimeTracking> {
    private final InterfaceC83974a<UISPrimeTrackingImpl> implProvider;

    public AppModule_ProvideFlightsTrackerFactory(InterfaceC83974a<UISPrimeTrackingImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideFlightsTrackerFactory create(InterfaceC83974a<UISPrimeTrackingImpl> interfaceC83974a) {
        return new AppModule_ProvideFlightsTrackerFactory(interfaceC83974a);
    }

    public static UISPrimeTracking provideFlightsTracker(UISPrimeTrackingImpl uISPrimeTrackingImpl) {
        return (UISPrimeTracking) C86010f.m270122e(AppModule.INSTANCE.provideFlightsTracker(uISPrimeTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeTracking get() {
        return provideFlightsTracker(this.implProvider.get());
    }
}
