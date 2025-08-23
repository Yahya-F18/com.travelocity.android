package com.expedia.performance.rum.listener;

import com.expedia.performance.providers.RumInstanceIdProvider;
import com.expedia.performance.rum.providers.DatadogRumTraceProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DatadogPreRumPerformanceEventListener_Factory implements InterfaceC86007c<DatadogPreRumPerformanceEventListener> {
    private final InterfaceC83974a<DatadogRumTraceProvider> datadogRumTraceProvider;
    private final InterfaceC83974a<RumInstanceIdProvider> rumInstanceIdProvider;

    public DatadogPreRumPerformanceEventListener_Factory(InterfaceC83974a<DatadogRumTraceProvider> interfaceC83974a, InterfaceC83974a<RumInstanceIdProvider> interfaceC83974a2) {
        this.datadogRumTraceProvider = interfaceC83974a;
        this.rumInstanceIdProvider = interfaceC83974a2;
    }

    public static DatadogPreRumPerformanceEventListener_Factory create(InterfaceC83974a<DatadogRumTraceProvider> interfaceC83974a, InterfaceC83974a<RumInstanceIdProvider> interfaceC83974a2) {
        return new DatadogPreRumPerformanceEventListener_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static DatadogPreRumPerformanceEventListener newInstance(DatadogRumTraceProvider datadogRumTraceProvider, RumInstanceIdProvider rumInstanceIdProvider) {
        return new DatadogPreRumPerformanceEventListener(datadogRumTraceProvider, rumInstanceIdProvider);
    }

    @Override // xt3.InterfaceC83974a
    public DatadogPreRumPerformanceEventListener get() {
        return newInstance(this.datadogRumTraceProvider.get(), this.rumInstanceIdProvider.get());
    }
}
