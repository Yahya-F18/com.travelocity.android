package com.expedia.bookings.notification.notificationtest;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NotificationInterceptor_Factory implements InterfaceC86007c<NotificationInterceptor> {

    public static final class InstanceHolder {
        private static final NotificationInterceptor_Factory INSTANCE = new NotificationInterceptor_Factory();

        private InstanceHolder() {
        }
    }

    public static NotificationInterceptor_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NotificationInterceptor newInstance() {
        return new NotificationInterceptor();
    }

    @Override // xt3.InterfaceC83974a
    public NotificationInterceptor get() {
        return newInstance();
    }
}
