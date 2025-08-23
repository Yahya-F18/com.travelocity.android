package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.tripstore.utils.ITripSyncManager;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDependencies.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/dagger/TripsDependencies;", "", "tripsTracking", "Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;", "tripSyncManager", "Lcom/expedia/bookings/itin/tripstore/utils/ITripSyncManager;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TripsDependencies {
    @NotNull
    ITripSyncManager tripSyncManager();

    @NotNull
    ITripsTracking tripsTracking();
}
