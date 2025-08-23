package com.expedia.bookings.deviceRegistry;

import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeviceRegistryServiceImpl_Factory implements InterfaceC86007c<DeviceRegistryServiceImpl> {
    private final InterfaceC83974a<DeviceRegistryApi> deviceRegistryApiProvider;
    private final InterfaceC83974a<AbstractC80857y> observeOnProvider;
    private final InterfaceC83974a<AbstractC80857y> subscribeOnProvider;

    public DeviceRegistryServiceImpl_Factory(InterfaceC83974a<DeviceRegistryApi> interfaceC83974a, InterfaceC83974a<AbstractC80857y> interfaceC83974a2, InterfaceC83974a<AbstractC80857y> interfaceC83974a3) {
        this.deviceRegistryApiProvider = interfaceC83974a;
        this.observeOnProvider = interfaceC83974a2;
        this.subscribeOnProvider = interfaceC83974a3;
    }

    public static DeviceRegistryServiceImpl_Factory create(InterfaceC83974a<DeviceRegistryApi> interfaceC83974a, InterfaceC83974a<AbstractC80857y> interfaceC83974a2, InterfaceC83974a<AbstractC80857y> interfaceC83974a3) {
        return new DeviceRegistryServiceImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static DeviceRegistryServiceImpl newInstance(DeviceRegistryApi deviceRegistryApi, AbstractC80857y abstractC80857y, AbstractC80857y abstractC80857y2) {
        return new DeviceRegistryServiceImpl(deviceRegistryApi, abstractC80857y, abstractC80857y2);
    }

    @Override // xt3.InterfaceC83974a
    public DeviceRegistryServiceImpl get() {
        return newInstance(this.deviceRegistryApiProvider.get(), this.observeOnProvider.get(), this.subscribeOnProvider.get());
    }
}
