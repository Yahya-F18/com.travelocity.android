package com.expedia.performance.analytics.collector.p136v2.service;

import android.annotation.SuppressLint;
import android.location.Location;
import android.os.Build;
import com.expedia.bookings.androidcommon.connectivity.AndroidNetworkConnectivity;
import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.androidcommon.startup.AppLaunchType;
import com.expedia.bookings.androidcommon.startup.AppLaunchTypeEvaluator;
import com.expedia.bookings.androidcommon.startup.AppStartupStateTracker;
import com.expedia.bookings.androidcommon.startup.EntryPointTracker;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.EmptyObserverKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.StringExtKt;
import com.expedia.p125lx.common.MapConstants;
import com.expedia.performance.analytics.collector.p136v2.api.DataStreamCollectorApiV2;
import com.expedia.performance.analytics.collector.p136v2.model.DataStreamCollectorContextV2;
import com.expedia.performance.analytics.collector.p136v2.model.DataStreamCollectorDeviceInformationV2;
import com.expedia.performance.analytics.collector.p136v2.model.DataStreamCollectorPerformanceMetricsGeolocationV2;
import com.expedia.performance.analytics.collector.p136v2.model.DataStreamCollectorPerformanceMetricsV2;
import com.expedia.performance.analytics.collector.p136v2.model.DataStreamCollectorRequestV2;
import com.expedia.performance.analytics.collector.p136v2.service.DataStreamCollectorServiceV2;
import com.expedia.performance.providers.RumInstanceIdProvider;
import com.expedia.performance.rum.utils.GeoLocationResult;
import com.expedia.performance.rum.utils.GeoLocator;
import com.expedia.performance.rum.utils.RumPerformanceTrackerConstants;
import com.expedia.performance.rum.utils.RumPerformanceTrackerInfoLoggerEvent;
import com.salesforce.marketingcloud.config.C20116a;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import mr3.InterfaceC53109a;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* compiled from: DataStreamCollectorServiceV2.kt */
@Metadata(m122959d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0002H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0003¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u00100\u001a\u00020/2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b0\u00101J'\u00104\u001a\u00020/2\u0006\u0010 \u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010\u00022\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00106R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00106R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00107R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00108R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00109R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010:R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010;R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010;R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010<R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010=R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010>R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010?R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010@R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010AR\u001b\u0010G\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006H"}, m122960d2 = {"Lcom/expedia/performance/analytics/collector/v2/service/DataStreamCollectorServiceV2;", "", "", C20116a.f68531i, Constants.APP_VERSION_COOKIE, "Lokhttp3/OkHttpClient;", "okHttpClient", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "deviceUserAgentIdProvider", "Lcom/expedia/bookings/androidcommon/connectivity/AndroidNetworkConnectivity;", "androidNetworkConnectivity", "Lcom/expedia/performance/providers/RumInstanceIdProvider;", "rumInstanceIdProvider", "Lmr3/a;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/performance/rum/utils/GeoLocator;", "geoLocator", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "locationProvider", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "permissionsCheckSource", "Lcom/expedia/bookings/androidcommon/startup/AppLaunchTypeEvaluator;", "appLaunchTypeEvaluator", "Lcom/expedia/bookings/androidcommon/startup/EntryPointTracker;", "entryPointTracker", "Lcom/expedia/bookings/androidcommon/startup/AppStartupStateTracker;", "appStartupStateTracker", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokhttp3/OkHttpClient;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/androidcommon/connectivity/AndroidNetworkConnectivity;Lcom/expedia/performance/providers/RumInstanceIdProvider;Lmr3/a;Lmr3/a;Lcom/expedia/performance/rum/utils/GeoLocator;Lcom/expedia/bookings/androidcommon/location/LocationProvider;Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;Lcom/expedia/bookings/androidcommon/startup/AppLaunchTypeEvaluator;Lcom/expedia/bookings/androidcommon/startup/EntryPointTracker;Lcom/expedia/bookings/androidcommon/startup/AppStartupStateTracker;)V", "viewId", "viewName", "Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorContextV2;", "getContext", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorContextV2;", "getFormattedLaunchScenario", "()Ljava/lang/String;", "Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorDeviceInformationV2;", "getDeviceInformation", "()Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorDeviceInformationV2;", "Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorPerformanceMetricsGeolocationV2;", "getGeolocation", "()Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorPerformanceMetricsGeolocationV2;", "Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorRequestV2;", "dataStreamCollectorRequestV2", "", "logRequestIfEnabled", "(Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorRequestV2;)V", "Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorPerformanceMetricsV2;", "dataStreamCollectorPerformanceMetrics", "collectNativePerformanceMetrics", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorPerformanceMetricsV2;)V", "Ljava/lang/String;", "Lokhttp3/OkHttpClient;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Lcom/expedia/bookings/androidcommon/connectivity/AndroidNetworkConnectivity;", "Lcom/expedia/performance/providers/RumInstanceIdProvider;", "Lmr3/a;", "Lcom/expedia/performance/rum/utils/GeoLocator;", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "Lcom/expedia/bookings/androidcommon/startup/AppLaunchTypeEvaluator;", "Lcom/expedia/bookings/androidcommon/startup/EntryPointTracker;", "Lcom/expedia/bookings/androidcommon/startup/AppStartupStateTracker;", "Lcom/expedia/performance/analytics/collector/v2/api/DataStreamCollectorApiV2;", "dataStreamCollectorApi$delegate", "Lkotlin/Lazy;", "getDataStreamCollectorApi", "()Lcom/expedia/performance/analytics/collector/v2/api/DataStreamCollectorApiV2;", "dataStreamCollectorApi", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class DataStreamCollectorServiceV2 {

    @NotNull
    private final AndroidNetworkConnectivity androidNetworkConnectivity;

    @NotNull
    private final AppLaunchTypeEvaluator appLaunchTypeEvaluator;

    @NotNull
    private final AppStartupStateTracker appStartupStateTracker;

    @NotNull
    private final String appVersion;

    /* renamed from: dataStreamCollectorApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dataStreamCollectorApi;

    @NotNull
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    @NotNull
    private final String endpoint;

    @NotNull
    private final EntryPointTracker entryPointTracker;

    @NotNull
    private final GeoLocator geoLocator;

    @NotNull
    private final LocationProvider locationProvider;

    @NotNull
    private final OkHttpClient okHttpClient;

    @NotNull
    private final PermissionsCheckSource permissionsCheckSource;

    @NotNull
    private final RumInstanceIdProvider rumInstanceIdProvider;

    @NotNull
    private final InterfaceC53109a<SystemEventLogger> systemEventLogger;

    @NotNull
    private final InterfaceC53109a<TnLEvaluator> tnLEvaluator;

    /* compiled from: DataStreamCollectorServiceV2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppLaunchType.values().length];
            try {
                iArr[AppLaunchType.FIRST_LAUNCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppLaunchType.VERSION_UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AppLaunchType.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DataStreamCollectorServiceV2(@NotNull String endpoint, @NotNull String appVersion, @NotNull OkHttpClient okHttpClient, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull AndroidNetworkConnectivity androidNetworkConnectivity, @NotNull RumInstanceIdProvider rumInstanceIdProvider, @NotNull InterfaceC53109a<TnLEvaluator> tnLEvaluator, @NotNull InterfaceC53109a<SystemEventLogger> systemEventLogger, @NotNull GeoLocator geoLocator, @NotNull LocationProvider locationProvider, @NotNull PermissionsCheckSource permissionsCheckSource, @NotNull AppLaunchTypeEvaluator appLaunchTypeEvaluator, @NotNull EntryPointTracker entryPointTracker, @NotNull AppStartupStateTracker appStartupStateTracker) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(androidNetworkConnectivity, "androidNetworkConnectivity");
        Intrinsics.checkNotNullParameter(rumInstanceIdProvider, "rumInstanceIdProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(geoLocator, "geoLocator");
        Intrinsics.checkNotNullParameter(locationProvider, "locationProvider");
        Intrinsics.checkNotNullParameter(permissionsCheckSource, "permissionsCheckSource");
        Intrinsics.checkNotNullParameter(appLaunchTypeEvaluator, "appLaunchTypeEvaluator");
        Intrinsics.checkNotNullParameter(entryPointTracker, "entryPointTracker");
        Intrinsics.checkNotNullParameter(appStartupStateTracker, "appStartupStateTracker");
        this.endpoint = endpoint;
        this.appVersion = appVersion;
        this.okHttpClient = okHttpClient;
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
        this.androidNetworkConnectivity = androidNetworkConnectivity;
        this.rumInstanceIdProvider = rumInstanceIdProvider;
        this.tnLEvaluator = tnLEvaluator;
        this.systemEventLogger = systemEventLogger;
        this.geoLocator = geoLocator;
        this.locationProvider = locationProvider;
        this.permissionsCheckSource = permissionsCheckSource;
        this.appLaunchTypeEvaluator = appLaunchTypeEvaluator;
        this.entryPointTracker = entryPointTracker;
        this.appStartupStateTracker = appStartupStateTracker;
        this.dataStreamCollectorApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: s83.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DataStreamCollectorServiceV2.dataStreamCollectorApi_delegate$lambda$0(this.f272315d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DataStreamCollectorApiV2 dataStreamCollectorApi_delegate$lambda$0(DataStreamCollectorServiceV2 dataStreamCollectorServiceV2) {
        return (DataStreamCollectorApiV2) new Retrofit.Builder().baseUrl(dataStreamCollectorServiceV2.endpoint).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(dataStreamCollectorServiceV2.okHttpClient).build().create(DataStreamCollectorApiV2.class);
    }

    private final DataStreamCollectorContextV2 getContext(String viewId, String viewName) {
        String duaid = this.deviceUserAgentIdProvider.getDuaid();
        String str = StringExtKt.isUUID$default(viewId, false, 1, null) ? viewId : null;
        if (viewName == null) {
            viewName = "unknown";
        }
        String str2 = viewName;
        String str3 = this.appVersion;
        String rumInstanceId = this.rumInstanceIdProvider.getRumInstanceId(viewId);
        String formattedLaunchScenario = getFormattedLaunchScenario();
        String strName = this.entryPointTracker.getLaunchMethod().getMethod().name();
        Locale locale = Locale.ROOT;
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String lowerCase2 = this.appStartupStateTracker.getAppStartupState().name().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return new DataStreamCollectorContextV2(duaid, str, str2, str3, rumInstanceId, formattedLaunchScenario, lowerCase, lowerCase2);
    }

    private final DataStreamCollectorApiV2 getDataStreamCollectorApi() {
        Object value = this.dataStreamCollectorApi.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DataStreamCollectorApiV2) value;
    }

    @SuppressLint({"MissingPermission"})
    private final DataStreamCollectorDeviceInformationV2 getDeviceInformation() {
        try {
            String str = Build.MODEL;
            String strName = "unknown";
            if (str == null) {
                str = "unknown";
            }
            String str2 = Build.MANUFACTURER;
            if (str2 == null) {
                str2 = "unknown";
            }
            String str3 = Build.VERSION.RELEASE;
            if (str3 == null) {
                str3 = "unknown";
            }
            String string = Locale.getDefault().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strValueOf = String.valueOf(Duration.m130480x(DurationKt.m130508s(TimeZone.getDefault().getOffset(System.currentTimeMillis()), DurationUnit.f164533g)));
            if (this.permissionsCheckSource.versionReturn() && this.permissionsCheckSource.checkBasicReadPermission()) {
                strName = this.androidNetworkConnectivity.connectionType().name();
            }
            return new DataStreamCollectorDeviceInformationV2(str, str2, "android", str3, string, strValueOf, strName, String.valueOf(!this.androidNetworkConnectivity.isBackgroundDataRestricted()));
        } catch (Exception unused) {
            return DataStreamCollectorDeviceInformationV2.INSTANCE.getUNKNOWN();
        }
    }

    private final String getFormattedLaunchScenario() {
        int i14 = WhenMappings.$EnumSwitchMapping$0[this.appLaunchTypeEvaluator.getCurrentLaunchType().ordinal()];
        if (i14 == 1) {
            return "firstLaunch";
        }
        if (i14 == 2) {
            return "versionUpdate";
        }
        if (i14 == 3) {
            return "other";
        }
        throw new NoWhenBranchMatchedException();
    }

    private final DataStreamCollectorPerformanceMetricsGeolocationV2 getGeolocation() {
        String countryCode;
        String continent;
        try {
            Location value = this.locationProvider.getLastLocation().getValue();
            double longitude = MapConstants.DEFAULT_COORDINATE;
            double latitude = value != null ? value.getLatitude() : 0.0d;
            Location value2 = this.locationProvider.getLastLocation().getValue();
            if (value2 != null) {
                longitude = value2.getLongitude();
            }
            GeoLocationResult lastLocation = this.geoLocator.getLastLocation();
            String str = "unknown";
            if (lastLocation == null || (countryCode = lastLocation.getCountryCode()) == null) {
                countryCode = "unknown";
            }
            GeoLocationResult lastLocation2 = this.geoLocator.getLastLocation();
            if (lastLocation2 != null && (continent = lastLocation2.getContinent()) != null) {
                str = continent;
            }
            GeoLocationResult lastLocation3 = this.geoLocator.getLastLocation();
            return new DataStreamCollectorPerformanceMetricsGeolocationV2(latitude, longitude, countryCode, str, lastLocation3 != null ? lastLocation3.getPostalCode() : null);
        } catch (Exception unused) {
            return DataStreamCollectorPerformanceMetricsGeolocationV2.INSTANCE.getUNKNOWN();
        }
    }

    private final void logRequestIfEnabled(DataStreamCollectorRequestV2 dataStreamCollectorRequestV2) {
        if (TnLEvaluator.DefaultImpls.isVariantTwo$default(this.tnLEvaluator.get(), TnLMVTValue.ANDROID_TELEMETRY_API_FEATURE_GATE, false, 2, null)) {
            String viewId = dataStreamCollectorRequestV2.getContext().getViewId();
            if (viewId == null) {
                viewId = "unknown";
            }
            String viewName = dataStreamCollectorRequestV2.getContext().getViewName();
            SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger.get(), RumPerformanceTrackerInfoLoggerEvent.INSTANCE, C41077t.m123594n(TuplesKt.m122991a("Message", "[DataStreamCollectorServiceV2]: Collecting native performance metrics for viewId: " + viewId + ", viewName: " + viewName), TuplesKt.m122991a("ViewId", viewId), TuplesKt.m122991a(RumPerformanceTrackerConstants.VIEW_NAME, viewName), TuplesKt.m122991a("Context", dataStreamCollectorRequestV2.getContext().toString()), TuplesKt.m122991a("Metrics", dataStreamCollectorRequestV2.getMetrics().toString()), TuplesKt.m122991a("DeviceInformation", dataStreamCollectorRequestV2.getDeviceInformation().toString()), TuplesKt.m122991a("Geolocation", dataStreamCollectorRequestV2.getGeolocation().toString())), null, 4, null);
        }
    }

    public final void collectNativePerformanceMetrics(@NotNull String viewId, String viewName, @NotNull DataStreamCollectorPerformanceMetricsV2 dataStreamCollectorPerformanceMetrics) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(dataStreamCollectorPerformanceMetrics, "dataStreamCollectorPerformanceMetrics");
        DataStreamCollectorRequestV2 dataStreamCollectorRequestV2 = new DataStreamCollectorRequestV2(getContext(viewId, viewName), dataStreamCollectorPerformanceMetrics, getDeviceInformation(), getGeolocation());
        logRequestIfEnabled(dataStreamCollectorRequestV2);
        getDataStreamCollectorApi().collectNativePerformanceMetricsV2(dataStreamCollectorRequestV2).enqueue(EmptyObserverKt.getNoOpCallback());
    }
}
