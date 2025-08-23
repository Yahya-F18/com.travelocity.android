package com.expedia.bookings.dagger;

import com.expedia.bookings.notification.FirebaseTokenKeeper;
import com.expedia.bookings.server.NetworkConnectivityDispatcher;
import com.google.firebase.messaging.FirebaseMessaging;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.FirebaseModule_ProvideFirebaseTokenKeeper$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10803xcb25e768 implements InterfaceC86007c<FirebaseTokenKeeper> {
    private final InterfaceC83974a<NetworkConnectivityDispatcher> connectivityDispatcherProvider;
    private final InterfaceC83974a<FirebaseMessaging> firebaseMessagingProvider;

    public C10803xcb25e768(InterfaceC83974a<FirebaseMessaging> interfaceC83974a, InterfaceC83974a<NetworkConnectivityDispatcher> interfaceC83974a2) {
        this.firebaseMessagingProvider = interfaceC83974a;
        this.connectivityDispatcherProvider = interfaceC83974a2;
    }

    public static C10803xcb25e768 create(InterfaceC83974a<FirebaseMessaging> interfaceC83974a, InterfaceC83974a<NetworkConnectivityDispatcher> interfaceC83974a2) {
        return new C10803xcb25e768(interfaceC83974a, interfaceC83974a2);
    }

    public static FirebaseTokenKeeper provideFirebaseTokenKeeper$project_travelocityRelease(FirebaseMessaging firebaseMessaging, NetworkConnectivityDispatcher networkConnectivityDispatcher) {
        return (FirebaseTokenKeeper) C86010f.m270122e(FirebaseModule.INSTANCE.provideFirebaseTokenKeeper$project_travelocityRelease(firebaseMessaging, networkConnectivityDispatcher));
    }

    @Override // xt3.InterfaceC83974a
    public FirebaseTokenKeeper get() {
        return provideFirebaseTokenKeeper$project_travelocityRelease(this.firebaseMessagingProvider.get(), this.connectivityDispatcherProvider.get());
    }
}
