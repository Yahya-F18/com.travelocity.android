package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.usertoken.MatchUserTokenManager;
import com.expedia.bookings.deeplink.usertoken.MatchUserTokenManagerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterCommonModule_ProvideMatchUserTokenManagerFactory implements InterfaceC86007c<MatchUserTokenManager> {
    private final InterfaceC83974a<MatchUserTokenManagerImpl> matchUserTokenManagerImplProvider;
    private final DeepLinkRouterCommonModule module;

    public DeepLinkRouterCommonModule_ProvideMatchUserTokenManagerFactory(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<MatchUserTokenManagerImpl> interfaceC83974a) {
        this.module = deepLinkRouterCommonModule;
        this.matchUserTokenManagerImplProvider = interfaceC83974a;
    }

    public static DeepLinkRouterCommonModule_ProvideMatchUserTokenManagerFactory create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<MatchUserTokenManagerImpl> interfaceC83974a) {
        return new DeepLinkRouterCommonModule_ProvideMatchUserTokenManagerFactory(deepLinkRouterCommonModule, interfaceC83974a);
    }

    public static MatchUserTokenManager provideMatchUserTokenManager(DeepLinkRouterCommonModule deepLinkRouterCommonModule, MatchUserTokenManagerImpl matchUserTokenManagerImpl) {
        return (MatchUserTokenManager) C86010f.m270122e(deepLinkRouterCommonModule.provideMatchUserTokenManager(matchUserTokenManagerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public MatchUserTokenManager get() {
        return provideMatchUserTokenManager(this.module, this.matchUserTokenManagerImplProvider.get());
    }
}
