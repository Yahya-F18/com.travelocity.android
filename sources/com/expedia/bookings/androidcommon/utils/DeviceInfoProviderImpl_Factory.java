package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import kotlin.coroutines.CoroutineContext;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class DeviceInfoProviderImpl_Factory implements InterfaceC86007c<DeviceInfoProviderImpl> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<CoroutineContext> ioCoroutineContextProvider;

    public DeviceInfoProviderImpl_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<CoroutineContext> interfaceC83974a2) {
        this.contextProvider = interfaceC83974a;
        this.ioCoroutineContextProvider = interfaceC83974a2;
    }

    public static DeviceInfoProviderImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<CoroutineContext> interfaceC83974a2) {
        return new DeviceInfoProviderImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static DeviceInfoProviderImpl newInstance(Context context, CoroutineContext coroutineContext) {
        return new DeviceInfoProviderImpl(context, coroutineContext);
    }

    @Override // xt3.InterfaceC83974a
    public DeviceInfoProviderImpl get() {
        return newInstance(this.contextProvider.get(), this.ioCoroutineContextProvider.get());
    }
}
