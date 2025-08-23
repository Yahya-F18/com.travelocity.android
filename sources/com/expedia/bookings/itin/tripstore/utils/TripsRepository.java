package com.expedia.bookings.itin.tripstore.utils;

import com.expedia.bookings.androidcommon.itin.ItinSource;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsRepository.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0004H&J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\rH&¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/TripsRepository;", "Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;", "Lcom/expedia/bookings/androidcommon/itin/ItinSource;", "addFolder", "", "folder", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "addItin", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "clearCache", "removeFolder", "folderId", "", "removeItin", "itinId", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TripsRepository extends FolderProvider, ItinSource {
    void addFolder(@NotNull TripFolder folder);

    void addItin(@NotNull Itin itin);

    void clearCache();

    void removeFolder(@NotNull String folderId);

    void removeItin(@NotNull String itinId);
}
