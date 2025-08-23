package com.expedia.bookings.dagger;

import com.expedia.bookings.launch.referral.RAFProvider;
import com.expedia.bookings.p076di.RAFProviderSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideRAFProviderFactory implements InterfaceC86007c<RAFProviderSource> {
    private final InterfaceC83974a<RAFProvider> implProvider;

    public AppModule_ProvideRAFProviderFactory(InterfaceC83974a<RAFProvider> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideRAFProviderFactory create(InterfaceC83974a<RAFProvider> interfaceC83974a) {
        return new AppModule_ProvideRAFProviderFactory(interfaceC83974a);
    }

    public static RAFProviderSource provideRAFProvider(RAFProvider rAFProvider) {
        return (RAFProviderSource) C86010f.m270122e(AppModule.INSTANCE.provideRAFProvider(rAFProvider));
    }

    @Override // xt3.InterfaceC83974a
    public RAFProviderSource get() {
        return provideRAFProvider(this.implProvider.get());
    }
}
