package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.IDeepLinkRouter;
import com.expedia.p148vm.launch.DeepLinkRouter;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterModule_ProvideIDeepLinkRouterFactory implements InterfaceC86007c<IDeepLinkRouter> {
    private final DeepLinkRouterModule module;
    private final InterfaceC83974a<DeepLinkRouter> routerProvider;

    public DeepLinkRouterModule_ProvideIDeepLinkRouterFactory(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<DeepLinkRouter> interfaceC83974a) {
        this.module = deepLinkRouterModule;
        this.routerProvider = interfaceC83974a;
    }

    public static DeepLinkRouterModule_ProvideIDeepLinkRouterFactory create(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<DeepLinkRouter> interfaceC83974a) {
        return new DeepLinkRouterModule_ProvideIDeepLinkRouterFactory(deepLinkRouterModule, interfaceC83974a);
    }

    public static IDeepLinkRouter provideIDeepLinkRouter(DeepLinkRouterModule deepLinkRouterModule, DeepLinkRouter deepLinkRouter) {
        return (IDeepLinkRouter) C86010f.m270122e(deepLinkRouterModule.provideIDeepLinkRouter(deepLinkRouter));
    }

    @Override // xt3.InterfaceC83974a
    public IDeepLinkRouter get() {
        return provideIDeepLinkRouter(this.module, this.routerProvider.get());
    }
}
