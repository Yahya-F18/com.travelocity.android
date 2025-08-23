package com.expedia.bookings.launch.directword;

import com.expedia.bookings.account.AccountTracking;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AccountDirectWordViewModelFactory_Factory implements InterfaceC86007c<AccountDirectWordViewModelFactory> {
    private final InterfaceC83974a<AccountTracking> accountTrackingProvider;
    private final InterfaceC83974a<DirectWordLauncher> directWordLauncherProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public AccountDirectWordViewModelFactory_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<DirectWordLauncher> interfaceC83974a2, InterfaceC83974a<AccountTracking> interfaceC83974a3) {
        this.stringSourceProvider = interfaceC83974a;
        this.directWordLauncherProvider = interfaceC83974a2;
        this.accountTrackingProvider = interfaceC83974a3;
    }

    public static AccountDirectWordViewModelFactory_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<DirectWordLauncher> interfaceC83974a2, InterfaceC83974a<AccountTracking> interfaceC83974a3) {
        return new AccountDirectWordViewModelFactory_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static AccountDirectWordViewModelFactory newInstance(StringSource stringSource, DirectWordLauncher directWordLauncher, AccountTracking accountTracking) {
        return new AccountDirectWordViewModelFactory(stringSource, directWordLauncher, accountTracking);
    }

    @Override // xt3.InterfaceC83974a
    public AccountDirectWordViewModelFactory get() {
        return newInstance(this.stringSourceProvider.get(), this.directWordLauncherProvider.get(), this.accountTrackingProvider.get());
    }
}
