package com.expedia.bookings.services;

import bb.InterfaceC6282a;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PriceInsightSpinnerServiceImpl_Factory implements InterfaceC86007c<PriceInsightSpinnerServiceImpl> {
    private final InterfaceC83974a<InterfaceC6282a> apollo4OperationsHeaderInterceptorProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> bexApiContextInputProvider;
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<String> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final InterfaceC83974a<AbstractC80857y> observeOnProvider;
    private final InterfaceC83974a<Rx3ApolloSource> rx3ApolloSourceProvider;
    private final InterfaceC83974a<AbstractC80857y> subscribeOnProvider;

    public PriceInsightSpinnerServiceImpl_Factory(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<InterfaceC6282a> interfaceC83974a4, InterfaceC83974a<AbstractC80857y> interfaceC83974a5, InterfaceC83974a<AbstractC80857y> interfaceC83974a6, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a7, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a8) {
        this.endpointProvider = interfaceC83974a;
        this.clientProvider = interfaceC83974a2;
        this.interceptorProvider = interfaceC83974a3;
        this.apollo4OperationsHeaderInterceptorProvider = interfaceC83974a4;
        this.observeOnProvider = interfaceC83974a5;
        this.subscribeOnProvider = interfaceC83974a6;
        this.bexApiContextInputProvider = interfaceC83974a7;
        this.rx3ApolloSourceProvider = interfaceC83974a8;
    }

    public static PriceInsightSpinnerServiceImpl_Factory create(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<InterfaceC6282a> interfaceC83974a4, InterfaceC83974a<AbstractC80857y> interfaceC83974a5, InterfaceC83974a<AbstractC80857y> interfaceC83974a6, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a7, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a8) {
        return new PriceInsightSpinnerServiceImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static PriceInsightSpinnerServiceImpl newInstance(String str, OkHttpClient okHttpClient, Interceptor interceptor, InterfaceC6282a interfaceC6282a, AbstractC80857y abstractC80857y, AbstractC80857y abstractC80857y2, BexApiContextInputProvider bexApiContextInputProvider, Rx3ApolloSource rx3ApolloSource) {
        return new PriceInsightSpinnerServiceImpl(str, okHttpClient, interceptor, interfaceC6282a, abstractC80857y, abstractC80857y2, bexApiContextInputProvider, rx3ApolloSource);
    }

    @Override // xt3.InterfaceC83974a
    public PriceInsightSpinnerServiceImpl get() {
        return newInstance(this.endpointProvider.get(), this.clientProvider.get(), this.interceptorProvider.get(), this.apollo4OperationsHeaderInterceptorProvider.get(), this.observeOnProvider.get(), this.subscribeOnProvider.get(), this.bexApiContextInputProvider.get(), this.rx3ApolloSourceProvider.get());
    }
}
