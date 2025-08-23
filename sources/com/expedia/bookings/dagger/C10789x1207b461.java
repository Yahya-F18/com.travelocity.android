package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.AffiliateShopDeeplinkHandler;
import com.expedia.bookings.deeplink.AffiliateShopDeeplinkHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.DeepLinkRouterCommonModule_ProvideAffiliateShopDeeplinkHandlerFactory */
/* loaded from: classes4.dex */
public final class C10789x1207b461 implements InterfaceC86007c<AffiliateShopDeeplinkHandler> {
    private final InterfaceC83974a<AffiliateShopDeeplinkHandlerImpl> implProvider;
    private final DeepLinkRouterCommonModule module;

    public C10789x1207b461(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<AffiliateShopDeeplinkHandlerImpl> interfaceC83974a) {
        this.module = deepLinkRouterCommonModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10789x1207b461 create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<AffiliateShopDeeplinkHandlerImpl> interfaceC83974a) {
        return new C10789x1207b461(deepLinkRouterCommonModule, interfaceC83974a);
    }

    public static AffiliateShopDeeplinkHandler provideAffiliateShopDeeplinkHandler(DeepLinkRouterCommonModule deepLinkRouterCommonModule, AffiliateShopDeeplinkHandlerImpl affiliateShopDeeplinkHandlerImpl) {
        return (AffiliateShopDeeplinkHandler) C86010f.m270122e(deepLinkRouterCommonModule.provideAffiliateShopDeeplinkHandler(affiliateShopDeeplinkHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public AffiliateShopDeeplinkHandler get() {
        return provideAffiliateShopDeeplinkHandler(this.module, this.implProvider.get());
    }
}
