package com.expedia.analytics.appsflyer;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AppsFlyerDeepLinkListener_Factory implements InterfaceC86007c<AppsFlyerDeepLinkListener> {
    private final InterfaceC83974a<AppsFlyerDeepLinkSource> appsFlyerDeeplinkSourceProvider;

    public AppsFlyerDeepLinkListener_Factory(InterfaceC83974a<AppsFlyerDeepLinkSource> interfaceC83974a) {
        this.appsFlyerDeeplinkSourceProvider = interfaceC83974a;
    }

    public static AppsFlyerDeepLinkListener_Factory create(InterfaceC83974a<AppsFlyerDeepLinkSource> interfaceC83974a) {
        return new AppsFlyerDeepLinkListener_Factory(interfaceC83974a);
    }

    public static AppsFlyerDeepLinkListener newInstance(AppsFlyerDeepLinkSource appsFlyerDeepLinkSource) {
        return new AppsFlyerDeepLinkListener(appsFlyerDeepLinkSource);
    }

    @Override // xt3.InterfaceC83974a
    public AppsFlyerDeepLinkListener get() {
        return newInstance(this.appsFlyerDeeplinkSourceProvider.get());
    }
}
