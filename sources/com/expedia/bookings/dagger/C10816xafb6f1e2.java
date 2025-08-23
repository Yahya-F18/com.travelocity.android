package com.expedia.bookings.dagger;

import bb.InterfaceC6282a;
import com.expedia.bookings.utils.exceptions.ApolloExceptionHandlerInterceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.InterceptorModule_ProvideApolloExceptionHandlerInterceptorFactory */
/* loaded from: classes4.dex */
public final class C10816xafb6f1e2 implements InterfaceC86007c<InterfaceC6282a> {
    private final InterfaceC83974a<ApolloExceptionHandlerInterceptor> implProvider;

    public C10816xafb6f1e2(InterfaceC83974a<ApolloExceptionHandlerInterceptor> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C10816xafb6f1e2 create(InterfaceC83974a<ApolloExceptionHandlerInterceptor> interfaceC83974a) {
        return new C10816xafb6f1e2(interfaceC83974a);
    }

    public static InterfaceC6282a provideApolloExceptionHandlerInterceptor(ApolloExceptionHandlerInterceptor apolloExceptionHandlerInterceptor) {
        return (InterfaceC6282a) C86010f.m270122e(InterceptorModule.INSTANCE.provideApolloExceptionHandlerInterceptor(apolloExceptionHandlerInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC6282a get() {
        return provideApolloExceptionHandlerInterceptor(this.implProvider.get());
    }
}
