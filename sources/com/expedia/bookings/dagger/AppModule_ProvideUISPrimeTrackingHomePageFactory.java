package com.expedia.bookings.dagger;

import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideUISPrimeTrackingHomePageFactory implements InterfaceC86007c<UISPrimeTracking> {
    private final InterfaceC83974a<UISPrimeTrackingImpl> implProvider;

    public AppModule_ProvideUISPrimeTrackingHomePageFactory(InterfaceC83974a<UISPrimeTrackingImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideUISPrimeTrackingHomePageFactory create(InterfaceC83974a<UISPrimeTrackingImpl> interfaceC83974a) {
        return new AppModule_ProvideUISPrimeTrackingHomePageFactory(interfaceC83974a);
    }

    public static UISPrimeTracking provideUISPrimeTrackingHomePage(UISPrimeTrackingImpl uISPrimeTrackingImpl) {
        return (UISPrimeTracking) C86010f.m270122e(AppModule.INSTANCE.provideUISPrimeTrackingHomePage(uISPrimeTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeTracking get() {
        return provideUISPrimeTrackingHomePage(this.implProvider.get());
    }
}
