package com.expedia.destination.utils;

import bz1.TCEInputEstimatePayload;
import com.expedia.bookings.services.destination.TripCostEstimatorQueryParams;
import com.expedia.destination.navigation.ScreenKt;
import cz1.C21009c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.CostEstimatorInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripCostEstimatorHelper.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0007\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/destination/utils/TripCostEstimatorHelperImpl;", "Lcom/expedia/destination/utils/TripCostEstimatorHelper;", "<init>", "()V", "", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "Lcom/expedia/bookings/services/destination/TripCostEstimatorQueryParams;", "generateTripCostEstimatorQueryParams", "(Ljava/lang/String;)Lcom/expedia/bookings/services/destination/TripCostEstimatorQueryParams;", "Lbz1/z;", "payload", "(Lbz1/z;)Lcom/expedia/bookings/services/destination/TripCostEstimatorQueryParams;", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripCostEstimatorHelperImpl implements TripCostEstimatorHelper {
    public static final int $stable = 0;

    @Override // com.expedia.destination.utils.TripCostEstimatorHelper
    @NotNull
    public TripCostEstimatorQueryParams generateTripCostEstimatorQueryParams(@NotNull String placeId) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        return new TripCostEstimatorQueryParams(new CostEstimatorInput(AbstractC46506w0.INSTANCE.m146518b(placeId), null, null, false, null, 0, 0, 0, null, null, 790, null));
    }

    @Override // com.expedia.destination.utils.TripCostEstimatorHelper
    @NotNull
    public TripCostEstimatorQueryParams generateTripCostEstimatorQueryParams(@NotNull TCEInputEstimatePayload payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return new TripCostEstimatorQueryParams(C21009c.m61571e(payload));
    }
}
