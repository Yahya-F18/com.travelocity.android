package com.expedia.performance.rum.dagger;

import com.expedia.bookings.androidcommon.BexSystemClock;
import com.expedia.bookings.androidcommon.connectivity.AndroidNetworkConnectivity;
import com.expedia.bookings.androidcommon.splashscreen.SplashScreenLaunchListenerImpl;
import com.expedia.bookings.androidcommon.startup.AppStartupTimeRecorder;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.telemetry.ExternalTelemetryService;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.performance.analytics.collector.p134v1.service.DataStreamCollectorService;
import com.expedia.performance.analytics.collector.p136v2.service.DataStreamCollectorServiceV2;
import com.expedia.performance.providers.RumInstanceIdProvider;
import com.expedia.performance.rum.providers.DatadogRumTraceProvider;
import com.expedia.performance.rum.utils.GeoLocator;
import com.expedia.performance.trace.BexTraceMetadata;
import mr3.InterfaceC53109a;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.C86006b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.performance.rum.dagger.RumPerformanceTrackerModule_ProvidesRumPerformanceTrackerProviderFactory */
/* loaded from: classes6.dex */
public final class C17125x90fcdc3a implements InterfaceC86007c<InterfaceC72640c0> {
    private final InterfaceC83974a<AndroidNetworkConnectivity> androidNetworkConnectivityProvider;
    private final InterfaceC83974a<AppStartupTimeRecorder> appStartupTimeRecorderProvider;
    private final InterfaceC83974a<BexTraceMetadata> bexTraceMetadataProvider;
    private final InterfaceC83974a<BexSystemClock> clockProvider;
    private final InterfaceC83974a<AbstractC84087k0> coroutineDispatcherProvider;
    private final InterfaceC83974a<DataStreamCollectorService> dataStreamCollectorServiceProvider;
    private final InterfaceC83974a<DataStreamCollectorServiceV2> dataStreamCollectorServiceV2Provider;
    private final InterfaceC83974a<DatadogRumTraceProvider> datadogRumTraceProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProviderInterfaceProvider;
    private final InterfaceC83974a<GeoLocator> geoLocatorProvider;
    private final InterfaceC83974a<RumInstanceIdProvider> rumInstanceIdProvider;
    private final InterfaceC83974a<SplashScreenLaunchListenerImpl> splashScreenLaunchListenerProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<ExternalTelemetryService> telemetryServiceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public C17125x90fcdc3a(InterfaceC83974a<AbstractC84087k0> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3, InterfaceC83974a<DatadogRumTraceProvider> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<ExternalTelemetryService> interfaceC83974a6, InterfaceC83974a<BexSystemClock> interfaceC83974a7, InterfaceC83974a<BexTraceMetadata> interfaceC83974a8, InterfaceC83974a<AppStartupTimeRecorder> interfaceC83974a9, InterfaceC83974a<DataStreamCollectorService> interfaceC83974a10, InterfaceC83974a<DataStreamCollectorServiceV2> interfaceC83974a11, InterfaceC83974a<RumInstanceIdProvider> interfaceC83974a12, InterfaceC83974a<SplashScreenLaunchListenerImpl> interfaceC83974a13, InterfaceC83974a<GeoLocator> interfaceC83974a14, InterfaceC83974a<AndroidNetworkConnectivity> interfaceC83974a15) {
        this.coroutineDispatcherProvider = interfaceC83974a;
        this.systemEventLoggerProvider = interfaceC83974a2;
        this.endpointProviderInterfaceProvider = interfaceC83974a3;
        this.datadogRumTraceProvider = interfaceC83974a4;
        this.tnLEvaluatorProvider = interfaceC83974a5;
        this.telemetryServiceProvider = interfaceC83974a6;
        this.clockProvider = interfaceC83974a7;
        this.bexTraceMetadataProvider = interfaceC83974a8;
        this.appStartupTimeRecorderProvider = interfaceC83974a9;
        this.dataStreamCollectorServiceProvider = interfaceC83974a10;
        this.dataStreamCollectorServiceV2Provider = interfaceC83974a11;
        this.rumInstanceIdProvider = interfaceC83974a12;
        this.splashScreenLaunchListenerProvider = interfaceC83974a13;
        this.geoLocatorProvider = interfaceC83974a14;
        this.androidNetworkConnectivityProvider = interfaceC83974a15;
    }

    public static C17125x90fcdc3a create(InterfaceC83974a<AbstractC84087k0> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3, InterfaceC83974a<DatadogRumTraceProvider> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<ExternalTelemetryService> interfaceC83974a6, InterfaceC83974a<BexSystemClock> interfaceC83974a7, InterfaceC83974a<BexTraceMetadata> interfaceC83974a8, InterfaceC83974a<AppStartupTimeRecorder> interfaceC83974a9, InterfaceC83974a<DataStreamCollectorService> interfaceC83974a10, InterfaceC83974a<DataStreamCollectorServiceV2> interfaceC83974a11, InterfaceC83974a<RumInstanceIdProvider> interfaceC83974a12, InterfaceC83974a<SplashScreenLaunchListenerImpl> interfaceC83974a13, InterfaceC83974a<GeoLocator> interfaceC83974a14, InterfaceC83974a<AndroidNetworkConnectivity> interfaceC83974a15) {
        return new C17125x90fcdc3a(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15);
    }

    public static InterfaceC72640c0 providesRumPerformanceTrackerProvider(AbstractC84087k0 abstractC84087k0, InterfaceC53109a<SystemEventLogger> interfaceC53109a, EndpointProviderInterface endpointProviderInterface, DatadogRumTraceProvider datadogRumTraceProvider, InterfaceC53109a<TnLEvaluator> interfaceC53109a2, InterfaceC83974a<ExternalTelemetryService> interfaceC83974a, BexSystemClock bexSystemClock, BexTraceMetadata bexTraceMetadata, AppStartupTimeRecorder appStartupTimeRecorder, InterfaceC53109a<DataStreamCollectorService> interfaceC53109a3, InterfaceC53109a<DataStreamCollectorServiceV2> interfaceC53109a4, RumInstanceIdProvider rumInstanceIdProvider, SplashScreenLaunchListenerImpl splashScreenLaunchListenerImpl, GeoLocator geoLocator, AndroidNetworkConnectivity androidNetworkConnectivity) {
        return (InterfaceC72640c0) C86010f.m270122e(RumPerformanceTrackerModule.INSTANCE.providesRumPerformanceTrackerProvider(abstractC84087k0, interfaceC53109a, endpointProviderInterface, datadogRumTraceProvider, interfaceC53109a2, interfaceC83974a, bexSystemClock, bexTraceMetadata, appStartupTimeRecorder, interfaceC53109a3, interfaceC53109a4, rumInstanceIdProvider, splashScreenLaunchListenerImpl, geoLocator, androidNetworkConnectivity));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC72640c0 get() {
        return providesRumPerformanceTrackerProvider(this.coroutineDispatcherProvider.get(), C86006b.m270108a(this.systemEventLoggerProvider), this.endpointProviderInterfaceProvider.get(), this.datadogRumTraceProvider.get(), C86006b.m270108a(this.tnLEvaluatorProvider), this.telemetryServiceProvider, this.clockProvider.get(), this.bexTraceMetadataProvider.get(), this.appStartupTimeRecorderProvider.get(), C86006b.m270108a(this.dataStreamCollectorServiceProvider), C86006b.m270108a(this.dataStreamCollectorServiceV2Provider), this.rumInstanceIdProvider.get(), this.splashScreenLaunchListenerProvider.get(), this.geoLocatorProvider.get(), this.androidNetworkConnectivityProvider.get());
    }
}
