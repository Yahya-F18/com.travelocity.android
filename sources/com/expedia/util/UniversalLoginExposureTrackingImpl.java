package com.expedia.util;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalLoginExposureTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/util/UniversalLoginExposureTrackingImpl;", "Lcom/expedia/util/UniversalLoginExposureTracking;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "universalLoginFeatureFilter", "Lcom/expedia/util/UniversalLoginFeatureFilter;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/util/UniversalLoginFeatureFilter;)V", "trackExposure", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class UniversalLoginExposureTrackingImpl implements UniversalLoginExposureTracking {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final UniversalLoginFeatureFilter universalLoginFeatureFilter;

    public UniversalLoginExposureTrackingImpl(@NotNull TnLEvaluator tnLEvaluator, @NotNull UniversalLoginFeatureFilter universalLoginFeatureFilter) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(universalLoginFeatureFilter, "universalLoginFeatureFilter");
        this.tnLEvaluator = tnLEvaluator;
        this.universalLoginFeatureFilter = universalLoginFeatureFilter;
    }

    @Override // com.expedia.util.UniversalLoginExposureTracking
    public void trackExposure() {
        TnLMVTValue eGTNLTestForCurrentBrand = this.universalLoginFeatureFilter.getEGTNLTestForCurrentBrand();
        if (eGTNLTestForCurrentBrand != null) {
            this.tnLEvaluator.report(eGTNLTestForCurrentBrand);
        }
    }
}
