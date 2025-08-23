package com.expedia.performance.rum;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RumPerformanceProvider_Factory implements InterfaceC86007c<RumPerformanceProvider> {
    private final InterfaceC83974a<RumPerformanceTrackerProvider> rumPerformanceTrackerProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public RumPerformanceProvider_Factory(InterfaceC83974a<RumPerformanceTrackerProvider> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2) {
        this.rumPerformanceTrackerProvider = interfaceC83974a;
        this.systemEventLoggerProvider = interfaceC83974a2;
    }

    public static RumPerformanceProvider_Factory create(InterfaceC83974a<RumPerformanceTrackerProvider> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2) {
        return new RumPerformanceProvider_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static RumPerformanceProvider newInstance(RumPerformanceTrackerProvider rumPerformanceTrackerProvider, SystemEventLogger systemEventLogger) {
        return new RumPerformanceProvider(rumPerformanceTrackerProvider, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public RumPerformanceProvider get() {
        return newInstance(this.rumPerformanceTrackerProvider.get(), this.systemEventLoggerProvider.get());
    }
}
