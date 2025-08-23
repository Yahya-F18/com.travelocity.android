package com.p063eg.clickstream.dagger.modules;

import com.p063eg.clickstream.ClickstreamApplicationDataProvider;
import com.p063eg.clickstream.android.ClickstreamWebviewDecorator;
import com.p063eg.clickstream.api.DeviceContextProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class ClickstreamModule_ClickstreamWebviewDecoratorFactory implements InterfaceC86007c<ClickstreamWebviewDecorator> {
    private final InterfaceC83974a<ClickstreamApplicationDataProvider> applicationContextProvider;
    private final InterfaceC83974a<DeviceContextProvider> deviceContextProvider;
    private final ClickstreamModule module;

    public ClickstreamModule_ClickstreamWebviewDecoratorFactory(ClickstreamModule clickstreamModule, InterfaceC83974a<DeviceContextProvider> interfaceC83974a, InterfaceC83974a<ClickstreamApplicationDataProvider> interfaceC83974a2) {
        this.module = clickstreamModule;
        this.deviceContextProvider = interfaceC83974a;
        this.applicationContextProvider = interfaceC83974a2;
    }

    public static ClickstreamWebviewDecorator clickstreamWebviewDecorator(ClickstreamModule clickstreamModule, DeviceContextProvider deviceContextProvider, ClickstreamApplicationDataProvider clickstreamApplicationDataProvider) {
        return (ClickstreamWebviewDecorator) C86010f.m270122e(clickstreamModule.clickstreamWebviewDecorator(deviceContextProvider, clickstreamApplicationDataProvider));
    }

    public static ClickstreamModule_ClickstreamWebviewDecoratorFactory create(ClickstreamModule clickstreamModule, InterfaceC83974a<DeviceContextProvider> interfaceC83974a, InterfaceC83974a<ClickstreamApplicationDataProvider> interfaceC83974a2) {
        return new ClickstreamModule_ClickstreamWebviewDecoratorFactory(clickstreamModule, interfaceC83974a, interfaceC83974a2);
    }

    @Override // xt3.InterfaceC83974a
    public ClickstreamWebviewDecorator get() {
        return clickstreamWebviewDecorator(this.module, this.deviceContextProvider.get(), this.applicationContextProvider.get());
    }
}
