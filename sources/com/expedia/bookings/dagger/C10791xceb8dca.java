package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.AffiliateShopDeeplinkParser;
import com.expedia.bookings.deeplink.AffiliateShopDeeplinkParserImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.DeepLinkRouterCommonModule_ProvideAffiliateShopDeeplinkParserFactory */
/* loaded from: classes4.dex */
public final class C10791xceb8dca implements InterfaceC86007c<AffiliateShopDeeplinkParser> {
    private final InterfaceC83974a<AffiliateShopDeeplinkParserImpl> implProvider;
    private final DeepLinkRouterCommonModule module;

    public C10791xceb8dca(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<AffiliateShopDeeplinkParserImpl> interfaceC83974a) {
        this.module = deepLinkRouterCommonModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10791xceb8dca create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<AffiliateShopDeeplinkParserImpl> interfaceC83974a) {
        return new C10791xceb8dca(deepLinkRouterCommonModule, interfaceC83974a);
    }

    public static AffiliateShopDeeplinkParser provideAffiliateShopDeeplinkParser(DeepLinkRouterCommonModule deepLinkRouterCommonModule, AffiliateShopDeeplinkParserImpl affiliateShopDeeplinkParserImpl) {
        return (AffiliateShopDeeplinkParser) C86010f.m270122e(deepLinkRouterCommonModule.provideAffiliateShopDeeplinkParser(affiliateShopDeeplinkParserImpl));
    }

    @Override // xt3.InterfaceC83974a
    public AffiliateShopDeeplinkParser get() {
        return provideAffiliateShopDeeplinkParser(this.module, this.implProvider.get());
    }
}
