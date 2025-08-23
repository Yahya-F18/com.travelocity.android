package com.expedia.bookings.dagger;

import android.content.Context;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideGaiaRequestInterceptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<Context> contextProvider;

    public InterceptorModule_ProvideGaiaRequestInterceptorFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvideGaiaRequestInterceptorFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new InterceptorModule_ProvideGaiaRequestInterceptorFactory(interfaceC83974a);
    }

    public static Interceptor provideGaiaRequestInterceptor(Context context) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideGaiaRequestInterceptor(context));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideGaiaRequestInterceptor(this.contextProvider.get());
    }
}
