package com.expedia.bookings.dagger;

import bb.InterfaceC6282a;
import com.expedia.bookings.interceptors.OfflineRequestHeaderApolloInterceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.InterceptorModule_ProvideOfflineRequestHeaderInterceptorGraphQLFactory */
/* loaded from: classes4.dex */
public final class C10819xc9356d3a implements InterfaceC86007c<InterfaceC6282a> {
    private final InterfaceC83974a<OfflineRequestHeaderApolloInterceptor> offlineRequestHeaderApolloInterceptorProvider;

    public C10819xc9356d3a(InterfaceC83974a<OfflineRequestHeaderApolloInterceptor> interfaceC83974a) {
        this.offlineRequestHeaderApolloInterceptorProvider = interfaceC83974a;
    }

    public static C10819xc9356d3a create(InterfaceC83974a<OfflineRequestHeaderApolloInterceptor> interfaceC83974a) {
        return new C10819xc9356d3a(interfaceC83974a);
    }

    public static InterfaceC6282a provideOfflineRequestHeaderInterceptorGraphQL(OfflineRequestHeaderApolloInterceptor offlineRequestHeaderApolloInterceptor) {
        return (InterfaceC6282a) C86010f.m270122e(InterceptorModule.INSTANCE.provideOfflineRequestHeaderInterceptorGraphQL(offlineRequestHeaderApolloInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC6282a get() {
        return provideOfflineRequestHeaderInterceptorGraphQL(this.offlineRequestHeaderApolloInterceptorProvider.get());
    }
}
