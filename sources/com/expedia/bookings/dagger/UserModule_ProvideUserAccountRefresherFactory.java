package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.user.IUserAccountRefresher;
import com.expedia.bookings.utils.UserAccountRefresher;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserModule_ProvideUserAccountRefresherFactory implements InterfaceC86007c<IUserAccountRefresher> {
    private final UserModule module;
    private final InterfaceC83974a<UserAccountRefresher> refresherProvider;

    public UserModule_ProvideUserAccountRefresherFactory(UserModule userModule, InterfaceC83974a<UserAccountRefresher> interfaceC83974a) {
        this.module = userModule;
        this.refresherProvider = interfaceC83974a;
    }

    public static UserModule_ProvideUserAccountRefresherFactory create(UserModule userModule, InterfaceC83974a<UserAccountRefresher> interfaceC83974a) {
        return new UserModule_ProvideUserAccountRefresherFactory(userModule, interfaceC83974a);
    }

    public static IUserAccountRefresher provideUserAccountRefresher(UserModule userModule, UserAccountRefresher userAccountRefresher) {
        return (IUserAccountRefresher) C86010f.m270122e(userModule.provideUserAccountRefresher(userAccountRefresher));
    }

    @Override // xt3.InterfaceC83974a
    public IUserAccountRefresher get() {
        return provideUserAccountRefresher(this.module, this.refresherProvider.get());
    }
}
