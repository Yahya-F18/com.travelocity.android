package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.exceptions.OkHttpExceptionHandlerInterceptor;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.InterceptorModule_ProvideOkHttpExceptionHandlerInterceptorFactory */
/* loaded from: classes4.dex */
public final class C10820x58d08c57 implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<OkHttpExceptionHandlerInterceptor> implProvider;

    public C10820x58d08c57(InterfaceC83974a<OkHttpExceptionHandlerInterceptor> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C10820x58d08c57 create(InterfaceC83974a<OkHttpExceptionHandlerInterceptor> interfaceC83974a) {
        return new C10820x58d08c57(interfaceC83974a);
    }

    public static Interceptor provideOkHttpExceptionHandlerInterceptor(OkHttpExceptionHandlerInterceptor okHttpExceptionHandlerInterceptor) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideOkHttpExceptionHandlerInterceptor(okHttpExceptionHandlerInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideOkHttpExceptionHandlerInterceptor(this.implProvider.get());
    }
}
