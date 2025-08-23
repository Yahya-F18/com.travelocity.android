package com.expedia.analytics.legacy.branch.data;

import android.content.SharedPreferences;
import com.expedia.analytics.legacy.branch.BranchEventSource;
import com.expedia.analytics.legacy.branch.BranchInitResult;
import com.expedia.analytics.legacy.branch.BranchProxy;
import com.expedia.analytics.platformentry.PlatformEntryDataCollector;
import com.expedia.analytics.tracking.Logger;
import com.expedia.analytics.tracking.LoggerProvider;
import com.expedia.analytics.tracking.trace.BexTrace;
import com.expedia.analytics.tracking.trace.BexTraceKt;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.startup.AppStartupConstants;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.BranchConstants;
import io.branch.referral.C35122c;
import io.branch.referral.C35128f;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BranchProxyImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 @2\u00020\u0001:\u0001@BQ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!J#\u0010\"\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\"\u0010!J\u001f\u0010%\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J1\u0010-\u001a\u00020,2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00180'2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00180*H\u0016¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00103R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00104R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00105R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00106R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00107R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00108R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, m122960d2 = {"Lcom/expedia/analytics/legacy/branch/data/BranchProxyImpl;", "Lcom/expedia/analytics/legacy/branch/BranchProxy;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "deviceUserAgentIdProvider", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/analytics/legacy/branch/data/BranchToCGPMapper;", "branchToCGPMapper", "Lcom/expedia/analytics/legacy/branch/data/BranchLoggingHelper;", "branchLoggingHelper", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "traceProvider", "Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;", "platformEntryDataCollector", "Lcom/expedia/analytics/legacy/branch/BranchEventSource;", "branchEventSource", "<init>", "(Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Landroid/content/SharedPreferences;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/analytics/legacy/branch/data/BranchToCGPMapper;Lcom/expedia/analytics/legacy/branch/data/BranchLoggingHelper;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/analytics/tracking/trace/BexTraceProvider;Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;Lcom/expedia/analytics/legacy/branch/BranchEventSource;)V", "Lio/branch/referral/c;", "branch", "", "setBranchDMAParams", "(Lio/branch/referral/c;)V", "", "isBranchLinkClicked", "Lorg/json/JSONObject;", "jsonObj", "", "getAbovString", "(ZLorg/json/JSONObject;)Ljava/lang/String;", "getForceBucketString", "Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitData;", "branchSessionInitData", "branchSessionInit", "(Lio/branch/referral/c;Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitData;)V", "Lkotlin/Function1;", "Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitResponseData;", "successHandler", "Lkotlin/Function0;", "errorHandler", "Lio/branch/referral/c$f;", "getBranchInitListener", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Lio/branch/referral/c$f;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "getDeviceUserAgentIdProvider", "()Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Landroid/content/SharedPreferences;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/analytics/legacy/branch/data/BranchToCGPMapper;", "Lcom/expedia/analytics/legacy/branch/data/BranchLoggingHelper;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;", "Lcom/expedia/analytics/legacy/branch/BranchEventSource;", "Lcom/expedia/analytics/tracking/Logger;", "logger", "Lcom/expedia/analytics/tracking/Logger;", "Lcom/expedia/analytics/tracking/trace/BexTrace;", "branchInitTrace", "Lcom/expedia/analytics/tracking/trace/BexTrace;", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class BranchProxyImpl implements BranchProxy {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    public static final String TARGETING_ENABLED = "TARGETING_ENABLED";

    @NotNull
    private final BranchEventSource branchEventSource;
    private BexTrace branchInitTrace;

    @NotNull
    private final BranchLoggingHelper branchLoggingHelper;

    @NotNull
    private final BranchToCGPMapper branchToCGPMapper;

    @NotNull
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    @NotNull
    private final Logger logger;

    @NotNull
    private final PlatformEntryDataCollector platformEntryDataCollector;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final BexTraceProvider traceProvider;

    /* compiled from: BranchProxyImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/analytics/legacy/branch/data/BranchProxyImpl$Companion;", "", "<init>", "()V", "TARGETING_ENABLED", "", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public BranchProxyImpl(@NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull SharedPreferences sharedPreferences, @NotNull TnLEvaluator tnLEvaluator, @NotNull BranchToCGPMapper branchToCGPMapper, @NotNull BranchLoggingHelper branchLoggingHelper, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull BexTraceProvider traceProvider, @NotNull PlatformEntryDataCollector platformEntryDataCollector, @NotNull BranchEventSource branchEventSource) {
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(branchToCGPMapper, "branchToCGPMapper");
        Intrinsics.checkNotNullParameter(branchLoggingHelper, "branchLoggingHelper");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(traceProvider, "traceProvider");
        Intrinsics.checkNotNullParameter(platformEntryDataCollector, "platformEntryDataCollector");
        Intrinsics.checkNotNullParameter(branchEventSource, "branchEventSource");
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
        this.sharedPreferences = sharedPreferences;
        this.tnLEvaluator = tnLEvaluator;
        this.branchToCGPMapper = branchToCGPMapper;
        this.branchLoggingHelper = branchLoggingHelper;
        this.pointOfSaleSource = pointOfSaleSource;
        this.traceProvider = traceProvider;
        this.platformEntryDataCollector = platformEntryDataCollector;
        this.branchEventSource = branchEventSource;
        this.logger = new LoggerProvider();
    }

    private final String getAbovString(boolean isBranchLinkClicked, JSONObject jsonObj) {
        if (isBranchLinkClicked && jsonObj != null && jsonObj.has(BranchConstants.ABOV)) {
            return jsonObj.getString(BranchConstants.ABOV);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getBranchInitListener$lambda$3(BranchProxyImpl branchProxyImpl, Function1 function1, Function0 function0, JSONObject jSONObject, C35128f c35128f) {
        if (c35128f != null) {
            BexTrace bexTrace = branchProxyImpl.branchInitTrace;
            if (bexTrace != null) {
                String strM105031b = c35128f.m105031b();
                if (strM105031b == null) {
                    strM105031b = "Branch initialization error";
                }
                BexTraceKt.stopWithError(bexTrace, strM105031b);
            }
            Logger logger = branchProxyImpl.logger;
            String strM105031b2 = c35128f.m105031b();
            Intrinsics.checkNotNullExpressionValue(strM105031b2, "getMessage(...)");
            logger.error(strM105031b2);
            branchProxyImpl.branchEventSource.setBranchInitResult(BranchInitResult.ERROR);
            function0.invoke();
            return;
        }
        try {
            BexTrace bexTrace2 = branchProxyImpl.branchInitTrace;
            if (bexTrace2 != null) {
                bexTrace2.stop();
            }
            HashMap<String, String> mapMapData = null;
            if (TnLEvaluator.DefaultImpls.isVariant$default(branchProxyImpl.tnLEvaluator, TnLMVTValue.BRANCH_JSON_LOGGING, false, 2, null) && jSONObject != null) {
                BranchLoggingHelper branchLoggingHelper = branchProxyImpl.branchLoggingHelper;
                String string = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                branchLoggingHelper.logBranchJson(string);
            }
            String string2 = (jSONObject == null || !jSONObject.has(BranchConstants.REFERRING_LINK)) ? "" : jSONObject.getString(BranchConstants.REFERRING_LINK);
            boolean z14 = (jSONObject == null || !jSONObject.has(BranchConstants.IS_FIRST_SESSION)) ? false : jSONObject.getBoolean(BranchConstants.IS_FIRST_SESSION);
            long j14 = (jSONObject == null || !jSONObject.has(BranchConstants.CLICK_TIMESTAMP)) ? 0L : jSONObject.getLong(BranchConstants.CLICK_TIMESTAMP);
            boolean z15 = jSONObject != null ? jSONObject.getBoolean(BranchConstants.CLICKED_BRANCH_LINK) : false;
            String string3 = (z15 && jSONObject != null && jSONObject.has("$canonical_url")) ? jSONObject.getString("$canonical_url") : null;
            String string4 = (z15 && jSONObject != null && jSONObject.has("~customer_placement")) ? jSONObject.getString("~customer_placement") : null;
            branchProxyImpl.branchEventSource.setBranchInitResult(!z15 ? BranchInitResult.OTHER : z14 ? BranchInitResult.DEFERRED_DEEPLINK : BranchInitResult.DIRECT_DEEPLINK);
            String forceBucketString = branchProxyImpl.getForceBucketString(z15, jSONObject);
            String abovString = branchProxyImpl.getAbovString(z15, jSONObject);
            if (string4 != null) {
                branchProxyImpl.sharedPreferences.edit().putString(BranchConstants.DEEPLINK_CUSTOMER_PLACEMENT, string4).commit();
            }
            if (TnLEvaluator.DefaultImpls.isVariant$default(branchProxyImpl.tnLEvaluator, TnLMVTValue.BRANCH_CGP_TRACKING_VARIANT, false, 2, null) && jSONObject != null) {
                mapMapData = branchProxyImpl.branchToCGPMapper.mapData(jSONObject);
            }
            function1.invoke(new BranchSessionInitResponseData(string3, z15, mapMapData, string4, forceBucketString, abovString));
            if (z15) {
                PlatformEntryDataCollector platformEntryDataCollector = branchProxyImpl.platformEntryDataCollector;
                Intrinsics.m123812g(string2);
                platformEntryDataCollector.updateBranchData(string2, "", j14, z14);
                if (string3 == null || string3.length() <= 0) {
                    return;
                }
                branchProxyImpl.platformEntryDataCollector.updateTargetUrl(string3);
            }
        } catch (JSONException e14) {
            Logger logger2 = branchProxyImpl.logger;
            String message = e14.getMessage();
            if (message == null) {
                message = BranchConstants.DEFAULT_EXCEPTION_MESSAGE_FOR_SESSION_INIT_RESPONSE;
            }
            logger2.error(message, e14);
            branchProxyImpl.branchEventSource.setBranchInitResult(BranchInitResult.ERROR);
            function0.invoke();
        }
    }

    private final String getForceBucketString(boolean isBranchLinkClicked, JSONObject jsonObj) {
        if (isBranchLinkClicked && jsonObj != null && jsonObj.has(BranchConstants.FORCE_BUCKET)) {
            return jsonObj.getString(BranchConstants.FORCE_BUCKET);
        }
        return null;
    }

    private final void setBranchDMAParams(C35122c branch) {
        boolean zIsGdprEnabled = this.pointOfSaleSource.getPointOfSale().isGdprEnabled();
        boolean z14 = !zIsGdprEnabled ? true : this.sharedPreferences.getBoolean("TARGETING_ENABLED", false);
        branch.m104951v0(zIsGdprEnabled, z14, z14);
    }

    @Override // com.expedia.analytics.legacy.branch.BranchProxy
    public void branchSessionInit(@NotNull C35122c branch, @NotNull BranchSessionInitData branchSessionInitData) throws JSONException {
        Intrinsics.checkNotNullParameter(branch, "branch");
        Intrinsics.checkNotNullParameter(branchSessionInitData, "branchSessionInitData");
        BexTrace bexTraceNewTraceIfNotExists = this.traceProvider.newTraceIfNotExists(AppStartupConstants.METRIC_NAME, AppStartupConstants.TRACE_BRANCH_INIT);
        if (bexTraceNewTraceIfNotExists != null) {
            bexTraceNewTraceIfNotExists.start();
        } else {
            bexTraceNewTraceIfNotExists = null;
        }
        this.branchInitTrace = bexTraceNewTraceIfNotExists;
        C35122c.i iVarM104965e = C35122c.m104894s0(branchSessionInitData.getActivity()).m104965e(getBranchInitListener(branchSessionInitData.getBranchInitSuccessHandler(), branchSessionInitData.getBranchInitErrorHandler()));
        if (branchSessionInitData.isInitOnNewIntent()) {
            iVarM104965e.m104964d();
        } else {
            iVarM104965e.m104966f(branchSessionInitData.getData()).m104962b();
        }
        setBranchDMAParams(branch);
    }

    @Override // com.expedia.analytics.legacy.branch.BranchProxy
    @NotNull
    public C35122c.f getBranchInitListener(@NotNull final Function1<? super BranchSessionInitResponseData, Unit> successHandler, @NotNull final Function0<Unit> errorHandler) {
        Intrinsics.checkNotNullParameter(successHandler, "successHandler");
        Intrinsics.checkNotNullParameter(errorHandler, "errorHandler");
        return new C35122c.f() { // from class: com.expedia.analytics.legacy.branch.data.a
            @Override // io.branch.referral.C35122c.f
            /* renamed from: a */
            public final void mo37350a(JSONObject jSONObject, C35128f c35128f) {
                BranchProxyImpl.getBranchInitListener$lambda$3(this.f46668a, successHandler, errorHandler, jSONObject, c35128f);
            }
        };
    }

    @NotNull
    public final DeviceUserAgentIdProvider getDeviceUserAgentIdProvider() {
        return this.deviceUserAgentIdProvider;
    }
}
