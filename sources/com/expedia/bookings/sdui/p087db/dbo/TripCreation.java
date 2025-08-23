package com.expedia.bookings.sdui.p087db.dbo;

import com.expedia.bookings.data.sdui.trips.SDUITripsDrawer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.wq3;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripCreation.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/sdui/db/dbo/TripCreation;", "", "Lmd0/wq3;", "source", "", "userId", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;", "tripsView", "<init>", "(Lmd0/wq3;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;)V", "component1", "()Lmd0/wq3;", "component2", "()Ljava/lang/String;", "component3", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;", "copy", "(Lmd0/wq3;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;)Lcom/expedia/bookings/sdui/db/dbo/TripCreation;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/wq3;", "getSource", "Ljava/lang/String;", "getUserId", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;", "getTripsView", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripCreation {
    public static final int $stable = 8;
    private final wq3 source;
    private final SDUITripsDrawer tripsView;

    @NotNull
    private final String userId;

    public TripCreation(wq3 wq3Var, @NotNull String userId, SDUITripsDrawer sDUITripsDrawer) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.source = wq3Var;
        this.userId = userId;
        this.tripsView = sDUITripsDrawer;
    }

    public static /* synthetic */ TripCreation copy$default(TripCreation tripCreation, wq3 wq3Var, String str, SDUITripsDrawer sDUITripsDrawer, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            wq3Var = tripCreation.source;
        }
        if ((i14 & 2) != 0) {
            str = tripCreation.userId;
        }
        if ((i14 & 4) != 0) {
            sDUITripsDrawer = tripCreation.tripsView;
        }
        return tripCreation.copy(wq3Var, str, sDUITripsDrawer);
    }

    /* renamed from: component1, reason: from getter */
    public final wq3 getSource() {
        return this.source;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* renamed from: component3, reason: from getter */
    public final SDUITripsDrawer getTripsView() {
        return this.tripsView;
    }

    @NotNull
    public final TripCreation copy(wq3 source, @NotNull String userId, SDUITripsDrawer tripsView) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return new TripCreation(source, userId, tripsView);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripCreation)) {
            return false;
        }
        TripCreation tripCreation = (TripCreation) other;
        return this.source == tripCreation.source && Intrinsics.m123810e(this.userId, tripCreation.userId) && Intrinsics.m123810e(this.tripsView, tripCreation.tripsView);
    }

    public final wq3 getSource() {
        return this.source;
    }

    public final SDUITripsDrawer getTripsView() {
        return this.tripsView;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        wq3 wq3Var = this.source;
        int iHashCode = (((wq3Var == null ? 0 : wq3Var.hashCode()) * 31) + this.userId.hashCode()) * 31;
        SDUITripsDrawer sDUITripsDrawer = this.tripsView;
        return iHashCode + (sDUITripsDrawer != null ? sDUITripsDrawer.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripCreation(source=" + this.source + ", userId=" + this.userId + ", tripsView=" + this.tripsView + ")";
    }
}
