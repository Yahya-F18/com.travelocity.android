package com.expedia.bookings.dagger;

import com.expedia.bookings.interceptors.GraphQLInformationInterceptor;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideGraphQlInfoInterceptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<GraphQLInformationInterceptor> implProvider;

    public InterceptorModule_ProvideGraphQlInfoInterceptorFactory(InterfaceC83974a<GraphQLInformationInterceptor> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvideGraphQlInfoInterceptorFactory create(InterfaceC83974a<GraphQLInformationInterceptor> interfaceC83974a) {
        return new InterceptorModule_ProvideGraphQlInfoInterceptorFactory(interfaceC83974a);
    }

    public static Interceptor provideGraphQlInfoInterceptor(GraphQLInformationInterceptor graphQLInformationInterceptor) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideGraphQlInfoInterceptor(graphQLInformationInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideGraphQlInfoInterceptor(this.implProvider.get());
    }
}
