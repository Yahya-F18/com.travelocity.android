package com.expedia.bookings.dagger;

import com.expedia.bookings.user.CookieDomainProvider;
import com.expedia.bookings.user.CookieDomainProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserModule_ProvideCookieDomainProviderFactory implements InterfaceC86007c<CookieDomainProvider> {
    private final InterfaceC83974a<CookieDomainProviderImpl> implProvider;
    private final UserModule module;

    public UserModule_ProvideCookieDomainProviderFactory(UserModule userModule, InterfaceC83974a<CookieDomainProviderImpl> interfaceC83974a) {
        this.module = userModule;
        this.implProvider = interfaceC83974a;
    }

    public static UserModule_ProvideCookieDomainProviderFactory create(UserModule userModule, InterfaceC83974a<CookieDomainProviderImpl> interfaceC83974a) {
        return new UserModule_ProvideCookieDomainProviderFactory(userModule, interfaceC83974a);
    }

    public static CookieDomainProvider provideCookieDomainProvider(UserModule userModule, CookieDomainProviderImpl cookieDomainProviderImpl) {
        return (CookieDomainProvider) C86010f.m270122e(userModule.provideCookieDomainProvider(cookieDomainProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CookieDomainProvider get() {
        return provideCookieDomainProvider(this.module, this.implProvider.get());
    }
}
