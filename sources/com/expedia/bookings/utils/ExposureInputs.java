package com.expedia.bookings.utils;

import com.expedia.bookings.apollographql.type.ExposureInput;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExposureInputs.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/utils/ExposureInputs;", "", "getExposureInputs", "", "Lcom/expedia/bookings/apollographql/type/ExposureInput;", "createAbTestOverride", "abTest", "Lcom/expedia/bookings/platformfeatures/abacus/ABTest;", "abTestEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestKey", "", "bucketed", "", "bucket", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ExposureInputs {
    @NotNull
    ExposureInput createAbTestOverride(@NotNull ABTest abTest, @NotNull ABTestEvaluator abTestEvaluator);

    @NotNull
    ExposureInput createAbTestOverride(@NotNull String abTestKey, int bucket);

    @NotNull
    ExposureInput createAbTestOverride(@NotNull String abTestKey, boolean bucketed);

    @NotNull
    List<ExposureInput> getExposureInputs();

    /* compiled from: ExposureInputs.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        @NotNull
        public static ExposureInput createAbTestOverride(@NotNull ExposureInputs exposureInputs, @NotNull ABTest abTest, @NotNull ABTestEvaluator abTestEvaluator) {
            Intrinsics.checkNotNullParameter(abTest, "abTest");
            Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
            return exposureInputs.createAbTestOverride(String.valueOf(abTest.getKey()), abTestEvaluator.isVariant1(abTest));
        }

        @NotNull
        public static ExposureInput createAbTestOverride(@NotNull ExposureInputs exposureInputs, @NotNull String abTestKey, boolean z14) {
            Intrinsics.checkNotNullParameter(abTestKey, "abTestKey");
            return new ExposureInput(z14 ? 1 : 0, abTestKey);
        }

        @NotNull
        public static ExposureInput createAbTestOverride(@NotNull ExposureInputs exposureInputs, @NotNull String abTestKey, int i14) {
            Intrinsics.checkNotNullParameter(abTestKey, "abTestKey");
            return new ExposureInput(i14, abTestKey);
        }
    }
}
