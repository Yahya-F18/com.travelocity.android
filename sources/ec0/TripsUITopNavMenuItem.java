package ec0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUITopNavMenuItem.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lec0/q1;", "Lma/m0;", "", "__typename", "Lec0/c2;", "tripsUITopNavMenuItemPrint", "Lec0/w1;", "tripsUITopNavMenuItemEditTrip", "Lec0/r1;", "tripsUITopNavMenuItemDeleteTrip", "<init>", "(Ljava/lang/String;Lec0/c2;Lec0/w1;Lec0/r1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lec0/c2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lec0/c2;", PhoneLaunchActivity.TAG, "Lec0/w1;", "b", "()Lec0/w1;", "g", "Lec0/r1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lec0/r1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ec0.q1, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUITopNavMenuItem implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripsUITopNavMenuItemPrint tripsUITopNavMenuItemPrint;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsUITopNavMenuItemEditTrip tripsUITopNavMenuItemEditTrip;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TripsUITopNavMenuItemDeleteTrip tripsUITopNavMenuItemDeleteTrip;

    public TripsUITopNavMenuItem(@NotNull String __typename, TripsUITopNavMenuItemPrint c24494c2, TripsUITopNavMenuItemEditTrip c24562w1, TripsUITopNavMenuItemDeleteTrip c24547r1) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.tripsUITopNavMenuItemPrint = c24494c2;
        this.tripsUITopNavMenuItemEditTrip = c24562w1;
        this.tripsUITopNavMenuItemDeleteTrip = c24547r1;
    }

    /* renamed from: a, reason: from getter */
    public final TripsUITopNavMenuItemDeleteTrip getTripsUITopNavMenuItemDeleteTrip() {
        return this.tripsUITopNavMenuItemDeleteTrip;
    }

    /* renamed from: b, reason: from getter */
    public final TripsUITopNavMenuItemEditTrip getTripsUITopNavMenuItemEditTrip() {
        return this.tripsUITopNavMenuItemEditTrip;
    }

    /* renamed from: c, reason: from getter */
    public final TripsUITopNavMenuItemPrint getTripsUITopNavMenuItemPrint() {
        return this.tripsUITopNavMenuItemPrint;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUITopNavMenuItem)) {
            return false;
        }
        TripsUITopNavMenuItem tripsUITopNavMenuItem = (TripsUITopNavMenuItem) other;
        return Intrinsics.m123810e(this.__typename, tripsUITopNavMenuItem.__typename) && Intrinsics.m123810e(this.tripsUITopNavMenuItemPrint, tripsUITopNavMenuItem.tripsUITopNavMenuItemPrint) && Intrinsics.m123810e(this.tripsUITopNavMenuItemEditTrip, tripsUITopNavMenuItem.tripsUITopNavMenuItemEditTrip) && Intrinsics.m123810e(this.tripsUITopNavMenuItemDeleteTrip, tripsUITopNavMenuItem.tripsUITopNavMenuItemDeleteTrip);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        TripsUITopNavMenuItemPrint c24494c2 = this.tripsUITopNavMenuItemPrint;
        int iHashCode2 = (iHashCode + (c24494c2 == null ? 0 : c24494c2.hashCode())) * 31;
        TripsUITopNavMenuItemEditTrip c24562w1 = this.tripsUITopNavMenuItemEditTrip;
        int iHashCode3 = (iHashCode2 + (c24562w1 == null ? 0 : c24562w1.hashCode())) * 31;
        TripsUITopNavMenuItemDeleteTrip c24547r1 = this.tripsUITopNavMenuItemDeleteTrip;
        return iHashCode3 + (c24547r1 != null ? c24547r1.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsUITopNavMenuItem(__typename=" + this.__typename + ", tripsUITopNavMenuItemPrint=" + this.tripsUITopNavMenuItemPrint + ", tripsUITopNavMenuItemEditTrip=" + this.tripsUITopNavMenuItemEditTrip + ", tripsUITopNavMenuItemDeleteTrip=" + this.tripsUITopNavMenuItemDeleteTrip + ")";
    }
}
