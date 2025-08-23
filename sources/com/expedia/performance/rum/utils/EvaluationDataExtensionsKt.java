package com.expedia.performance.rum.utils;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EvaluationDataExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003¨\u0006\u0004"}, m122960d2 = {"toPerformanceTrackerEgtnlAttributePair", "Lkotlin/Pair;", "", "Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "PerformanceTracker_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class EvaluationDataExtensionsKt {
    @NotNull
    public static final Pair<String, String> toPerformanceTrackerEgtnlAttributePair(@NotNull EvaluationData evaluationData) {
        Intrinsics.checkNotNullParameter(evaluationData, "<this>");
        return TuplesKt.m122991a(RumPerformanceTrackerConstants.EGTNL_KEY, evaluationData.getExperimentId() + FlightsConstants.MINUS_OPERATOR + evaluationData.getBucketValue());
    }
}
