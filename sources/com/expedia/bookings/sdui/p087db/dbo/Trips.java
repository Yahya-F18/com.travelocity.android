package com.expedia.bookings.sdui.p087db.dbo;

import com.expedia.bookings.data.sdui.trips.SDUITripsView;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Trips.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/sdui/db/dbo/Trips;", "", "userId", "", "tripsView", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "segments", "", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;Ljava/util/List;)V", "getUserId", "()Ljava/lang/String;", "getTripsView", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "getSegments", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Trips {
    public static final int $stable = 8;

    @NotNull
    private final List<String> segments;
    private final SDUITripsView tripsView;

    @NotNull
    private final String userId;

    public Trips(@NotNull String userId, SDUITripsView sDUITripsView, @NotNull List<String> segments) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(segments, "segments");
        this.userId = userId;
        this.tripsView = sDUITripsView;
        this.segments = segments;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Trips copy$default(Trips trips, String str, SDUITripsView sDUITripsView, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = trips.userId;
        }
        if ((i14 & 2) != 0) {
            sDUITripsView = trips.tripsView;
        }
        if ((i14 & 4) != 0) {
            list = trips.segments;
        }
        return trips.copy(str, sDUITripsView, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUITripsView getTripsView() {
        return this.tripsView;
    }

    @NotNull
    public final List<String> component3() {
        return this.segments;
    }

    @NotNull
    public final Trips copy(@NotNull String userId, SDUITripsView tripsView, @NotNull List<String> segments) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(segments, "segments");
        return new Trips(userId, tripsView, segments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Trips)) {
            return false;
        }
        Trips trips = (Trips) other;
        return Intrinsics.m123810e(this.userId, trips.userId) && Intrinsics.m123810e(this.tripsView, trips.tripsView) && Intrinsics.m123810e(this.segments, trips.segments);
    }

    @NotNull
    public final List<String> getSegments() {
        return this.segments;
    }

    public final SDUITripsView getTripsView() {
        return this.tripsView;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int iHashCode = this.userId.hashCode() * 31;
        SDUITripsView sDUITripsView = this.tripsView;
        return ((iHashCode + (sDUITripsView == null ? 0 : sDUITripsView.hashCode())) * 31) + this.segments.hashCode();
    }

    @NotNull
    public String toString() {
        return "Trips(userId=" + this.userId + ", tripsView=" + this.tripsView + ", segments=" + this.segments + ")";
    }

    public /* synthetic */ Trips(String str, SDUITripsView sDUITripsView, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, sDUITripsView, (i14 & 4) != 0 ? C41063f.m123527n() : list);
    }
}
