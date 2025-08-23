package com.expedia.bookings.tnl;

import com.expedia.bookings.services.telemetry.ExternalTelemetryService;
import com.expedia.bookings.services.telemetry.MetricEvent;
import iw3.C35705g;
import iw3.InterfaceC35699a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TnlEvaluatorTelemetry.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0001#B)\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001aR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/tnl/TnlEvaluatorTelemetry;", "", "Lmr3/a;", "Lcom/expedia/bookings/services/telemetry/ExternalTelemetryService;", "telemetry", "Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;", "stateHolder", "Lxv3/o0;", "ioScope", "<init>", "(Lmr3/a;Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;Lxv3/o0;)V", "", "id", "", "isMainThreadString", "Lcom/expedia/bookings/tnl/InitializedState;", "cacheStatus", "", "accumulateEvents", "(JLjava/lang/String;Lcom/expedia/bookings/tnl/InitializedState;)V", "networkStatus", "sendTelemetryAndClearAccumulator", "(Lcom/expedia/bookings/tnl/InitializedState;)V", "checkAndReportEarlyEvaluation", "(JLjava/lang/String;)V", "Lmr3/a;", "Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;", "Lxv3/o0;", "", "Lcom/expedia/bookings/services/telemetry/MetricEvent;", "eventAccumulator", "Ljava/util/List;", "Liw3/a;", "mutex", "Liw3/a;", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TnlEvaluatorTelemetry {

    @NotNull
    public static final String CACHE_STATUS = "CacheStatus";

    @NotNull
    public static final String EGTNL_ID = "EGTNL_ID";

    @NotNull
    public static final String IS_MAIN_THREAD = "IsMainThread";

    @NotNull
    public static final String METRIC_NAME = "CachedTNLEvaluated";

    @NotNull
    private final List<MetricEvent> eventAccumulator;

    @NotNull
    private final InterfaceC84103o0 ioScope;

    @NotNull
    private final InterfaceC35699a mutex;

    @NotNull
    private final TnlSDKInitializationStateHolder stateHolder;

    @NotNull
    private final InterfaceC53109a<ExternalTelemetryService> telemetry;

    public TnlEvaluatorTelemetry(@NotNull InterfaceC53109a<ExternalTelemetryService> telemetry, @NotNull TnlSDKInitializationStateHolder stateHolder, @NotNull InterfaceC84103o0 ioScope) {
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(stateHolder, "stateHolder");
        Intrinsics.checkNotNullParameter(ioScope, "ioScope");
        this.telemetry = telemetry;
        this.stateHolder = stateHolder;
        this.ioScope = ioScope;
        List<MetricEvent> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.eventAccumulator = listSynchronizedList;
        this.mutex = C35705g.m106817b(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void accumulateEvents(long id4, String isMainThreadString, InitializedState cacheStatus) {
        this.eventAccumulator.add(new MetricEvent(METRIC_NAME, "", C41063f.m123530q(TuplesKt.m122991a(CACHE_STATUS, cacheStatus.name()), TuplesKt.m122991a(EGTNL_ID, String.valueOf(id4)), TuplesKt.m122991a(IS_MAIN_THREAD, isMainThreadString))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendTelemetryAndClearAccumulator(InitializedState networkStatus) {
        if (networkStatus == InitializedState.NETWORK_DATA_RECEIVED) {
            for (MetricEvent metricEvent : this.eventAccumulator) {
                ExternalTelemetryService externalTelemetryService = this.telemetry.get();
                String metricName = metricEvent.getMetricName();
                Pair[] pairArr = (Pair[]) metricEvent.getTags().toArray(new Pair[0]);
                ExternalTelemetryService.DefaultImpls.reportMetric$default(externalTelemetryService, metricName, "", null, (Pair[]) Arrays.copyOf(pairArr, pairArr.length), 4, null);
            }
        }
        if (this.eventAccumulator.isEmpty()) {
            return;
        }
        this.eventAccumulator.clear();
    }

    public final void checkAndReportEarlyEvaluation(long id4, @NotNull String isMainThreadString) {
        Intrinsics.checkNotNullParameter(isMainThreadString, "isMainThreadString");
        C84086k.m264625d(this.ioScope, null, null, new TnlEvaluatorTelemetry$checkAndReportEarlyEvaluation$1$1(this, this.stateHolder.getState().getValue(), id4, isMainThreadString, null), 3, null);
    }
}
