package com.expedia.bookings.marketing.salesforce.notificationStrategies;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NotificationManagerWrapper_Factory implements InterfaceC86007c<NotificationManagerWrapper> {

    public static final class InstanceHolder {
        private static final NotificationManagerWrapper_Factory INSTANCE = new NotificationManagerWrapper_Factory();

        private InstanceHolder() {
        }
    }

    public static NotificationManagerWrapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NotificationManagerWrapper newInstance() {
        return new NotificationManagerWrapper();
    }

    @Override // xt3.InterfaceC83974a
    public NotificationManagerWrapper get() {
        return newInstance();
    }
}
