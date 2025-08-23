package p90;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripItemPrice.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001a\u001e\"B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lp90/a;", "Lma/m0;", "", "__typename", "Lp90/a$b;", "onTripsUIItemSimplePrice", "Lp90/a$c;", "onTripsUIItemUnavailablePrice", "Lp90/a$a;", "onTripsUIItemEnrichedPrice", "<init>", "(Ljava/lang/String;Lp90/a$b;Lp90/a$c;Lp90/a$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lp90/a$b;", "b", "()Lp90/a$b;", PhoneLaunchActivity.TAG, "Lp90/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lp90/a$c;", "g", "Lp90/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lp90/a$a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p90.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripItemPrice implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnTripsUIItemSimplePrice onTripsUIItemSimplePrice;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnTripsUIItemUnavailablePrice onTripsUIItemUnavailablePrice;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OnTripsUIItemEnrichedPrice onTripsUIItemEnrichedPrice;

    /* compiled from: TripItemPrice.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp90/a$a;", "", "", "__typename", "Lp90/q;", "tripsItemEnrichedPrice", "<init>", "(Ljava/lang/String;Lp90/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp90/q;", "()Lp90/q;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p90.a$a, reason: from toString */
    public static final /* data */ class OnTripsUIItemEnrichedPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsItemEnrichedPrice tripsItemEnrichedPrice;

        public OnTripsUIItemEnrichedPrice(@NotNull String __typename, @NotNull TripsItemEnrichedPrice tripsItemEnrichedPrice) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsItemEnrichedPrice, "tripsItemEnrichedPrice");
            this.__typename = __typename;
            this.tripsItemEnrichedPrice = tripsItemEnrichedPrice;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsItemEnrichedPrice getTripsItemEnrichedPrice() {
            return this.tripsItemEnrichedPrice;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnTripsUIItemEnrichedPrice)) {
                return false;
            }
            OnTripsUIItemEnrichedPrice onTripsUIItemEnrichedPrice = (OnTripsUIItemEnrichedPrice) other;
            return Intrinsics.m123810e(this.__typename, onTripsUIItemEnrichedPrice.__typename) && Intrinsics.m123810e(this.tripsItemEnrichedPrice, onTripsUIItemEnrichedPrice.tripsItemEnrichedPrice);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsItemEnrichedPrice.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnTripsUIItemEnrichedPrice(__typename=" + this.__typename + ", tripsItemEnrichedPrice=" + this.tripsItemEnrichedPrice + ")";
        }
    }

    /* compiled from: TripItemPrice.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp90/a$b;", "", "", "__typename", "Lp90/j;", "tripItemSimplePrice", "<init>", "(Ljava/lang/String;Lp90/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp90/j;", "()Lp90/j;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p90.a$b, reason: from toString */
    public static final /* data */ class OnTripsUIItemSimplePrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripItemSimplePrice tripItemSimplePrice;

        public OnTripsUIItemSimplePrice(@NotNull String __typename, @NotNull TripItemSimplePrice tripItemSimplePrice) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripItemSimplePrice, "tripItemSimplePrice");
            this.__typename = __typename;
            this.tripItemSimplePrice = tripItemSimplePrice;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripItemSimplePrice getTripItemSimplePrice() {
            return this.tripItemSimplePrice;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnTripsUIItemSimplePrice)) {
                return false;
            }
            OnTripsUIItemSimplePrice onTripsUIItemSimplePrice = (OnTripsUIItemSimplePrice) other;
            return Intrinsics.m123810e(this.__typename, onTripsUIItemSimplePrice.__typename) && Intrinsics.m123810e(this.tripItemSimplePrice, onTripsUIItemSimplePrice.tripItemSimplePrice);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripItemSimplePrice.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnTripsUIItemSimplePrice(__typename=" + this.__typename + ", tripItemSimplePrice=" + this.tripItemSimplePrice + ")";
        }
    }

    /* compiled from: TripItemPrice.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp90/a$c;", "", "", "__typename", "Lp90/m;", "tripItemUnavailablePrice", "<init>", "(Ljava/lang/String;Lp90/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp90/m;", "()Lp90/m;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p90.a$c, reason: from toString */
    public static final /* data */ class OnTripsUIItemUnavailablePrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripItemUnavailablePrice tripItemUnavailablePrice;

        public OnTripsUIItemUnavailablePrice(@NotNull String __typename, @NotNull TripItemUnavailablePrice tripItemUnavailablePrice) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripItemUnavailablePrice, "tripItemUnavailablePrice");
            this.__typename = __typename;
            this.tripItemUnavailablePrice = tripItemUnavailablePrice;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripItemUnavailablePrice getTripItemUnavailablePrice() {
            return this.tripItemUnavailablePrice;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnTripsUIItemUnavailablePrice)) {
                return false;
            }
            OnTripsUIItemUnavailablePrice onTripsUIItemUnavailablePrice = (OnTripsUIItemUnavailablePrice) other;
            return Intrinsics.m123810e(this.__typename, onTripsUIItemUnavailablePrice.__typename) && Intrinsics.m123810e(this.tripItemUnavailablePrice, onTripsUIItemUnavailablePrice.tripItemUnavailablePrice);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripItemUnavailablePrice.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnTripsUIItemUnavailablePrice(__typename=" + this.__typename + ", tripItemUnavailablePrice=" + this.tripItemUnavailablePrice + ")";
        }
    }

    public TripItemPrice(@NotNull String __typename, OnTripsUIItemSimplePrice onTripsUIItemSimplePrice, OnTripsUIItemUnavailablePrice onTripsUIItemUnavailablePrice, OnTripsUIItemEnrichedPrice onTripsUIItemEnrichedPrice) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onTripsUIItemSimplePrice = onTripsUIItemSimplePrice;
        this.onTripsUIItemUnavailablePrice = onTripsUIItemUnavailablePrice;
        this.onTripsUIItemEnrichedPrice = onTripsUIItemEnrichedPrice;
    }

    /* renamed from: a, reason: from getter */
    public final OnTripsUIItemEnrichedPrice getOnTripsUIItemEnrichedPrice() {
        return this.onTripsUIItemEnrichedPrice;
    }

    /* renamed from: b, reason: from getter */
    public final OnTripsUIItemSimplePrice getOnTripsUIItemSimplePrice() {
        return this.onTripsUIItemSimplePrice;
    }

    /* renamed from: c, reason: from getter */
    public final OnTripsUIItemUnavailablePrice getOnTripsUIItemUnavailablePrice() {
        return this.onTripsUIItemUnavailablePrice;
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
        if (!(other instanceof TripItemPrice)) {
            return false;
        }
        TripItemPrice tripItemPrice = (TripItemPrice) other;
        return Intrinsics.m123810e(this.__typename, tripItemPrice.__typename) && Intrinsics.m123810e(this.onTripsUIItemSimplePrice, tripItemPrice.onTripsUIItemSimplePrice) && Intrinsics.m123810e(this.onTripsUIItemUnavailablePrice, tripItemPrice.onTripsUIItemUnavailablePrice) && Intrinsics.m123810e(this.onTripsUIItemEnrichedPrice, tripItemPrice.onTripsUIItemEnrichedPrice);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnTripsUIItemSimplePrice onTripsUIItemSimplePrice = this.onTripsUIItemSimplePrice;
        int iHashCode2 = (iHashCode + (onTripsUIItemSimplePrice == null ? 0 : onTripsUIItemSimplePrice.hashCode())) * 31;
        OnTripsUIItemUnavailablePrice onTripsUIItemUnavailablePrice = this.onTripsUIItemUnavailablePrice;
        int iHashCode3 = (iHashCode2 + (onTripsUIItemUnavailablePrice == null ? 0 : onTripsUIItemUnavailablePrice.hashCode())) * 31;
        OnTripsUIItemEnrichedPrice onTripsUIItemEnrichedPrice = this.onTripsUIItemEnrichedPrice;
        return iHashCode3 + (onTripsUIItemEnrichedPrice != null ? onTripsUIItemEnrichedPrice.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripItemPrice(__typename=" + this.__typename + ", onTripsUIItemSimplePrice=" + this.onTripsUIItemSimplePrice + ", onTripsUIItemUnavailablePrice=" + this.onTripsUIItemUnavailablePrice + ", onTripsUIItemEnrichedPrice=" + this.onTripsUIItemEnrichedPrice + ")";
    }
}
