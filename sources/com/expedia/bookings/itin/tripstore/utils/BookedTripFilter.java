package com.expedia.bookings.itin.tripstore.utils;

import com.expedia.bookings.itin.tripstore.data.TripFolder;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookedTripFilter.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/BookedTripFilter;", "", "filterCurrentOrUpcomingTripFolders", "", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "folders", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface BookedTripFilter {
    @NotNull
    List<TripFolder> filterCurrentOrUpcomingTripFolders(@NotNull List<TripFolder> folders);
}
