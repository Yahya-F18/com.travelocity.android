package com.expedia.bookings.dagger;

import com.expedia.bookings.account.UserLoginClosedNotifier;
import com.expedia.bookings.platformfeatures.user.UserLoginClosedListener;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserModule_ProvideUserLoginClosedListenerFactory implements InterfaceC86007c<UserLoginClosedListener> {
    private final InterfaceC83974a<UserLoginClosedNotifier> implProvider;
    private final UserModule module;

    public UserModule_ProvideUserLoginClosedListenerFactory(UserModule userModule, InterfaceC83974a<UserLoginClosedNotifier> interfaceC83974a) {
        this.module = userModule;
        this.implProvider = interfaceC83974a;
    }

    public static UserModule_ProvideUserLoginClosedListenerFactory create(UserModule userModule, InterfaceC83974a<UserLoginClosedNotifier> interfaceC83974a) {
        return new UserModule_ProvideUserLoginClosedListenerFactory(userModule, interfaceC83974a);
    }

    public static UserLoginClosedListener provideUserLoginClosedListener(UserModule userModule, UserLoginClosedNotifier userLoginClosedNotifier) {
        return (UserLoginClosedListener) C86010f.m270122e(userModule.provideUserLoginClosedListener(userLoginClosedNotifier));
    }

    @Override // xt3.InterfaceC83974a
    public UserLoginClosedListener get() {
        return provideUserLoginClosedListener(this.module, this.implProvider.get());
    }
}
