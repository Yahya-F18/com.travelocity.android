package com.expedia.analytics.platformentry.dagger;

import com.expedia.analytics.platformentry.PlatformEntryApi;
import com.expedia.bookings.server.EndpointProviderInterface;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class PlatformEntryModule_ProvidesPlatformEntryApiFactory implements InterfaceC86007c<PlatformEntryApi> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final PlatformEntryModule module;

    public PlatformEntryModule_ProvidesPlatformEntryApiFactory(PlatformEntryModule platformEntryModule, InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3) {
        this.module = platformEntryModule;
        this.clientProvider = interfaceC83974a;
        this.interceptorProvider = interfaceC83974a2;
        this.endpointProvider = interfaceC83974a3;
    }

    public static PlatformEntryModule_ProvidesPlatformEntryApiFactory create(PlatformEntryModule platformEntryModule, InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3) {
        return new PlatformEntryModule_ProvidesPlatformEntryApiFactory(platformEntryModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static PlatformEntryApi providesPlatformEntryApi(PlatformEntryModule platformEntryModule, OkHttpClient okHttpClient, Interceptor interceptor, EndpointProviderInterface endpointProviderInterface) {
        return (PlatformEntryApi) C86010f.m270122e(platformEntryModule.providesPlatformEntryApi(okHttpClient, interceptor, endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public PlatformEntryApi get() {
        return providesPlatformEntryApi(this.module, this.clientProvider.get(), this.interceptorProvider.get(), this.endpointProvider.get());
    }
}
