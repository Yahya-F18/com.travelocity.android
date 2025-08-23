package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import mr3.InterfaceC53109a;
import v03.InterfaceC77012r;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.UniversalLoginModule_ProvideUniversalLoginTelemetryProviderFactory */
/* loaded from: classes4.dex */
public final class C11051xfdb0254a implements InterfaceC86007c<InterfaceC77012r> {
    private final InterfaceC83974a<SystemEventLogger> eventLoggerProvider;
    private final UniversalLoginModule module;

    public C11051xfdb0254a(UniversalLoginModule universalLoginModule, InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        this.module = universalLoginModule;
        this.eventLoggerProvider = interfaceC83974a;
    }

    public static C11051xfdb0254a create(UniversalLoginModule universalLoginModule, InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        return new C11051xfdb0254a(universalLoginModule, interfaceC83974a);
    }

    public static InterfaceC77012r provideUniversalLoginTelemetryProvider(UniversalLoginModule universalLoginModule, InterfaceC53109a<SystemEventLogger> interfaceC53109a) {
        return (InterfaceC77012r) C86010f.m270122e(universalLoginModule.provideUniversalLoginTelemetryProvider(interfaceC53109a));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC77012r get() {
        return provideUniversalLoginTelemetryProvider(this.module, C86006b.m270108a(this.eventLoggerProvider));
    }
}
