package com.p063eg.clickstream;

import com.p063eg.clickstream.api.DeviceContextProvider;
import com.p063eg.clickstream.time.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class ClickstreamPayloadFactory_Factory implements InterfaceC86007c<ClickstreamPayloadFactory> {
    private final InterfaceC83974a<ClickstreamApplicationDataProvider> applicationDataProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<DeviceContextProvider> deviceContextProvider;

    public ClickstreamPayloadFactory_Factory(InterfaceC83974a<DeviceContextProvider> interfaceC83974a, InterfaceC83974a<ClickstreamApplicationDataProvider> interfaceC83974a2, InterfaceC83974a<DateTimeSource> interfaceC83974a3) {
        this.deviceContextProvider = interfaceC83974a;
        this.applicationDataProvider = interfaceC83974a2;
        this.dateTimeSourceProvider = interfaceC83974a3;
    }

    public static ClickstreamPayloadFactory_Factory create(InterfaceC83974a<DeviceContextProvider> interfaceC83974a, InterfaceC83974a<ClickstreamApplicationDataProvider> interfaceC83974a2, InterfaceC83974a<DateTimeSource> interfaceC83974a3) {
        return new ClickstreamPayloadFactory_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ClickstreamPayloadFactory newInstance(DeviceContextProvider deviceContextProvider, ClickstreamApplicationDataProvider clickstreamApplicationDataProvider, DateTimeSource dateTimeSource) {
        return new ClickstreamPayloadFactory(deviceContextProvider, clickstreamApplicationDataProvider, dateTimeSource);
    }

    @Override // xt3.InterfaceC83974a
    public ClickstreamPayloadFactory get() {
        return newInstance(this.deviceContextProvider.get(), this.applicationDataProvider.get(), this.dateTimeSourceProvider.get());
    }
}
