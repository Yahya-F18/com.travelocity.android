package com.expedia.flights.error.dagger;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.flights.error.tracking.FlightsErrorTracking;
import com.expedia.flights.error.tracking.FlightsErrorTrackingImpl;
import com.expedia.flights.shared.statemanagers.ErrorFetcher;
import com.expedia.flights.shared.tracking.ExtensionUtil;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsErrorModule.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/flights/error/dagger/FlightsErrorModule;", "", "<init>", "()V", "provideFlightsErrorTracking", "Lcom/expedia/flights/error/tracking/FlightsErrorTracking;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "errorFetcher", "Lcom/expedia/flights/shared/statemanagers/ErrorFetcher;", "flightsPageIdentityProvider", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "parentViewProvider", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "extensionUtil", "Lcom/expedia/flights/shared/tracking/ExtensionUtil;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsErrorModule {
    public static final int $stable = 0;

    @FlightsErrorScope
    @NotNull
    public final FlightsErrorTracking provideFlightsErrorTracking(@NotNull UISPrimeTracking uisPrimeTracking, @NotNull ErrorFetcher errorFetcher, @NotNull FlightsPageIdentityProvider flightsPageIdentityProvider, @NotNull ParentViewProvider parentViewProvider, @NotNull ExtensionUtil extensionUtil) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(errorFetcher, "errorFetcher");
        Intrinsics.checkNotNullParameter(flightsPageIdentityProvider, "flightsPageIdentityProvider");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(extensionUtil, "extensionUtil");
        return new FlightsErrorTrackingImpl(uisPrimeTracking, errorFetcher, flightsPageIdentityProvider, parentViewProvider, extensionUtil);
    }
}
