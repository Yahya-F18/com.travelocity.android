package com.p063eg.clickstream.android;

import android.content.Context;
import com.p063eg.clickstream.api.DeviceContextProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class AndroidSdkDataProvider_Factory implements InterfaceC86007c<AndroidSdkDataProvider> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<DeviceContextProvider> deviceContextProvider;

    public AndroidSdkDataProvider_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<DeviceContextProvider> interfaceC83974a2) {
        this.contextProvider = interfaceC83974a;
        this.deviceContextProvider = interfaceC83974a2;
    }

    public static AndroidSdkDataProvider_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<DeviceContextProvider> interfaceC83974a2) {
        return new AndroidSdkDataProvider_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static AndroidSdkDataProvider newInstance(Context context, DeviceContextProvider deviceContextProvider) {
        return new AndroidSdkDataProvider(context, deviceContextProvider);
    }

    @Override // xt3.InterfaceC83974a
    public AndroidSdkDataProvider get() {
        return newInstance(this.contextProvider.get(), this.deviceContextProvider.get());
    }
}
