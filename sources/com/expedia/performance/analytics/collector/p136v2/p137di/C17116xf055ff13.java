package com.expedia.performance.analytics.collector.p136v2.p137di;

import com.expedia.bookings.androidcommon.connectivity.AndroidNetworkConnectivity;
import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckProvider;
import com.expedia.bookings.androidcommon.startup.AppLaunchTypeEvaluator;
import com.expedia.bookings.androidcommon.startup.AppStartupStateTracker;
import com.expedia.bookings.androidcommon.startup.EntryPointTracker;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.performance.analytics.collector.p136v2.service.DataStreamCollectorServiceV2;
import com.expedia.performance.providers.RumInstanceIdProvider;
import com.expedia.performance.rum.utils.GeoLocator;
import mr3.InterfaceC53109a;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.performance.analytics.collector.v2.di.PerformanceAnalyticsServiceModuleV2_ProvideDataStreamCollectorServiceV2Factory */
/* loaded from: classes6.dex */
public final class C17116xf055ff13 implements InterfaceC86007c<DataStreamCollectorServiceV2> {
    private final InterfaceC83974a<AndroidNetworkConnectivity> androidNetworkConnectivityProvider;
    private final InterfaceC83974a<AppLaunchTypeEvaluator> appLaunchTypeEvaluatorProvider;
    private final InterfaceC83974a<AppStartupStateTracker> appStartupStateTrackerProvider;
    private final InterfaceC83974a<String> appVersionProvider;
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<EntryPointTracker> entryPointTrackerProvider;
    private final InterfaceC83974a<GeoLocator> geoLocatorProvider;
    private final InterfaceC83974a<LocationProvider> locationProvider;
    private final InterfaceC83974a<PermissionsCheckProvider> permissionsCheckProvider;
    private final InterfaceC83974a<RumInstanceIdProvider> rumInstanceIdProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public C17116xf055ff13(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<OkHttpClient> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4, InterfaceC83974a<AndroidNetworkConnectivity> interfaceC83974a5, InterfaceC83974a<RumInstanceIdProvider> interfaceC83974a6, InterfaceC83974a<TnLEvaluator> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8, InterfaceC83974a<GeoLocator> interfaceC83974a9, InterfaceC83974a<LocationProvider> interfaceC83974a10, InterfaceC83974a<PermissionsCheckProvider> interfaceC83974a11, InterfaceC83974a<AppLaunchTypeEvaluator> interfaceC83974a12, InterfaceC83974a<EntryPointTracker> interfaceC83974a13, InterfaceC83974a<AppStartupStateTracker> interfaceC83974a14) {
        this.endpointProvider = interfaceC83974a;
        this.appVersionProvider = interfaceC83974a2;
        this.clientProvider = interfaceC83974a3;
        this.deviceUserAgentIdProvider = interfaceC83974a4;
        this.androidNetworkConnectivityProvider = interfaceC83974a5;
        this.rumInstanceIdProvider = interfaceC83974a6;
        this.tnLEvaluatorProvider = interfaceC83974a7;
        this.systemEventLoggerProvider = interfaceC83974a8;
        this.geoLocatorProvider = interfaceC83974a9;
        this.locationProvider = interfaceC83974a10;
        this.permissionsCheckProvider = interfaceC83974a11;
        this.appLaunchTypeEvaluatorProvider = interfaceC83974a12;
        this.entryPointTrackerProvider = interfaceC83974a13;
        this.appStartupStateTrackerProvider = interfaceC83974a14;
    }

    public static C17116xf055ff13 create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<OkHttpClient> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4, InterfaceC83974a<AndroidNetworkConnectivity> interfaceC83974a5, InterfaceC83974a<RumInstanceIdProvider> interfaceC83974a6, InterfaceC83974a<TnLEvaluator> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8, InterfaceC83974a<GeoLocator> interfaceC83974a9, InterfaceC83974a<LocationProvider> interfaceC83974a10, InterfaceC83974a<PermissionsCheckProvider> interfaceC83974a11, InterfaceC83974a<AppLaunchTypeEvaluator> interfaceC83974a12, InterfaceC83974a<EntryPointTracker> interfaceC83974a13, InterfaceC83974a<AppStartupStateTracker> interfaceC83974a14) {
        return new C17116xf055ff13(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14);
    }

    public static DataStreamCollectorServiceV2 provideDataStreamCollectorServiceV2(EndpointProviderInterface endpointProviderInterface, String str, OkHttpClient okHttpClient, DeviceUserAgentIdProvider deviceUserAgentIdProvider, AndroidNetworkConnectivity androidNetworkConnectivity, RumInstanceIdProvider rumInstanceIdProvider, InterfaceC53109a<TnLEvaluator> interfaceC53109a, InterfaceC53109a<SystemEventLogger> interfaceC53109a2, GeoLocator geoLocator, LocationProvider locationProvider, PermissionsCheckProvider permissionsCheckProvider, AppLaunchTypeEvaluator appLaunchTypeEvaluator, EntryPointTracker entryPointTracker, AppStartupStateTracker appStartupStateTracker) {
        return (DataStreamCollectorServiceV2) C86010f.m270122e(PerformanceAnalyticsServiceModuleV2.INSTANCE.provideDataStreamCollectorServiceV2(endpointProviderInterface, str, okHttpClient, deviceUserAgentIdProvider, androidNetworkConnectivity, rumInstanceIdProvider, interfaceC53109a, interfaceC53109a2, geoLocator, locationProvider, permissionsCheckProvider, appLaunchTypeEvaluator, entryPointTracker, appStartupStateTracker));
    }

    @Override // xt3.InterfaceC83974a
    public DataStreamCollectorServiceV2 get() {
        return provideDataStreamCollectorServiceV2(this.endpointProvider.get(), this.appVersionProvider.get(), this.clientProvider.get(), this.deviceUserAgentIdProvider.get(), this.androidNetworkConnectivityProvider.get(), this.rumInstanceIdProvider.get(), C86006b.m270108a(this.tnLEvaluatorProvider), C86006b.m270108a(this.systemEventLoggerProvider), this.geoLocatorProvider.get(), this.locationProvider.get(), this.permissionsCheckProvider.get(), this.appLaunchTypeEvaluatorProvider.get(), this.entryPointTrackerProvider.get(), this.appStartupStateTrackerProvider.get());
    }
}
