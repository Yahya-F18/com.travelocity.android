package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class DeviceTypeProvider_Factory implements InterfaceC86007c<DeviceTypeProvider> {
    private final InterfaceC83974a<Context> contextProvider;

    public DeviceTypeProvider_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static DeviceTypeProvider_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new DeviceTypeProvider_Factory(interfaceC83974a);
    }

    public static DeviceTypeProvider newInstance(Context context) {
        return new DeviceTypeProvider(context);
    }

    @Override // xt3.InterfaceC83974a
    public DeviceTypeProvider get() {
        return newInstance(this.contextProvider.get());
    }
}
