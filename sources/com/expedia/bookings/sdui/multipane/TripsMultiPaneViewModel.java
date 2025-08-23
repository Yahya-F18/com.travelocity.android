package com.expedia.bookings.sdui.multipane;

import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.tabletmap.TripData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsMultiPaneViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0003J#\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\u0003R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0013¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/sdui/multipane/TripsMultiPaneViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "closeSecondaryPane", "supportSecondaryPane", "", "tripId", "tripItemId", "setTripsDataForMap", "(Ljava/lang/String;Ljava/lang/String;)V", "", "visible", "setSecondaryPaneAvailability", "(Z)V", "trackInviteToYourTripError", "Law3/s0;", "isMultiPaneApplicableForPage", "()Law3/s0;", "isMultiPaneEnabled", "Lcom/expedia/bookings/tabletmap/TripData;", "getTripData", "tripData", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class TripsMultiPaneViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    public static /* synthetic */ void setTripsDataForMap$default(TripsMultiPaneViewModel tripsMultiPaneViewModel, String str, String str2, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTripsDataForMap");
        }
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        tripsMultiPaneViewModel.setTripsDataForMap(str, str2);
    }

    public abstract void closeSecondaryPane();

    @NotNull
    public abstract InterfaceC5625s0<TripData> getTripData();

    @NotNull
    public abstract InterfaceC5625s0<Boolean> isMultiPaneApplicableForPage();

    @NotNull
    public abstract InterfaceC5625s0<Boolean> isMultiPaneEnabled();

    public abstract void setSecondaryPaneAvailability(boolean visible);

    public abstract void setTripsDataForMap(@NotNull String tripId, String tripItemId);

    public abstract void supportSecondaryPane();

    public abstract void trackInviteToYourTripError();
}
