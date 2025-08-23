package com.expedia.profile.repo;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ResultProvider_Factory implements InterfaceC86007c<ResultProvider> {
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<SystemEvent> systemEventProvider;

    public ResultProvider_Factory(InterfaceC83974a<SystemEventLogger> interfaceC83974a, InterfaceC83974a<SystemEvent> interfaceC83974a2) {
        this.systemEventLoggerProvider = interfaceC83974a;
        this.systemEventProvider = interfaceC83974a2;
    }

    public static ResultProvider_Factory create(InterfaceC83974a<SystemEventLogger> interfaceC83974a, InterfaceC83974a<SystemEvent> interfaceC83974a2) {
        return new ResultProvider_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ResultProvider newInstance(SystemEventLogger systemEventLogger, SystemEvent systemEvent) {
        return new ResultProvider(systemEventLogger, systemEvent);
    }

    @Override // xt3.InterfaceC83974a
    public ResultProvider get() {
        return newInstance(this.systemEventLoggerProvider.get(), this.systemEventProvider.get());
    }
}
