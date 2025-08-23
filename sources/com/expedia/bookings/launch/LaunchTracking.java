package com.expedia.bookings.launch;

import android.location.Location;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchTracking.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J&\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H&¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/launch/LaunchTracking;", "", "trackLaunch", "", "isLocationEnabled", "", "lastLocation", "Landroid/location/Location;", "trackPageLoad", "tripFolders", "", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "hasSearchedTrips", "couponCardDisplayed", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface LaunchTracking {
    void trackLaunch(boolean isLocationEnabled, Location lastLocation);

    void trackPageLoad(@NotNull List<TripFolder> tripFolders, boolean hasSearchedTrips, boolean couponCardDisplayed);
}
