package com.expedia.cars.analytics;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.cars.common.CarsPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarsDropOffTracking_Factory implements InterfaceC86007c<CarsDropOffTracking> {
    private final InterfaceC83974a<AppAnalytics> appAnalyticsProvider;
    private final InterfaceC83974a<CarsPageLoadOmnitureTracking> carsPageLoadOmnitureTrackingProvider;
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final InterfaceC83974a<FirebaseCrashlyticsLogger> firebaseCrashlyticsLoggerProvider;
    private final InterfaceC83974a<CarsPageIdentityProvider> pageIdentityProvider;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public CarsDropOffTracking_Factory(InterfaceC83974a<ParentViewProvider> interfaceC83974a, InterfaceC83974a<UISPrimeTracking> interfaceC83974a2, InterfaceC83974a<CarsPageIdentityProvider> interfaceC83974a3, InterfaceC83974a<ExtensionProvider> interfaceC83974a4, InterfaceC83974a<AppAnalytics> interfaceC83974a5, InterfaceC83974a<CarsPageLoadOmnitureTracking> interfaceC83974a6, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a7) {
        this.parentViewProvider = interfaceC83974a;
        this.uisPrimeTrackingProvider = interfaceC83974a2;
        this.pageIdentityProvider = interfaceC83974a3;
        this.extensionProvider = interfaceC83974a4;
        this.appAnalyticsProvider = interfaceC83974a5;
        this.carsPageLoadOmnitureTrackingProvider = interfaceC83974a6;
        this.firebaseCrashlyticsLoggerProvider = interfaceC83974a7;
    }

    public static CarsDropOffTracking_Factory create(InterfaceC83974a<ParentViewProvider> interfaceC83974a, InterfaceC83974a<UISPrimeTracking> interfaceC83974a2, InterfaceC83974a<CarsPageIdentityProvider> interfaceC83974a3, InterfaceC83974a<ExtensionProvider> interfaceC83974a4, InterfaceC83974a<AppAnalytics> interfaceC83974a5, InterfaceC83974a<CarsPageLoadOmnitureTracking> interfaceC83974a6, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a7) {
        return new CarsDropOffTracking_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static CarsDropOffTracking newInstance(ParentViewProvider parentViewProvider, UISPrimeTracking uISPrimeTracking, CarsPageIdentityProvider carsPageIdentityProvider, ExtensionProvider extensionProvider, AppAnalytics appAnalytics, CarsPageLoadOmnitureTracking carsPageLoadOmnitureTracking, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        return new CarsDropOffTracking(parentViewProvider, uISPrimeTracking, carsPageIdentityProvider, extensionProvider, appAnalytics, carsPageLoadOmnitureTracking, firebaseCrashlyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public CarsDropOffTracking get() {
        return newInstance(this.parentViewProvider.get(), this.uisPrimeTrackingProvider.get(), this.pageIdentityProvider.get(), this.extensionProvider.get(), this.appAnalyticsProvider.get(), this.carsPageLoadOmnitureTrackingProvider.get(), this.firebaseCrashlyticsLoggerProvider.get());
    }
}
