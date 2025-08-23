package com.expedia.bookings.notification;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NotificationTokenChangeHandler_Factory implements InterfaceC86007c<NotificationTokenChangeHandler> {
    private final InterfaceC83974a<FirebaseTokenKeeper> firebaseTokenKeeperProvider;

    public NotificationTokenChangeHandler_Factory(InterfaceC83974a<FirebaseTokenKeeper> interfaceC83974a) {
        this.firebaseTokenKeeperProvider = interfaceC83974a;
    }

    public static NotificationTokenChangeHandler_Factory create(InterfaceC83974a<FirebaseTokenKeeper> interfaceC83974a) {
        return new NotificationTokenChangeHandler_Factory(interfaceC83974a);
    }

    public static NotificationTokenChangeHandler newInstance(FirebaseTokenKeeper firebaseTokenKeeper) {
        return new NotificationTokenChangeHandler(firebaseTokenKeeper);
    }

    @Override // xt3.InterfaceC83974a
    public NotificationTokenChangeHandler get() {
        return newInstance(this.firebaseTokenKeeperProvider.get());
    }
}
