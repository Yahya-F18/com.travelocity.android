package com.expedia.mobile.egtnl.bucket.android;

import com.expedia.mobile.egtnl.bucket.EvaluationData;
import com.expedia.mobile.egtnl.bucket.ExperimentLogger;
import com.expedia.mobile.egtnl.bucket.android.service.DataCaptureTrackerService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgTnlLogger.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/mobile/egtnl/bucket/android/EgTnlLogger;", "Lcom/expedia/mobile/egtnl/bucket/ExperimentLogger;", "dataCaptureTrackerService", "Lcom/expedia/mobile/egtnl/bucket/android/service/DataCaptureTrackerService;", "exposuresCache", "Lcom/expedia/mobile/egtnl/bucket/android/ExposuresCache;", "(Lcom/expedia/mobile/egtnl/bucket/android/service/DataCaptureTrackerService;Lcom/expedia/mobile/egtnl/bucket/android/ExposuresCache;)V", "log", "", "evaluationData", "Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "egtnl-bucket-android_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class EgTnlLogger implements ExperimentLogger {

    @NotNull
    private final DataCaptureTrackerService dataCaptureTrackerService;

    @NotNull
    private final ExposuresCache exposuresCache;

    public EgTnlLogger(@NotNull DataCaptureTrackerService dataCaptureTrackerService, @NotNull ExposuresCache exposuresCache) {
        Intrinsics.checkNotNullParameter(dataCaptureTrackerService, "dataCaptureTrackerService");
        Intrinsics.checkNotNullParameter(exposuresCache, "exposuresCache");
        this.dataCaptureTrackerService = dataCaptureTrackerService;
        this.exposuresCache = exposuresCache;
    }

    @Override // com.expedia.mobile.egtnl.bucket.ExperimentLogger
    public void log(@NotNull EvaluationData evaluationData) {
        Intrinsics.checkNotNullParameter(evaluationData, "evaluationData");
        if (!evaluationData.shouldBeLogged() || this.exposuresCache.isLoggedAlready(evaluationData)) {
            return;
        }
        this.dataCaptureTrackerService.trackEvent(evaluationData);
        this.exposuresCache.exposureLogged(evaluationData);
    }
}
