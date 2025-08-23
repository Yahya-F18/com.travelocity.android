package com.expedia.bookings.dagger;

import com.expedia.bookings.account.UserLoginStateChangeNotifier;
import com.expedia.bookings.account.UserLoginStateChangeNotifierImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserModule_ProvideUserLoginStateChangeNotifierFactory implements InterfaceC86007c<UserLoginStateChangeNotifier> {
    private final InterfaceC83974a<UserLoginStateChangeNotifierImpl> implProvider;
    private final UserModule module;

    public UserModule_ProvideUserLoginStateChangeNotifierFactory(UserModule userModule, InterfaceC83974a<UserLoginStateChangeNotifierImpl> interfaceC83974a) {
        this.module = userModule;
        this.implProvider = interfaceC83974a;
    }

    public static UserModule_ProvideUserLoginStateChangeNotifierFactory create(UserModule userModule, InterfaceC83974a<UserLoginStateChangeNotifierImpl> interfaceC83974a) {
        return new UserModule_ProvideUserLoginStateChangeNotifierFactory(userModule, interfaceC83974a);
    }

    public static UserLoginStateChangeNotifier provideUserLoginStateChangeNotifier(UserModule userModule, UserLoginStateChangeNotifierImpl userLoginStateChangeNotifierImpl) {
        return (UserLoginStateChangeNotifier) C86010f.m270122e(userModule.provideUserLoginStateChangeNotifier(userLoginStateChangeNotifierImpl));
    }

    @Override // xt3.InterfaceC83974a
    public UserLoginStateChangeNotifier get() {
        return provideUserLoginStateChangeNotifier(this.module, this.implProvider.get());
    }
}
