package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.MerchandisingCampaignDeepLinkParserHelper;
import com.expedia.bookings.deeplink.MerchandisingCampaignDeepLinkParserHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.DeepLinkRouterCommonModule_ProvideMerchandisingCampaignDeepLinkParserHelperFactory */
/* loaded from: classes4.dex */
public final class C10795xdbd6aef implements InterfaceC86007c<MerchandisingCampaignDeepLinkParserHelper> {
    private final InterfaceC83974a<MerchandisingCampaignDeepLinkParserHelperImpl> implProvider;
    private final DeepLinkRouterCommonModule module;

    public C10795xdbd6aef(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<MerchandisingCampaignDeepLinkParserHelperImpl> interfaceC83974a) {
        this.module = deepLinkRouterCommonModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10795xdbd6aef create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<MerchandisingCampaignDeepLinkParserHelperImpl> interfaceC83974a) {
        return new C10795xdbd6aef(deepLinkRouterCommonModule, interfaceC83974a);
    }

    public static MerchandisingCampaignDeepLinkParserHelper provideMerchandisingCampaignDeepLinkParserHelper(DeepLinkRouterCommonModule deepLinkRouterCommonModule, MerchandisingCampaignDeepLinkParserHelperImpl merchandisingCampaignDeepLinkParserHelperImpl) {
        return (MerchandisingCampaignDeepLinkParserHelper) C86010f.m270122e(deepLinkRouterCommonModule.provideMerchandisingCampaignDeepLinkParserHelper(merchandisingCampaignDeepLinkParserHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public MerchandisingCampaignDeepLinkParserHelper get() {
        return provideMerchandisingCampaignDeepLinkParserHelper(this.module, this.implProvider.get());
    }
}
