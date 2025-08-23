package com.expedia.bookings.itin.confirmation.common;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ReferFriendLauncherImpl_Factory implements InterfaceC86007c<ReferFriendLauncherImpl> {

    public static final class InstanceHolder {
        private static final ReferFriendLauncherImpl_Factory INSTANCE = new ReferFriendLauncherImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static ReferFriendLauncherImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ReferFriendLauncherImpl newInstance() {
        return new ReferFriendLauncherImpl();
    }

    @Override // xt3.InterfaceC83974a
    public ReferFriendLauncherImpl get() {
        return newInstance();
    }
}
