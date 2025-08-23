package com.expedia.bookings.account.fragment;

import com.expedia.bookings.account.fragment.AccountSettingsFragment;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AccountSettingsFragment_Injector_Factory implements InterfaceC86007c<AccountSettingsFragment.Injector> {
    private final InterfaceC83974a<AccountSettingsFragment.Dependencies> dependenciesProvider;

    public AccountSettingsFragment_Injector_Factory(InterfaceC83974a<AccountSettingsFragment.Dependencies> interfaceC83974a) {
        this.dependenciesProvider = interfaceC83974a;
    }

    public static AccountSettingsFragment_Injector_Factory create(InterfaceC83974a<AccountSettingsFragment.Dependencies> interfaceC83974a) {
        return new AccountSettingsFragment_Injector_Factory(interfaceC83974a);
    }

    public static AccountSettingsFragment.Injector newInstance(AccountSettingsFragment.Dependencies dependencies) {
        return new AccountSettingsFragment.Injector(dependencies);
    }

    @Override // xt3.InterfaceC83974a
    public AccountSettingsFragment.Injector get() {
        return newInstance(this.dependenciesProvider.get());
    }
}
