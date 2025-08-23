package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.TripsSDUIDeepLinkRouter;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterModule_ProvidesTripsSDUIDeepLinkRouterFactory implements InterfaceC86007c<TripsSDUIDeepLinkRouter> {
    private final DeepLinkRouterModule module;

    public DeepLinkRouterModule_ProvidesTripsSDUIDeepLinkRouterFactory(DeepLinkRouterModule deepLinkRouterModule) {
        this.module = deepLinkRouterModule;
    }

    public static DeepLinkRouterModule_ProvidesTripsSDUIDeepLinkRouterFactory create(DeepLinkRouterModule deepLinkRouterModule) {
        return new DeepLinkRouterModule_ProvidesTripsSDUIDeepLinkRouterFactory(deepLinkRouterModule);
    }

    public static TripsSDUIDeepLinkRouter providesTripsSDUIDeepLinkRouter(DeepLinkRouterModule deepLinkRouterModule) {
        return (TripsSDUIDeepLinkRouter) C86010f.m270122e(deepLinkRouterModule.providesTripsSDUIDeepLinkRouter());
    }

    @Override // xt3.InterfaceC83974a
    public TripsSDUIDeepLinkRouter get() {
        return providesTripsSDUIDeepLinkRouter(this.module);
    }
}
