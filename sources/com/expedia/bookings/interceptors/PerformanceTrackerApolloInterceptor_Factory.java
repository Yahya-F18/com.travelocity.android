package com.expedia.bookings.interceptors;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import java.util.Set;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PerformanceTrackerApolloInterceptor_Factory implements InterfaceC86007c<PerformanceTrackerApolloInterceptor> {
    private final InterfaceC83974a<Set<ScreenKeyComponent>> allScreensKeyComponentsProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public PerformanceTrackerApolloInterceptor_Factory(InterfaceC83974a<InterfaceC72640c0> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<Set<ScreenKeyComponent>> interfaceC83974a3) {
        this.rumTrackerProvider = interfaceC83974a;
        this.systemEventLoggerProvider = interfaceC83974a2;
        this.allScreensKeyComponentsProvider = interfaceC83974a3;
    }

    public static PerformanceTrackerApolloInterceptor_Factory create(InterfaceC83974a<InterfaceC72640c0> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<Set<ScreenKeyComponent>> interfaceC83974a3) {
        return new PerformanceTrackerApolloInterceptor_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static PerformanceTrackerApolloInterceptor newInstance(InterfaceC72640c0 interfaceC72640c0, SystemEventLogger systemEventLogger, Set<ScreenKeyComponent> set) {
        return new PerformanceTrackerApolloInterceptor(interfaceC72640c0, systemEventLogger, set);
    }

    @Override // xt3.InterfaceC83974a
    public PerformanceTrackerApolloInterceptor get() {
        return newInstance(this.rumTrackerProvider.get(), this.systemEventLoggerProvider.get(), this.allScreensKeyComponentsProvider.get());
    }
}
