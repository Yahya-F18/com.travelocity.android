package com.expedia.packages.shared;

import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.packages.data.PackagesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesPageNameProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, m122960d2 = {"Lcom/expedia/packages/shared/PackagesPageNameProviderImpl;", "Lcom/expedia/packages/shared/PackagesPageNameProvider;", "<init>", "()V", "getFlightResultsPageName", "", FlightsConstants.LEG_NUMBER, "", "tripType", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "shouldAvoidSuffix", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesPageNameProviderImpl implements PackagesPageNameProvider {
    public static final int $stable = 0;

    @Override // com.expedia.flights.shared.tracking.PageNameProvider
    @NotNull
    public String getFlightResultsPageName(int legNumber, @NotNull FlightSearchParams.TripType tripType, boolean shouldAvoidSuffix) {
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        return legNumber == 0 ? PackagesConstants.PACKAGES_FH_FLIGHT_OUT_PAGE_HEADER : PackagesConstants.PACKAGES_FH_FLIGHT_IN_PAGE_HEADER;
    }
}
