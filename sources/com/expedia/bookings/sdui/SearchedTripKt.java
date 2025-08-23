package com.expedia.bookings.sdui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchedTrip.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0002*\u00020\u0001¨\u0006\u0004"}, m122960d2 = {"toSharedSearchedTrip", "Lcom/expedia/bookings/androidcommon/navigation/SearchedTrip;", "Lcom/expedia/bookings/sdui/SearchedTrip;", "toSearchedTrip", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SearchedTripKt {
    @NotNull
    public static final SearchedTrip toSearchedTrip(@NotNull com.expedia.bookings.androidcommon.navigation.SearchedTrip searchedTrip) {
        Intrinsics.checkNotNullParameter(searchedTrip, "<this>");
        return new SearchedTrip(searchedTrip.getTripName(), searchedTrip.getDisplayDateRange(), searchedTrip.getImageUrl(), searchedTrip.getImageContentDescription(), searchedTrip.getStartDate(), searchedTrip.getEndDate(), searchedTrip.getGaiaId(), searchedTrip.getRegionType());
    }

    @NotNull
    public static final com.expedia.bookings.androidcommon.navigation.SearchedTrip toSharedSearchedTrip(@NotNull SearchedTrip searchedTrip) {
        Intrinsics.checkNotNullParameter(searchedTrip, "<this>");
        return new com.expedia.bookings.androidcommon.navigation.SearchedTrip(searchedTrip.getTripName(), searchedTrip.getDisplayDateRange(), searchedTrip.getImageUrl(), searchedTrip.getImageContentDescription(), searchedTrip.getStartDate(), searchedTrip.getEndDate(), searchedTrip.getGaiaId(), searchedTrip.getRegionType());
    }
}
