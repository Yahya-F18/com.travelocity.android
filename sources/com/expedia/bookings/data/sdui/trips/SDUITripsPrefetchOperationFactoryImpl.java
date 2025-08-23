package com.expedia.bookings.data.sdui.trips;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsPrefetchOperation;
import s30.TripsPrefetchTripItemDetails;
import s30.TripsPrefetchTripOverview;

/* compiled from: SDUITripsPrefetchOperationFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchOperationFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchOperationFactory;", "<init>", "()V", "Ls30/ki;", "prefetchOperation", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchOperation;", "create", "(Ls30/ki;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchOperation;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsPrefetchOperationFactoryImpl implements SDUITripsPrefetchOperationFactory {
    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsPrefetchOperationFactory
    public SDUITripsPrefetchOperation create(@NotNull TripsPrefetchOperation prefetchOperation) {
        Intrinsics.checkNotNullParameter(prefetchOperation, "prefetchOperation");
        TripsPrefetchTripOverview tripsPrefetchTripOverview = prefetchOperation.getTripsPrefetchTripOverview();
        TripsPrefetchTripItemDetails tripsPrefetchTripItemDetails = prefetchOperation.getTripsPrefetchTripItemDetails();
        if (tripsPrefetchTripOverview != null) {
            return new SDUITripsPrefetchTripOverview(new SDUITripOverviewItem(tripsPrefetchTripOverview.getOverview().getTripViewId(), tripsPrefetchTripOverview.getOverview().getFilter(), (String) null, (List) null, 8, (DefaultConstructorMarker) null));
        }
        if (tripsPrefetchTripItemDetails == null) {
            return null;
        }
        TripsPrefetchTripItemDetails.Item item = tripsPrefetchTripItemDetails.getItem();
        return new SDUITripsPrefetchTripItemDetails(new SDUITripItem(item.getTripItemId(), item.getTripViewId(), item.getFilter(), (SDUITripEntity) null, (List) null, 24, (DefaultConstructorMarker) null));
    }
}
