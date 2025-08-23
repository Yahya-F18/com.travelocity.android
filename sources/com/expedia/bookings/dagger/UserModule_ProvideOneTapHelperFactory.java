package com.expedia.bookings.dagger;

import com.expedia.account.onetap.OneTapHelper;
import com.expedia.account.onetap.OneTapHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserModule_ProvideOneTapHelperFactory implements InterfaceC86007c<OneTapHelper> {
    private final InterfaceC83974a<OneTapHelperImpl> implProvider;
    private final UserModule module;

    public UserModule_ProvideOneTapHelperFactory(UserModule userModule, InterfaceC83974a<OneTapHelperImpl> interfaceC83974a) {
        this.module = userModule;
        this.implProvider = interfaceC83974a;
    }

    public static UserModule_ProvideOneTapHelperFactory create(UserModule userModule, InterfaceC83974a<OneTapHelperImpl> interfaceC83974a) {
        return new UserModule_ProvideOneTapHelperFactory(userModule, interfaceC83974a);
    }

    public static OneTapHelper provideOneTapHelper(UserModule userModule, OneTapHelperImpl oneTapHelperImpl) {
        return (OneTapHelper) C86010f.m270122e(userModule.provideOneTapHelper(oneTapHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public OneTapHelper get() {
        return provideOneTapHelper(this.module, this.implProvider.get());
    }
}
