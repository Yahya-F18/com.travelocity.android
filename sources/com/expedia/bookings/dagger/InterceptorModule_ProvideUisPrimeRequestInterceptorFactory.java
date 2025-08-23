package com.expedia.bookings.dagger;

import com.expedia.bookings.interceptors.UISPrimeInterceptor;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideUisPrimeRequestInterceptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<UISPrimeInterceptor> uisPrimeInterceptorProvider;

    public InterceptorModule_ProvideUisPrimeRequestInterceptorFactory(InterfaceC83974a<UISPrimeInterceptor> interfaceC83974a) {
        this.uisPrimeInterceptorProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvideUisPrimeRequestInterceptorFactory create(InterfaceC83974a<UISPrimeInterceptor> interfaceC83974a) {
        return new InterceptorModule_ProvideUisPrimeRequestInterceptorFactory(interfaceC83974a);
    }

    public static Interceptor provideUisPrimeRequestInterceptor(UISPrimeInterceptor uISPrimeInterceptor) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideUisPrimeRequestInterceptor(uISPrimeInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideUisPrimeRequestInterceptor(this.uisPrimeInterceptorProvider.get());
    }
}
