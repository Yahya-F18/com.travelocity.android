package com.expedia.bookings.dagger;

import bb.InterfaceC6282a;
import com.expedia.bookings.interceptors.Apollo4OperationHeaderInterceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.InterceptorModule_ProvideApollo4OperationHeaderInterceptorFactory */
/* loaded from: classes4.dex */
public final class C10815xc5c7ea87 implements InterfaceC86007c<InterfaceC6282a> {
    private final InterfaceC83974a<Apollo4OperationHeaderInterceptor> implProvider;

    public C10815xc5c7ea87(InterfaceC83974a<Apollo4OperationHeaderInterceptor> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C10815xc5c7ea87 create(InterfaceC83974a<Apollo4OperationHeaderInterceptor> interfaceC83974a) {
        return new C10815xc5c7ea87(interfaceC83974a);
    }

    public static InterfaceC6282a provideApollo4OperationHeaderInterceptor(Apollo4OperationHeaderInterceptor apollo4OperationHeaderInterceptor) {
        return (InterfaceC6282a) C86010f.m270122e(InterceptorModule.INSTANCE.provideApollo4OperationHeaderInterceptor(apollo4OperationHeaderInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC6282a get() {
        return provideApollo4OperationHeaderInterceptor(this.implProvider.get());
    }
}
