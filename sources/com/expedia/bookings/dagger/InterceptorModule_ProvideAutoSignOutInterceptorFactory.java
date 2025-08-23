package com.expedia.bookings.dagger;

import com.expedia.bookings.interceptors.AutoSignOutInterceptor;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideAutoSignOutInterceptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<AutoSignOutInterceptor> autoSignOutInterceptorProvider;

    public InterceptorModule_ProvideAutoSignOutInterceptorFactory(InterfaceC83974a<AutoSignOutInterceptor> interfaceC83974a) {
        this.autoSignOutInterceptorProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvideAutoSignOutInterceptorFactory create(InterfaceC83974a<AutoSignOutInterceptor> interfaceC83974a) {
        return new InterceptorModule_ProvideAutoSignOutInterceptorFactory(interfaceC83974a);
    }

    public static Interceptor provideAutoSignOutInterceptor(AutoSignOutInterceptor autoSignOutInterceptor) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideAutoSignOutInterceptor(autoSignOutInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideAutoSignOutInterceptor(this.autoSignOutInterceptorProvider.get());
    }
}
