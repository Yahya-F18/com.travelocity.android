package com.expedia.analytics.appsflyer;

import android.content.Context;
import com.appsflyer.AppsFlyerLib;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AppsFlyerEventTrackingImpl_Factory implements InterfaceC86007c<AppsFlyerEventTrackingImpl> {
    private final InterfaceC83974a<AppsFlyerLib> appsFlyerLibProvider;
    private final InterfaceC83974a<Context> contextProvider;

    public AppsFlyerEventTrackingImpl_Factory(InterfaceC83974a<AppsFlyerLib> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2) {
        this.appsFlyerLibProvider = interfaceC83974a;
        this.contextProvider = interfaceC83974a2;
    }

    public static AppsFlyerEventTrackingImpl_Factory create(InterfaceC83974a<AppsFlyerLib> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2) {
        return new AppsFlyerEventTrackingImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static AppsFlyerEventTrackingImpl newInstance(AppsFlyerLib appsFlyerLib, Context context) {
        return new AppsFlyerEventTrackingImpl(appsFlyerLib, context);
    }

    @Override // xt3.InterfaceC83974a
    public AppsFlyerEventTrackingImpl get() {
        return newInstance(this.appsFlyerLibProvider.get(), this.contextProvider.get());
    }
}
