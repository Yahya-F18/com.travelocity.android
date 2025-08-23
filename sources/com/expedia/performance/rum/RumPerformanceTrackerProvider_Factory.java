package com.expedia.performance.rum;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.performance.rum.listener.RumPerformanceEventListener;
import com.expedia.performance.rum.providers.DatadogRumTraceProvider;
import java.util.List;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import xv3.InterfaceC84091l0;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RumPerformanceTrackerProvider_Factory implements InterfaceC86007c<RumPerformanceTrackerProvider> {
    private final InterfaceC83974a<AbstractC84087k0> coroutineDispatcherProvider;
    private final InterfaceC83974a<InterfaceC84091l0> coroutineExceptionHandlerProvider;
    private final InterfaceC83974a<DatadogRumTraceProvider> datadogRumTraceProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProviderInterfaceProvider;
    private final InterfaceC83974a<Integer> eventsBufferSizeProvider;
    private final InterfaceC83974a<List<? extends RumPerformanceEventListener>> listenersProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerLazyProvider;
    private final InterfaceC83974a<Integer> timelinesCacheSizeProvider;

    public RumPerformanceTrackerProvider_Factory(InterfaceC83974a<AbstractC84087k0> interfaceC83974a, InterfaceC83974a<InterfaceC84091l0> interfaceC83974a2, InterfaceC83974a<List<? extends RumPerformanceEventListener>> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a5, InterfaceC83974a<Integer> interfaceC83974a6, InterfaceC83974a<Integer> interfaceC83974a7, InterfaceC83974a<DatadogRumTraceProvider> interfaceC83974a8) {
        this.coroutineDispatcherProvider = interfaceC83974a;
        this.coroutineExceptionHandlerProvider = interfaceC83974a2;
        this.listenersProvider = interfaceC83974a3;
        this.systemEventLoggerLazyProvider = interfaceC83974a4;
        this.endpointProviderInterfaceProvider = interfaceC83974a5;
        this.timelinesCacheSizeProvider = interfaceC83974a6;
        this.eventsBufferSizeProvider = interfaceC83974a7;
        this.datadogRumTraceProvider = interfaceC83974a8;
    }

    public static RumPerformanceTrackerProvider_Factory create(InterfaceC83974a<AbstractC84087k0> interfaceC83974a, InterfaceC83974a<InterfaceC84091l0> interfaceC83974a2, InterfaceC83974a<List<? extends RumPerformanceEventListener>> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a5, InterfaceC83974a<Integer> interfaceC83974a6, InterfaceC83974a<Integer> interfaceC83974a7, InterfaceC83974a<DatadogRumTraceProvider> interfaceC83974a8) {
        return new RumPerformanceTrackerProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static RumPerformanceTrackerProvider newInstance(AbstractC84087k0 abstractC84087k0, InterfaceC84091l0 interfaceC84091l0, List<? extends RumPerformanceEventListener> list, InterfaceC53109a<SystemEventLogger> interfaceC53109a, EndpointProviderInterface endpointProviderInterface, int i14, int i15, DatadogRumTraceProvider datadogRumTraceProvider) {
        return new RumPerformanceTrackerProvider(abstractC84087k0, interfaceC84091l0, list, interfaceC53109a, endpointProviderInterface, i14, i15, datadogRumTraceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public RumPerformanceTrackerProvider get() {
        return newInstance(this.coroutineDispatcherProvider.get(), this.coroutineExceptionHandlerProvider.get(), this.listenersProvider.get(), C86006b.m270108a(this.systemEventLoggerLazyProvider), this.endpointProviderInterfaceProvider.get(), this.timelinesCacheSizeProvider.get().intValue(), this.eventsBufferSizeProvider.get().intValue(), this.datadogRumTraceProvider.get());
    }
}
