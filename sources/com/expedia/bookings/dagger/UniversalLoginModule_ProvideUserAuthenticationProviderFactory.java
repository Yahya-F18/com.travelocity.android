package com.expedia.bookings.dagger;

import com.expedia.universalloginv2.provider.UserAuthenticationProvider;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalLoginModule_ProvideUserAuthenticationProviderFactory implements InterfaceC86007c<UserAuthenticationProvider> {
    private final UniversalLoginModule module;

    public UniversalLoginModule_ProvideUserAuthenticationProviderFactory(UniversalLoginModule universalLoginModule) {
        this.module = universalLoginModule;
    }

    public static UniversalLoginModule_ProvideUserAuthenticationProviderFactory create(UniversalLoginModule universalLoginModule) {
        return new UniversalLoginModule_ProvideUserAuthenticationProviderFactory(universalLoginModule);
    }

    public static UserAuthenticationProvider provideUserAuthenticationProvider(UniversalLoginModule universalLoginModule) {
        return (UserAuthenticationProvider) C86010f.m270122e(universalLoginModule.provideUserAuthenticationProvider());
    }

    @Override // xt3.InterfaceC83974a
    public UserAuthenticationProvider get() {
        return provideUserAuthenticationProvider(this.module);
    }
}
