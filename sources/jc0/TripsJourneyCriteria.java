package jc0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.x64;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsJourneyCriteria.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0019\u001d!B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0017\u0010%¨\u0006&"}, m122960d2 = {"Ljc0/c;", "Lma/m0;", "Ljc0/c$a;", "dateRange", "Ljc0/c$b;", "destination", "Ljc0/c$c;", "origin", "Lmd0/x64;", "tripScheduleChangeStatus", "<init>", "(Ljc0/c$a;Ljc0/c$b;Ljc0/c$c;Lmd0/x64;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljc0/c$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljc0/c$a;", "e", "Ljc0/c$b;", "b", "()Ljc0/c$b;", PhoneLaunchActivity.TAG, "Ljc0/c$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljc0/c$c;", "g", "Lmd0/x64;", "()Lmd0/x64;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jc0.c, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsJourneyCriteria implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final DateRange dateRange;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Destination destination;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Origin origin;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final x64 tripScheduleChangeStatus;

    /* compiled from: TripsJourneyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljc0/c$a;", "", "", "__typename", "Ls30/o;", "dateRange", "<init>", "(Ljava/lang/String;Ls30/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/o;", "()Ls30/o;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jc0.c$a, reason: from toString */
    public static final /* data */ class DateRange {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final s30.DateRange dateRange;

        public DateRange(@NotNull String __typename, @NotNull s30.DateRange dateRange) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dateRange, "dateRange");
            this.__typename = __typename;
            this.dateRange = dateRange;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final s30.DateRange getDateRange() {
            return this.dateRange;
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
            if (!(other instanceof DateRange)) {
                return false;
            }
            DateRange dateRange = (DateRange) other;
            return Intrinsics.m123810e(this.__typename, dateRange.__typename) && Intrinsics.m123810e(this.dateRange, dateRange.dateRange);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dateRange.hashCode();
        }

        @NotNull
        public String toString() {
            return "DateRange(__typename=" + this.__typename + ", dateRange=" + this.dateRange + ")";
        }
    }

    /* compiled from: TripsJourneyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljc0/c$b;", "", "", "__typename", "Ljc0/h;", "tripsJourneyCriteriaLocation", "<init>", "(Ljava/lang/String;Ljc0/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljc0/h;", "()Ljc0/h;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jc0.c$b, reason: from toString */
    public static final /* data */ class Destination {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsJourneyCriteriaLocation tripsJourneyCriteriaLocation;

        public Destination(@NotNull String __typename, @NotNull TripsJourneyCriteriaLocation tripsJourneyCriteriaLocation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsJourneyCriteriaLocation, "tripsJourneyCriteriaLocation");
            this.__typename = __typename;
            this.tripsJourneyCriteriaLocation = tripsJourneyCriteriaLocation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsJourneyCriteriaLocation getTripsJourneyCriteriaLocation() {
            return this.tripsJourneyCriteriaLocation;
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
            if (!(other instanceof Destination)) {
                return false;
            }
            Destination destination = (Destination) other;
            return Intrinsics.m123810e(this.__typename, destination.__typename) && Intrinsics.m123810e(this.tripsJourneyCriteriaLocation, destination.tripsJourneyCriteriaLocation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsJourneyCriteriaLocation.hashCode();
        }

        @NotNull
        public String toString() {
            return "Destination(__typename=" + this.__typename + ", tripsJourneyCriteriaLocation=" + this.tripsJourneyCriteriaLocation + ")";
        }
    }

    /* compiled from: TripsJourneyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljc0/c$c;", "", "", "__typename", "Ljc0/h;", "tripsJourneyCriteriaLocation", "<init>", "(Ljava/lang/String;Ljc0/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljc0/h;", "()Ljc0/h;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jc0.c$c, reason: from toString */
    public static final /* data */ class Origin {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsJourneyCriteriaLocation tripsJourneyCriteriaLocation;

        public Origin(@NotNull String __typename, @NotNull TripsJourneyCriteriaLocation tripsJourneyCriteriaLocation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsJourneyCriteriaLocation, "tripsJourneyCriteriaLocation");
            this.__typename = __typename;
            this.tripsJourneyCriteriaLocation = tripsJourneyCriteriaLocation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsJourneyCriteriaLocation getTripsJourneyCriteriaLocation() {
            return this.tripsJourneyCriteriaLocation;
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
            if (!(other instanceof Origin)) {
                return false;
            }
            Origin origin = (Origin) other;
            return Intrinsics.m123810e(this.__typename, origin.__typename) && Intrinsics.m123810e(this.tripsJourneyCriteriaLocation, origin.tripsJourneyCriteriaLocation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsJourneyCriteriaLocation.hashCode();
        }

        @NotNull
        public String toString() {
            return "Origin(__typename=" + this.__typename + ", tripsJourneyCriteriaLocation=" + this.tripsJourneyCriteriaLocation + ")";
        }
    }

    public TripsJourneyCriteria(DateRange dateRange, Destination destination, Origin origin, x64 x64Var) {
        this.dateRange = dateRange;
        this.destination = destination;
        this.origin = origin;
        this.tripScheduleChangeStatus = x64Var;
    }

    /* renamed from: a, reason: from getter */
    public final DateRange getDateRange() {
        return this.dateRange;
    }

    /* renamed from: b, reason: from getter */
    public final Destination getDestination() {
        return this.destination;
    }

    /* renamed from: c, reason: from getter */
    public final Origin getOrigin() {
        return this.origin;
    }

    /* renamed from: d, reason: from getter */
    public final x64 getTripScheduleChangeStatus() {
        return this.tripScheduleChangeStatus;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsJourneyCriteria)) {
            return false;
        }
        TripsJourneyCriteria tripsJourneyCriteria = (TripsJourneyCriteria) other;
        return Intrinsics.m123810e(this.dateRange, tripsJourneyCriteria.dateRange) && Intrinsics.m123810e(this.destination, tripsJourneyCriteria.destination) && Intrinsics.m123810e(this.origin, tripsJourneyCriteria.origin) && this.tripScheduleChangeStatus == tripsJourneyCriteria.tripScheduleChangeStatus;
    }

    public int hashCode() {
        DateRange dateRange = this.dateRange;
        int iHashCode = (dateRange == null ? 0 : dateRange.hashCode()) * 31;
        Destination destination = this.destination;
        int iHashCode2 = (iHashCode + (destination == null ? 0 : destination.hashCode())) * 31;
        Origin origin = this.origin;
        int iHashCode3 = (iHashCode2 + (origin == null ? 0 : origin.hashCode())) * 31;
        x64 x64Var = this.tripScheduleChangeStatus;
        return iHashCode3 + (x64Var != null ? x64Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsJourneyCriteria(dateRange=" + this.dateRange + ", destination=" + this.destination + ", origin=" + this.origin + ", tripScheduleChangeStatus=" + this.tripScheduleChangeStatus + ")";
    }
}
