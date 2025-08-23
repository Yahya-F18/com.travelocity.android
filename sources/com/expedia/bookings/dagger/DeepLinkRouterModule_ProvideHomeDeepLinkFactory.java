package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.HomeDeepLink;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterModule_ProvideHomeDeepLinkFactory implements InterfaceC86007c<HomeDeepLink> {
    private final DeepLinkRouterModule module;

    public DeepLinkRouterModule_ProvideHomeDeepLinkFactory(DeepLinkRouterModule deepLinkRouterModule) {
        this.module = deepLinkRouterModule;
    }

    public static DeepLinkRouterModule_ProvideHomeDeepLinkFactory create(DeepLinkRouterModule deepLinkRouterModule) {
        return new DeepLinkRouterModule_ProvideHomeDeepLinkFactory(deepLinkRouterModule);
    }

    public static HomeDeepLink provideHomeDeepLink(DeepLinkRouterModule deepLinkRouterModule) {
        return (HomeDeepLink) C86010f.m270122e(deepLinkRouterModule.provideHomeDeepLink());
    }

    @Override // xt3.InterfaceC83974a
    public HomeDeepLink get() {
        return provideHomeDeepLink(this.module);
    }
}
