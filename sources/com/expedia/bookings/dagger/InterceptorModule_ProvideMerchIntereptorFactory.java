package com.expedia.bookings.dagger;

import com.expedia.bookings.merchandising.MerchandisingCampaignRequestHeadersInterceptor;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideMerchIntereptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<MerchandisingCampaignRequestHeadersInterceptor> implProvider;

    public InterceptorModule_ProvideMerchIntereptorFactory(InterfaceC83974a<MerchandisingCampaignRequestHeadersInterceptor> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvideMerchIntereptorFactory create(InterfaceC83974a<MerchandisingCampaignRequestHeadersInterceptor> interfaceC83974a) {
        return new InterceptorModule_ProvideMerchIntereptorFactory(interfaceC83974a);
    }

    public static Interceptor provideMerchIntereptor(MerchandisingCampaignRequestHeadersInterceptor merchandisingCampaignRequestHeadersInterceptor) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideMerchIntereptor(merchandisingCampaignRequestHeadersInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideMerchIntereptor(this.implProvider.get());
    }
}
