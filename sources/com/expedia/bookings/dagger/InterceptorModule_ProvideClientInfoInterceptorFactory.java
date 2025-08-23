package com.expedia.bookings.dagger;

import com.expedia.bookings.http.ClientInfoInterceptor;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideClientInfoInterceptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<ClientInfoInterceptor> implProvider;

    public InterceptorModule_ProvideClientInfoInterceptorFactory(InterfaceC83974a<ClientInfoInterceptor> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvideClientInfoInterceptorFactory create(InterfaceC83974a<ClientInfoInterceptor> interfaceC83974a) {
        return new InterceptorModule_ProvideClientInfoInterceptorFactory(interfaceC83974a);
    }

    public static Interceptor provideClientInfoInterceptor(ClientInfoInterceptor clientInfoInterceptor) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideClientInfoInterceptor(clientInfoInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideClientInfoInterceptor(this.implProvider.get());
    }
}
