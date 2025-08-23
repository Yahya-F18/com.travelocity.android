package com.expedia.destination.utils;

import bz1.TCEInputEstimatePayload;
import com.expedia.bookings.services.destination.TripCostEstimatorQueryParams;
import com.expedia.destination.navigation.ScreenKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripCostEstimatorHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/destination/utils/TripCostEstimatorHelper;", "", "", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "Lcom/expedia/bookings/services/destination/TripCostEstimatorQueryParams;", "generateTripCostEstimatorQueryParams", "(Ljava/lang/String;)Lcom/expedia/bookings/services/destination/TripCostEstimatorQueryParams;", "Lbz1/z;", "payload", "(Lbz1/z;)Lcom/expedia/bookings/services/destination/TripCostEstimatorQueryParams;", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface TripCostEstimatorHelper {
    @NotNull
    TripCostEstimatorQueryParams generateTripCostEstimatorQueryParams(@NotNull TCEInputEstimatePayload payload);

    @NotNull
    TripCostEstimatorQueryParams generateTripCostEstimatorQueryParams(@NotNull String placeId);
}
