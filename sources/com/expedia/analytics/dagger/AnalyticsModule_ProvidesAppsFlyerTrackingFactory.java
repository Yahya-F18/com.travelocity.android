package com.expedia.analytics.dagger;

import com.expedia.analytics.appsflyer.AppsFlyerEventTracking;
import com.expedia.analytics.appsflyer.AppsFlyerTracking;
import com.expedia.bookings.platformfeatures.user.UserState;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AnalyticsModule_ProvidesAppsFlyerTrackingFactory implements InterfaceC86007c<AppsFlyerTracking> {
    private final InterfaceC83974a<AppsFlyerEventTracking> appsFlyerEventTrackingProvider;
    private final AnalyticsModule module;
    private final InterfaceC83974a<UserState> userStateProvider;

    public AnalyticsModule_ProvidesAppsFlyerTrackingFactory(AnalyticsModule analyticsModule, InterfaceC83974a<AppsFlyerEventTracking> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2) {
        this.module = analyticsModule;
        this.appsFlyerEventTrackingProvider = interfaceC83974a;
        this.userStateProvider = interfaceC83974a2;
    }

    public static AnalyticsModule_ProvidesAppsFlyerTrackingFactory create(AnalyticsModule analyticsModule, InterfaceC83974a<AppsFlyerEventTracking> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2) {
        return new AnalyticsModule_ProvidesAppsFlyerTrackingFactory(analyticsModule, interfaceC83974a, interfaceC83974a2);
    }

    public static AppsFlyerTracking providesAppsFlyerTracking(AnalyticsModule analyticsModule, AppsFlyerEventTracking appsFlyerEventTracking, UserState userState) {
        return (AppsFlyerTracking) C86010f.m270122e(analyticsModule.providesAppsFlyerTracking(appsFlyerEventTracking, userState));
    }

    @Override // xt3.InterfaceC83974a
    public AppsFlyerTracking get() {
        return providesAppsFlyerTracking(this.module, this.appsFlyerEventTrackingProvider.get(), this.userStateProvider.get());
    }
}
