package com.expedia.bookings.sdui;

import android.view.View;
import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import com.expedia.trips.common.navigation.TripsNavigationActionExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w23.InterfaceC78782d;
import wt2.InterfaceC80868c;

/* compiled from: TripItemCustomerSupportViewModel.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J0\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0013J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b$\u0010\u0013¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripItemCustomerSupportViewModel;", "Lw23/d;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "tripsActionHandler", "", "tripItemId", "tripViewId", "<init>", "(Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/View;", "view", "Lwt2/c;", "navAction", "", "onClick", "(Landroid/view/View;Lwt2/c;)V", "component1", "()Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/sdui/TripItemCustomerSupportViewModel;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "getTripsActionHandler", "Ljava/lang/String;", "getTripItemId", "getTripViewId", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripItemCustomerSupportViewModel implements InterfaceC78782d {
    public static final int $stable = 8;
    private final String tripItemId;

    @NotNull
    private final String tripViewId;

    @NotNull
    private final TripsActionHandler tripsActionHandler;

    public TripItemCustomerSupportViewModel(@NotNull TripsActionHandler tripsActionHandler, String str, @NotNull String tripViewId) {
        Intrinsics.checkNotNullParameter(tripsActionHandler, "tripsActionHandler");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        this.tripsActionHandler = tripsActionHandler;
        this.tripItemId = str;
        this.tripViewId = tripViewId;
    }

    public static /* synthetic */ TripItemCustomerSupportViewModel copy$default(TripItemCustomerSupportViewModel tripItemCustomerSupportViewModel, TripsActionHandler tripsActionHandler, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            tripsActionHandler = tripItemCustomerSupportViewModel.tripsActionHandler;
        }
        if ((i14 & 2) != 0) {
            str = tripItemCustomerSupportViewModel.tripItemId;
        }
        if ((i14 & 4) != 0) {
            str2 = tripItemCustomerSupportViewModel.tripViewId;
        }
        return tripItemCustomerSupportViewModel.copy(tripsActionHandler, str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final TripsActionHandler getTripsActionHandler() {
        return this.tripsActionHandler;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    @NotNull
    public final TripItemCustomerSupportViewModel copy(@NotNull TripsActionHandler tripsActionHandler, String tripItemId, @NotNull String tripViewId) {
        Intrinsics.checkNotNullParameter(tripsActionHandler, "tripsActionHandler");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        return new TripItemCustomerSupportViewModel(tripsActionHandler, tripItemId, tripViewId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripItemCustomerSupportViewModel)) {
            return false;
        }
        TripItemCustomerSupportViewModel tripItemCustomerSupportViewModel = (TripItemCustomerSupportViewModel) other;
        return Intrinsics.m123810e(this.tripsActionHandler, tripItemCustomerSupportViewModel.tripsActionHandler) && Intrinsics.m123810e(this.tripItemId, tripItemCustomerSupportViewModel.tripItemId) && Intrinsics.m123810e(this.tripViewId, tripItemCustomerSupportViewModel.tripViewId);
    }

    public String getTripItemId() {
        return this.tripItemId;
    }

    @NotNull
    public String getTripViewId() {
        return this.tripViewId;
    }

    @NotNull
    public final TripsActionHandler getTripsActionHandler() {
        return this.tripsActionHandler;
    }

    public int hashCode() {
        int iHashCode = this.tripsActionHandler.hashCode() * 31;
        String str = this.tripItemId;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.tripViewId.hashCode();
    }

    public void onClick(@NotNull View view, @NotNull InterfaceC80868c navAction) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        this.tripsActionHandler.onClick(view, TripsNavigationActionExtensionsKt.toTripAction(navAction), null, Boolean.TRUE);
    }

    @NotNull
    public String toString() {
        return "TripItemCustomerSupportViewModel(tripsActionHandler=" + this.tripsActionHandler + ", tripItemId=" + this.tripItemId + ", tripViewId=" + this.tripViewId + ")";
    }
}
