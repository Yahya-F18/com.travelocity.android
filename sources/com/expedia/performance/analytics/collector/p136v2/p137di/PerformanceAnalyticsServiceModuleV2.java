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
import com.expedia.bookings.utils.Constants;
import com.expedia.performance.analytics.collector.p136v2.service.DataStreamCollectorServiceV2;
import com.expedia.performance.providers.RumInstanceIdProvider;
import com.expedia.performance.rum.utils.GeoLocator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mr3.InterfaceC53109a;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: PerformanceAnalyticsServiceModuleV2.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u008d\u0001\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lcom/expedia/performance/analytics/collector/v2/di/PerformanceAnalyticsServiceModuleV2;", "", "<init>", "()V", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "", Constants.APP_VERSION_COOKIE, "Lokhttp3/OkHttpClient;", "client", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "deviceUserAgentIdProvider", "Lcom/expedia/bookings/androidcommon/connectivity/AndroidNetworkConnectivity;", "androidNetworkConnectivity", "Lcom/expedia/performance/providers/RumInstanceIdProvider;", "rumInstanceIdProvider", "Lmr3/a;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/performance/rum/utils/GeoLocator;", "geoLocator", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "locationProvider", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckProvider;", "permissionsCheckProvider", "Lcom/expedia/bookings/androidcommon/startup/AppLaunchTypeEvaluator;", "appLaunchTypeEvaluator", "Lcom/expedia/bookings/androidcommon/startup/EntryPointTracker;", "entryPointTracker", "Lcom/expedia/bookings/androidcommon/startup/AppStartupStateTracker;", "appStartupStateTracker", "Lcom/expedia/performance/analytics/collector/v2/service/DataStreamCollectorServiceV2;", "provideDataStreamCollectorServiceV2", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Ljava/lang/String;Lokhttp3/OkHttpClient;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/androidcommon/connectivity/AndroidNetworkConnectivity;Lcom/expedia/performance/providers/RumInstanceIdProvider;Lmr3/a;Lmr3/a;Lcom/expedia/performance/rum/utils/GeoLocator;Lcom/expedia/bookings/androidcommon/location/LocationProvider;Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckProvider;Lcom/expedia/bookings/androidcommon/startup/AppLaunchTypeEvaluator;Lcom/expedia/bookings/androidcommon/startup/EntryPointTracker;Lcom/expedia/bookings/androidcommon/startup/AppStartupStateTracker;)Lcom/expedia/performance/analytics/collector/v2/service/DataStreamCollectorServiceV2;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PerformanceAnalyticsServiceModuleV2 {

    @NotNull
    public static final PerformanceAnalyticsServiceModuleV2 INSTANCE = new PerformanceAnalyticsServiceModuleV2();

    private PerformanceAnalyticsServiceModuleV2() {
    }

    @NotNull
    public final DataStreamCollectorServiceV2 provideDataStreamCollectorServiceV2(@NotNull EndpointProviderInterface endpointProvider, @NotNull String appVersion, @NotNull OkHttpClient client, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull AndroidNetworkConnectivity androidNetworkConnectivity, @NotNull RumInstanceIdProvider rumInstanceIdProvider, @NotNull InterfaceC53109a<TnLEvaluator> tnLEvaluator, @NotNull InterfaceC53109a<SystemEventLogger> systemEventLogger, @NotNull GeoLocator geoLocator, @NotNull LocationProvider locationProvider, @NotNull PermissionsCheckProvider permissionsCheckProvider, @NotNull AppLaunchTypeEvaluator appLaunchTypeEvaluator, @NotNull EntryPointTracker entryPointTracker, @NotNull AppStartupStateTracker appStartupStateTracker) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(androidNetworkConnectivity, "androidNetworkConnectivity");
        Intrinsics.checkNotNullParameter(rumInstanceIdProvider, "rumInstanceIdProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(geoLocator, "geoLocator");
        Intrinsics.checkNotNullParameter(locationProvider, "locationProvider");
        Intrinsics.checkNotNullParameter(permissionsCheckProvider, "permissionsCheckProvider");
        Intrinsics.checkNotNullParameter(appLaunchTypeEvaluator, "appLaunchTypeEvaluator");
        Intrinsics.checkNotNullParameter(entryPointTracker, "entryPointTracker");
        Intrinsics.checkNotNullParameter(appStartupStateTracker, "appStartupStateTracker");
        return new DataStreamCollectorServiceV2(endpointProvider.getE3EndpointUrl(), appVersion, client, deviceUserAgentIdProvider, androidNetworkConnectivity, rumInstanceIdProvider, tnLEvaluator, systemEventLogger, geoLocator, locationProvider, permissionsCheckProvider, appLaunchTypeEvaluator, entryPointTracker, appStartupStateTracker);
    }
}
