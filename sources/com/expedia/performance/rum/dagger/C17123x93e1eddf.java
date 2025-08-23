package com.expedia.performance.rum.dagger;

import com.expedia.performance.rum.providers.DatadogRumTraceProvider;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.performance.rum.dagger.RumPerformanceTrackerModule_ProvidesDatadogRumTraceProviderFactory */
/* loaded from: classes6.dex */
public final class C17123x93e1eddf implements InterfaceC86007c<DatadogRumTraceProvider> {
    private final InterfaceC83974a<AbstractC84087k0> coroutineDispatcherProvider;

    public C17123x93e1eddf(InterfaceC83974a<AbstractC84087k0> interfaceC83974a) {
        this.coroutineDispatcherProvider = interfaceC83974a;
    }

    public static C17123x93e1eddf create(InterfaceC83974a<AbstractC84087k0> interfaceC83974a) {
        return new C17123x93e1eddf(interfaceC83974a);
    }

    public static DatadogRumTraceProvider providesDatadogRumTraceProvider(AbstractC84087k0 abstractC84087k0) {
        return (DatadogRumTraceProvider) C86010f.m270122e(RumPerformanceTrackerModule.INSTANCE.providesDatadogRumTraceProvider(abstractC84087k0));
    }

    @Override // xt3.InterfaceC83974a
    public DatadogRumTraceProvider get() {
        return providesDatadogRumTraceProvider(this.coroutineDispatcherProvider.get());
    }
}
