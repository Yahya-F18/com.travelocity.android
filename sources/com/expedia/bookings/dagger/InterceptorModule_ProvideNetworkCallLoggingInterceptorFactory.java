package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.networklogging.NetworkCallLoggingInterceptor;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideNetworkCallLoggingInterceptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<NetworkCallLoggingInterceptor> implProvider;

    public InterceptorModule_ProvideNetworkCallLoggingInterceptorFactory(InterfaceC83974a<NetworkCallLoggingInterceptor> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvideNetworkCallLoggingInterceptorFactory create(InterfaceC83974a<NetworkCallLoggingInterceptor> interfaceC83974a) {
        return new InterceptorModule_ProvideNetworkCallLoggingInterceptorFactory(interfaceC83974a);
    }

    public static Interceptor provideNetworkCallLoggingInterceptor(NetworkCallLoggingInterceptor networkCallLoggingInterceptor) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideNetworkCallLoggingInterceptor(networkCallLoggingInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideNetworkCallLoggingInterceptor(this.implProvider.get());
    }
}
