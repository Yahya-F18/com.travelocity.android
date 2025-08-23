package com.expedia.analytics.platformentry.dagger;

import com.expedia.analytics.platformentry.PlatformEntryApi;
import com.expedia.analytics.platformentry.PlatformEntryGlobalValuesProvider;
import com.expedia.analytics.platformentry.PlatformEntryService;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class PlatformEntryModule_ProvidePlatformEntryServiceFactory implements InterfaceC86007c<PlatformEntryService> {
    private final InterfaceC83974a<SystemEventLogger> loggerProvider;
    private final PlatformEntryModule module;
    private final InterfaceC83974a<PlatformEntryApi> platformEntryApiProvider;
    private final InterfaceC83974a<PlatformEntryGlobalValuesProvider> platformEntryGlobalValuesProvider;

    public PlatformEntryModule_ProvidePlatformEntryServiceFactory(PlatformEntryModule platformEntryModule, InterfaceC83974a<PlatformEntryApi> interfaceC83974a, InterfaceC83974a<PlatformEntryGlobalValuesProvider> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3) {
        this.module = platformEntryModule;
        this.platformEntryApiProvider = interfaceC83974a;
        this.platformEntryGlobalValuesProvider = interfaceC83974a2;
        this.loggerProvider = interfaceC83974a3;
    }

    public static PlatformEntryModule_ProvidePlatformEntryServiceFactory create(PlatformEntryModule platformEntryModule, InterfaceC83974a<PlatformEntryApi> interfaceC83974a, InterfaceC83974a<PlatformEntryGlobalValuesProvider> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3) {
        return new PlatformEntryModule_ProvidePlatformEntryServiceFactory(platformEntryModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static PlatformEntryService providePlatformEntryService(PlatformEntryModule platformEntryModule, PlatformEntryApi platformEntryApi, PlatformEntryGlobalValuesProvider platformEntryGlobalValuesProvider, SystemEventLogger systemEventLogger) {
        return (PlatformEntryService) C86010f.m270122e(platformEntryModule.providePlatformEntryService(platformEntryApi, platformEntryGlobalValuesProvider, systemEventLogger));
    }

    @Override // xt3.InterfaceC83974a
    public PlatformEntryService get() {
        return providePlatformEntryService(this.module, this.platformEntryApiProvider.get(), this.platformEntryGlobalValuesProvider.get(), this.loggerProvider.get());
    }
}
