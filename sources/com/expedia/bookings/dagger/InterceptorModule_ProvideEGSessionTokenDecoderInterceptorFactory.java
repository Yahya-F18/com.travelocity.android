package com.expedia.bookings.dagger;

import com.expedia.bookings.universallogin.EGSessionTokenDecodeInterceptor;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideEGSessionTokenDecoderInterceptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<EGSessionTokenDecodeInterceptor> implProvider;

    public InterceptorModule_ProvideEGSessionTokenDecoderInterceptorFactory(InterfaceC83974a<EGSessionTokenDecodeInterceptor> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvideEGSessionTokenDecoderInterceptorFactory create(InterfaceC83974a<EGSessionTokenDecodeInterceptor> interfaceC83974a) {
        return new InterceptorModule_ProvideEGSessionTokenDecoderInterceptorFactory(interfaceC83974a);
    }

    public static Interceptor provideEGSessionTokenDecoderInterceptor(EGSessionTokenDecodeInterceptor eGSessionTokenDecodeInterceptor) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideEGSessionTokenDecoderInterceptor(eGSessionTokenDecodeInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideEGSessionTokenDecoderInterceptor(this.implProvider.get());
    }
}
