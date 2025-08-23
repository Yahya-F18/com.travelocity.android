package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.AffiliateShopDeeplinkHandlerImpl;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.DeepLinkRouterCommonModule_ProvideAffiliateShopDeeplinkHandlerImplFactory */
/* loaded from: classes4.dex */
public final class C10790x8812c2a1 implements InterfaceC86007c<AffiliateShopDeeplinkHandlerImpl> {
    private final DeepLinkRouterCommonModule module;
    private final InterfaceC83974a<NavUtilsWrapper> navUtilsWrapperProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public C10790x8812c2a1(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.module = deepLinkRouterCommonModule;
        this.navUtilsWrapperProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static C10790x8812c2a1 create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new C10790x8812c2a1(deepLinkRouterCommonModule, interfaceC83974a, interfaceC83974a2);
    }

    public static AffiliateShopDeeplinkHandlerImpl provideAffiliateShopDeeplinkHandlerImpl(DeepLinkRouterCommonModule deepLinkRouterCommonModule, NavUtilsWrapper navUtilsWrapper, TnLEvaluator tnLEvaluator) {
        return (AffiliateShopDeeplinkHandlerImpl) C86010f.m270122e(deepLinkRouterCommonModule.provideAffiliateShopDeeplinkHandlerImpl(navUtilsWrapper, tnLEvaluator));
    }

    @Override // xt3.InterfaceC83974a
    public AffiliateShopDeeplinkHandlerImpl get() {
        return provideAffiliateShopDeeplinkHandlerImpl(this.module, this.navUtilsWrapperProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
