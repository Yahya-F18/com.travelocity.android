package com.expedia.bookings.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.profile.account.AccountFragmentViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AccountModule_ProvideAccountFragmentViewModelFactory implements InterfaceC86007c<AbstractC4086d1> {
    private final AccountModule module;
    private final InterfaceC83974a<AccountFragmentViewModel> viewModelProvider;

    public AccountModule_ProvideAccountFragmentViewModelFactory(AccountModule accountModule, InterfaceC83974a<AccountFragmentViewModel> interfaceC83974a) {
        this.module = accountModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static AccountModule_ProvideAccountFragmentViewModelFactory create(AccountModule accountModule, InterfaceC83974a<AccountFragmentViewModel> interfaceC83974a) {
        return new AccountModule_ProvideAccountFragmentViewModelFactory(accountModule, interfaceC83974a);
    }

    public static AbstractC4086d1 provideAccountFragmentViewModel(AccountModule accountModule, AccountFragmentViewModel accountFragmentViewModel) {
        return (AbstractC4086d1) C86010f.m270122e(accountModule.provideAccountFragmentViewModel(accountFragmentViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return provideAccountFragmentViewModel(this.module, this.viewModelProvider.get());
    }
}
