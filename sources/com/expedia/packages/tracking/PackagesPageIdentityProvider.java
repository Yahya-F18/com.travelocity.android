package com.expedia.packages.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesPageIdentityProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "getHSRPageIdentity", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "getHISPageIdentity", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackagesPageIdentityProvider extends FlightsPageIdentityProvider {

    /* compiled from: PackagesPageIdentityProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static void setTripType(@NotNull PackagesPageIdentityProvider packagesPageIdentityProvider, @NotNull FlightSearchParams.TripType tripType) {
            Intrinsics.checkNotNullParameter(tripType, "tripType");
            FlightsPageIdentityProvider.DefaultImpls.setTripType(packagesPageIdentityProvider, tripType);
        }
    }

    @NotNull
    UISPrimeData.PageIdentity getHISPageIdentity();

    @NotNull
    UISPrimeData.PageIdentity getHSRPageIdentity();
}
