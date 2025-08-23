package com.p063eg.clickstream.android;

import com.p063eg.clickstream.ClickstreamApplicationDataProvider;
import com.p063eg.clickstream.api.DeviceContextProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class ClickstreamWebviewDecorator_Factory implements InterfaceC86007c<ClickstreamWebviewDecorator> {
    private final InterfaceC83974a<ClickstreamApplicationDataProvider> applicationContextProvider;
    private final InterfaceC83974a<DeviceContextProvider> deviceContextProvider;

    public ClickstreamWebviewDecorator_Factory(InterfaceC83974a<DeviceContextProvider> interfaceC83974a, InterfaceC83974a<ClickstreamApplicationDataProvider> interfaceC83974a2) {
        this.deviceContextProvider = interfaceC83974a;
        this.applicationContextProvider = interfaceC83974a2;
    }

    public static ClickstreamWebviewDecorator_Factory create(InterfaceC83974a<DeviceContextProvider> interfaceC83974a, InterfaceC83974a<ClickstreamApplicationDataProvider> interfaceC83974a2) {
        return new ClickstreamWebviewDecorator_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ClickstreamWebviewDecorator newInstance(DeviceContextProvider deviceContextProvider, ClickstreamApplicationDataProvider clickstreamApplicationDataProvider) {
        return new ClickstreamWebviewDecorator(deviceContextProvider, clickstreamApplicationDataProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ClickstreamWebviewDecorator get() {
        return newInstance(this.deviceContextProvider.get(), this.applicationContextProvider.get());
    }
}
