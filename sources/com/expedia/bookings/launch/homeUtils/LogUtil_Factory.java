package com.expedia.bookings.launch.homeUtils;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LogUtil_Factory implements InterfaceC86007c<LogUtil> {
    private final InterfaceC83974a<InterfaceC84103o0> ioScopeProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public LogUtil_Factory(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2) {
        this.ioScopeProvider = interfaceC83974a;
        this.systemEventLoggerProvider = interfaceC83974a2;
    }

    public static LogUtil_Factory create(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2) {
        return new LogUtil_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static LogUtil newInstance(InterfaceC84103o0 interfaceC84103o0, InterfaceC53109a<SystemEventLogger> interfaceC53109a) {
        return new LogUtil(interfaceC84103o0, interfaceC53109a);
    }

    @Override // xt3.InterfaceC83974a
    public LogUtil get() {
        return newInstance(this.ioScopeProvider.get(), C86006b.m270108a(this.systemEventLoggerProvider));
    }
}
