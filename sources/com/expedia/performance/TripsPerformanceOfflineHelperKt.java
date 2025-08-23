package com.expedia.performance;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsPerformanceOfflineHelper.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, m122960d2 = {"getOfflineAppTnL", "Lcom/expedia/bookings/data/tnl/TnLMVTValue;", "Lcom/expedia/performance/TripsPerformanceScreenId;", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripsPerformanceOfflineHelperKt {
    public static final TnLMVTValue getOfflineAppTnL(@NotNull TripsPerformanceScreenId tripsPerformanceScreenId) {
        Intrinsics.checkNotNullParameter(tripsPerformanceScreenId, "<this>");
        String id4 = tripsPerformanceScreenId.getId();
        if (Intrinsics.m123810e(id4, "trip_item_details") || Intrinsics.m123810e(id4, "overview")) {
            return TnLMVTValue.TRIPS_OFFLINE_APP_TO_AND_TID;
        }
        return null;
    }
}
