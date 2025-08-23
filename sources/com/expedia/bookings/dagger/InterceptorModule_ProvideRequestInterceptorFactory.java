package com.expedia.bookings.dagger;

import com.expedia.bookings.interceptors.AdditionalInformationInterceptor;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideRequestInterceptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<AdditionalInformationInterceptor> additionalInformationInterceptorProvider;

    public InterceptorModule_ProvideRequestInterceptorFactory(InterfaceC83974a<AdditionalInformationInterceptor> interfaceC83974a) {
        this.additionalInformationInterceptorProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvideRequestInterceptorFactory create(InterfaceC83974a<AdditionalInformationInterceptor> interfaceC83974a) {
        return new InterceptorModule_ProvideRequestInterceptorFactory(interfaceC83974a);
    }

    public static Interceptor provideRequestInterceptor(AdditionalInformationInterceptor additionalInformationInterceptor) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideRequestInterceptor(additionalInformationInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideRequestInterceptor(this.additionalInformationInterceptorProvider.get());
    }
}
