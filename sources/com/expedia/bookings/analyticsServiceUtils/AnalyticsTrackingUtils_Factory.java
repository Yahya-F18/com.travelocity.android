package com.expedia.bookings.analyticsServiceUtils;

import com.google.android.gms.appset.AppSetIdClient;
import com.google.firebase.analytics.FirebaseAnalytics;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AnalyticsTrackingUtils_Factory implements InterfaceC86007c<AnalyticsTrackingUtils> {
    private final InterfaceC83974a<AppSetIdClient> appSetIdClientProvider;
    private final InterfaceC83974a<AbstractC84087k0> coroutineDispatcherProvider;
    private final InterfaceC83974a<FirebaseAnalytics> firebaseAnalyticsProvider;
    private final InterfaceC83974a<AdvertisingIdClientHelper> gAidClientProvider;
    private final InterfaceC83974a<Boolean> isGoogleApiAvailableResultCodeProvider;

    public AnalyticsTrackingUtils_Factory(InterfaceC83974a<FirebaseAnalytics> interfaceC83974a, InterfaceC83974a<AppSetIdClient> interfaceC83974a2, InterfaceC83974a<AdvertisingIdClientHelper> interfaceC83974a3, InterfaceC83974a<Boolean> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5) {
        this.firebaseAnalyticsProvider = interfaceC83974a;
        this.appSetIdClientProvider = interfaceC83974a2;
        this.gAidClientProvider = interfaceC83974a3;
        this.isGoogleApiAvailableResultCodeProvider = interfaceC83974a4;
        this.coroutineDispatcherProvider = interfaceC83974a5;
    }

    public static AnalyticsTrackingUtils_Factory create(InterfaceC83974a<FirebaseAnalytics> interfaceC83974a, InterfaceC83974a<AppSetIdClient> interfaceC83974a2, InterfaceC83974a<AdvertisingIdClientHelper> interfaceC83974a3, InterfaceC83974a<Boolean> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5) {
        return new AnalyticsTrackingUtils_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static AnalyticsTrackingUtils newInstance(FirebaseAnalytics firebaseAnalytics, AppSetIdClient appSetIdClient, AdvertisingIdClientHelper advertisingIdClientHelper, boolean z14, AbstractC84087k0 abstractC84087k0) {
        return new AnalyticsTrackingUtils(firebaseAnalytics, appSetIdClient, advertisingIdClientHelper, z14, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public AnalyticsTrackingUtils get() {
        return newInstance(this.firebaseAnalyticsProvider.get(), this.appSetIdClientProvider.get(), this.gAidClientProvider.get(), this.isGoogleApiAvailableResultCodeProvider.get().booleanValue(), this.coroutineDispatcherProvider.get());
    }
}
