package com.expedia.bookings.dagger;

import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.InterceptorModule_ProvideUserAgentInterceptor$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10824x3a3a6f57 implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<UserAgentInterceptor> implProvider;

    public C10824x3a3a6f57(InterfaceC83974a<UserAgentInterceptor> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C10824x3a3a6f57 create(InterfaceC83974a<UserAgentInterceptor> interfaceC83974a) {
        return new C10824x3a3a6f57(interfaceC83974a);
    }

    public static Interceptor provideUserAgentInterceptor$project_travelocityRelease(Object obj) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideUserAgentInterceptor$project_travelocityRelease((UserAgentInterceptor) obj));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideUserAgentInterceptor$project_travelocityRelease(this.implProvider.get());
    }
}
