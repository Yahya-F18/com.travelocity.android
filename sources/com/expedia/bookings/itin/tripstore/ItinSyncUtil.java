package com.expedia.bookings.itin.tripstore;

import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinSyncUtil.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J3\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070\tH&¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/ItinSyncUtil;", "", "getTripDetails", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinIdentifier", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "refreshTripDetails", "", "callback", "Lkotlin/Function1;", "Lcom/expedia/bookings/itin/tripstore/TripFoldersResult;", "Lkotlin/ParameterName;", "name", "result", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinSyncUtil {
    Itin getTripDetails(@NotNull ItinIdentifier itinIdentifier);

    void refreshTripDetails(@NotNull ItinIdentifier itinIdentifier, @NotNull Function1<? super TripFoldersResult, Unit> callback);
}
