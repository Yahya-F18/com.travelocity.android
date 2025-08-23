package com.expedia.bookings.dagger;

import bb.InterfaceC6282a;
import ok0.C57832a;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideCheckoutInterceptorFactory implements InterfaceC86007c<InterfaceC6282a> {
    private final InterfaceC83974a<C57832a> implProvider;

    public InterceptorModule_ProvideCheckoutInterceptorFactory(InterfaceC83974a<C57832a> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvideCheckoutInterceptorFactory create(InterfaceC83974a<C57832a> interfaceC83974a) {
        return new InterceptorModule_ProvideCheckoutInterceptorFactory(interfaceC83974a);
    }

    public static InterfaceC6282a provideCheckoutInterceptor(C57832a c57832a) {
        return (InterfaceC6282a) C86010f.m270122e(InterceptorModule.INSTANCE.provideCheckoutInterceptor(c57832a));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC6282a get() {
        return provideCheckoutInterceptor(this.implProvider.get());
    }
}
