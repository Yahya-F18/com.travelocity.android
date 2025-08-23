package com.expedia.bookings.deeplink;

import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class MerchandisingCampaignDeepLinkRouter_Factory implements InterfaceC86007c<MerchandisingCampaignDeepLinkRouter> {
    private final InterfaceC83974a<NavUtilsWrapper> navUtilsWrapperProvider;

    public MerchandisingCampaignDeepLinkRouter_Factory(InterfaceC83974a<NavUtilsWrapper> interfaceC83974a) {
        this.navUtilsWrapperProvider = interfaceC83974a;
    }

    public static MerchandisingCampaignDeepLinkRouter_Factory create(InterfaceC83974a<NavUtilsWrapper> interfaceC83974a) {
        return new MerchandisingCampaignDeepLinkRouter_Factory(interfaceC83974a);
    }

    public static MerchandisingCampaignDeepLinkRouter newInstance(NavUtilsWrapper navUtilsWrapper) {
        return new MerchandisingCampaignDeepLinkRouter(navUtilsWrapper);
    }

    @Override // xt3.InterfaceC83974a
    public MerchandisingCampaignDeepLinkRouter get() {
        return newInstance(this.navUtilsWrapperProvider.get());
    }
}
