package com.expedia.bookings.dagger;

import com.expedia.account.onetap.GMSIdentityHelper;
import com.expedia.account.onetap.GMSIdentityHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserModule_ProvideGmsIdentityHelperFactory implements InterfaceC86007c<GMSIdentityHelper> {
    private final InterfaceC83974a<GMSIdentityHelperImpl> implProvider;
    private final UserModule module;

    public UserModule_ProvideGmsIdentityHelperFactory(UserModule userModule, InterfaceC83974a<GMSIdentityHelperImpl> interfaceC83974a) {
        this.module = userModule;
        this.implProvider = interfaceC83974a;
    }

    public static UserModule_ProvideGmsIdentityHelperFactory create(UserModule userModule, InterfaceC83974a<GMSIdentityHelperImpl> interfaceC83974a) {
        return new UserModule_ProvideGmsIdentityHelperFactory(userModule, interfaceC83974a);
    }

    public static GMSIdentityHelper provideGmsIdentityHelper(UserModule userModule, GMSIdentityHelperImpl gMSIdentityHelperImpl) {
        return (GMSIdentityHelper) C86010f.m270122e(userModule.provideGmsIdentityHelper(gMSIdentityHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public GMSIdentityHelper get() {
        return provideGmsIdentityHelper(this.module, this.implProvider.get());
    }
}
