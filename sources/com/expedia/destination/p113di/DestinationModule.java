package com.expedia.destination.p113di;

import com.expedia.destination.utils.PropertyRecommendationsHelper;
import com.expedia.destination.utils.PropertyRecommendationsHelperImpl;
import com.expedia.destination.utils.TripCostEstimatorHelper;
import com.expedia.destination.utils.TripCostEstimatorHelperImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationModule.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0007¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/destination/di/DestinationModule;", "", "<init>", "()V", "providePropertyRecommendationsHelper", "Lcom/expedia/destination/utils/PropertyRecommendationsHelper;", "impl", "Lcom/expedia/destination/utils/PropertyRecommendationsHelperImpl;", "tripCostEstimatorHelper", "Lcom/expedia/destination/utils/TripCostEstimatorHelper;", "Lcom/expedia/destination/utils/TripCostEstimatorHelperImpl;", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DestinationModule {
    public static final int $stable = 0;

    @NotNull
    public static final DestinationModule INSTANCE = new DestinationModule();

    private DestinationModule() {
    }

    @NotNull
    public final PropertyRecommendationsHelper providePropertyRecommendationsHelper(@NotNull PropertyRecommendationsHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final TripCostEstimatorHelper tripCostEstimatorHelper(@NotNull TripCostEstimatorHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
