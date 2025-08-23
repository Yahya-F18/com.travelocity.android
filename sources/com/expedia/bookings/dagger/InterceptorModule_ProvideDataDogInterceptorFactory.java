package com.expedia.bookings.dagger;

import com.expedia.bookings.server.EndpointProviderInterface;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideDataDogInterceptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;

    public InterceptorModule_ProvideDataDogInterceptorFactory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        this.endpointProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvideDataDogInterceptorFactory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        return new InterceptorModule_ProvideDataDogInterceptorFactory(interfaceC83974a);
    }

    public static Interceptor provideDataDogInterceptor(EndpointProviderInterface endpointProviderInterface) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideDataDogInterceptor(endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideDataDogInterceptor(this.endpointProvider.get());
    }
}
