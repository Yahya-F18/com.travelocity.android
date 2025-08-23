package com.expedia.bookings.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.profile.account.AccountFragmentSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AccountModule_ProvideAccountFragmentSharedViewModelFactory implements InterfaceC86007c<AbstractC4086d1> {
    private final AccountModule module;
    private final InterfaceC83974a<AccountFragmentSharedViewModel> viewModelProvider;

    public AccountModule_ProvideAccountFragmentSharedViewModelFactory(AccountModule accountModule, InterfaceC83974a<AccountFragmentSharedViewModel> interfaceC83974a) {
        this.module = accountModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static AccountModule_ProvideAccountFragmentSharedViewModelFactory create(AccountModule accountModule, InterfaceC83974a<AccountFragmentSharedViewModel> interfaceC83974a) {
        return new AccountModule_ProvideAccountFragmentSharedViewModelFactory(accountModule, interfaceC83974a);
    }

    public static AbstractC4086d1 provideAccountFragmentSharedViewModel(AccountModule accountModule, AccountFragmentSharedViewModel accountFragmentSharedViewModel) {
        return (AbstractC4086d1) C86010f.m270122e(accountModule.provideAccountFragmentSharedViewModel(accountFragmentSharedViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return provideAccountFragmentSharedViewModel(this.module, this.viewModelProvider.get());
    }
}
