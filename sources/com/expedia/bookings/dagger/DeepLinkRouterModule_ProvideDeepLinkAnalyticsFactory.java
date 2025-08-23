package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.DeepLinkAnalytics;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterModule_ProvideDeepLinkAnalyticsFactory implements InterfaceC86007c<DeepLinkAnalytics> {
    private final DeepLinkRouterModule module;

    public DeepLinkRouterModule_ProvideDeepLinkAnalyticsFactory(DeepLinkRouterModule deepLinkRouterModule) {
        this.module = deepLinkRouterModule;
    }

    public static DeepLinkRouterModule_ProvideDeepLinkAnalyticsFactory create(DeepLinkRouterModule deepLinkRouterModule) {
        return new DeepLinkRouterModule_ProvideDeepLinkAnalyticsFactory(deepLinkRouterModule);
    }

    public static DeepLinkAnalytics provideDeepLinkAnalytics(DeepLinkRouterModule deepLinkRouterModule) {
        return (DeepLinkAnalytics) C86010f.m270122e(deepLinkRouterModule.provideDeepLinkAnalytics());
    }

    @Override // xt3.InterfaceC83974a
    public DeepLinkAnalytics get() {
        return provideDeepLinkAnalytics(this.module);
    }
}
