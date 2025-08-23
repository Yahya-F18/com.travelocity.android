package com.expedia.bookings.account;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UserLoginStateChangeNotifierImpl_Factory implements InterfaceC86007c<UserLoginStateChangeNotifierImpl> {

    public static final class InstanceHolder {
        private static final UserLoginStateChangeNotifierImpl_Factory INSTANCE = new UserLoginStateChangeNotifierImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static UserLoginStateChangeNotifierImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static UserLoginStateChangeNotifierImpl newInstance() {
        return new UserLoginStateChangeNotifierImpl();
    }

    @Override // xt3.InterfaceC83974a
    public UserLoginStateChangeNotifierImpl get() {
        return newInstance();
    }
}
