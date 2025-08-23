package com.expedia.bookings.services.referral;

import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ReferralCodeServiceProvider_Factory implements InterfaceC86007c<ReferralCodeServiceProvider> {
    private final InterfaceC83974a<String> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final InterfaceC83974a<AbstractC80857y> observeOnProvider;
    private final InterfaceC83974a<OkHttpClient> okHttpClientProvider;
    private final InterfaceC83974a<AbstractC80857y> subscribeOnProvider;

    public ReferralCodeServiceProvider_Factory(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<AbstractC80857y> interfaceC83974a4, InterfaceC83974a<AbstractC80857y> interfaceC83974a5) {
        this.endpointProvider = interfaceC83974a;
        this.okHttpClientProvider = interfaceC83974a2;
        this.interceptorProvider = interfaceC83974a3;
        this.observeOnProvider = interfaceC83974a4;
        this.subscribeOnProvider = interfaceC83974a5;
    }

    public static ReferralCodeServiceProvider_Factory create(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<AbstractC80857y> interfaceC83974a4, InterfaceC83974a<AbstractC80857y> interfaceC83974a5) {
        return new ReferralCodeServiceProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static ReferralCodeServiceProvider newInstance(String str, OkHttpClient okHttpClient, Interceptor interceptor, AbstractC80857y abstractC80857y, AbstractC80857y abstractC80857y2) {
        return new ReferralCodeServiceProvider(str, okHttpClient, interceptor, abstractC80857y, abstractC80857y2);
    }

    @Override // xt3.InterfaceC83974a
    public ReferralCodeServiceProvider get() {
        return newInstance(this.endpointProvider.get(), this.okHttpClientProvider.get(), this.interceptorProvider.get(), this.observeOnProvider.get(), this.subscribeOnProvider.get());
    }
}
