package com.expedia.bookings.dagger;

import com.expedia.bookings.user.UserLogoutService;
import com.expedia.bookings.user.UserLogoutServiceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserModule_ProvideUserLogoutServiceFactory implements InterfaceC86007c<UserLogoutService> {
    private final InterfaceC83974a<UserLogoutServiceImpl> implProvider;
    private final UserModule module;

    public UserModule_ProvideUserLogoutServiceFactory(UserModule userModule, InterfaceC83974a<UserLogoutServiceImpl> interfaceC83974a) {
        this.module = userModule;
        this.implProvider = interfaceC83974a;
    }

    public static UserModule_ProvideUserLogoutServiceFactory create(UserModule userModule, InterfaceC83974a<UserLogoutServiceImpl> interfaceC83974a) {
        return new UserModule_ProvideUserLogoutServiceFactory(userModule, interfaceC83974a);
    }

    public static UserLogoutService provideUserLogoutService(UserModule userModule, UserLogoutServiceImpl userLogoutServiceImpl) {
        return (UserLogoutService) C86010f.m270122e(userModule.provideUserLogoutService(userLogoutServiceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public UserLogoutService get() {
        return provideUserLogoutService(this.module, this.implProvider.get());
    }
}
