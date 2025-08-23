package com.expedia.bookings.deeplink;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class MerchandisingCampaignDeepLinkParserHelperImpl_Factory implements InterfaceC86007c<MerchandisingCampaignDeepLinkParserHelperImpl> {

    public static final class InstanceHolder {
        private static final MerchandisingCampaignDeepLinkParserHelperImpl_Factory INSTANCE = new MerchandisingCampaignDeepLinkParserHelperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static MerchandisingCampaignDeepLinkParserHelperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MerchandisingCampaignDeepLinkParserHelperImpl newInstance() {
        return new MerchandisingCampaignDeepLinkParserHelperImpl();
    }

    @Override // xt3.InterfaceC83974a
    public MerchandisingCampaignDeepLinkParserHelperImpl get() {
        return newInstance();
    }
}
