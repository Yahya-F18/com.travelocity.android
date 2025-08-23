package com.expedia.bookings.dagger;

import com.expedia.universalloginv2.provider.NavigationProvider;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalLoginModule_ProvideNavigationProviderFactory implements InterfaceC86007c<NavigationProvider> {
    private final UniversalLoginModule module;

    public UniversalLoginModule_ProvideNavigationProviderFactory(UniversalLoginModule universalLoginModule) {
        this.module = universalLoginModule;
    }

    public static UniversalLoginModule_ProvideNavigationProviderFactory create(UniversalLoginModule universalLoginModule) {
        return new UniversalLoginModule_ProvideNavigationProviderFactory(universalLoginModule);
    }

    public static NavigationProvider provideNavigationProvider(UniversalLoginModule universalLoginModule) {
        return (NavigationProvider) C86010f.m270122e(universalLoginModule.provideNavigationProvider());
    }

    @Override // xt3.InterfaceC83974a
    public NavigationProvider get() {
        return provideNavigationProvider(this.module);
    }
}
