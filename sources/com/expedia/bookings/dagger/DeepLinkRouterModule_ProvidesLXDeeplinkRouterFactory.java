package com.expedia.bookings.dagger;

import com.expedia.bookings.p082lx.deeplinkrouter.LXDeepLinkRouter;
import com.expedia.bookings.p082lx.deeplinkrouter.LXDeepLinkRouterImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterModule_ProvidesLXDeeplinkRouterFactory implements InterfaceC86007c<LXDeepLinkRouter> {
    private final DeepLinkRouterModule module;
    private final InterfaceC83974a<LXDeepLinkRouterImpl> routerProvider;

    public DeepLinkRouterModule_ProvidesLXDeeplinkRouterFactory(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<LXDeepLinkRouterImpl> interfaceC83974a) {
        this.module = deepLinkRouterModule;
        this.routerProvider = interfaceC83974a;
    }

    public static DeepLinkRouterModule_ProvidesLXDeeplinkRouterFactory create(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<LXDeepLinkRouterImpl> interfaceC83974a) {
        return new DeepLinkRouterModule_ProvidesLXDeeplinkRouterFactory(deepLinkRouterModule, interfaceC83974a);
    }

    public static LXDeepLinkRouter providesLXDeeplinkRouter(DeepLinkRouterModule deepLinkRouterModule, LXDeepLinkRouterImpl lXDeepLinkRouterImpl) {
        return (LXDeepLinkRouter) C86010f.m270122e(deepLinkRouterModule.providesLXDeeplinkRouter(lXDeepLinkRouterImpl));
    }

    @Override // xt3.InterfaceC83974a
    public LXDeepLinkRouter get() {
        return providesLXDeeplinkRouter(this.module, this.routerProvider.get());
    }
}
