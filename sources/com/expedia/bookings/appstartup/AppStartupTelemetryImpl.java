package com.expedia.bookings.appstartup;

import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.expedia.bookings.androidcommon.BexSystemClock;
import com.expedia.bookings.androidcommon.startup.AppStartupTimeRecorder;
import com.expedia.bookings.platformfeatures.startup.AppStartupConstants;
import com.expedia.bookings.services.telemetry.ExternalTelemetryService;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.performance.trace.BexTraceMetadata;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.google.firebase.AbstractC19333m;
import com.p063eg.clickstream.serde.Key;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppStartupTelemetry.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u0018\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rH\u0002J\u001a\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00170\u0016H\u0002J*\u0010\u0018\u001a\u00020\u000f2\u0018\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00170\u00162\u0006\u0010\u0014\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/appstartup/AppStartupTelemetryImpl;", "Lcom/expedia/bookings/appstartup/AppStartupTelemetry;", "telemetryService", "Lcom/expedia/bookings/services/telemetry/ExternalTelemetryService;", Key.METADATA, "Lcom/expedia/performance/trace/BexTraceMetadata;", "clock", "Lcom/expedia/bookings/androidcommon/BexSystemClock;", "appStartupTimeRecorder", "Lcom/expedia/bookings/androidcommon/startup/AppStartupTimeRecorder;", "<init>", "(Lcom/expedia/bookings/services/telemetry/ExternalTelemetryService;Lcom/expedia/performance/trace/BexTraceMetadata;Lcom/expedia/bookings/androidcommon/BexSystemClock;Lcom/expedia/bookings/androidcommon/startup/AppStartupTimeRecorder;)V", "appInitThreshold", "", "reportApplicationStart", "", "recordAndReportLaunchActivityStart", "reportOperation", GraphQLAction.JSON_PROPERTY_OPERATION_NAME, "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "getMetadata", "", "Lkotlin/Pair;", "reportCurrentTimeToTelemetry", C20314k.a.f69535g, "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class AppStartupTelemetryImpl implements AppStartupTelemetry {
    public static final int $stable = 8;
    private final long appInitThreshold;

    @NotNull
    private final AppStartupTimeRecorder appStartupTimeRecorder;

    @NotNull
    private final BexSystemClock clock;

    @NotNull
    private final BexTraceMetadata metadata;

    @NotNull
    private final ExternalTelemetryService telemetryService;

    public AppStartupTelemetryImpl(@NotNull ExternalTelemetryService telemetryService, @NotNull BexTraceMetadata metadata, @NotNull BexSystemClock clock, @NotNull AppStartupTimeRecorder appStartupTimeRecorder) {
        Intrinsics.checkNotNullParameter(telemetryService, "telemetryService");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(appStartupTimeRecorder, "appStartupTimeRecorder");
        this.telemetryService = telemetryService;
        this.metadata = metadata;
        this.clock = clock;
        this.appStartupTimeRecorder = appStartupTimeRecorder;
        this.appInitThreshold = ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY;
    }

    private final List<Pair<String, String>> getMetadata() {
        Set<Map.Entry<String, String>> setEntrySet = this.metadata.getLaunchMetadata(AppStartupConstants.METRIC_NAME).entrySet();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(setEntrySet, 10));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            arrayList.add(TuplesKt.m122991a(entry.getKey(), entry.getValue()));
        }
        return CollectionsKt.m123358t1(arrayList);
    }

    private final void reportCurrentTimeToTelemetry(List<Pair<String, String>> tags, double duration) {
        ExternalTelemetryService externalTelemetryService = this.telemetryService;
        String strValueOf = String.valueOf(duration);
        Pair[] pairArr = (Pair[]) tags.toArray(new Pair[0]);
        ExternalTelemetryService.DefaultImpls.reportMetric$default(externalTelemetryService, AppStartupConstants.METRIC_NAME, strValueOf, null, (Pair[]) Arrays.copyOf(pairArr, pairArr.length), 4, null);
    }

    private final void reportOperation(String operationName, long duration) {
        List<Pair<String, String>> metadata = getMetadata();
        metadata.add(TuplesKt.m122991a("operation", operationName));
        reportCurrentTimeToTelemetry(metadata, duration / 1000.0d);
    }

    @Override // com.expedia.bookings.appstartup.AppStartupTelemetry
    public void recordAndReportLaunchActivityStart() {
        this.appStartupTimeRecorder.recordLaunchActivityOnStart();
        reportOperation(AppStartupConstants.TRACE_APP_STARTUP_START, 0L);
    }

    @Override // com.expedia.bookings.appstartup.AppStartupTelemetry
    public void reportApplicationStart() {
        AbstractC19333m abstractC19333mStartupTime = this.clock.startupTime();
        if (abstractC19333mStartupTime != null) {
            Long lValueOf = Long.valueOf(abstractC19333mStartupTime.mo53284d());
            if (this.clock.uptimeMillis() - lValueOf.longValue() >= this.appInitThreshold) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                long jLongValue = lValueOf.longValue();
                Long applicationCreateStartTime = this.appStartupTimeRecorder.getApplicationCreateStartTime();
                if (applicationCreateStartTime != null) {
                    long jLongValue2 = applicationCreateStartTime.longValue();
                    reportOperation(AppStartupConstants.TRACE_CONTENT_PROVIDERS_CREATED, jLongValue2 - jLongValue);
                    Long applicationCreateEndTime = this.appStartupTimeRecorder.getApplicationCreateEndTime();
                    if (applicationCreateEndTime != null) {
                        reportOperation(AppStartupConstants.TRACE_APPLICATION_CREATED, applicationCreateEndTime.longValue() - jLongValue2);
                    }
                }
            }
        }
    }
}
