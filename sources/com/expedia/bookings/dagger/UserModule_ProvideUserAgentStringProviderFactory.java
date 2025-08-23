package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.UserAgentStringProvider;
import com.expedia.bookings.androidcommon.utils.UserAgentStringProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserModule_ProvideUserAgentStringProviderFactory implements InterfaceC86007c<UserAgentStringProvider> {
    private final InterfaceC83974a<UserAgentStringProviderImpl> implProvider;
    private final UserModule module;

    public UserModule_ProvideUserAgentStringProviderFactory(UserModule userModule, InterfaceC83974a<UserAgentStringProviderImpl> interfaceC83974a) {
        this.module = userModule;
        this.implProvider = interfaceC83974a;
    }

    public static UserModule_ProvideUserAgentStringProviderFactory create(UserModule userModule, InterfaceC83974a<UserAgentStringProviderImpl> interfaceC83974a) {
        return new UserModule_ProvideUserAgentStringProviderFactory(userModule, interfaceC83974a);
    }

    public static UserAgentStringProvider provideUserAgentStringProvider(UserModule userModule, UserAgentStringProviderImpl userAgentStringProviderImpl) {
        return (UserAgentStringProvider) C86010f.m270122e(userModule.provideUserAgentStringProvider(userAgentStringProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public UserAgentStringProvider get() {
        return provideUserAgentStringProvider(this.module, this.implProvider.get());
    }
}
