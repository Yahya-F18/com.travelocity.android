package com.expedia.profile.account;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class AccountFragmentSharedViewModel_Factory implements InterfaceC86007c<AccountFragmentSharedViewModel> {

    public static final class InstanceHolder {
        private static final AccountFragmentSharedViewModel_Factory INSTANCE = new AccountFragmentSharedViewModel_Factory();

        private InstanceHolder() {
        }
    }

    public static AccountFragmentSharedViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AccountFragmentSharedViewModel newInstance() {
        return new AccountFragmentSharedViewModel();
    }

    @Override // xt3.InterfaceC83974a
    public AccountFragmentSharedViewModel get() {
        return newInstance();
    }
}
