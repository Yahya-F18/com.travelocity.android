package com.expedia.analytics.dagger;

import com.expedia.analytics.appsflyer.AppsFlyerEventTracking;
import com.expedia.analytics.appsflyer.AppsFlyerEventTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AppsFlyerModule_ProvidesAppsFlyerEventTrackingFactory implements InterfaceC86007c<AppsFlyerEventTracking> {
    private final InterfaceC83974a<AppsFlyerEventTrackingImpl> implProvider;

    public AppsFlyerModule_ProvidesAppsFlyerEventTrackingFactory(InterfaceC83974a<AppsFlyerEventTrackingImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppsFlyerModule_ProvidesAppsFlyerEventTrackingFactory create(InterfaceC83974a<AppsFlyerEventTrackingImpl> interfaceC83974a) {
        return new AppsFlyerModule_ProvidesAppsFlyerEventTrackingFactory(interfaceC83974a);
    }

    public static AppsFlyerEventTracking providesAppsFlyerEventTracking(AppsFlyerEventTrackingImpl appsFlyerEventTrackingImpl) {
        return (AppsFlyerEventTracking) C86010f.m270122e(AppsFlyerModule.INSTANCE.providesAppsFlyerEventTracking(appsFlyerEventTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public AppsFlyerEventTracking get() {
        return providesAppsFlyerEventTracking(this.implProvider.get());
    }
}
