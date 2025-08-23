package com.expedia.trips.common.navigation;

import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsViewArgsExtensions.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u001d\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t\".\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u000b\"\u0017\u0010\f\u001a\u0004\u0018\u00010\u0001*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u0001*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m122960d2 = {"destination", "", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Trips;", "getDestination", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Trips;)Ljava/lang/String;", C20314k.a.f69535g, "", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "getTags", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)Ljava/util/List;", "", "(Ljava/util/Map;)Ljava/util/List;", "tripId", "getTripId", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)Ljava/lang/String;", "tripItemId", "getTripItemId", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripsViewArgsExtensionsKt {
    @NotNull
    public static final String getDestination(@NotNull TripsViewArgs.Trips trips) {
        Intrinsics.checkNotNullParameter(trips, "<this>");
        return trips.isInModalActivity() ? "&destination=tripListModal" : "";
    }

    public static final List<String> getTags(@NotNull TripsViewArgs tripsViewArgs) {
        Intrinsics.checkNotNullParameter(tripsViewArgs, "<this>");
        if (tripsViewArgs instanceof TripsViewArgs.Overview) {
            return getTags(((TripsViewArgs.Overview) tripsViewArgs).getDeepLinkQueryParams());
        }
        return null;
    }

    public static final String getTripId(@NotNull TripsViewArgs tripsViewArgs) {
        Intrinsics.checkNotNullParameter(tripsViewArgs, "<this>");
        if (tripsViewArgs instanceof TripsViewArgs.Overview) {
            return ((TripsViewArgs.Overview) tripsViewArgs).getTripViewId();
        }
        if (tripsViewArgs instanceof TripsViewArgs.ItemDetails) {
            return ((TripsViewArgs.ItemDetails) tripsViewArgs).getTripViewId();
        }
        if (tripsViewArgs instanceof TripsViewArgs.TripItineary) {
            return ((TripsViewArgs.TripItineary) tripsViewArgs).getTripViewId();
        }
        if (tripsViewArgs instanceof TripsViewArgs.ManageBooking) {
            return ((TripsViewArgs.ManageBooking) tripsViewArgs).getTripViewId();
        }
        if (tripsViewArgs instanceof TripsViewArgs.PricingRewards) {
            return ((TripsViewArgs.PricingRewards) tripsViewArgs).getTripViewId();
        }
        if (tripsViewArgs instanceof TripsViewArgs.PostAncillary) {
            return ((TripsViewArgs.PostAncillary) tripsViewArgs).getLegacyTripId();
        }
        if (tripsViewArgs instanceof TripsViewArgs.ItemVoucher) {
            return ((TripsViewArgs.ItemVoucher) tripsViewArgs).getTripViewId();
        }
        if (tripsViewArgs instanceof TripsViewArgs.ItemEssentialInfo) {
            return ((TripsViewArgs.ItemEssentialInfo) tripsViewArgs).getTripViewId();
        }
        if (tripsViewArgs instanceof TripsViewArgs.ItemManageGuests) {
            return ((TripsViewArgs.ItemManageGuests) tripsViewArgs).getTripViewId();
        }
        if (tripsViewArgs instanceof TripsViewArgs.TripAssist) {
            return ((TripsViewArgs.TripAssist) tripsViewArgs).getTripViewId();
        }
        return null;
    }

    public static final String getTripItemId(@NotNull TripsViewArgs tripsViewArgs) {
        Intrinsics.checkNotNullParameter(tripsViewArgs, "<this>");
        if (tripsViewArgs instanceof TripsViewArgs.ItemDetails) {
            return ((TripsViewArgs.ItemDetails) tripsViewArgs).getItemId();
        }
        if (tripsViewArgs instanceof TripsViewArgs.ManageBooking) {
            return ((TripsViewArgs.ManageBooking) tripsViewArgs).getItemId();
        }
        if (tripsViewArgs instanceof TripsViewArgs.PricingRewards) {
            return ((TripsViewArgs.PricingRewards) tripsViewArgs).getItemId();
        }
        if (tripsViewArgs instanceof TripsViewArgs.PostAncillary) {
            return ((TripsViewArgs.PostAncillary) tripsViewArgs).getItemId();
        }
        if (tripsViewArgs instanceof TripsViewArgs.ItemVoucher) {
            return ((TripsViewArgs.ItemVoucher) tripsViewArgs).getItemId();
        }
        if (tripsViewArgs instanceof TripsViewArgs.ItemEssentialInfo) {
            return ((TripsViewArgs.ItemEssentialInfo) tripsViewArgs).getItemId();
        }
        return null;
    }

    private static final List<String> getTags(Map<String, String> map) {
        String str = map.get(C20314k.a.f69535g);
        if (str != null) {
            return StringsKt.split$default(str, new String[]{","}, false, 0, 6, null);
        }
        return null;
    }
}
