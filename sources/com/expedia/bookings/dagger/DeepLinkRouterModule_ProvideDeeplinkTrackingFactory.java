package com.expedia.bookings.dagger;

import com.expedia.bookings.tracking.DeepLinkTracking;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterModule_ProvideDeeplinkTrackingFactory implements InterfaceC86007c<DeepLinkTracking> {
    private final DeepLinkRouterModule module;

    public DeepLinkRouterModule_ProvideDeeplinkTrackingFactory(DeepLinkRouterModule deepLinkRouterModule) {
        this.module = deepLinkRouterModule;
    }

    public static DeepLinkRouterModule_ProvideDeeplinkTrackingFactory create(DeepLinkRouterModule deepLinkRouterModule) {
        return new DeepLinkRouterModule_ProvideDeeplinkTrackingFactory(deepLinkRouterModule);
    }

    public static DeepLinkTracking provideDeeplinkTracking(DeepLinkRouterModule deepLinkRouterModule) {
        return (DeepLinkTracking) C86010f.m270122e(deepLinkRouterModule.provideDeeplinkTracking());
    }

    @Override // xt3.InterfaceC83974a
    public DeepLinkTracking get() {
        return provideDeeplinkTracking(this.module);
    }
}
