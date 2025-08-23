package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIInlineNotification;
import com.expedia.bookings.data.sdui.trips.SDUITripsView;
import com.expedia.bookings.sdui.SearchedTrip;
import com.expedia.bookings.sdui.TripsViewItems;
import com.expedia.bookings.utils.raf.ReferFriendItem;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsViewItemsFactory.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001JF\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H&¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsViewItemsFactory;", "", "create", "Lcom/expedia/bookings/sdui/TripsViewItems;", "tripsView", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "fallbackNavIcon", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "inlineNotification", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotification;", "inlineNotificationRafBanner", "Lcom/expedia/bookings/utils/raf/ReferFriendItem;", "searchedTrips", "", "Lcom/expedia/bookings/sdui/SearchedTrip;", "isTripsListingPage", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsViewItemsFactory {
    @NotNull
    TripsViewItems create(SDUITripsView tripsView, DrawableResource.ResIdHolder fallbackNavIcon, SDUIInlineNotification inlineNotification, ReferFriendItem inlineNotificationRafBanner, @NotNull List<SearchedTrip> searchedTrips, boolean isTripsListingPage);
}
