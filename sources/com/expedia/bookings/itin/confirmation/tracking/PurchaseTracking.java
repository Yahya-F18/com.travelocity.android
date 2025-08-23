package com.expedia.bookings.itin.confirmation.tracking;

import com.expedia.bookings.itin.tripstore.data.Itin;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PurchaseTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/tracking/PurchaseTracking;", "", "trackHotelConfirmation", "", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "trackFlightConfirmation", "trackLxConfirmation", "trackBundleConfirmation", "trackCarConfirmation", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface PurchaseTracking {
    void trackBundleConfirmation(@NotNull Itin itin);

    void trackCarConfirmation(@NotNull Itin itin);

    void trackFlightConfirmation(@NotNull Itin itin);

    void trackHotelConfirmation(@NotNull Itin itin);

    void trackLxConfirmation(@NotNull Itin itin);
}
