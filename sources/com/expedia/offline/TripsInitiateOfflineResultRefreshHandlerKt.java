package com.expedia.offline;

import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.offline.models.OfflineTrip;
import com.expedia.offline.models.OfflineTripItem;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: TripsInitiateOfflineResultRefreshHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\"\u0018\u0010\u0005\u001a\u00020\u0006*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"toViewArgs", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemDetails;", "Lcom/expedia/offline/models/OfflineTripItem;", "tripViewId", "", "viewArgs", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;", "Lcom/expedia/offline/models/OfflineTrip;", "getViewArgs", "(Lcom/expedia/offline/models/OfflineTrip;)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripsInitiateOfflineResultRefreshHandlerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final TripsViewArgs.Overview getViewArgs(OfflineTrip offlineTrip) {
        return new TripsViewArgs.Overview(offlineTrip.getTripViewId(), (String) null, (List) null, false, (Map) null, 30, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TripsViewArgs.ItemDetails toViewArgs(OfflineTripItem offlineTripItem, String str) {
        return new TripsViewArgs.ItemDetails(str, offlineTripItem.getTripItemId(), (List) null, false, 12, (DefaultConstructorMarker) null);
    }
}
