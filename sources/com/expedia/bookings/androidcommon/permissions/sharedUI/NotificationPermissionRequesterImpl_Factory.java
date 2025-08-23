package com.expedia.bookings.androidcommon.permissions.sharedUI;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class NotificationPermissionRequesterImpl_Factory implements InterfaceC86007c<NotificationPermissionRequesterImpl> {
    private final InterfaceC83974a<PushNotificationPersistenceSource> persistenceSourceProvider;

    public NotificationPermissionRequesterImpl_Factory(InterfaceC83974a<PushNotificationPersistenceSource> interfaceC83974a) {
        this.persistenceSourceProvider = interfaceC83974a;
    }

    public static NotificationPermissionRequesterImpl_Factory create(InterfaceC83974a<PushNotificationPersistenceSource> interfaceC83974a) {
        return new NotificationPermissionRequesterImpl_Factory(interfaceC83974a);
    }

    public static NotificationPermissionRequesterImpl newInstance(PushNotificationPersistenceSource pushNotificationPersistenceSource) {
        return new NotificationPermissionRequesterImpl(pushNotificationPersistenceSource);
    }

    @Override // xt3.InterfaceC83974a
    public NotificationPermissionRequesterImpl get() {
        return newInstance(this.persistenceSourceProvider.get());
    }
}
