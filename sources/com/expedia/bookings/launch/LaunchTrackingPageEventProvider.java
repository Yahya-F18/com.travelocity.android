package com.expedia.bookings.launch;

import com.expedia.bookings.itin.tripstore.data.TripFolder;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchTrackingPageEventProvider.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/launch/LaunchTrackingPageEventProvider;", "", "getLaunchTrackingEvents", "", "Lcom/expedia/bookings/launch/PageEvent;", "tripFolders", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "hasSearchedTrips", "", "couponCardDisplayed", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface LaunchTrackingPageEventProvider {
    @NotNull
    List<PageEvent> getLaunchTrackingEvents(@NotNull List<TripFolder> tripFolders, boolean hasSearchedTrips, boolean couponCardDisplayed);
}
