package com.expedia.bookings.itin.tripstore;

import com.expedia.bookings.itin.tripstore.data.ItinDetailsResponse;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsStorageManager.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0016\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&J\b\u0010\f\u001a\u00020\u0003H&J\u0016\u0010\r\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\nH&¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/TripsStorageManager;", "", "writeAndAddToRepo", "", "folderId", "", "folder", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "storeTripDetailsToLocalStorage", "tripDetails", "", "Lcom/expedia/bookings/itin/tripstore/data/ItinDetailsResponse;", "clearStorage", "writeFoldersToDisk", "folders", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TripsStorageManager {
    void clearStorage();

    void storeTripDetailsToLocalStorage(@NotNull List<ItinDetailsResponse> tripDetails);

    void writeAndAddToRepo(@NotNull String folderId, @NotNull TripFolder folder);

    void writeFoldersToDisk(@NotNull List<TripFolder> folders);
}
