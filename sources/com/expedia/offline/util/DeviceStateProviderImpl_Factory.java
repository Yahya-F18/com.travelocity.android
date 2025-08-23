package com.expedia.offline.util;

import android.os.PowerManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DeviceStateProviderImpl_Factory implements InterfaceC86007c<DeviceStateProviderImpl> {
    private final InterfaceC83974a<PowerManager> powerManagerProvider;

    public DeviceStateProviderImpl_Factory(InterfaceC83974a<PowerManager> interfaceC83974a) {
        this.powerManagerProvider = interfaceC83974a;
    }

    public static DeviceStateProviderImpl_Factory create(InterfaceC83974a<PowerManager> interfaceC83974a) {
        return new DeviceStateProviderImpl_Factory(interfaceC83974a);
    }

    public static DeviceStateProviderImpl newInstance(PowerManager powerManager) {
        return new DeviceStateProviderImpl(powerManager);
    }

    @Override // xt3.InterfaceC83974a
    public DeviceStateProviderImpl get() {
        return newInstance(this.powerManagerProvider.get());
    }
}
