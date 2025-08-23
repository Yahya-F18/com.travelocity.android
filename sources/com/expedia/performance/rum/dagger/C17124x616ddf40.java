package com.expedia.performance.rum.dagger;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import tj0.InterfaceC72636a0;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.performance.rum.dagger.RumPerformanceTrackerModule_ProvidesRumPerformanceProviderFactory */
/* loaded from: classes6.dex */
public final class C17124x616ddf40 implements InterfaceC86007c<InterfaceC72636a0> {
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackableProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public C17124x616ddf40(InterfaceC83974a<InterfaceC72640c0> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2) {
        this.rumTrackableProvider = interfaceC83974a;
        this.systemEventLoggerProvider = interfaceC83974a2;
    }

    public static C17124x616ddf40 create(InterfaceC83974a<InterfaceC72640c0> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2) {
        return new C17124x616ddf40(interfaceC83974a, interfaceC83974a2);
    }

    public static InterfaceC72636a0 providesRumPerformanceProvider(InterfaceC72640c0 interfaceC72640c0, SystemEventLogger systemEventLogger) {
        return (InterfaceC72636a0) C86010f.m270122e(RumPerformanceTrackerModule.INSTANCE.providesRumPerformanceProvider(interfaceC72640c0, systemEventLogger));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC72636a0 get() {
        return providesRumPerformanceProvider(this.rumTrackableProvider.get(), this.systemEventLoggerProvider.get());
    }
}
