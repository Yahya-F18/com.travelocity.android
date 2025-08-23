package com.expedia.bookings.dagger;

import android.accounts.AccountManager;
import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserModule_ProvideAccountManagerFactory implements InterfaceC86007c<AccountManager> {
    private final InterfaceC83974a<Context> contextProvider;
    private final UserModule module;

    public UserModule_ProvideAccountManagerFactory(UserModule userModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = userModule;
        this.contextProvider = interfaceC83974a;
    }

    public static UserModule_ProvideAccountManagerFactory create(UserModule userModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new UserModule_ProvideAccountManagerFactory(userModule, interfaceC83974a);
    }

    public static AccountManager provideAccountManager(UserModule userModule, Context context) {
        return (AccountManager) C86010f.m270122e(userModule.provideAccountManager(context));
    }

    @Override // xt3.InterfaceC83974a
    public AccountManager get() {
        return provideAccountManager(this.module, this.contextProvider.get());
    }
}
