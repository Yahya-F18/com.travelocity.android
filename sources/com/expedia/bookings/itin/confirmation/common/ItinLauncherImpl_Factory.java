package com.expedia.bookings.itin.confirmation.common;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinLauncherImpl_Factory implements InterfaceC86007c<ItinLauncherImpl> {

    public static final class InstanceHolder {
        private static final ItinLauncherImpl_Factory INSTANCE = new ItinLauncherImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static ItinLauncherImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ItinLauncherImpl newInstance() {
        return new ItinLauncherImpl();
    }

    @Override // xt3.InterfaceC83974a
    public ItinLauncherImpl get() {
        return newInstance();
    }
}
