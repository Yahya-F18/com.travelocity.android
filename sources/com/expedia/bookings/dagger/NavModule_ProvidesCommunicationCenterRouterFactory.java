package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.CommunicationCenterDeeplinkRouter;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NavModule_ProvidesCommunicationCenterRouterFactory implements InterfaceC86007c<CommunicationCenterDeeplinkRouter> {
    private final NavModule module;

    public NavModule_ProvidesCommunicationCenterRouterFactory(NavModule navModule) {
        this.module = navModule;
    }

    public static NavModule_ProvidesCommunicationCenterRouterFactory create(NavModule navModule) {
        return new NavModule_ProvidesCommunicationCenterRouterFactory(navModule);
    }

    public static CommunicationCenterDeeplinkRouter providesCommunicationCenterRouter(NavModule navModule) {
        return (CommunicationCenterDeeplinkRouter) C86010f.m270122e(navModule.providesCommunicationCenterRouter());
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterDeeplinkRouter get() {
        return providesCommunicationCenterRouter(this.module);
    }
}
