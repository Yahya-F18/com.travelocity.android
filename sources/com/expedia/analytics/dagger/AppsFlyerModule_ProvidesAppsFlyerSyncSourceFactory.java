package com.expedia.analytics.dagger;

import com.expedia.analytics.appsflyer.AppsFlyerDeepLinkSource;
import com.expedia.analytics.appsflyer.AppsFlyerDeepLinkSourceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AppsFlyerModule_ProvidesAppsFlyerSyncSourceFactory implements InterfaceC86007c<AppsFlyerDeepLinkSource> {
    private final InterfaceC83974a<AppsFlyerDeepLinkSourceImpl> appsFlyerDeepLinkSourceImplProvider;

    public AppsFlyerModule_ProvidesAppsFlyerSyncSourceFactory(InterfaceC83974a<AppsFlyerDeepLinkSourceImpl> interfaceC83974a) {
        this.appsFlyerDeepLinkSourceImplProvider = interfaceC83974a;
    }

    public static AppsFlyerModule_ProvidesAppsFlyerSyncSourceFactory create(InterfaceC83974a<AppsFlyerDeepLinkSourceImpl> interfaceC83974a) {
        return new AppsFlyerModule_ProvidesAppsFlyerSyncSourceFactory(interfaceC83974a);
    }

    public static AppsFlyerDeepLinkSource providesAppsFlyerSyncSource(AppsFlyerDeepLinkSourceImpl appsFlyerDeepLinkSourceImpl) {
        return (AppsFlyerDeepLinkSource) C86010f.m270122e(AppsFlyerModule.INSTANCE.providesAppsFlyerSyncSource(appsFlyerDeepLinkSourceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public AppsFlyerDeepLinkSource get() {
        return providesAppsFlyerSyncSource(this.appsFlyerDeepLinkSourceImplProvider.get());
    }
}
