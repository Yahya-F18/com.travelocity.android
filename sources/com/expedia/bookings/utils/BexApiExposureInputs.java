package com.expedia.bookings.utils;

import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ExposureInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: BexApiExposureInputs.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\n\u0010\u0010J\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\n\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/utils/BexApiExposureInputs;", "", "", "Lmd0/lw0;", "getExposureInputs", "()Ljava/util/List;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTest;", "abTest", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "createAbTestOverride", "(Lcom/expedia/bookings/platformfeatures/abacus/ABTest;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;)Lmd0/lw0;", "", "abTestKey", "", "bucketed", "(Ljava/lang/String;Z)Lmd0/lw0;", "", "bucket", "(Ljava/lang/String;I)Lmd0/lw0;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface BexApiExposureInputs {
    @NotNull
    ExposureInput createAbTestOverride(@NotNull ABTest abTest, @NotNull ABTestEvaluator abTestEvaluator);

    @NotNull
    ExposureInput createAbTestOverride(@NotNull String abTestKey, int bucket);

    @NotNull
    ExposureInput createAbTestOverride(@NotNull String abTestKey, boolean bucketed);

    @NotNull
    List<ExposureInput> getExposureInputs();

    /* compiled from: BexApiExposureInputs.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        @NotNull
        public static ExposureInput createAbTestOverride(@NotNull BexApiExposureInputs bexApiExposureInputs, @NotNull ABTest abTest, @NotNull ABTestEvaluator abTestEvaluator) {
            Intrinsics.checkNotNullParameter(abTest, "abTest");
            Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
            return bexApiExposureInputs.createAbTestOverride(String.valueOf(abTest.getKey()), abTestEvaluator.isVariant1(abTest));
        }

        @NotNull
        public static ExposureInput createAbTestOverride(@NotNull BexApiExposureInputs bexApiExposureInputs, @NotNull String abTestKey, boolean z14) {
            Intrinsics.checkNotNullParameter(abTestKey, "abTestKey");
            return new ExposureInput(z14 ? 1 : 0, abTestKey);
        }

        @NotNull
        public static ExposureInput createAbTestOverride(@NotNull BexApiExposureInputs bexApiExposureInputs, @NotNull String abTestKey, int i14) {
            Intrinsics.checkNotNullParameter(abTestKey, "abTestKey");
            return new ExposureInput(i14, abTestKey);
        }
    }
}
