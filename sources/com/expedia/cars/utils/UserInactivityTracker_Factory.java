package com.expedia.cars.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class UserInactivityTracker_Factory implements InterfaceC86007c<UserInactivityTracker> {

    public static final class InstanceHolder {
        private static final UserInactivityTracker_Factory INSTANCE = new UserInactivityTracker_Factory();

        private InstanceHolder() {
        }
    }

    public static UserInactivityTracker_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static UserInactivityTracker newInstance() {
        return new UserInactivityTracker();
    }

    @Override // xt3.InterfaceC83974a
    public UserInactivityTracker get() {
        return newInstance();
    }
}
