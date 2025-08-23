package com.expedia.bookings.dagger;

import com.expedia.bookings.interceptors.AdditionalInformationInterceptor;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.InterceptorModule_ProvideTemplateDeviceInformationInterceptorFactory */
/* loaded from: classes4.dex */
public final class C10823xaf5ed4ce implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<AdditionalInformationInterceptor> additionalInformationInterceptorProvider;

    public C10823xaf5ed4ce(InterfaceC83974a<AdditionalInformationInterceptor> interfaceC83974a) {
        this.additionalInformationInterceptorProvider = interfaceC83974a;
    }

    public static C10823xaf5ed4ce create(InterfaceC83974a<AdditionalInformationInterceptor> interfaceC83974a) {
        return new C10823xaf5ed4ce(interfaceC83974a);
    }

    public static Interceptor provideTemplateDeviceInformationInterceptor(AdditionalInformationInterceptor additionalInformationInterceptor) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideTemplateDeviceInformationInterceptor(additionalInformationInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideTemplateDeviceInformationInterceptor(this.additionalInformationInterceptorProvider.get());
    }
}
