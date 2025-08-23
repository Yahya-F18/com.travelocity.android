package com.expedia.bookings.utils;

import com.expedia.bookings.notification.FirebaseTokenKeeper;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DebugInfoUtilsWrapper_Factory implements InterfaceC86007c<DebugInfoUtilsWrapper> {
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaIdProvider;
    private final InterfaceC83974a<FirebaseTokenKeeper> firebaseTokenKeeperProvider;

    public DebugInfoUtilsWrapper_Factory(InterfaceC83974a<FirebaseTokenKeeper> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2) {
        this.firebaseTokenKeeperProvider = interfaceC83974a;
        this.duaIdProvider = interfaceC83974a2;
    }

    public static DebugInfoUtilsWrapper_Factory create(InterfaceC83974a<FirebaseTokenKeeper> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2) {
        return new DebugInfoUtilsWrapper_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static DebugInfoUtilsWrapper newInstance(FirebaseTokenKeeper firebaseTokenKeeper, DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        return new DebugInfoUtilsWrapper(firebaseTokenKeeper, deviceUserAgentIdProvider);
    }

    @Override // xt3.InterfaceC83974a
    public DebugInfoUtilsWrapper get() {
        return newInstance(this.firebaseTokenKeeperProvider.get(), this.duaIdProvider.get());
    }
}
