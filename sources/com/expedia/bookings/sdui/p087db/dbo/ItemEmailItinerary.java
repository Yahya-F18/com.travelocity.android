package com.expedia.bookings.sdui.p087db.dbo;

import com.expedia.bookings.data.sdui.trips.SDUITripsDrawer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItemEmailItinerary.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/sdui/db/dbo/ItemEmailItinerary;", "", "tripViewId", "", "tripItemId", "userId", "tripsView", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;)V", "getTripViewId", "()Ljava/lang/String;", "getTripItemId", "getUserId", "getTripsView", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ItemEmailItinerary {
    public static final int $stable = 8;

    @NotNull
    private final String tripItemId;

    @NotNull
    private final String tripViewId;
    private final SDUITripsDrawer tripsView;

    @NotNull
    private final String userId;

    public ItemEmailItinerary(@NotNull String tripViewId, @NotNull String tripItemId, @NotNull String userId, SDUITripsDrawer sDUITripsDrawer) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.tripViewId = tripViewId;
        this.tripItemId = tripItemId;
        this.userId = userId;
        this.tripsView = sDUITripsDrawer;
    }

    public static /* synthetic */ ItemEmailItinerary copy$default(ItemEmailItinerary itemEmailItinerary, String str, String str2, String str3, SDUITripsDrawer sDUITripsDrawer, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = itemEmailItinerary.tripViewId;
        }
        if ((i14 & 2) != 0) {
            str2 = itemEmailItinerary.tripItemId;
        }
        if ((i14 & 4) != 0) {
            str3 = itemEmailItinerary.userId;
        }
        if ((i14 & 8) != 0) {
            sDUITripsDrawer = itemEmailItinerary.tripsView;
        }
        return itemEmailItinerary.copy(str, str2, str3, sDUITripsDrawer);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUITripsDrawer getTripsView() {
        return this.tripsView;
    }

    @NotNull
    public final ItemEmailItinerary copy(@NotNull String tripViewId, @NotNull String tripItemId, @NotNull String userId, SDUITripsDrawer tripsView) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        return new ItemEmailItinerary(tripViewId, tripItemId, userId, tripsView);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemEmailItinerary)) {
            return false;
        }
        ItemEmailItinerary itemEmailItinerary = (ItemEmailItinerary) other;
        return Intrinsics.m123810e(this.tripViewId, itemEmailItinerary.tripViewId) && Intrinsics.m123810e(this.tripItemId, itemEmailItinerary.tripItemId) && Intrinsics.m123810e(this.userId, itemEmailItinerary.userId) && Intrinsics.m123810e(this.tripsView, itemEmailItinerary.tripsView);
    }

    @NotNull
    public final String getTripItemId() {
        return this.tripItemId;
    }

    @NotNull
    public final String getTripViewId() {
        return this.tripViewId;
    }

    public final SDUITripsDrawer getTripsView() {
        return this.tripsView;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int iHashCode = ((((this.tripViewId.hashCode() * 31) + this.tripItemId.hashCode()) * 31) + this.userId.hashCode()) * 31;
        SDUITripsDrawer sDUITripsDrawer = this.tripsView;
        return iHashCode + (sDUITripsDrawer == null ? 0 : sDUITripsDrawer.hashCode());
    }

    @NotNull
    public String toString() {
        return "ItemEmailItinerary(tripViewId=" + this.tripViewId + ", tripItemId=" + this.tripItemId + ", userId=" + this.userId + ", tripsView=" + this.tripsView + ")";
    }
}
