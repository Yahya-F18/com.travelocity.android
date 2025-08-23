package com.expedia.bookings.sdui.p087db.dbo;

import com.expedia.bookings.data.sdui.trips.SDUITripsDrawer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.hz3;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsPlan.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/sdui/db/dbo/TripsPlan;", "", "Lmd0/hz3;", "source", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;", "tripsView", "<init>", "(Lmd0/hz3;Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;)V", "component1", "()Lmd0/hz3;", "component2", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;", "copy", "(Lmd0/hz3;Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;)Lcom/expedia/bookings/sdui/db/dbo/TripsPlan;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/hz3;", "getSource", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;", "getTripsView", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsPlan {
    public static final int $stable = 8;

    @NotNull
    private final hz3 source;

    @NotNull
    private final SDUITripsDrawer tripsView;

    public TripsPlan(@NotNull hz3 source, @NotNull SDUITripsDrawer tripsView) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(tripsView, "tripsView");
        this.source = source;
        this.tripsView = tripsView;
    }

    public static /* synthetic */ TripsPlan copy$default(TripsPlan tripsPlan, hz3 hz3Var, SDUITripsDrawer sDUITripsDrawer, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            hz3Var = tripsPlan.source;
        }
        if ((i14 & 2) != 0) {
            sDUITripsDrawer = tripsPlan.tripsView;
        }
        return tripsPlan.copy(hz3Var, sDUITripsDrawer);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final hz3 getSource() {
        return this.source;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SDUITripsDrawer getTripsView() {
        return this.tripsView;
    }

    @NotNull
    public final TripsPlan copy(@NotNull hz3 source, @NotNull SDUITripsDrawer tripsView) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(tripsView, "tripsView");
        return new TripsPlan(source, tripsView);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsPlan)) {
            return false;
        }
        TripsPlan tripsPlan = (TripsPlan) other;
        return this.source == tripsPlan.source && Intrinsics.m123810e(this.tripsView, tripsPlan.tripsView);
    }

    @NotNull
    public final hz3 getSource() {
        return this.source;
    }

    @NotNull
    public final SDUITripsDrawer getTripsView() {
        return this.tripsView;
    }

    public int hashCode() {
        return (this.source.hashCode() * 31) + this.tripsView.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsPlan(source=" + this.source + ", tripsView=" + this.tripsView + ")";
    }
}
