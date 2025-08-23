package com.p063eg.clickstream.dagger.modules;

import android.content.Context;
import com.p063eg.clickstream.api.DeviceContextProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class ClickstreamModule_DeviceIdContextProviderFactory implements InterfaceC86007c<DeviceContextProvider> {
    private final InterfaceC83974a<Context> contextProvider;
    private final ClickstreamModule module;

    public ClickstreamModule_DeviceIdContextProviderFactory(ClickstreamModule clickstreamModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = clickstreamModule;
        this.contextProvider = interfaceC83974a;
    }

    public static ClickstreamModule_DeviceIdContextProviderFactory create(ClickstreamModule clickstreamModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new ClickstreamModule_DeviceIdContextProviderFactory(clickstreamModule, interfaceC83974a);
    }

    public static DeviceContextProvider deviceIdContextProvider(ClickstreamModule clickstreamModule, Context context) {
        return (DeviceContextProvider) C86010f.m270122e(clickstreamModule.deviceIdContextProvider(context));
    }

    @Override // xt3.InterfaceC83974a
    public DeviceContextProvider get() {
        return deviceIdContextProvider(this.module, this.contextProvider.get());
    }
}
