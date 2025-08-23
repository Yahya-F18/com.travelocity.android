package com.expedia.bookings.account;

import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class AccountSyncService_MembersInjector implements InterfaceC53110b<AccountSyncService> {
    private final InterfaceC83974a<AccountSyncAdapter> p0Provider;

    public AccountSyncService_MembersInjector(InterfaceC83974a<AccountSyncAdapter> interfaceC83974a) {
        this.p0Provider = interfaceC83974a;
    }

    public static InterfaceC53110b<AccountSyncService> create(InterfaceC83974a<AccountSyncAdapter> interfaceC83974a) {
        return new AccountSyncService_MembersInjector(interfaceC83974a);
    }

    public static void injectSetSyncAdapter(AccountSyncService accountSyncService, AccountSyncAdapter accountSyncAdapter) {
        accountSyncService.setSyncAdapter(accountSyncAdapter);
    }

    public void injectMembers(AccountSyncService accountSyncService) {
        injectSetSyncAdapter(accountSyncService, this.p0Provider.get());
    }
}
