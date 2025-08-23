package com.expedia.bookings.deeplink;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AffiliateShopDeeplinkHandlerImpl_Factory implements InterfaceC86007c<AffiliateShopDeeplinkHandlerImpl> {
    private final InterfaceC83974a<NavUtilsWrapper> navUtilsProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public AffiliateShopDeeplinkHandlerImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a2) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.navUtilsProvider = interfaceC83974a2;
    }

    public static AffiliateShopDeeplinkHandlerImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a2) {
        return new AffiliateShopDeeplinkHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static AffiliateShopDeeplinkHandlerImpl newInstance(TnLEvaluator tnLEvaluator, NavUtilsWrapper navUtilsWrapper) {
        return new AffiliateShopDeeplinkHandlerImpl(tnLEvaluator, navUtilsWrapper);
    }

    @Override // xt3.InterfaceC83974a
    public AffiliateShopDeeplinkHandlerImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.navUtilsProvider.get());
    }
}
