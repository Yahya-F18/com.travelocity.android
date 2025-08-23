package com.expedia.bookings.androidcommon.cookiemanagement;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class EGCookieManagementLogger_Factory implements InterfaceC86007c<EGCookieManagementLogger> {
    private final InterfaceC83974a<SystemEventLogger> loggerProvider;

    public EGCookieManagementLogger_Factory(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        this.loggerProvider = interfaceC83974a;
    }

    public static EGCookieManagementLogger_Factory create(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        return new EGCookieManagementLogger_Factory(interfaceC83974a);
    }

    public static EGCookieManagementLogger newInstance(InterfaceC53109a<SystemEventLogger> interfaceC53109a) {
        return new EGCookieManagementLogger(interfaceC53109a);
    }

    @Override // xt3.InterfaceC83974a
    public EGCookieManagementLogger get() {
        return newInstance(C86006b.m270108a(this.loggerProvider));
    }
}
