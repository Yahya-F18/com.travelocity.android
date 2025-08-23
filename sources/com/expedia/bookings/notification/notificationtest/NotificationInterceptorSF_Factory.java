package com.expedia.bookings.notification.notificationtest;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NotificationInterceptorSF_Factory implements InterfaceC86007c<NotificationInterceptorSF> {

    public static final class InstanceHolder {
        private static final NotificationInterceptorSF_Factory INSTANCE = new NotificationInterceptorSF_Factory();

        private InstanceHolder() {
        }
    }

    public static NotificationInterceptorSF_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NotificationInterceptorSF newInstance() {
        return new NotificationInterceptorSF();
    }

    @Override // xt3.InterfaceC83974a
    public NotificationInterceptorSF get() {
        return newInstance();
    }
}
