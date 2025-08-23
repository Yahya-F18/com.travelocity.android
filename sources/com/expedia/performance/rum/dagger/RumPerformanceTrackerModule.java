package com.expedia.performance.rum.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.BexSystemClock;
import com.expedia.bookings.androidcommon.connectivity.AndroidNetworkConnectivity;
import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.androidcommon.splashscreen.SplashScreenLaunchListenerImpl;
import com.expedia.bookings.androidcommon.startup.AppStartupTimeRecorder;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.telemetry.ExternalTelemetryService;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.performance.analytics.collector.p134v1.service.DataStreamCollectorService;
import com.expedia.performance.analytics.collector.p136v2.service.DataStreamCollectorServiceV2;
import com.expedia.performance.providers.RumInstanceIdProvider;
import com.expedia.performance.rum.RumPerformanceProvider;
import com.expedia.performance.rum.RumPerformanceTrackerProvider;
import com.expedia.performance.rum.exception.RumPerformanceTrackerProviderExceptionHandler;
import com.expedia.performance.rum.listener.AppStartupListener;
import com.expedia.performance.rum.listener.ComponentAvailabilityRumPerformanceEventListener;
import com.expedia.performance.rum.listener.ComponentTimingRumPerformanceEventListener;
import com.expedia.performance.rum.listener.DatadogPostRumPerformanceEventListener;
import com.expedia.performance.rum.listener.DatadogPreRumPerformanceEventListener;
import com.expedia.performance.rum.listener.NTTIRumPerformanceEventListener;
import com.expedia.performance.rum.listener.PUTRumPerformanceEventListener;
import com.expedia.performance.rum.listener.TTILRumPerformanceEventListener;
import com.expedia.performance.rum.providers.DatadogRumTraceProvider;
import com.expedia.performance.rum.providers.DefaultDatadogRumTraceProvider;
import com.expedia.performance.rum.reportable.DataStreamCollectorReporter;
import com.expedia.performance.rum.reportable.DataStreamCollectorReporterV2;
import com.expedia.performance.rum.reportable.DatadogRumPerformanceReporter;
import com.expedia.performance.rum.reportable.TelemetryReporter;
import com.expedia.performance.rum.traceable.DatadogPerformanceTracer;
import com.expedia.performance.rum.traceable.FirebasePerformanceTracer;
import com.expedia.performance.rum.utils.GeoLocator;
import com.expedia.performance.trace.BexTraceMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72636a0;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;

/* compiled from: RumPerformanceTrackerModule.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ¥\u0001\u0010+\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\r2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00102\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00102\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0007¢\u0006\u0004\b+\u0010,J=\u00103\u001a\u00020'2\u0006\u0010.\u001a\u00020-2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00102\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0007¢\u0006\u0004\b3\u00104¨\u00065"}, m122960d2 = {"Lcom/expedia/performance/rum/dagger/RumPerformanceTrackerModule;", "", "<init>", "()V", "Ltj0/c0;", "rumTrackable", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Ltj0/a0;", "providesRumPerformanceProvider", "(Ltj0/c0;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)Ltj0/a0;", "Lxv3/k0;", "coroutineDispatcher", "Lcom/expedia/performance/rum/providers/DatadogRumTraceProvider;", "providesDatadogRumTraceProvider", "(Lxv3/k0;)Lcom/expedia/performance/rum/providers/DatadogRumTraceProvider;", "Lmr3/a;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProviderInterface", "datadogRumTraceProvider", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lxt3/a;", "Lcom/expedia/bookings/services/telemetry/ExternalTelemetryService;", "telemetryService", "Lcom/expedia/bookings/androidcommon/BexSystemClock;", "clock", "Lcom/expedia/performance/trace/BexTraceMetadata;", "bexTraceMetadata", "Lcom/expedia/bookings/androidcommon/startup/AppStartupTimeRecorder;", "appStartupTimeRecorder", "Lcom/expedia/performance/analytics/collector/v1/service/DataStreamCollectorService;", "dataStreamCollectorService", "Lcom/expedia/performance/analytics/collector/v2/service/DataStreamCollectorServiceV2;", "dataStreamCollectorServiceV2", "Lcom/expedia/performance/providers/RumInstanceIdProvider;", "rumInstanceIdProvider", "Lcom/expedia/bookings/androidcommon/splashscreen/SplashScreenLaunchListenerImpl;", "splashScreenLaunchListener", "Lcom/expedia/performance/rum/utils/GeoLocator;", "geoLocator", "Lcom/expedia/bookings/androidcommon/connectivity/AndroidNetworkConnectivity;", "androidNetworkConnectivity", "providesRumPerformanceTrackerProvider", "(Lxv3/k0;Lmr3/a;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/performance/rum/providers/DatadogRumTraceProvider;Lmr3/a;Lxt3/a;Lcom/expedia/bookings/androidcommon/BexSystemClock;Lcom/expedia/performance/trace/BexTraceMetadata;Lcom/expedia/bookings/androidcommon/startup/AppStartupTimeRecorder;Lmr3/a;Lmr3/a;Lcom/expedia/performance/providers/RumInstanceIdProvider;Lcom/expedia/bookings/androidcommon/splashscreen/SplashScreenLaunchListenerImpl;Lcom/expedia/performance/rum/utils/GeoLocator;Lcom/expedia/bookings/androidcommon/connectivity/AndroidNetworkConnectivity;)Ltj0/c0;", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "locationProvider", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "permissionsCheckSource", "providesGeoLocator", "(Landroid/content/Context;Lxv3/k0;Lmr3/a;Lcom/expedia/bookings/androidcommon/location/LocationProvider;Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;)Lcom/expedia/performance/rum/utils/GeoLocator;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class RumPerformanceTrackerModule {

    @NotNull
    public static final RumPerformanceTrackerModule INSTANCE = new RumPerformanceTrackerModule();

    private RumPerformanceTrackerModule() {
    }

    @NotNull
    public final DatadogRumTraceProvider providesDatadogRumTraceProvider(@NotNull AbstractC84087k0 coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        return new DefaultDatadogRumTraceProvider(coroutineDispatcher);
    }

    @NotNull
    public final GeoLocator providesGeoLocator(@NotNull Context context, @NotNull AbstractC84087k0 coroutineDispatcher, @NotNull InterfaceC53109a<TnLEvaluator> tnLEvaluator, @NotNull LocationProvider locationProvider, @NotNull PermissionsCheckSource permissionsCheckSource) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(locationProvider, "locationProvider");
        Intrinsics.checkNotNullParameter(permissionsCheckSource, "permissionsCheckSource");
        return new GeoLocator(context, coroutineDispatcher, tnLEvaluator, locationProvider, permissionsCheckSource);
    }

    @NotNull
    public final InterfaceC72636a0 providesRumPerformanceProvider(@NotNull InterfaceC72640c0 rumTrackable, @NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(rumTrackable, "rumTrackable");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        return new RumPerformanceProvider((RumPerformanceTrackerProvider) rumTrackable, systemEventLogger);
    }

    @NotNull
    public final InterfaceC72640c0 providesRumPerformanceTrackerProvider(@NotNull AbstractC84087k0 coroutineDispatcher, @NotNull InterfaceC53109a<SystemEventLogger> systemEventLogger, @NotNull EndpointProviderInterface endpointProviderInterface, @NotNull DatadogRumTraceProvider datadogRumTraceProvider, @NotNull InterfaceC53109a<TnLEvaluator> tnLEvaluator, @NotNull InterfaceC83974a<ExternalTelemetryService> telemetryService, @NotNull BexSystemClock clock, @NotNull BexTraceMetadata bexTraceMetadata, @NotNull AppStartupTimeRecorder appStartupTimeRecorder, @NotNull InterfaceC53109a<DataStreamCollectorService> dataStreamCollectorService, @NotNull InterfaceC53109a<DataStreamCollectorServiceV2> dataStreamCollectorServiceV2, @NotNull RumInstanceIdProvider rumInstanceIdProvider, @NotNull SplashScreenLaunchListenerImpl splashScreenLaunchListener, @NotNull GeoLocator geoLocator, @NotNull AndroidNetworkConnectivity androidNetworkConnectivity) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "endpointProviderInterface");
        Intrinsics.checkNotNullParameter(datadogRumTraceProvider, "datadogRumTraceProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(telemetryService, "telemetryService");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(bexTraceMetadata, "bexTraceMetadata");
        Intrinsics.checkNotNullParameter(appStartupTimeRecorder, "appStartupTimeRecorder");
        Intrinsics.checkNotNullParameter(dataStreamCollectorService, "dataStreamCollectorService");
        Intrinsics.checkNotNullParameter(dataStreamCollectorServiceV2, "dataStreamCollectorServiceV2");
        Intrinsics.checkNotNullParameter(rumInstanceIdProvider, "rumInstanceIdProvider");
        Intrinsics.checkNotNullParameter(splashScreenLaunchListener, "splashScreenLaunchListener");
        Intrinsics.checkNotNullParameter(geoLocator, "geoLocator");
        Intrinsics.checkNotNullParameter(androidNetworkConnectivity, "androidNetworkConnectivity");
        List listM123527n = C41063f.m123527n();
        DatadogPerformanceTracer datadogPerformanceTracer = new DatadogPerformanceTracer(datadogRumTraceProvider, geoLocator, androidNetworkConnectivity);
        FirebasePerformanceTracer firebasePerformanceTracer = new FirebasePerformanceTracer(systemEventLogger, 0, 2, null);
        List listM123530q = C41063f.m123530q(firebasePerformanceTracer, datadogPerformanceTracer);
        return new RumPerformanceTrackerProvider(coroutineDispatcher, new RumPerformanceTrackerProviderExceptionHandler(systemEventLogger), C41063f.m123530q(new DatadogPreRumPerformanceEventListener(datadogRumTraceProvider, rumInstanceIdProvider), new ComponentAvailabilityRumPerformanceEventListener(), new ComponentTimingRumPerformanceEventListener(listM123527n, C41062e.m123518e(datadogPerformanceTracer)), new NTTIRumPerformanceEventListener(C41063f.m123530q(new DatadogRumPerformanceReporter(androidNetworkConnectivity), new DataStreamCollectorReporter(dataStreamCollectorService), new DataStreamCollectorReporterV2(dataStreamCollectorServiceV2)), listM123530q), new TTILRumPerformanceEventListener(listM123527n, listM123530q), new PUTRumPerformanceEventListener(listM123527n, C41062e.m123518e(firebasePerformanceTracer)), new AppStartupListener(C41062e.m123518e(new TelemetryReporter(telemetryService)), clock, bexTraceMetadata, appStartupTimeRecorder, splashScreenLaunchListener.getSplashScreenLaunched(), coroutineDispatcher), new DatadogPostRumPerformanceEventListener(datadogRumTraceProvider, listM123530q, systemEventLogger, tnLEvaluator)), systemEventLogger, endpointProviderInterface, 0, 0, datadogRumTraceProvider, 96, null);
    }
}
