package com.expedia.bookings.dagger;

import com.expedia.bookings.account.UserLoginStateChangeNotifier;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserModule_ProvideUserLoginStateChangeListenerFactory implements InterfaceC86007c<UserLoginStateChangeListener> {
    private final UserModule module;
    private final InterfaceC83974a<UserLoginStateChangeNotifier> notifierProvider;

    public UserModule_ProvideUserLoginStateChangeListenerFactory(UserModule userModule, InterfaceC83974a<UserLoginStateChangeNotifier> interfaceC83974a) {
        this.module = userModule;
        this.notifierProvider = interfaceC83974a;
    }

    public static UserModule_ProvideUserLoginStateChangeListenerFactory create(UserModule userModule, InterfaceC83974a<UserLoginStateChangeNotifier> interfaceC83974a) {
        return new UserModule_ProvideUserLoginStateChangeListenerFactory(userModule, interfaceC83974a);
    }

    public static UserLoginStateChangeListener provideUserLoginStateChangeListener(UserModule userModule, UserLoginStateChangeNotifier userLoginStateChangeNotifier) {
        return (UserLoginStateChangeListener) C86010f.m270122e(userModule.provideUserLoginStateChangeListener(userLoginStateChangeNotifier));
    }

    @Override // xt3.InterfaceC83974a
    public UserLoginStateChangeListener get() {
        return provideUserLoginStateChangeListener(this.module, this.notifierProvider.get());
    }
}
