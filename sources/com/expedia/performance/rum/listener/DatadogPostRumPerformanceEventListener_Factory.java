package com.expedia.performance.rum.listener;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.performance.rum.providers.DatadogRumTraceProvider;
import com.expedia.performance.rum.traceable.Traceable;
import java.util.List;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DatadogPostRumPerformanceEventListener_Factory implements InterfaceC86007c<DatadogPostRumPerformanceEventListener> {
    private final InterfaceC83974a<DatadogRumTraceProvider> datadogRumTraceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerLazyProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorLazyProvider;
    private final InterfaceC83974a<List<? extends Traceable>> tracersProvider;

    public DatadogPostRumPerformanceEventListener_Factory(InterfaceC83974a<DatadogRumTraceProvider> interfaceC83974a, InterfaceC83974a<List<? extends Traceable>> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        this.datadogRumTraceProvider = interfaceC83974a;
        this.tracersProvider = interfaceC83974a2;
        this.systemEventLoggerLazyProvider = interfaceC83974a3;
        this.tnLEvaluatorLazyProvider = interfaceC83974a4;
    }

    public static DatadogPostRumPerformanceEventListener_Factory create(InterfaceC83974a<DatadogRumTraceProvider> interfaceC83974a, InterfaceC83974a<List<? extends Traceable>> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        return new DatadogPostRumPerformanceEventListener_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static DatadogPostRumPerformanceEventListener newInstance(DatadogRumTraceProvider datadogRumTraceProvider, List<? extends Traceable> list, InterfaceC53109a<SystemEventLogger> interfaceC53109a, InterfaceC53109a<TnLEvaluator> interfaceC53109a2) {
        return new DatadogPostRumPerformanceEventListener(datadogRumTraceProvider, list, interfaceC53109a, interfaceC53109a2);
    }

    @Override // xt3.InterfaceC83974a
    public DatadogPostRumPerformanceEventListener get() {
        return newInstance(this.datadogRumTraceProvider.get(), this.tracersProvider.get(), C86006b.m270108a(this.systemEventLoggerLazyProvider), C86006b.m270108a(this.tnLEvaluatorLazyProvider));
    }
}
