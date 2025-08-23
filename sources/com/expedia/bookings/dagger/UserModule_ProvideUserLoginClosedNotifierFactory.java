package com.expedia.bookings.dagger;

import com.expedia.bookings.account.UserLoginClosedNotifier;
import com.expedia.bookings.account.UserLoginClosedNotifierImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserModule_ProvideUserLoginClosedNotifierFactory implements InterfaceC86007c<UserLoginClosedNotifier> {
    private final InterfaceC83974a<UserLoginClosedNotifierImpl> implProvider;
    private final UserModule module;

    public UserModule_ProvideUserLoginClosedNotifierFactory(UserModule userModule, InterfaceC83974a<UserLoginClosedNotifierImpl> interfaceC83974a) {
        this.module = userModule;
        this.implProvider = interfaceC83974a;
    }

    public static UserModule_ProvideUserLoginClosedNotifierFactory create(UserModule userModule, InterfaceC83974a<UserLoginClosedNotifierImpl> interfaceC83974a) {
        return new UserModule_ProvideUserLoginClosedNotifierFactory(userModule, interfaceC83974a);
    }

    public static UserLoginClosedNotifier provideUserLoginClosedNotifier(UserModule userModule, UserLoginClosedNotifierImpl userLoginClosedNotifierImpl) {
        return (UserLoginClosedNotifier) C86010f.m270122e(userModule.provideUserLoginClosedNotifier(userLoginClosedNotifierImpl));
    }

    @Override // xt3.InterfaceC83974a
    public UserLoginClosedNotifier get() {
        return provideUserLoginClosedNotifier(this.module, this.implProvider.get());
    }
}
