package com.expedia.bookings.launch;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NotificationChannelProvider_Factory implements InterfaceC86007c<NotificationChannelProvider> {

    public static final class InstanceHolder {
        private static final NotificationChannelProvider_Factory INSTANCE = new NotificationChannelProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static NotificationChannelProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NotificationChannelProvider newInstance() {
        return new NotificationChannelProvider();
    }

    @Override // xt3.InterfaceC83974a
    public NotificationChannelProvider get() {
        return newInstance();
    }
}
