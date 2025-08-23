package com.expedia.bookings.account;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UserLoginClosedNotifierImpl_Factory implements InterfaceC86007c<UserLoginClosedNotifierImpl> {

    public static final class InstanceHolder {
        private static final UserLoginClosedNotifierImpl_Factory INSTANCE = new UserLoginClosedNotifierImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static UserLoginClosedNotifierImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static UserLoginClosedNotifierImpl newInstance() {
        return new UserLoginClosedNotifierImpl();
    }

    @Override // xt3.InterfaceC83974a
    public UserLoginClosedNotifierImpl get() {
        return newInstance();
    }
}
