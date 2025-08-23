package com.expedia.packages.psr.common.interceptors;

import com.expedia.bookings.services.graphql.GraphQlResponseLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesNetworkLoggingInterceptor_Factory implements InterfaceC86007c<PackagesNetworkLoggingInterceptor> {
    private final InterfaceC83974a<GraphQlResponseLogger> loggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public PackagesNetworkLoggingInterceptor_Factory(InterfaceC83974a<GraphQlResponseLogger> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.loggerProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static PackagesNetworkLoggingInterceptor_Factory create(InterfaceC83974a<GraphQlResponseLogger> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new PackagesNetworkLoggingInterceptor_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PackagesNetworkLoggingInterceptor newInstance(GraphQlResponseLogger graphQlResponseLogger, TnLEvaluator tnLEvaluator) {
        return new PackagesNetworkLoggingInterceptor(graphQlResponseLogger, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesNetworkLoggingInterceptor get() {
        return newInstance(this.loggerProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
