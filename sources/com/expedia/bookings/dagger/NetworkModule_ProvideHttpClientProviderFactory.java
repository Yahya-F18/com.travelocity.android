package com.expedia.bookings.dagger;

import com.expedia.bookings.sharedui.ExpediaHttpClientProvider;
import tz2.InterfaceC74584p;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideHttpClientProviderFactory implements InterfaceC86007c<InterfaceC74584p> {
    private final InterfaceC83974a<ExpediaHttpClientProvider> implProvider;

    public NetworkModule_ProvideHttpClientProviderFactory(InterfaceC83974a<ExpediaHttpClientProvider> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static NetworkModule_ProvideHttpClientProviderFactory create(InterfaceC83974a<ExpediaHttpClientProvider> interfaceC83974a) {
        return new NetworkModule_ProvideHttpClientProviderFactory(interfaceC83974a);
    }

    public static InterfaceC74584p provideHttpClientProvider(ExpediaHttpClientProvider expediaHttpClientProvider) {
        return (InterfaceC74584p) C86010f.m270122e(NetworkModule.INSTANCE.provideHttpClientProvider(expediaHttpClientProvider));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC74584p get() {
        return provideHttpClientProvider(this.implProvider.get());
    }
}
