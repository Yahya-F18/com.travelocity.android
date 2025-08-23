package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.analytics.C9653R;
import com.expedia.analytics.tracking.trace.BexTrace;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.bookings.abacus.ABTestEvaluatorImpl;
import com.expedia.bookings.androidcommon.utils.SettingUtils;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.startup.AppStartupConstants;
import com.expedia.bookings.server.EndPoint;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tnl.TnLEvaluatorImpl;
import com.expedia.bookings.tnl.TnLExperimentCache;
import com.expedia.bookings.tnl.TnLExperimentCacheImpl;
import com.expedia.bookings.tnl.TnLProvider;
import com.expedia.bookings.tnl.TnlSDKInitializationCallback;
import com.expedia.mobile.egtnl.bucket.android.ExperimentApplication;
import com.expedia.mobile.egtnl.bucket.android.ExperimentApplicationSetup;
import com.expedia.mobile.egtnl.bucket.android.InitializationCallback;
import com.p063eg.clickstream.DataCaptureTracker;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TnlModule.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J,\u0010\u0017\u001a\u00020\u00182\b\b\u0001\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0001\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0007J\u0010\u0010!\u001a\u00020\"2\u0006\u0010\n\u001a\u00020#H\u0007¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/dagger/TnlModule;", "", "<init>", "()V", "providesInitializationCallback", "Lcom/expedia/mobile/egtnl/bucket/android/InitializationCallback;", "callback", "Lcom/expedia/bookings/tnl/TnlSDKInitializationCallback;", "provideTnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "impl", "Lcom/expedia/bookings/tnl/TnLEvaluatorImpl;", "provideTnLProvider", "Lcom/expedia/bookings/tnl/TnLProvider;", "provideExperimentLogger", "Lcom/expedia/bookings/tnl/TnLExperimentCache;", "tnLExperimentCacheImpl", "Lcom/expedia/bookings/tnl/TnLExperimentCacheImpl;", "providesTnlCacheTrace", "Lcom/expedia/analytics/tracking/trace/BexTrace;", "provider", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "providesTnlNetworkTrace", "providesExperimentApplication", "Lcom/expedia/mobile/egtnl/bucket/android/ExperimentApplication;", "context", "Landroid/content/Context;", "dataCaptureTracker", "Lcom/eg/clickstream/DataCaptureTracker;", "versionName", "", "endpointProviderInterface", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "provideABTestEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "Lcom/expedia/bookings/abacus/ABTestEvaluatorImpl;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TnlModule {

    @NotNull
    public static final TnlModule INSTANCE = new TnlModule();

    private TnlModule() {
    }

    @NotNull
    public final ABTestEvaluator provideABTestEvaluator(@NotNull ABTestEvaluatorImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final TnLExperimentCache provideExperimentLogger(@NotNull TnLExperimentCacheImpl tnLExperimentCacheImpl) {
        Intrinsics.checkNotNullParameter(tnLExperimentCacheImpl, "tnLExperimentCacheImpl");
        return tnLExperimentCacheImpl;
    }

    @NotNull
    public final TnLEvaluator provideTnLEvaluator(@NotNull TnLEvaluatorImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final TnLProvider provideTnLProvider(@NotNull TnLEvaluatorImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ExperimentApplication providesExperimentApplication(@NotNull Context context, @NotNull DataCaptureTracker dataCaptureTracker, @NotNull String versionName, @NotNull EndpointProviderInterface endpointProviderInterface) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCaptureTracker, "dataCaptureTracker");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "endpointProviderInterface");
        String string = context.getString(C9653R.string.preference_egtnl_use_prod_environment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ExperimentApplicationSetup.Builder builderWithDataCaptureTracker = ExperimentApplicationSetup.builder(SettingUtils.get(context, string, true)).withApplicationContext(context).withClientId("EGAndroidMobileApp").withAppVersion(versionName).withDataCaptureTracker(dataCaptureTracker);
        if (endpointProviderInterface.getEndPoint() == EndPoint.CUSTOM_SERVER) {
            builderWithDataCaptureTracker.withNonProdBaseUrlOverride(endpointProviderInterface.getCustomServerAddress());
        }
        return new ExperimentApplication(builderWithDataCaptureTracker.build());
    }

    @NotNull
    public final InitializationCallback providesInitializationCallback(@NotNull TnlSDKInitializationCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return callback;
    }

    @NotNull
    public final BexTrace providesTnlCacheTrace(@NotNull BexTraceProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return provider.newTrace(AppStartupConstants.METRIC_NAME, AppStartupConstants.TRACE_TNL_CACHE_INIT);
    }

    @NotNull
    public final BexTrace providesTnlNetworkTrace(@NotNull BexTraceProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return provider.newTrace(AppStartupConstants.METRIC_NAME, AppStartupConstants.TRACE_TNL_NETWORK_INIT);
    }
}
