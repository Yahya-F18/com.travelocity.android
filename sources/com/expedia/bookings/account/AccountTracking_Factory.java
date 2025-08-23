package com.expedia.bookings.account;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AccountTracking_Factory implements InterfaceC86007c<AccountTracking> {

    public static final class InstanceHolder {
        private static final AccountTracking_Factory INSTANCE = new AccountTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static AccountTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AccountTracking newInstance() {
        return new AccountTracking();
    }

    @Override // xt3.InterfaceC83974a
    public AccountTracking get() {
        return newInstance();
    }
}
