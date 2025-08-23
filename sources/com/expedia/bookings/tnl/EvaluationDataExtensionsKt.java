package com.expedia.bookings.tnl;

import com.expedia.mobile.egtnl.bucket.EvaluationData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EvaluationDataExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0007\u001a\u00020\u0001*\u00020\u0002¨\u0006\b"}, m122960d2 = {"isControl", "", "Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "isVariant", "isVariantOne", "isVariantTwo", "isVariantThree", "isVariantFour", "analytics_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class EvaluationDataExtensionsKt {
    public static final boolean isControl(@NotNull EvaluationData evaluationData) {
        Intrinsics.checkNotNullParameter(evaluationData, "<this>");
        return !isVariant(evaluationData);
    }

    public static final boolean isVariant(@NotNull EvaluationData evaluationData) {
        Intrinsics.checkNotNullParameter(evaluationData, "<this>");
        return evaluationData.getBucketValue() > 0;
    }

    public static final boolean isVariantFour(@NotNull EvaluationData evaluationData) {
        Intrinsics.checkNotNullParameter(evaluationData, "<this>");
        return evaluationData.getBucketValue() == 4;
    }

    public static final boolean isVariantOne(@NotNull EvaluationData evaluationData) {
        Intrinsics.checkNotNullParameter(evaluationData, "<this>");
        return evaluationData.getBucketValue() == 1;
    }

    public static final boolean isVariantThree(@NotNull EvaluationData evaluationData) {
        Intrinsics.checkNotNullParameter(evaluationData, "<this>");
        return evaluationData.getBucketValue() == 3;
    }

    public static final boolean isVariantTwo(@NotNull EvaluationData evaluationData) {
        Intrinsics.checkNotNullParameter(evaluationData, "<this>");
        return evaluationData.getBucketValue() == 2;
    }
}
