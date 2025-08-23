package com.expedia.analytics.appsflyer;

import com.expedia.bookings.platformfeatures.user.UserState;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AppsFlyerTrackingImpl_Factory implements InterfaceC86007c<AppsFlyerTrackingImpl> {
    private final InterfaceC83974a<AppsFlyerEventTracking> appsFlyerEventTrackingProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public AppsFlyerTrackingImpl_Factory(InterfaceC83974a<AppsFlyerEventTracking> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2) {
        this.appsFlyerEventTrackingProvider = interfaceC83974a;
        this.userStateProvider = interfaceC83974a2;
    }

    public static AppsFlyerTrackingImpl_Factory create(InterfaceC83974a<AppsFlyerEventTracking> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2) {
        return new AppsFlyerTrackingImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static AppsFlyerTrackingImpl newInstance(AppsFlyerEventTracking appsFlyerEventTracking, UserState userState) {
        return new AppsFlyerTrackingImpl(appsFlyerEventTracking, userState);
    }

    @Override // xt3.InterfaceC83974a
    public AppsFlyerTrackingImpl get() {
        return newInstance(this.appsFlyerEventTrackingProvider.get(), this.userStateProvider.get());
    }
}
