package com.expedia.bookings.dagger;

import com.expedia.bookings.services.usertoken.MatchUserTokenApi;
import com.expedia.bookings.services.usertoken.MatchUserTokenService;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterCommonModule_ProvideMatchUserTokenServiceFactory implements InterfaceC86007c<MatchUserTokenService> {
    private final InterfaceC83974a<MatchUserTokenApi> matchUserTokenApiProvider;
    private final DeepLinkRouterCommonModule module;

    public DeepLinkRouterCommonModule_ProvideMatchUserTokenServiceFactory(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<MatchUserTokenApi> interfaceC83974a) {
        this.module = deepLinkRouterCommonModule;
        this.matchUserTokenApiProvider = interfaceC83974a;
    }

    public static DeepLinkRouterCommonModule_ProvideMatchUserTokenServiceFactory create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<MatchUserTokenApi> interfaceC83974a) {
        return new DeepLinkRouterCommonModule_ProvideMatchUserTokenServiceFactory(deepLinkRouterCommonModule, interfaceC83974a);
    }

    public static MatchUserTokenService provideMatchUserTokenService(DeepLinkRouterCommonModule deepLinkRouterCommonModule, MatchUserTokenApi matchUserTokenApi) {
        return (MatchUserTokenService) C86010f.m270122e(deepLinkRouterCommonModule.provideMatchUserTokenService(matchUserTokenApi));
    }

    @Override // xt3.InterfaceC83974a
    public MatchUserTokenService get() {
        return provideMatchUserTokenService(this.module, this.matchUserTokenApiProvider.get());
    }
}
