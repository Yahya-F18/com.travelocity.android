package com.expedia.bookings.lifecycle;

import com.expedia.analytics.platformentry.PlatformEntryDataCollector;
import com.expedia.analytics.platformentry.PlatformEntryService;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PlatformEntryLifecycleObserver_Factory implements InterfaceC86007c<PlatformEntryLifecycleObserver> {
    private final InterfaceC83974a<AbstractC84087k0> dispatcherProvider;
    private final InterfaceC83974a<SystemEventLogger> loggerProvider;
    private final InterfaceC83974a<PlatformEntryDataCollector> platformEntryDataCollectorProvider;
    private final InterfaceC83974a<PlatformEntryService> platformEntryServiceProvider;

    public PlatformEntryLifecycleObserver_Factory(InterfaceC83974a<AbstractC84087k0> interfaceC83974a, InterfaceC83974a<PlatformEntryDataCollector> interfaceC83974a2, InterfaceC83974a<PlatformEntryService> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4) {
        this.dispatcherProvider = interfaceC83974a;
        this.platformEntryDataCollectorProvider = interfaceC83974a2;
        this.platformEntryServiceProvider = interfaceC83974a3;
        this.loggerProvider = interfaceC83974a4;
    }

    public static PlatformEntryLifecycleObserver_Factory create(InterfaceC83974a<AbstractC84087k0> interfaceC83974a, InterfaceC83974a<PlatformEntryDataCollector> interfaceC83974a2, InterfaceC83974a<PlatformEntryService> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4) {
        return new PlatformEntryLifecycleObserver_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static PlatformEntryLifecycleObserver newInstance(AbstractC84087k0 abstractC84087k0, PlatformEntryDataCollector platformEntryDataCollector, PlatformEntryService platformEntryService, SystemEventLogger systemEventLogger) {
        return new PlatformEntryLifecycleObserver(abstractC84087k0, platformEntryDataCollector, platformEntryService, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public PlatformEntryLifecycleObserver get() {
        return newInstance(this.dispatcherProvider.get(), this.platformEntryDataCollectorProvider.get(), this.platformEntryServiceProvider.get(), this.loggerProvider.get());
    }
}
