package com.expedia.bookings.itin.confirmation.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationLauncherImpl_Factory implements InterfaceC86007c<ItinConfirmationLauncherImpl> {

    public static final class InstanceHolder {
        private static final ItinConfirmationLauncherImpl_Factory INSTANCE = new ItinConfirmationLauncherImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static ItinConfirmationLauncherImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ItinConfirmationLauncherImpl newInstance() {
        return new ItinConfirmationLauncherImpl();
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationLauncherImpl get() {
        return newInstance();
    }
}
