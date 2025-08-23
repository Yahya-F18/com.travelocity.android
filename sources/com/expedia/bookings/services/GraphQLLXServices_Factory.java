package com.expedia.bookings.services;

import bb.InterfaceC6282a;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class GraphQLLXServices_Factory implements InterfaceC86007c<GraphQLLXServices> {
    private final InterfaceC83974a<InterfaceC6282a> apollo4OperationsInterceptorProvider;
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<String> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final InterfaceC83974a<AbstractC80857y> observeOnProvider;
    private final InterfaceC83974a<InterfaceC6282a> performanceTrackerApolloInterceptorProvider;
    private final InterfaceC83974a<AbstractC80857y> subscribeOnProvider;
    private final InterfaceC83974a<Interceptor> uisPrimeTraceIdInterceptorProvider;

    public GraphQLLXServices_Factory(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4, InterfaceC83974a<AbstractC80857y> interfaceC83974a5, InterfaceC83974a<AbstractC80857y> interfaceC83974a6, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a7, InterfaceC83974a<InterfaceC6282a> interfaceC83974a8, InterfaceC83974a<InterfaceC6282a> interfaceC83974a9) {
        this.endpointProvider = interfaceC83974a;
        this.clientProvider = interfaceC83974a2;
        this.interceptorProvider = interfaceC83974a3;
        this.uisPrimeTraceIdInterceptorProvider = interfaceC83974a4;
        this.observeOnProvider = interfaceC83974a5;
        this.subscribeOnProvider = interfaceC83974a6;
        this.contextInputProvider = interfaceC83974a7;
        this.performanceTrackerApolloInterceptorProvider = interfaceC83974a8;
        this.apollo4OperationsInterceptorProvider = interfaceC83974a9;
    }

    public static GraphQLLXServices_Factory create(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4, InterfaceC83974a<AbstractC80857y> interfaceC83974a5, InterfaceC83974a<AbstractC80857y> interfaceC83974a6, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a7, InterfaceC83974a<InterfaceC6282a> interfaceC83974a8, InterfaceC83974a<InterfaceC6282a> interfaceC83974a9) {
        return new GraphQLLXServices_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static GraphQLLXServices newInstance(String str, OkHttpClient okHttpClient, Interceptor interceptor, Interceptor interceptor2, AbstractC80857y abstractC80857y, AbstractC80857y abstractC80857y2, BexApiContextInputProvider bexApiContextInputProvider, InterfaceC6282a interfaceC6282a, InterfaceC6282a interfaceC6282a2) {
        return new GraphQLLXServices(str, okHttpClient, interceptor, interceptor2, abstractC80857y, abstractC80857y2, bexApiContextInputProvider, interfaceC6282a, interfaceC6282a2);
    }

    @Override // xt3.InterfaceC83974a
    public GraphQLLXServices get() {
        return newInstance(this.endpointProvider.get(), this.clientProvider.get(), this.interceptorProvider.get(), this.uisPrimeTraceIdInterceptorProvider.get(), this.observeOnProvider.get(), this.subscribeOnProvider.get(), this.contextInputProvider.get(), this.performanceTrackerApolloInterceptorProvider.get(), this.apollo4OperationsInterceptorProvider.get());
    }
}
