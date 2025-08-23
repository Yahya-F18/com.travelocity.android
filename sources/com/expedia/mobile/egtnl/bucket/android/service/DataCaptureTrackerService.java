package com.expedia.mobile.egtnl.bucket.android.service;

import com.expedia.mobile.egtnl.bucket.EvaluationData;
import com.expedia.mobile.egtnl.bucket.android.EvaluationDataEvent;
import com.p063eg.clickstream.DataCaptureTracker;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DataCaptureTrackerService.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/mobile/egtnl/bucket/android/service/DataCaptureTrackerService;", "", "dataCaptureTracker", "Lcom/eg/clickstream/DataCaptureTracker;", "(Lcom/eg/clickstream/DataCaptureTracker;)V", "trackEvent", "", "evaluationData", "Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "egtnl-bucket-android_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class DataCaptureTrackerService {

    @NotNull
    private final DataCaptureTracker dataCaptureTracker;

    public DataCaptureTrackerService(@NotNull DataCaptureTracker dataCaptureTracker) {
        Intrinsics.checkNotNullParameter(dataCaptureTracker, "dataCaptureTracker");
        this.dataCaptureTracker = dataCaptureTracker;
    }

    public final void trackEvent(@NotNull EvaluationData evaluationData) {
        Intrinsics.checkNotNullParameter(evaluationData, "evaluationData");
        this.dataCaptureTracker.trackEvent(new EvaluationDataEvent(evaluationData));
    }
}
