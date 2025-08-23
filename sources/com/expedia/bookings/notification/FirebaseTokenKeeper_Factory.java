package com.expedia.bookings.notification;

import com.expedia.bookings.server.NetworkConnectivityDispatcher;
import com.google.firebase.messaging.FirebaseMessaging;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FirebaseTokenKeeper_Factory implements InterfaceC86007c<FirebaseTokenKeeper> {
    private final InterfaceC83974a<FirebaseMessaging> firebaseMessagingProvider;
    private final InterfaceC83974a<NetworkConnectivityDispatcher> networkConnectivityDispatcherProvider;

    public FirebaseTokenKeeper_Factory(InterfaceC83974a<FirebaseMessaging> interfaceC83974a, InterfaceC83974a<NetworkConnectivityDispatcher> interfaceC83974a2) {
        this.firebaseMessagingProvider = interfaceC83974a;
        this.networkConnectivityDispatcherProvider = interfaceC83974a2;
    }

    public static FirebaseTokenKeeper_Factory create(InterfaceC83974a<FirebaseMessaging> interfaceC83974a, InterfaceC83974a<NetworkConnectivityDispatcher> interfaceC83974a2) {
        return new FirebaseTokenKeeper_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FirebaseTokenKeeper newInstance(FirebaseMessaging firebaseMessaging, NetworkConnectivityDispatcher networkConnectivityDispatcher) {
        return new FirebaseTokenKeeper(firebaseMessaging, networkConnectivityDispatcher);
    }

    @Override // xt3.InterfaceC83974a
    public FirebaseTokenKeeper get() {
        return newInstance(this.firebaseMessagingProvider.get(), this.networkConnectivityDispatcherProvider.get());
    }
}
