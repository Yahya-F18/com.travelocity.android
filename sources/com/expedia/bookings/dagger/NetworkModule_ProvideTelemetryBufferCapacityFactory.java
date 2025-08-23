package com.expedia.bookings.dagger;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideTelemetryBufferCapacityFactory implements InterfaceC86007c<Integer> {

    public static final class InstanceHolder {
        private static final NetworkModule_ProvideTelemetryBufferCapacityFactory INSTANCE = new NetworkModule_ProvideTelemetryBufferCapacityFactory();

        private InstanceHolder() {
        }
    }

    public static NetworkModule_ProvideTelemetryBufferCapacityFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static int provideTelemetryBufferCapacity() {
        return NetworkModule.INSTANCE.provideTelemetryBufferCapacity();
    }

    @Override // xt3.InterfaceC83974a
    public Integer get() {
        return Integer.valueOf(provideTelemetryBufferCapacity());
    }
}
