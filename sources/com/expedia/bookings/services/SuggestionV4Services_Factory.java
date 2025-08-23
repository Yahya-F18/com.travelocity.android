package com.expedia.bookings.services;

import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SuggestionV4Services_Factory implements InterfaceC86007c<SuggestionV4Services> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<String> essEndpointProvider;
    private final InterfaceC83974a<Interceptor> essInterceptorProvider;
    private final InterfaceC83974a<String> gaiaEndPointProvider;
    private final InterfaceC83974a<Interceptor> gaiaInterceptorProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final InterfaceC83974a<AbstractC80857y> observeOnProvider;
    private final InterfaceC83974a<OkHttpClient> okHttpClientProvider;
    private final InterfaceC83974a<AbstractC80857y> subscribeOnProvider;

    public SuggestionV4Services_Factory(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<OkHttpClient> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4, InterfaceC83974a<Interceptor> interfaceC83974a5, InterfaceC83974a<Interceptor> interfaceC83974a6, InterfaceC83974a<AbstractC80857y> interfaceC83974a7, InterfaceC83974a<AbstractC80857y> interfaceC83974a8, InterfaceC83974a<ABTestEvaluator> interfaceC83974a9) {
        this.essEndpointProvider = interfaceC83974a;
        this.gaiaEndPointProvider = interfaceC83974a2;
        this.okHttpClientProvider = interfaceC83974a3;
        this.interceptorProvider = interfaceC83974a4;
        this.essInterceptorProvider = interfaceC83974a5;
        this.gaiaInterceptorProvider = interfaceC83974a6;
        this.observeOnProvider = interfaceC83974a7;
        this.subscribeOnProvider = interfaceC83974a8;
        this.abTestEvaluatorProvider = interfaceC83974a9;
    }

    public static SuggestionV4Services_Factory create(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<OkHttpClient> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4, InterfaceC83974a<Interceptor> interfaceC83974a5, InterfaceC83974a<Interceptor> interfaceC83974a6, InterfaceC83974a<AbstractC80857y> interfaceC83974a7, InterfaceC83974a<AbstractC80857y> interfaceC83974a8, InterfaceC83974a<ABTestEvaluator> interfaceC83974a9) {
        return new SuggestionV4Services_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static SuggestionV4Services newInstance(String str, String str2, OkHttpClient okHttpClient, Interceptor interceptor, Interceptor interceptor2, Interceptor interceptor3, AbstractC80857y abstractC80857y, AbstractC80857y abstractC80857y2, ABTestEvaluator aBTestEvaluator) {
        return new SuggestionV4Services(str, str2, okHttpClient, interceptor, interceptor2, interceptor3, abstractC80857y, abstractC80857y2, aBTestEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public SuggestionV4Services get() {
        return newInstance(this.essEndpointProvider.get(), this.gaiaEndPointProvider.get(), this.okHttpClientProvider.get(), this.interceptorProvider.get(), this.essInterceptorProvider.get(), this.gaiaInterceptorProvider.get(), this.observeOnProvider.get(), this.subscribeOnProvider.get(), this.abTestEvaluatorProvider.get());
    }
}
