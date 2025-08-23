package com.expedia.bookings.androidcommon.navigation;

import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsViewArgs.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u001a\u0012\u0010\u0005\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007\u001a\n\u0010\b\u001a\u00020\u0007*\u00020\u0001¨\u0006\t"}, m122960d2 = {"copyWithSegments", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "segments", "", "", "copyIsInModalActivity", "isInModalActivity", "", "isMultipaneSupported", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsViewArgsKt {
    @NotNull
    public static final TripsViewArgs copyIsInModalActivity(@NotNull TripsViewArgs tripsViewArgs, boolean z14) {
        Intrinsics.checkNotNullParameter(tripsViewArgs, "<this>");
        return tripsViewArgs instanceof TripsViewArgs.Trips ? TripsViewArgs.Trips.copy$default((TripsViewArgs.Trips) tripsViewArgs, null, z14, 1, null) : tripsViewArgs;
    }

    @NotNull
    public static final TripsViewArgs copyWithSegments(@NotNull TripsViewArgs tripsViewArgs, @NotNull List<String> segments) {
        Intrinsics.checkNotNullParameter(tripsViewArgs, "<this>");
        Intrinsics.checkNotNullParameter(segments, "segments");
        return tripsViewArgs instanceof TripsViewArgs.Overview ? TripsViewArgs.Overview.copy$default((TripsViewArgs.Overview) tripsViewArgs, null, null, segments, false, null, 27, null) : tripsViewArgs instanceof TripsViewArgs.ItemDetails ? TripsViewArgs.ItemDetails.copy$default((TripsViewArgs.ItemDetails) tripsViewArgs, null, null, segments, false, 11, null) : tripsViewArgs instanceof TripsViewArgs.Trips ? TripsViewArgs.Trips.copy$default((TripsViewArgs.Trips) tripsViewArgs, segments, false, 2, null) : tripsViewArgs;
    }

    public static final boolean isMultipaneSupported(@NotNull TripsViewArgs tripsViewArgs) {
        Intrinsics.checkNotNullParameter(tripsViewArgs, "<this>");
        return (tripsViewArgs instanceof TripsViewArgs.Overview) || (tripsViewArgs instanceof TripsViewArgs.ItemDetails) || (tripsViewArgs instanceof TripsViewArgs.PricingRewards) || (tripsViewArgs instanceof TripsViewArgs.ManageBooking) || (tripsViewArgs instanceof TripsViewArgs.TripItineary) || (tripsViewArgs instanceof TripsViewArgs.TripAssist);
    }
}
