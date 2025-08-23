package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.mu3;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsCustomerNotificationOptionalContextJourneyCriteria.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001:\u0006\u001b\u001f\u0019!\u001d#B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u0019\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u001d\u0010*¨\u0006+"}, m122960d2 = {"Ls30/z7;", "Lma/m0;", "Ls30/z7$a;", "dateRange", "Ls30/z7$b;", "destination", "Ls30/z7$d;", "origin", "Lmd0/mu3;", "tripScheduleChangeStatus", "Ls30/z7$f;", "tripsData", "<init>", "(Ls30/z7$a;Ls30/z7$b;Ls30/z7$d;Lmd0/mu3;Ls30/z7$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ls30/z7$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls30/z7$a;", "e", "Ls30/z7$b;", "b", "()Ls30/z7$b;", PhoneLaunchActivity.TAG, "Ls30/z7$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls30/z7$d;", "g", "Lmd0/mu3;", "()Lmd0/mu3;", "h", "Ls30/z7$f;", "()Ls30/z7$f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.z7, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsCustomerNotificationOptionalContextJourneyCriteria implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final DateRange dateRange;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Destination destination;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Origin origin;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final mu3 tripScheduleChangeStatus;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final TripsData tripsData;

    /* compiled from: TripsCustomerNotificationOptionalContextJourneyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ls30/z7$a;", "", "Ls30/z7$e;", "start", "Ls30/z7$c;", "end", "<init>", "(Ls30/z7$e;Ls30/z7$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ls30/z7$e;", "b", "()Ls30/z7$e;", "Ls30/z7$c;", "()Ls30/z7$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.z7$a, reason: from toString */
    public static final /* data */ class DateRange {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Start start;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final End end;

        public DateRange(@NotNull Start start, @NotNull End end) {
            Intrinsics.checkNotNullParameter(start, "start");
            Intrinsics.checkNotNullParameter(end, "end");
            this.start = start;
            this.end = end;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final End getEnd() {
            return this.end;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Start getStart() {
            return this.start;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DateRange)) {
                return false;
            }
            DateRange dateRange = (DateRange) other;
            return Intrinsics.m123810e(this.start, dateRange.start) && Intrinsics.m123810e(this.end, dateRange.end);
        }

        public int hashCode() {
            return (this.start.hashCode() * 31) + this.end.hashCode();
        }

        @NotNull
        public String toString() {
            return "DateRange(start=" + this.start + ", end=" + this.end + ")";
        }
    }

    /* compiled from: TripsCustomerNotificationOptionalContextJourneyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/z7$b;", "", "", "__typename", "Ls30/h8;", "tripsCustomerNotificationOptionalContextJourneyCriteriaLocation", "<init>", "(Ljava/lang/String;Ls30/h8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/h8;", "()Ls30/h8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.z7$b, reason: from toString */
    public static final /* data */ class Destination {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsCustomerNotificationOptionalContextJourneyCriteriaLocation tripsCustomerNotificationOptionalContextJourneyCriteriaLocation;

        public Destination(@NotNull String __typename, @NotNull TripsCustomerNotificationOptionalContextJourneyCriteriaLocation tripsCustomerNotificationOptionalContextJourneyCriteriaLocation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsCustomerNotificationOptionalContextJourneyCriteriaLocation, "tripsCustomerNotificationOptionalContextJourneyCriteriaLocation");
            this.__typename = __typename;
            this.tripsCustomerNotificationOptionalContextJourneyCriteriaLocation = tripsCustomerNotificationOptionalContextJourneyCriteriaLocation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsCustomerNotificationOptionalContextJourneyCriteriaLocation getTripsCustomerNotificationOptionalContextJourneyCriteriaLocation() {
            return this.tripsCustomerNotificationOptionalContextJourneyCriteriaLocation;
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
            return Intrinsics.m123810e(this.__typename, destination.__typename) && Intrinsics.m123810e(this.tripsCustomerNotificationOptionalContextJourneyCriteriaLocation, destination.tripsCustomerNotificationOptionalContextJourneyCriteriaLocation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsCustomerNotificationOptionalContextJourneyCriteriaLocation.hashCode();
        }

        @NotNull
        public String toString() {
            return "Destination(__typename=" + this.__typename + ", tripsCustomerNotificationOptionalContextJourneyCriteriaLocation=" + this.tripsCustomerNotificationOptionalContextJourneyCriteriaLocation + ")";
        }
    }

    /* compiled from: TripsCustomerNotificationOptionalContextJourneyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/z7$c;", "", "", "__typename", "Lke/z;", "date", "<init>", "(Ljava/lang/String;Lke/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/z;", "()Lke/z;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.z7$c, reason: from toString */
    public static final /* data */ class End {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Date date;

        public End(@NotNull String __typename, @NotNull Date date) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(date, "date");
            this.__typename = __typename;
            this.date = date;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Date getDate() {
            return this.date;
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
            if (!(other instanceof End)) {
                return false;
            }
            End end = (End) other;
            return Intrinsics.m123810e(this.__typename, end.__typename) && Intrinsics.m123810e(this.date, end.date);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "End(__typename=" + this.__typename + ", date=" + this.date + ")";
        }
    }

    /* compiled from: TripsCustomerNotificationOptionalContextJourneyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/z7$d;", "", "", "__typename", "Ls30/h8;", "tripsCustomerNotificationOptionalContextJourneyCriteriaLocation", "<init>", "(Ljava/lang/String;Ls30/h8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/h8;", "()Ls30/h8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.z7$d, reason: from toString */
    public static final /* data */ class Origin {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsCustomerNotificationOptionalContextJourneyCriteriaLocation tripsCustomerNotificationOptionalContextJourneyCriteriaLocation;

        public Origin(@NotNull String __typename, @NotNull TripsCustomerNotificationOptionalContextJourneyCriteriaLocation tripsCustomerNotificationOptionalContextJourneyCriteriaLocation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsCustomerNotificationOptionalContextJourneyCriteriaLocation, "tripsCustomerNotificationOptionalContextJourneyCriteriaLocation");
            this.__typename = __typename;
            this.tripsCustomerNotificationOptionalContextJourneyCriteriaLocation = tripsCustomerNotificationOptionalContextJourneyCriteriaLocation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsCustomerNotificationOptionalContextJourneyCriteriaLocation getTripsCustomerNotificationOptionalContextJourneyCriteriaLocation() {
            return this.tripsCustomerNotificationOptionalContextJourneyCriteriaLocation;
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
            return Intrinsics.m123810e(this.__typename, origin.__typename) && Intrinsics.m123810e(this.tripsCustomerNotificationOptionalContextJourneyCriteriaLocation, origin.tripsCustomerNotificationOptionalContextJourneyCriteriaLocation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsCustomerNotificationOptionalContextJourneyCriteriaLocation.hashCode();
        }

        @NotNull
        public String toString() {
            return "Origin(__typename=" + this.__typename + ", tripsCustomerNotificationOptionalContextJourneyCriteriaLocation=" + this.tripsCustomerNotificationOptionalContextJourneyCriteriaLocation + ")";
        }
    }

    /* compiled from: TripsCustomerNotificationOptionalContextJourneyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/z7$e;", "", "", "__typename", "Lke/z;", "date", "<init>", "(Ljava/lang/String;Lke/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/z;", "()Lke/z;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.z7$e, reason: from toString */
    public static final /* data */ class Start {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Date date;

        public Start(@NotNull String __typename, @NotNull Date date) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(date, "date");
            this.__typename = __typename;
            this.date = date;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Date getDate() {
            return this.date;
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
            if (!(other instanceof Start)) {
                return false;
            }
            Start start = (Start) other;
            return Intrinsics.m123810e(this.__typename, start.__typename) && Intrinsics.m123810e(this.date, start.date);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "Start(__typename=" + this.__typename + ", date=" + this.date + ")";
        }
    }

    /* compiled from: TripsCustomerNotificationOptionalContextJourneyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/z7$f;", "", "", "__typename", "Ls30/m8;", "tripsData", "<init>", "(Ljava/lang/String;Ls30/m8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/m8;", "()Ls30/m8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.z7$f, reason: from toString */
    public static final /* data */ class TripsData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final s30.TripsData tripsData;

        public TripsData(@NotNull String __typename, @NotNull s30.TripsData tripsData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsData, "tripsData");
            this.__typename = __typename;
            this.tripsData = tripsData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final s30.TripsData getTripsData() {
            return this.tripsData;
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
            if (!(other instanceof TripsData)) {
                return false;
            }
            TripsData tripsData = (TripsData) other;
            return Intrinsics.m123810e(this.__typename, tripsData.__typename) && Intrinsics.m123810e(this.tripsData, tripsData.tripsData);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsData.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsData(__typename=" + this.__typename + ", tripsData=" + this.tripsData + ")";
        }
    }

    public TripsCustomerNotificationOptionalContextJourneyCriteria(DateRange dateRange, Destination destination, Origin origin, mu3 mu3Var, TripsData tripsData) {
        this.dateRange = dateRange;
        this.destination = destination;
        this.origin = origin;
        this.tripScheduleChangeStatus = mu3Var;
        this.tripsData = tripsData;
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
    public final mu3 getTripScheduleChangeStatus() {
        return this.tripScheduleChangeStatus;
    }

    /* renamed from: e, reason: from getter */
    public final TripsData getTripsData() {
        return this.tripsData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsCustomerNotificationOptionalContextJourneyCriteria)) {
            return false;
        }
        TripsCustomerNotificationOptionalContextJourneyCriteria tripsCustomerNotificationOptionalContextJourneyCriteria = (TripsCustomerNotificationOptionalContextJourneyCriteria) other;
        return Intrinsics.m123810e(this.dateRange, tripsCustomerNotificationOptionalContextJourneyCriteria.dateRange) && Intrinsics.m123810e(this.destination, tripsCustomerNotificationOptionalContextJourneyCriteria.destination) && Intrinsics.m123810e(this.origin, tripsCustomerNotificationOptionalContextJourneyCriteria.origin) && this.tripScheduleChangeStatus == tripsCustomerNotificationOptionalContextJourneyCriteria.tripScheduleChangeStatus && Intrinsics.m123810e(this.tripsData, tripsCustomerNotificationOptionalContextJourneyCriteria.tripsData);
    }

    public int hashCode() {
        DateRange dateRange = this.dateRange;
        int iHashCode = (dateRange == null ? 0 : dateRange.hashCode()) * 31;
        Destination destination = this.destination;
        int iHashCode2 = (iHashCode + (destination == null ? 0 : destination.hashCode())) * 31;
        Origin origin = this.origin;
        int iHashCode3 = (iHashCode2 + (origin == null ? 0 : origin.hashCode())) * 31;
        mu3 mu3Var = this.tripScheduleChangeStatus;
        int iHashCode4 = (iHashCode3 + (mu3Var == null ? 0 : mu3Var.hashCode())) * 31;
        TripsData tripsData = this.tripsData;
        return iHashCode4 + (tripsData != null ? tripsData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsCustomerNotificationOptionalContextJourneyCriteria(dateRange=" + this.dateRange + ", destination=" + this.destination + ", origin=" + this.origin + ", tripScheduleChangeStatus=" + this.tripScheduleChangeStatus + ", tripsData=" + this.tripsData + ")";
    }
}
