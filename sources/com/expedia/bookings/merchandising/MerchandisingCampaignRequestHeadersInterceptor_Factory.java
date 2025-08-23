package com.expedia.bookings.merchandising;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class MerchandisingCampaignRequestHeadersInterceptor_Factory implements InterfaceC86007c<MerchandisingCampaignRequestHeadersInterceptor> {

    public static final class InstanceHolder {
        private static final MerchandisingCampaignRequestHeadersInterceptor_Factory INSTANCE = new MerchandisingCampaignRequestHeadersInterceptor_Factory();

        private InstanceHolder() {
        }
    }

    public static MerchandisingCampaignRequestHeadersInterceptor_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MerchandisingCampaignRequestHeadersInterceptor newInstance() {
        return new MerchandisingCampaignRequestHeadersInterceptor();
    }

    @Override // xt3.InterfaceC83974a
    public MerchandisingCampaignRequestHeadersInterceptor get() {
        return newInstance();
    }
}
