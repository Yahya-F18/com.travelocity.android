package com.expedia.bookings.tnl;

import android.os.Looper;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.FeatureFlagsEvaluated;
import tj0.InterfaceC72640c0;

/* compiled from: TnLEvaluator.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0016\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u0018\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b%\u0010$J\u001f\u0010&\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b&\u0010$J'\u0010(\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b*\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/tnl/TnLEvaluatorImpl;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/tnl/TnLSdkAdapter;", "adapter", "Ltj0/c0;", "rumTrackable", "Lcom/expedia/bookings/tnl/TnlEvaluatorTelemetry;", "telemetry", "<init>", "(Lcom/expedia/bookings/tnl/TnLSdkAdapter;Ltj0/c0;Lcom/expedia/bookings/tnl/TnlEvaluatorTelemetry;)V", "", "experimentId", "Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "evaluationResult", "", "addEvaluationFeatureFlag", "(JLcom/expedia/mobile/egtnl/bucket/EvaluationData;)V", "id", "getExperimentEvaluation", "(J)Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "getExperimentEvaluationAndLog", "logTelemetryIfNotUsingNetworkData", "(J)V", "evaluate", "evaluateAndLog", "", "(I)I", "Lcom/expedia/bookings/data/tnl/TnLMVTValue;", "mvt", "", "shouldReport", "getEvaluationData", "(Lcom/expedia/bookings/data/tnl/TnLMVTValue;Z)Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "report", "(Lcom/expedia/bookings/data/tnl/TnLMVTValue;)V", "isVariant", "(Lcom/expedia/bookings/data/tnl/TnLMVTValue;Z)Z", "isVariantOne", "isVariantTwo", "variantNumber", "isVariantNth", "(Lcom/expedia/bookings/data/tnl/TnLMVTValue;IZ)Z", "isControl", "Lcom/expedia/bookings/tnl/TnLSdkAdapter;", "Ltj0/c0;", "Lcom/expedia/bookings/tnl/TnlEvaluatorTelemetry;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class TnLEvaluatorImpl implements TnLEvaluator {

    @NotNull
    private final TnLSdkAdapter adapter;

    @NotNull
    private final InterfaceC72640c0 rumTrackable;

    @NotNull
    private final TnlEvaluatorTelemetry telemetry;

    public TnLEvaluatorImpl(@NotNull TnLSdkAdapter adapter, @NotNull InterfaceC72640c0 rumTrackable, @NotNull TnlEvaluatorTelemetry telemetry) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(rumTrackable, "rumTrackable");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        this.adapter = adapter;
        this.rumTrackable = rumTrackable;
        this.telemetry = telemetry;
    }

    private final void addEvaluationFeatureFlag(long experimentId, EvaluationData evaluationResult) {
        if (evaluationResult.shouldBeLogged()) {
            this.rumTrackable.trackEvent(new FeatureFlagsEvaluated(null, C41076s.m123584f(TuplesKt.m122991a(String.valueOf(experimentId), Integer.valueOf(evaluationResult.getBucketValue()))), 1, null));
        }
    }

    private final EvaluationData getExperimentEvaluation(long id4) {
        logTelemetryIfNotUsingNetworkData(id4);
        EvaluationData experimentEvaluation = this.adapter.getEvaluator().getExperimentEvaluation(id4);
        Intrinsics.checkNotNullExpressionValue(experimentEvaluation, "getExperimentEvaluation(...)");
        return experimentEvaluation;
    }

    private final EvaluationData getExperimentEvaluationAndLog(long id4) {
        logTelemetryIfNotUsingNetworkData(id4);
        EvaluationData experimentEvaluationAndLog = this.adapter.getEvaluator().getExperimentEvaluationAndLog(id4);
        Intrinsics.checkNotNullExpressionValue(experimentEvaluationAndLog, "getExperimentEvaluationAndLog(...)");
        return experimentEvaluationAndLog;
    }

    private final void logTelemetryIfNotUsingNetworkData(long id4) {
        EvaluationData experimentEvaluation = this.adapter.getEvaluator().getExperimentEvaluation(TnLMVTValue.EGTNL_SDK_EARLY_TEST_EVALUATION.getExperimentId());
        Intrinsics.checkNotNullExpressionValue(experimentEvaluation, "getExperimentEvaluation(...)");
        if (EvaluationDataExtensionsKt.isControl(experimentEvaluation)) {
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        Looper mainLooper = Looper.getMainLooper();
        this.telemetry.checkAndReportEarlyEvaluation(id4, String.valueOf(Intrinsics.m123810e(threadCurrentThread, mainLooper != null ? mainLooper.getThread() : null)));
    }

    @Override // com.expedia.bookings.tnl.TnLEvaluator
    @NotNull
    public EvaluationData evaluate(long experimentId) {
        EvaluationData experimentEvaluation = getExperimentEvaluation(experimentId);
        addEvaluationFeatureFlag(experimentId, experimentEvaluation);
        return experimentEvaluation;
    }

    @Override // com.expedia.bookings.tnl.TnLEvaluator
    @NotNull
    public EvaluationData evaluateAndLog(long experimentId) {
        EvaluationData experimentEvaluationAndLog = getExperimentEvaluationAndLog(experimentId);
        addEvaluationFeatureFlag(experimentId, experimentEvaluationAndLog);
        return experimentEvaluationAndLog;
    }

    @Override // com.expedia.bookings.tnl.TnLEvaluator
    @NotNull
    public EvaluationData getEvaluationData(@NotNull TnLMVTValue mvt, boolean shouldReport) {
        Intrinsics.checkNotNullParameter(mvt, "mvt");
        EvaluationData experimentEvaluation = getExperimentEvaluation(mvt.getExperimentId());
        if (shouldReport) {
            report(mvt);
        }
        return experimentEvaluation;
    }

    @Override // com.expedia.bookings.tnl.TnLEvaluator
    public boolean isControl(@NotNull TnLMVTValue mvt, boolean shouldReport) {
        Intrinsics.checkNotNullParameter(mvt, "mvt");
        return EvaluationDataExtensionsKt.isControl(getEvaluationData(mvt, shouldReport));
    }

    @Override // com.expedia.bookings.tnl.TnLEvaluator
    public boolean isVariant(@NotNull TnLMVTValue mvt, boolean shouldReport) {
        Intrinsics.checkNotNullParameter(mvt, "mvt");
        return EvaluationDataExtensionsKt.isVariant(getEvaluationData(mvt, shouldReport));
    }

    @Override // com.expedia.bookings.tnl.TnLEvaluator
    public boolean isVariantNth(@NotNull TnLMVTValue mvt, int variantNumber, boolean shouldReport) {
        Intrinsics.checkNotNullParameter(mvt, "mvt");
        return getEvaluationData(mvt, shouldReport).getBucketValue() == variantNumber;
    }

    @Override // com.expedia.bookings.tnl.TnLEvaluator
    public boolean isVariantOne(@NotNull TnLMVTValue mvt, boolean shouldReport) {
        Intrinsics.checkNotNullParameter(mvt, "mvt");
        return EvaluationDataExtensionsKt.isVariantOne(getEvaluationData(mvt, shouldReport));
    }

    @Override // com.expedia.bookings.tnl.TnLEvaluator
    public boolean isVariantTwo(@NotNull TnLMVTValue mvt, boolean shouldReport) {
        Intrinsics.checkNotNullParameter(mvt, "mvt");
        return EvaluationDataExtensionsKt.isVariantTwo(getEvaluationData(mvt, shouldReport));
    }

    @Override // com.expedia.bookings.tnl.TnLEvaluator
    public void report(@NotNull TnLMVTValue mvt) {
        Intrinsics.checkNotNullParameter(mvt, "mvt");
        EvaluationData experimentEvaluation = getExperimentEvaluation(mvt.getExperimentId());
        this.adapter.getEvaluator().logExperiment(experimentEvaluation);
        addEvaluationFeatureFlag(mvt.getExperimentId(), experimentEvaluation);
    }

    @Override // com.expedia.bookings.tnl.TnLProvider
    public int evaluateAndLog(int experimentId) {
        return evaluateAndLog(experimentId).getBucketValue();
    }
}
