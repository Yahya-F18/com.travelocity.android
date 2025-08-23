package com.expedia.bookings.sdui.p087db.dbo;

import com.expedia.bookings.data.sdui.trips.SDUITripsView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilteredTrips.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/sdui/db/dbo/FilteredTrips;", "", "userId", "", "filter", "tripsView", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;)V", "getUserId", "()Ljava/lang/String;", "getFilter", "getTripsView", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class FilteredTrips {
    public static final int $stable = 8;

    @NotNull
    private final String filter;
    private final SDUITripsView tripsView;

    @NotNull
    private final String userId;

    public FilteredTrips(@NotNull String userId, @NotNull String filter, SDUITripsView sDUITripsView) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.userId = userId;
        this.filter = filter;
        this.tripsView = sDUITripsView;
    }

    public static /* synthetic */ FilteredTrips copy$default(FilteredTrips filteredTrips, String str, String str2, SDUITripsView sDUITripsView, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = filteredTrips.userId;
        }
        if ((i14 & 2) != 0) {
            str2 = filteredTrips.filter;
        }
        if ((i14 & 4) != 0) {
            sDUITripsView = filteredTrips.tripsView;
        }
        return filteredTrips.copy(str, str2, sDUITripsView);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getFilter() {
        return this.filter;
    }

    /* renamed from: component3, reason: from getter */
    public final SDUITripsView getTripsView() {
        return this.tripsView;
    }

    @NotNull
    public final FilteredTrips copy(@NotNull String userId, @NotNull String filter, SDUITripsView tripsView) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(filter, "filter");
        return new FilteredTrips(userId, filter, tripsView);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilteredTrips)) {
            return false;
        }
        FilteredTrips filteredTrips = (FilteredTrips) other;
        return Intrinsics.m123810e(this.userId, filteredTrips.userId) && Intrinsics.m123810e(this.filter, filteredTrips.filter) && Intrinsics.m123810e(this.tripsView, filteredTrips.tripsView);
    }

    @NotNull
    public final String getFilter() {
        return this.filter;
    }

    public final SDUITripsView getTripsView() {
        return this.tripsView;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int iHashCode = ((this.userId.hashCode() * 31) + this.filter.hashCode()) * 31;
        SDUITripsView sDUITripsView = this.tripsView;
        return iHashCode + (sDUITripsView == null ? 0 : sDUITripsView.hashCode());
    }

    @NotNull
    public String toString() {
        return "FilteredTrips(userId=" + this.userId + ", filter=" + this.filter + ", tripsView=" + this.tripsView + ")";
    }
}
