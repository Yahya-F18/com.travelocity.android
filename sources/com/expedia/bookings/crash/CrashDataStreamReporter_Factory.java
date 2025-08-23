package com.expedia.bookings.crash;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.crash.CrashReportingService;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CrashDataStreamReporter_Factory implements InterfaceC86007c<CrashDataStreamReporter> {
    private final InterfaceC83974a<InterfaceC84103o0> backgroundScopeProvider;
    private final InterfaceC83974a<CrashReportGenerator> crashReportGeneratorProvider;
    private final InterfaceC83974a<CrashReportingService> crashReportingServiceProvider;
    private final InterfaceC83974a<SystemEventLogger> loggerProvider;

    public CrashDataStreamReporter_Factory(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a, InterfaceC83974a<CrashReportGenerator> interfaceC83974a2, InterfaceC83974a<CrashReportingService> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4) {
        this.backgroundScopeProvider = interfaceC83974a;
        this.crashReportGeneratorProvider = interfaceC83974a2;
        this.crashReportingServiceProvider = interfaceC83974a3;
        this.loggerProvider = interfaceC83974a4;
    }

    public static CrashDataStreamReporter_Factory create(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a, InterfaceC83974a<CrashReportGenerator> interfaceC83974a2, InterfaceC83974a<CrashReportingService> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4) {
        return new CrashDataStreamReporter_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static CrashDataStreamReporter newInstance(InterfaceC84103o0 interfaceC84103o0, CrashReportGenerator crashReportGenerator, CrashReportingService crashReportingService, SystemEventLogger systemEventLogger) {
        return new CrashDataStreamReporter(interfaceC84103o0, crashReportGenerator, crashReportingService, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public CrashDataStreamReporter get() {
        return newInstance(this.backgroundScopeProvider.get(), this.crashReportGeneratorProvider.get(), this.crashReportingServiceProvider.get(), this.loggerProvider.get());
    }
}
