package com.expedia.bookings.creditcard.utils.logger;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OKCCSystemEventLogger_Factory implements InterfaceC86007c<OKCCSystemEventLogger> {
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public OKCCSystemEventLogger_Factory(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        this.systemEventLoggerProvider = interfaceC83974a;
    }

    public static OKCCSystemEventLogger_Factory create(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        return new OKCCSystemEventLogger_Factory(interfaceC83974a);
    }

    public static OKCCSystemEventLogger newInstance(InterfaceC53109a<SystemEventLogger> interfaceC53109a) {
        return new OKCCSystemEventLogger(interfaceC53109a);
    }

    @Override // xt3.InterfaceC83974a
    public OKCCSystemEventLogger get() {
        return newInstance(C86006b.m270108a(this.systemEventLoggerProvider));
    }
}
