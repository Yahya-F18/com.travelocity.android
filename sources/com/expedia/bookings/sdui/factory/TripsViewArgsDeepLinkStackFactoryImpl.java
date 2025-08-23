package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.dealdiscovery.navigation.ScreenKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsViewArgsDeepLinkStackFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsViewArgsDeepLinkStackFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsViewArgsDeepLinkStackFactory;", "<init>", "()V", "create", "", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", ScreenKt.DESTINATION_ARG, "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsViewArgsDeepLinkStackFactoryImpl implements TripsViewArgsDeepLinkStackFactory {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.sdui.factory.TripsViewArgsDeepLinkStackFactory
    @NotNull
    public List<TripsViewArgs> create(@NotNull TripsViewArgs destinationArgs) {
        Intrinsics.checkNotNullParameter(destinationArgs, "destinationArgs");
        if (destinationArgs instanceof TripsViewArgs.Trips) {
            return C41063f.m123527n();
        }
        if (destinationArgs instanceof TripsViewArgs.TripsModal) {
            return C41063f.m123527n();
        }
        if (destinationArgs instanceof TripsViewArgs.Filtered) {
            return C41062e.m123518e(destinationArgs);
        }
        if (destinationArgs instanceof TripsViewArgs.UpcomingAndPotential) {
            return C41062e.m123518e(destinationArgs);
        }
        if (destinationArgs instanceof TripsViewArgs.Potential) {
            return C41062e.m123518e(destinationArgs);
        }
        if (destinationArgs instanceof TripsViewArgs.Overview) {
            return C41062e.m123518e(destinationArgs);
        }
        if (destinationArgs instanceof TripsViewArgs.ItemVoucher) {
            TripsViewArgs.ItemVoucher itemVoucher = (TripsViewArgs.ItemVoucher) destinationArgs;
            DefaultConstructorMarker defaultConstructorMarker = null;
            return C41063f.m123530q(new TripsViewArgs.Overview(itemVoucher.getTripViewId(), (String) null, (List) null, false, (Map) null, 30, defaultConstructorMarker), new TripsViewArgs.ItemDetails(itemVoucher.getTripViewId(), itemVoucher.getItemId(), (List) null, false, 12, defaultConstructorMarker), destinationArgs);
        }
        if (destinationArgs instanceof TripsViewArgs.ItemDetails) {
            return C41063f.m123530q(new TripsViewArgs.Overview(((TripsViewArgs.ItemDetails) destinationArgs).getTripViewId(), (String) null, (List) null, false, (Map) null, 30, (DefaultConstructorMarker) null), destinationArgs);
        }
        if (destinationArgs instanceof TripsViewArgs.RideShare) {
            return C41063f.m123530q(new TripsViewArgs.Overview(((TripsViewArgs.RideShare) destinationArgs).getTripViewId(), (String) null, (List) null, false, (Map) null, 30, (DefaultConstructorMarker) null), destinationArgs);
        }
        if (destinationArgs instanceof TripsViewArgs.PricingRewards) {
            TripsViewArgs.PricingRewards pricingRewards = (TripsViewArgs.PricingRewards) destinationArgs;
            DefaultConstructorMarker defaultConstructorMarker2 = null;
            return C41063f.m123530q(new TripsViewArgs.Overview(pricingRewards.getTripViewId(), (String) null, (List) null, false, (Map) null, 30, defaultConstructorMarker2), new TripsViewArgs.ItemDetails(pricingRewards.getTripViewId(), pricingRewards.getItemId(), (List) null, false, 12, defaultConstructorMarker2), destinationArgs);
        }
        if (destinationArgs instanceof TripsViewArgs.ManageBooking) {
            TripsViewArgs.ManageBooking manageBooking = (TripsViewArgs.ManageBooking) destinationArgs;
            DefaultConstructorMarker defaultConstructorMarker3 = null;
            return C41063f.m123530q(new TripsViewArgs.Overview(manageBooking.getTripViewId(), (String) null, (List) null, false, (Map) null, 30, defaultConstructorMarker3), new TripsViewArgs.ItemDetails(manageBooking.getTripViewId(), manageBooking.getItemId(), (List) null, false, 12, defaultConstructorMarker3), destinationArgs);
        }
        if (destinationArgs instanceof TripsViewArgs.ItemEssentialInfo) {
            TripsViewArgs.ItemEssentialInfo itemEssentialInfo = (TripsViewArgs.ItemEssentialInfo) destinationArgs;
            DefaultConstructorMarker defaultConstructorMarker4 = null;
            return C41063f.m123530q(new TripsViewArgs.Overview(itemEssentialInfo.getTripViewId(), (String) null, (List) null, false, (Map) null, 30, defaultConstructorMarker4), new TripsViewArgs.ItemDetails(itemEssentialInfo.getTripViewId(), itemEssentialInfo.getItemId(), (List) null, false, 12, defaultConstructorMarker4), destinationArgs);
        }
        if (destinationArgs instanceof TripsViewArgs.ItemManageGuests) {
            TripsViewArgs.ItemManageGuests itemManageGuests = (TripsViewArgs.ItemManageGuests) destinationArgs;
            return C41063f.m123530q(new TripsViewArgs.Overview(itemManageGuests.getTripViewId(), (String) null, (List) null, false, (Map) null, 30, (DefaultConstructorMarker) null), new TripsViewArgs.ItemManageGuests(itemManageGuests.getTripViewId(), itemManageGuests.getFilter()), destinationArgs);
        }
        if (destinationArgs instanceof TripsViewArgs.Invite) {
            return C41062e.m123518e(destinationArgs);
        }
        if (destinationArgs instanceof TripsViewArgs.SearchBooking) {
            return C41062e.m123518e(destinationArgs);
        }
        if (destinationArgs instanceof TripsViewArgs.SearchBookingResult) {
            return C41062e.m123518e(destinationArgs);
        }
        if (destinationArgs instanceof TripsViewArgs.FindItinNumber) {
            return C41062e.m123518e(destinationArgs);
        }
        if (destinationArgs instanceof TripsViewArgs.FindItinNumberResult) {
            return C41062e.m123518e(destinationArgs);
        }
        if (destinationArgs instanceof TripsViewArgs.PostAncillary) {
            return C41063f.m123527n();
        }
        if (destinationArgs instanceof TripsViewArgs.TripItineary) {
            return C41062e.m123518e(destinationArgs);
        }
        if (destinationArgs instanceof TripsViewArgs.TripAssist) {
            return C41062e.m123518e(destinationArgs);
        }
        if (destinationArgs instanceof TripsViewArgs.TripInviteDrawer) {
            return C41062e.m123518e(destinationArgs);
        }
        throw new NoWhenBranchMatchedException();
    }
}
