package com.expedia.offline;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.offline.util.DeviceStateProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class BackgroundRefreshErrorHandler_Factory implements InterfaceC86007c<BackgroundRefreshErrorHandler> {
    private final InterfaceC83974a<DeviceStateProvider> deviceStateProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public BackgroundRefreshErrorHandler_Factory(InterfaceC83974a<SystemEventLogger> interfaceC83974a, InterfaceC83974a<DeviceStateProvider> interfaceC83974a2) {
        this.systemEventLoggerProvider = interfaceC83974a;
        this.deviceStateProvider = interfaceC83974a2;
    }

    public static BackgroundRefreshErrorHandler_Factory create(InterfaceC83974a<SystemEventLogger> interfaceC83974a, InterfaceC83974a<DeviceStateProvider> interfaceC83974a2) {
        return new BackgroundRefreshErrorHandler_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static BackgroundRefreshErrorHandler newInstance(SystemEventLogger systemEventLogger, DeviceStateProvider deviceStateProvider) {
        return new BackgroundRefreshErrorHandler(systemEventLogger, deviceStateProvider);
    }

    @Override // xt3.InterfaceC83974a
    public BackgroundRefreshErrorHandler get() {
        return newInstance(this.systemEventLoggerProvider.get(), this.deviceStateProvider.get());
    }
}
