package com.expedia.performance.rum.traceable;

import com.expedia.bookings.androidcommon.connectivity.AndroidNetworkConnectivity;
import com.expedia.performance.rum.providers.DatadogRumTraceProvider;
import com.expedia.performance.rum.utils.GeoLocator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DatadogPerformanceTracer_Factory implements InterfaceC86007c<DatadogPerformanceTracer> {
    private final InterfaceC83974a<AndroidNetworkConnectivity> androidNetworkConnectivityProvider;
    private final InterfaceC83974a<DatadogRumTraceProvider> datadogRumTraceProvider;
    private final InterfaceC83974a<GeoLocator> geoLocatorProvider;

    public DatadogPerformanceTracer_Factory(InterfaceC83974a<DatadogRumTraceProvider> interfaceC83974a, InterfaceC83974a<GeoLocator> interfaceC83974a2, InterfaceC83974a<AndroidNetworkConnectivity> interfaceC83974a3) {
        this.datadogRumTraceProvider = interfaceC83974a;
        this.geoLocatorProvider = interfaceC83974a2;
        this.androidNetworkConnectivityProvider = interfaceC83974a3;
    }

    public static DatadogPerformanceTracer_Factory create(InterfaceC83974a<DatadogRumTraceProvider> interfaceC83974a, InterfaceC83974a<GeoLocator> interfaceC83974a2, InterfaceC83974a<AndroidNetworkConnectivity> interfaceC83974a3) {
        return new DatadogPerformanceTracer_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static DatadogPerformanceTracer newInstance(DatadogRumTraceProvider datadogRumTraceProvider, GeoLocator geoLocator, AndroidNetworkConnectivity androidNetworkConnectivity) {
        return new DatadogPerformanceTracer(datadogRumTraceProvider, geoLocator, androidNetworkConnectivity);
    }

    @Override // xt3.InterfaceC83974a
    public DatadogPerformanceTracer get() {
        return newInstance(this.datadogRumTraceProvider.get(), this.geoLocatorProvider.get(), this.androidNetworkConnectivityProvider.get());
    }
}
