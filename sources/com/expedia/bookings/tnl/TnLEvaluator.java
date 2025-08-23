package com.expedia.bookings.tnl;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TnLEvaluator.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH&J\u001a\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH&J\u001a\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH&J\u001a\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH&J\"\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\n\u001a\u00020\u000bH&J\u001a\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH&¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/tnl/TnLProvider;", "evaluate", "Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "experimentId", "", "evaluateAndLog", "getEvaluationData", "mvt", "Lcom/expedia/bookings/data/tnl/TnLMVTValue;", "shouldReport", "", "report", "", "isVariant", "isVariantOne", "isVariantTwo", "isVariantNth", "variantNumber", "", "isControl", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface TnLEvaluator extends TnLProvider {

    /* compiled from: TnLEvaluator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ EvaluationData getEvaluationData$default(TnLEvaluator tnLEvaluator, TnLMVTValue tnLMVTValue, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEvaluationData");
            }
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            return tnLEvaluator.getEvaluationData(tnLMVTValue, z14);
        }

        public static /* synthetic */ boolean isControl$default(TnLEvaluator tnLEvaluator, TnLMVTValue tnLMVTValue, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isControl");
            }
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            return tnLEvaluator.isControl(tnLMVTValue, z14);
        }

        public static /* synthetic */ boolean isVariant$default(TnLEvaluator tnLEvaluator, TnLMVTValue tnLMVTValue, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isVariant");
            }
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            return tnLEvaluator.isVariant(tnLMVTValue, z14);
        }

        public static /* synthetic */ boolean isVariantNth$default(TnLEvaluator tnLEvaluator, TnLMVTValue tnLMVTValue, int i14, boolean z14, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isVariantNth");
            }
            if ((i15 & 4) != 0) {
                z14 = false;
            }
            return tnLEvaluator.isVariantNth(tnLMVTValue, i14, z14);
        }

        public static /* synthetic */ boolean isVariantOne$default(TnLEvaluator tnLEvaluator, TnLMVTValue tnLMVTValue, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isVariantOne");
            }
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            return tnLEvaluator.isVariantOne(tnLMVTValue, z14);
        }

        public static /* synthetic */ boolean isVariantTwo$default(TnLEvaluator tnLEvaluator, TnLMVTValue tnLMVTValue, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isVariantTwo");
            }
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            return tnLEvaluator.isVariantTwo(tnLMVTValue, z14);
        }
    }

    @NotNull
    EvaluationData evaluate(long experimentId);

    @NotNull
    EvaluationData evaluateAndLog(long experimentId);

    @NotNull
    EvaluationData getEvaluationData(@NotNull TnLMVTValue mvt, boolean shouldReport);

    boolean isControl(@NotNull TnLMVTValue mvt, boolean shouldReport);

    boolean isVariant(@NotNull TnLMVTValue mvt, boolean shouldReport);

    boolean isVariantNth(@NotNull TnLMVTValue mvt, int variantNumber, boolean shouldReport);

    boolean isVariantOne(@NotNull TnLMVTValue mvt, boolean shouldReport);

    boolean isVariantTwo(@NotNull TnLMVTValue mvt, boolean shouldReport);

    void report(@NotNull TnLMVTValue mvt);
}
