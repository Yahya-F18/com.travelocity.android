package com.expedia.bookings.dagger;

import com.expedia.bookings.interceptors.DeepLinkInterceptor;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterCommonModule_ProvideDeepLinkInterceptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<DeepLinkInterceptor> interceptorProvider;
    private final DeepLinkRouterCommonModule module;

    public DeepLinkRouterCommonModule_ProvideDeepLinkInterceptorFactory(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<DeepLinkInterceptor> interfaceC83974a) {
        this.module = deepLinkRouterCommonModule;
        this.interceptorProvider = interfaceC83974a;
    }

    public static DeepLinkRouterCommonModule_ProvideDeepLinkInterceptorFactory create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<DeepLinkInterceptor> interfaceC83974a) {
        return new DeepLinkRouterCommonModule_ProvideDeepLinkInterceptorFactory(deepLinkRouterCommonModule, interfaceC83974a);
    }

    public static Interceptor provideDeepLinkInterceptor(DeepLinkRouterCommonModule deepLinkRouterCommonModule, DeepLinkInterceptor deepLinkInterceptor) {
        return (Interceptor) C86010f.m270122e(deepLinkRouterCommonModule.provideDeepLinkInterceptor(deepLinkInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideDeepLinkInterceptor(this.module, this.interceptorProvider.get());
    }
}
