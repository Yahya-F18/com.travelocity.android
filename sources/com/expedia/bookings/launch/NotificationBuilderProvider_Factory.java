package com.expedia.bookings.launch;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NotificationBuilderProvider_Factory implements InterfaceC86007c<NotificationBuilderProvider> {

    public static final class InstanceHolder {
        private static final NotificationBuilderProvider_Factory INSTANCE = new NotificationBuilderProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static NotificationBuilderProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NotificationBuilderProvider newInstance() {
        return new NotificationBuilderProvider();
    }

    @Override // xt3.InterfaceC83974a
    public NotificationBuilderProvider get() {
        return newInstance();
    }
}
