package com.expedia.bookings.storefront.trips;

import com.expedia.bookings.androidcommon.action.NavigateToTripPlanningAction;
import com.expedia.bookings.androidcommon.sharedui.TripsFullBleedImageCardItem;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expedia.bookings.sdui.SearchedTrip;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningFullBleedImageItemFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/storefront/trips/TripPlanningFullBleedImageItemFactoryImpl;", "Lcom/expedia/bookings/storefront/trips/TripPlanningFullBleedImageItemFactory;", "<init>", "()V", "fullBleedImageCard", "Lcom/expedia/bookings/androidcommon/sharedui/TripsFullBleedImageCardItem;", "searchedTrip", "Lcom/expedia/bookings/sdui/SearchedTrip;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripPlanningFullBleedImageItemFactoryImpl implements TripPlanningFullBleedImageItemFactory {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.storefront.trips.TripPlanningFullBleedImageItemFactory
    @NotNull
    public TripsFullBleedImageCardItem fullBleedImageCard(@NotNull SearchedTrip searchedTrip) {
        Intrinsics.checkNotNullParameter(searchedTrip, "searchedTrip");
        String tripName = searchedTrip.getTripName();
        String displayDateRange = searchedTrip.getDisplayDateRange();
        String imageUrl = searchedTrip.getImageUrl();
        if (imageUrl == null) {
            imageUrl = "";
        }
        return new TripsFullBleedImageCardItem(tripName, displayDateRange, null, imageUrl, C41063f.m123527n(), new NavigateToTripPlanningAction(searchedTrip.getTripName(), searchedTrip.getGaiaId(), searchedTrip.getStartDate(), searchedTrip.getEndDate(), searchedTrip.getRegionType(), new SDUIAnalytics("App Landing", "App.LS.Trip.Planning", (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null)), 4, null);
    }
}
