package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.HomeDeepLinkParserHelper;
import com.expedia.bookings.deeplink.HomeDeepLinkParserHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterCommonModule_ProvedHomeDeepLinkParserHelperFactory implements InterfaceC86007c<HomeDeepLinkParserHelper> {
    private final InterfaceC83974a<HomeDeepLinkParserHelperImpl> implProvider;
    private final DeepLinkRouterCommonModule module;

    public DeepLinkRouterCommonModule_ProvedHomeDeepLinkParserHelperFactory(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<HomeDeepLinkParserHelperImpl> interfaceC83974a) {
        this.module = deepLinkRouterCommonModule;
        this.implProvider = interfaceC83974a;
    }

    public static DeepLinkRouterCommonModule_ProvedHomeDeepLinkParserHelperFactory create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<HomeDeepLinkParserHelperImpl> interfaceC83974a) {
        return new DeepLinkRouterCommonModule_ProvedHomeDeepLinkParserHelperFactory(deepLinkRouterCommonModule, interfaceC83974a);
    }

    public static HomeDeepLinkParserHelper provedHomeDeepLinkParserHelper(DeepLinkRouterCommonModule deepLinkRouterCommonModule, HomeDeepLinkParserHelperImpl homeDeepLinkParserHelperImpl) {
        return (HomeDeepLinkParserHelper) C86010f.m270122e(deepLinkRouterCommonModule.provedHomeDeepLinkParserHelper(homeDeepLinkParserHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public HomeDeepLinkParserHelper get() {
        return provedHomeDeepLinkParserHelper(this.module, this.implProvider.get());
    }
}
