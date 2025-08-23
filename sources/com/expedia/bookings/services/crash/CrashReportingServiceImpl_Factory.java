package com.expedia.bookings.services.crash;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CrashReportingServiceImpl_Factory implements InterfaceC86007c<CrashReportingServiceImpl> {
    private final InterfaceC83974a<CrashReportingApi> crashReportingApiProvider;

    public CrashReportingServiceImpl_Factory(InterfaceC83974a<CrashReportingApi> interfaceC83974a) {
        this.crashReportingApiProvider = interfaceC83974a;
    }

    public static CrashReportingServiceImpl_Factory create(InterfaceC83974a<CrashReportingApi> interfaceC83974a) {
        return new CrashReportingServiceImpl_Factory(interfaceC83974a);
    }

    public static CrashReportingServiceImpl newInstance(CrashReportingApi crashReportingApi) {
        return new CrashReportingServiceImpl(crashReportingApi);
    }

    @Override // xt3.InterfaceC83974a
    public CrashReportingServiceImpl get() {
        return newInstance(this.crashReportingApiProvider.get());
    }
}
