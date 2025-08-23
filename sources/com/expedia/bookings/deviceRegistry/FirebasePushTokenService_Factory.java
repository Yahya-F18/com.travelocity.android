package com.expedia.bookings.deviceRegistry;

import com.google.firebase.messaging.FirebaseMessaging;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FirebasePushTokenService_Factory implements InterfaceC86007c<FirebasePushTokenService> {
    private final InterfaceC83974a<FirebaseMessaging> messagingProvider;

    public FirebasePushTokenService_Factory(InterfaceC83974a<FirebaseMessaging> interfaceC83974a) {
        this.messagingProvider = interfaceC83974a;
    }

    public static FirebasePushTokenService_Factory create(InterfaceC83974a<FirebaseMessaging> interfaceC83974a) {
        return new FirebasePushTokenService_Factory(interfaceC83974a);
    }

    public static FirebasePushTokenService newInstance(FirebaseMessaging firebaseMessaging) {
        return new FirebasePushTokenService(firebaseMessaging);
    }

    @Override // xt3.InterfaceC83974a
    public FirebasePushTokenService get() {
        return newInstance(this.messagingProvider.get());
    }
}
