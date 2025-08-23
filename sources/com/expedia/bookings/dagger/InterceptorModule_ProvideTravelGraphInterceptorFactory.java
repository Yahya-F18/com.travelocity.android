package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.server.EndpointProviderInterface;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideTravelGraphInterceptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;

    public InterceptorModule_ProvideTravelGraphInterceptorFactory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2) {
        this.contextProvider = interfaceC83974a;
        this.endpointProvider = interfaceC83974a2;
    }

    public static InterceptorModule_ProvideTravelGraphInterceptorFactory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2) {
        return new InterceptorModule_ProvideTravelGraphInterceptorFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static Interceptor provideTravelGraphInterceptor(Context context, EndpointProviderInterface endpointProviderInterface) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideTravelGraphInterceptor(context, endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideTravelGraphInterceptor(this.contextProvider.get(), this.endpointProvider.get());
    }
}
