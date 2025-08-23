package com.expedia.performance.analytics.collector.p134v1.service;

import android.annotation.SuppressLint;
import com.expedia.bookings.androidcommon.connectivity.AndroidNetworkConnectivity;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.EmptyObserverKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.StringExtKt;
import com.expedia.performance.analytics.collector.p134v1.api.DataStreamCollectorApi;
import com.expedia.performance.analytics.collector.p134v1.model.DataStreamCollectorContext;
import com.expedia.performance.analytics.collector.p134v1.model.DataStreamCollectorPerformanceMetrics;
import com.expedia.performance.analytics.collector.p134v1.model.DataStreamCollectorRequest;
import com.expedia.performance.analytics.collector.p134v1.service.DataStreamCollectorService;
import com.expedia.performance.providers.RumInstanceIdProvider;
import com.expedia.performance.rum.utils.RumPerformanceTrackerConstants;
import com.expedia.performance.rum.utils.RumPerformanceTrackerInfoLoggerEvent;
import com.salesforce.marketingcloud.config.C20116a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mr3.InterfaceC53109a;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* compiled from: DataStreamCollectorService.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010#R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010$R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010%R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010&R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010&R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010'R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006."}, m122960d2 = {"Lcom/expedia/performance/analytics/collector/v1/service/DataStreamCollectorService;", "", "", C20116a.f68531i, Constants.APP_VERSION_COOKIE, "Lokhttp3/OkHttpClient;", "okHttpClient", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "deviceUserAgentIdProvider", "Lcom/expedia/bookings/androidcommon/connectivity/AndroidNetworkConnectivity;", "androidNetworkConnectivity", "Lcom/expedia/performance/providers/RumInstanceIdProvider;", "rumInstanceIdProvider", "Lmr3/a;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "permissionsCheckSource", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokhttp3/OkHttpClient;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/androidcommon/connectivity/AndroidNetworkConnectivity;Lcom/expedia/performance/providers/RumInstanceIdProvider;Lmr3/a;Lmr3/a;Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;)V", "Lcom/expedia/performance/analytics/collector/v1/model/DataStreamCollectorRequest;", "dataStreamCollectorRequest", "", "logRequestIfEnabled", "(Lcom/expedia/performance/analytics/collector/v1/model/DataStreamCollectorRequest;)V", "viewId", "viewName", "Lcom/expedia/performance/analytics/collector/v1/model/DataStreamCollectorPerformanceMetrics;", "dataStreamCollectorPerformanceMetrics", "collectNativePerformanceMetrics", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/performance/analytics/collector/v1/model/DataStreamCollectorPerformanceMetrics;)V", "Ljava/lang/String;", "Lokhttp3/OkHttpClient;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Lcom/expedia/bookings/androidcommon/connectivity/AndroidNetworkConnectivity;", "Lcom/expedia/performance/providers/RumInstanceIdProvider;", "Lmr3/a;", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "Lcom/expedia/performance/analytics/collector/v1/api/DataStreamCollectorApi;", "dataStreamCollectorApi$delegate", "Lkotlin/Lazy;", "getDataStreamCollectorApi", "()Lcom/expedia/performance/analytics/collector/v1/api/DataStreamCollectorApi;", "dataStreamCollectorApi", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class DataStreamCollectorService {

    @NotNull
    private final AndroidNetworkConnectivity androidNetworkConnectivity;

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
    private final OkHttpClient okHttpClient;

    @NotNull
    private final PermissionsCheckSource permissionsCheckSource;

    @NotNull
    private final RumInstanceIdProvider rumInstanceIdProvider;

    @NotNull
    private final InterfaceC53109a<SystemEventLogger> systemEventLogger;

    @NotNull
    private final InterfaceC53109a<TnLEvaluator> tnLEvaluator;

    public DataStreamCollectorService(@NotNull String endpoint, @NotNull String appVersion, @NotNull OkHttpClient okHttpClient, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull AndroidNetworkConnectivity androidNetworkConnectivity, @NotNull RumInstanceIdProvider rumInstanceIdProvider, @NotNull InterfaceC53109a<TnLEvaluator> tnLEvaluator, @NotNull InterfaceC53109a<SystemEventLogger> systemEventLogger, @NotNull PermissionsCheckSource permissionsCheckSource) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(androidNetworkConnectivity, "androidNetworkConnectivity");
        Intrinsics.checkNotNullParameter(rumInstanceIdProvider, "rumInstanceIdProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(permissionsCheckSource, "permissionsCheckSource");
        this.endpoint = endpoint;
        this.appVersion = appVersion;
        this.okHttpClient = okHttpClient;
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
        this.androidNetworkConnectivity = androidNetworkConnectivity;
        this.rumInstanceIdProvider = rumInstanceIdProvider;
        this.tnLEvaluator = tnLEvaluator;
        this.systemEventLogger = systemEventLogger;
        this.permissionsCheckSource = permissionsCheckSource;
        this.dataStreamCollectorApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: r83.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DataStreamCollectorService.dataStreamCollectorApi_delegate$lambda$0(this.f254712d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DataStreamCollectorApi dataStreamCollectorApi_delegate$lambda$0(DataStreamCollectorService dataStreamCollectorService) {
        return (DataStreamCollectorApi) new Retrofit.Builder().baseUrl(dataStreamCollectorService.endpoint).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(dataStreamCollectorService.okHttpClient).build().create(DataStreamCollectorApi.class);
    }

    private final DataStreamCollectorApi getDataStreamCollectorApi() {
        Object value = this.dataStreamCollectorApi.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DataStreamCollectorApi) value;
    }

    private final void logRequestIfEnabled(DataStreamCollectorRequest dataStreamCollectorRequest) {
        if (TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator.get(), TnLMVTValue.ANDROID_TELEMETRY_API_FEATURE_GATE, false, 2, null)) {
            String viewId = dataStreamCollectorRequest.getContext().getViewId();
            if (viewId == null) {
                viewId = "unknown";
            }
            String viewName = dataStreamCollectorRequest.getContext().getViewName();
            SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger.get(), RumPerformanceTrackerInfoLoggerEvent.INSTANCE, C41077t.m123594n(TuplesKt.m122991a("Message", "[DataStreamCollectorService]: Collecting native performance metrics for viewId: " + viewId + ", viewName: " + viewName), TuplesKt.m122991a("ViewId", viewId), TuplesKt.m122991a(RumPerformanceTrackerConstants.VIEW_NAME, viewName), TuplesKt.m122991a("Context", dataStreamCollectorRequest.getContext().toString()), TuplesKt.m122991a("Metrics", dataStreamCollectorRequest.getMetrics().toString())), null, 4, null);
        }
    }

    @SuppressLint({"MissingPermission"})
    public final void collectNativePerformanceMetrics(@NotNull String viewId, String viewName, @NotNull DataStreamCollectorPerformanceMetrics dataStreamCollectorPerformanceMetrics) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(dataStreamCollectorPerformanceMetrics, "dataStreamCollectorPerformanceMetrics");
        DataStreamCollectorRequest dataStreamCollectorRequest = new DataStreamCollectorRequest(new DataStreamCollectorContext(this.deviceUserAgentIdProvider.getDuaid(), StringExtKt.isUUID$default(viewId, false, 1, null) ? viewId : null, viewName == null ? "unknown" : viewName, "android", this.appVersion, this.rumInstanceIdProvider.getRumInstanceId(viewId), this.permissionsCheckSource.checkBasicReadPermission() ? this.androidNetworkConnectivity.connectionType().name() : "unknown"), dataStreamCollectorPerformanceMetrics);
        logRequestIfEnabled(dataStreamCollectorRequest);
        getDataStreamCollectorApi().collectNativePerformanceMetrics(dataStreamCollectorRequest).enqueue(EmptyObserverKt.getNoOpCallback());
    }
}
