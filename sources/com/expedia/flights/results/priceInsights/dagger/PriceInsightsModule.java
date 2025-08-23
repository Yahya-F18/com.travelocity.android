package com.expedia.flights.results.priceInsights.dagger;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.flights.results.common.presentation.tracking.FlightsTrackingHelper;
import com.expedia.flights.results.dagger.FlightsResultScope;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightsModule.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/results/priceInsights/dagger/PriceInsightsModule;", "", "<init>", "()V", "providesPriceInsightsTrackingHelper", "Lcom/expedia/flights/results/common/presentation/tracking/FlightsTrackingHelper;", "pageIdentityProvider", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "parentViewProvider", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PriceInsightsModule {
    public static final int $stable = 0;

    @NotNull
    public static final PriceInsightsModule INSTANCE = new PriceInsightsModule();

    private PriceInsightsModule() {
    }

    @FlightsResultScope
    @NotNull
    public final FlightsTrackingHelper providesPriceInsightsTrackingHelper(@NotNull FlightsPageIdentityProvider pageIdentityProvider, @NotNull ParentViewProvider parentViewProvider, @NotNull UISPrimeTracking uisPrimeTracking) {
        Intrinsics.checkNotNullParameter(pageIdentityProvider, "pageIdentityProvider");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        return new FlightsTrackingHelper(uisPrimeTracking, parentViewProvider, pageIdentityProvider);
    }
}
