package com.expedia.bookings.deeplink;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AffiliateShopDeeplinkParserImpl_Factory implements InterfaceC86007c<AffiliateShopDeeplinkParserImpl> {

    public static final class InstanceHolder {
        private static final AffiliateShopDeeplinkParserImpl_Factory INSTANCE = new AffiliateShopDeeplinkParserImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static AffiliateShopDeeplinkParserImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AffiliateShopDeeplinkParserImpl newInstance() {
        return new AffiliateShopDeeplinkParserImpl();
    }

    @Override // xt3.InterfaceC83974a
    public AffiliateShopDeeplinkParserImpl get() {
        return newInstance();
    }
}
