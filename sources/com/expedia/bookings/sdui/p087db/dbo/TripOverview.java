package com.expedia.bookings.sdui.p087db.dbo;

import com.expedia.bookings.data.sdui.trips.SDUITripsView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripOverview.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/sdui/db/dbo/TripOverview;", "", "userId", "", "tripViewId", "segments", "", "tripsView", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;)V", "getUserId", "()Ljava/lang/String;", "getTripViewId", "getSegments", "()Ljava/util/List;", "getTripsView", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripOverview {
    public static final int $stable = 8;

    @NotNull
    private final List<String> segments;

    @NotNull
    private final String tripViewId;
    private final SDUITripsView tripsView;

    @NotNull
    private final String userId;

    public TripOverview(@NotNull String userId, @NotNull String tripViewId, @NotNull List<String> segments, SDUITripsView sDUITripsView) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(segments, "segments");
        this.userId = userId;
        this.tripViewId = tripViewId;
        this.segments = segments;
        this.tripsView = sDUITripsView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripOverview copy$default(TripOverview tripOverview, String str, String str2, List list, SDUITripsView sDUITripsView, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripOverview.userId;
        }
        if ((i14 & 2) != 0) {
            str2 = tripOverview.tripViewId;
        }
        if ((i14 & 4) != 0) {
            list = tripOverview.segments;
        }
        if ((i14 & 8) != 0) {
            sDUITripsView = tripOverview.tripsView;
        }
        return tripOverview.copy(str, str2, list, sDUITripsView);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    @NotNull
    public final List<String> component3() {
        return this.segments;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUITripsView getTripsView() {
        return this.tripsView;
    }

    @NotNull
    public final TripOverview copy(@NotNull String userId, @NotNull String tripViewId, @NotNull List<String> segments, SDUITripsView tripsView) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(segments, "segments");
        return new TripOverview(userId, tripViewId, segments, tripsView);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripOverview)) {
            return false;
        }
        TripOverview tripOverview = (TripOverview) other;
        return Intrinsics.m123810e(this.userId, tripOverview.userId) && Intrinsics.m123810e(this.tripViewId, tripOverview.tripViewId) && Intrinsics.m123810e(this.segments, tripOverview.segments) && Intrinsics.m123810e(this.tripsView, tripOverview.tripsView);
    }

    @NotNull
    public final List<String> getSegments() {
        return this.segments;
    }

    @NotNull
    public final String getTripViewId() {
        return this.tripViewId;
    }

    public final SDUITripsView getTripsView() {
        return this.tripsView;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int iHashCode = ((((this.userId.hashCode() * 31) + this.tripViewId.hashCode()) * 31) + this.segments.hashCode()) * 31;
        SDUITripsView sDUITripsView = this.tripsView;
        return iHashCode + (sDUITripsView == null ? 0 : sDUITripsView.hashCode());
    }

    @NotNull
    public String toString() {
        return "TripOverview(userId=" + this.userId + ", tripViewId=" + this.tripViewId + ", segments=" + this.segments + ", tripsView=" + this.tripsView + ")";
    }
}
