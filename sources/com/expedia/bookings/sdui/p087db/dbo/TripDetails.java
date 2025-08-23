package com.expedia.bookings.sdui.p087db.dbo;

import com.expedia.bookings.data.sdui.trips.SDUITripsView;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripDetails.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/sdui/db/dbo/TripDetails;", "", "tripItemId", "", "tripsView", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "pageName", "", "segments", "", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;ILjava/util/List;)V", "getTripItemId", "()Ljava/lang/String;", "getTripsView", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "getPageName", "()I", "getSegments", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripDetails {
    public static final int $stable = 8;
    private final int pageName;

    @NotNull
    private final List<String> segments;

    @NotNull
    private final String tripItemId;
    private final SDUITripsView tripsView;

    public TripDetails(@NotNull String tripItemId, SDUITripsView sDUITripsView, int i14, @NotNull List<String> segments) {
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(segments, "segments");
        this.tripItemId = tripItemId;
        this.tripsView = sDUITripsView;
        this.pageName = i14;
        this.segments = segments;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripDetails copy$default(TripDetails tripDetails, String str, SDUITripsView sDUITripsView, int i14, List list, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = tripDetails.tripItemId;
        }
        if ((i15 & 2) != 0) {
            sDUITripsView = tripDetails.tripsView;
        }
        if ((i15 & 4) != 0) {
            i14 = tripDetails.pageName;
        }
        if ((i15 & 8) != 0) {
            list = tripDetails.segments;
        }
        return tripDetails.copy(str, sDUITripsView, i14, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUITripsView getTripsView() {
        return this.tripsView;
    }

    /* renamed from: component3, reason: from getter */
    public final int getPageName() {
        return this.pageName;
    }

    @NotNull
    public final List<String> component4() {
        return this.segments;
    }

    @NotNull
    public final TripDetails copy(@NotNull String tripItemId, SDUITripsView tripsView, int pageName, @NotNull List<String> segments) {
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(segments, "segments");
        return new TripDetails(tripItemId, tripsView, pageName, segments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripDetails)) {
            return false;
        }
        TripDetails tripDetails = (TripDetails) other;
        return Intrinsics.m123810e(this.tripItemId, tripDetails.tripItemId) && Intrinsics.m123810e(this.tripsView, tripDetails.tripsView) && this.pageName == tripDetails.pageName && Intrinsics.m123810e(this.segments, tripDetails.segments);
    }

    public final int getPageName() {
        return this.pageName;
    }

    @NotNull
    public final List<String> getSegments() {
        return this.segments;
    }

    @NotNull
    public final String getTripItemId() {
        return this.tripItemId;
    }

    public final SDUITripsView getTripsView() {
        return this.tripsView;
    }

    public int hashCode() {
        int iHashCode = this.tripItemId.hashCode() * 31;
        SDUITripsView sDUITripsView = this.tripsView;
        return ((((iHashCode + (sDUITripsView == null ? 0 : sDUITripsView.hashCode())) * 31) + Integer.hashCode(this.pageName)) * 31) + this.segments.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripDetails(tripItemId=" + this.tripItemId + ", tripsView=" + this.tripsView + ", pageName=" + this.pageName + ", segments=" + this.segments + ")";
    }

    public /* synthetic */ TripDetails(String str, SDUITripsView sDUITripsView, int i14, List list, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, sDUITripsView, i14, (i15 & 8) != 0 ? C41063f.m123527n() : list);
    }
}
