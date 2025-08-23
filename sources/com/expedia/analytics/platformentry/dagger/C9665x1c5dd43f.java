package com.expedia.analytics.platformentry.dagger;

import com.expedia.analytics.platformentry.PlatformEntryDataCollector;
import com.expedia.bookings.services.telemetry.SystemEventLoggerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.analytics.platformentry.dagger.PlatformEntryModule_ProvidePlatformEntryDeeplinkDataCollectorFactory */
/* loaded from: classes3.dex */
public final class C9665x1c5dd43f implements InterfaceC86007c<PlatformEntryDataCollector> {
    private final InterfaceC83974a<SystemEventLoggerImpl> loggerProvider;
    private final PlatformEntryModule module;

    public C9665x1c5dd43f(PlatformEntryModule platformEntryModule, InterfaceC83974a<SystemEventLoggerImpl> interfaceC83974a) {
        this.module = platformEntryModule;
        this.loggerProvider = interfaceC83974a;
    }

    public static C9665x1c5dd43f create(PlatformEntryModule platformEntryModule, InterfaceC83974a<SystemEventLoggerImpl> interfaceC83974a) {
        return new C9665x1c5dd43f(platformEntryModule, interfaceC83974a);
    }

    public static PlatformEntryDataCollector providePlatformEntryDeeplinkDataCollector(PlatformEntryModule platformEntryModule, SystemEventLoggerImpl systemEventLoggerImpl) {
        return (PlatformEntryDataCollector) C86010f.m270122e(platformEntryModule.providePlatformEntryDeeplinkDataCollector(systemEventLoggerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PlatformEntryDataCollector get() {
        return providePlatformEntryDeeplinkDataCollector(this.module, this.loggerProvider.get());
    }
}
