package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.LandingDeepLinkParserHelper;
import com.expedia.bookings.deeplink.LandingDeepLinkParserHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.DeepLinkRouterCommonModule_ProvideLandingDeepLinkParserHelperFactory */
/* loaded from: classes4.dex */
public final class C10794x40213f68 implements InterfaceC86007c<LandingDeepLinkParserHelper> {
    private final InterfaceC83974a<LandingDeepLinkParserHelperImpl> implProvider;
    private final DeepLinkRouterCommonModule module;

    public C10794x40213f68(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<LandingDeepLinkParserHelperImpl> interfaceC83974a) {
        this.module = deepLinkRouterCommonModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10794x40213f68 create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<LandingDeepLinkParserHelperImpl> interfaceC83974a) {
        return new C10794x40213f68(deepLinkRouterCommonModule, interfaceC83974a);
    }

    public static LandingDeepLinkParserHelper provideLandingDeepLinkParserHelper(DeepLinkRouterCommonModule deepLinkRouterCommonModule, LandingDeepLinkParserHelperImpl landingDeepLinkParserHelperImpl) {
        return (LandingDeepLinkParserHelper) C86010f.m270122e(deepLinkRouterCommonModule.provideLandingDeepLinkParserHelper(landingDeepLinkParserHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public LandingDeepLinkParserHelper get() {
        return provideLandingDeepLinkParserHelper(this.module, this.implProvider.get());
    }
}
