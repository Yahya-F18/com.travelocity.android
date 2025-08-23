package com.expedia.bookings.dagger;

import com.expedia.p125lx.tracking.LXSearchTrackingSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterModule_ProvideLXTrackingFactory implements InterfaceC86007c<LXSearchTrackingSource> {
    private final DeepLinkRouterModule module;

    public DeepLinkRouterModule_ProvideLXTrackingFactory(DeepLinkRouterModule deepLinkRouterModule) {
        this.module = deepLinkRouterModule;
    }

    public static DeepLinkRouterModule_ProvideLXTrackingFactory create(DeepLinkRouterModule deepLinkRouterModule) {
        return new DeepLinkRouterModule_ProvideLXTrackingFactory(deepLinkRouterModule);
    }

    public static LXSearchTrackingSource provideLXTracking(DeepLinkRouterModule deepLinkRouterModule) {
        return (LXSearchTrackingSource) C86010f.m270122e(deepLinkRouterModule.provideLXTracking());
    }

    @Override // xt3.InterfaceC83974a
    public LXSearchTrackingSource get() {
        return provideLXTracking(this.module);
    }
}
