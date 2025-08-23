package com.expedia.offline;

import com.expedia.trips.local.itinbuilder.TripItinBuilderPreferences;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsOfflineDataFetchHandler.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/offline/TripsOfflineDataFetchHandler;", "", "fetchViews", "", "tripsOfflineFetchAction", "Lcom/expedia/offline/TripsOfflineFetchAction;", "(Lcom/expedia/offline/TripsOfflineFetchAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readTripItinBuilderPreferences", "Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences;", "tripId", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface TripsOfflineDataFetchHandler {
    Object fetchViews(@NotNull TripsOfflineFetchAction tripsOfflineFetchAction, @NotNull Continuation<? super Unit> continuation);

    TripItinBuilderPreferences readTripItinBuilderPreferences(@NotNull String tripId);
}
