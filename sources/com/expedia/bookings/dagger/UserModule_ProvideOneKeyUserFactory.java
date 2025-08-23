package com.expedia.bookings.dagger;

import com.expedia.bookings.loyalty.OneKeyUser;
import com.expedia.bookings.loyalty.OneKeyUserImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserModule_ProvideOneKeyUserFactory implements InterfaceC86007c<OneKeyUser> {
    private final InterfaceC83974a<OneKeyUserImpl> implProvider;
    private final UserModule module;

    public UserModule_ProvideOneKeyUserFactory(UserModule userModule, InterfaceC83974a<OneKeyUserImpl> interfaceC83974a) {
        this.module = userModule;
        this.implProvider = interfaceC83974a;
    }

    public static UserModule_ProvideOneKeyUserFactory create(UserModule userModule, InterfaceC83974a<OneKeyUserImpl> interfaceC83974a) {
        return new UserModule_ProvideOneKeyUserFactory(userModule, interfaceC83974a);
    }

    public static OneKeyUser provideOneKeyUser(UserModule userModule, OneKeyUserImpl oneKeyUserImpl) {
        return (OneKeyUser) C86010f.m270122e(userModule.provideOneKeyUser(oneKeyUserImpl));
    }

    @Override // xt3.InterfaceC83974a
    public OneKeyUser get() {
        return provideOneKeyUser(this.module, this.implProvider.get());
    }
}
