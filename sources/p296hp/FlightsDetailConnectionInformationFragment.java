package p296hp;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsDetailJourneyAmenitiesFragment;
import p714wr.FlightsLabelAndLinkFragment;

/* compiled from: FlightsDetailConnectionInformationFragment.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\b\u0015\u0013\u0011\u0016\u0017\u0018\u0019\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001b"}, m122960d2 = {"Lhp/r;", "Lma/m0;", "Lhp/r$g;", "flightsConnection", "<init>", "(Lhp/r$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lhp/r$g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lhp/r$g;", "g", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "b", "h", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp.r, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsDetailConnectionInformationFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsConnection flightsConnection;

    /* compiled from: FlightsDetailConnectionInformationFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhp/r$a;", "", "", "__typename", "Lhp/d3;", "flightsDetailMarkPhrasesFragment", "<init>", "(Ljava/lang/String;Lhp/d3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lhp/d3;", "()Lhp/d3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp.r$a, reason: from toString */
    public static final /* data */ class AirlineDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDetailMarkPhrasesFragment flightsDetailMarkPhrasesFragment;

        public AirlineDetails(@NotNull String __typename, @NotNull FlightsDetailMarkPhrasesFragment flightsDetailMarkPhrasesFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDetailMarkPhrasesFragment, "flightsDetailMarkPhrasesFragment");
            this.__typename = __typename;
            this.flightsDetailMarkPhrasesFragment = flightsDetailMarkPhrasesFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDetailMarkPhrasesFragment getFlightsDetailMarkPhrasesFragment() {
            return this.flightsDetailMarkPhrasesFragment;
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
            if (!(other instanceof AirlineDetails)) {
                return false;
            }
            AirlineDetails airlineDetails = (AirlineDetails) other;
            return Intrinsics.m123810e(this.__typename, airlineDetails.__typename) && Intrinsics.m123810e(this.flightsDetailMarkPhrasesFragment, airlineDetails.flightsDetailMarkPhrasesFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDetailMarkPhrasesFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AirlineDetails(__typename=" + this.__typename + ", flightsDetailMarkPhrasesFragment=" + this.flightsDetailMarkPhrasesFragment + ")";
        }
    }

    /* compiled from: FlightsDetailConnectionInformationFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhp/r$b;", "", "", "__typename", "Lhp/u1;", "flightsDetailJourneyDetailsBadgeFragment", "<init>", "(Ljava/lang/String;Lhp/u1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lhp/u1;", "()Lhp/u1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp.r$b, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDetailJourneyDetailsBadgeFragment flightsDetailJourneyDetailsBadgeFragment;

        public Badge(@NotNull String __typename, @NotNull FlightsDetailJourneyDetailsBadgeFragment flightsDetailJourneyDetailsBadgeFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDetailJourneyDetailsBadgeFragment, "flightsDetailJourneyDetailsBadgeFragment");
            this.__typename = __typename;
            this.flightsDetailJourneyDetailsBadgeFragment = flightsDetailJourneyDetailsBadgeFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDetailJourneyDetailsBadgeFragment getFlightsDetailJourneyDetailsBadgeFragment() {
            return this.flightsDetailJourneyDetailsBadgeFragment;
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
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.flightsDetailJourneyDetailsBadgeFragment, badge.flightsDetailJourneyDetailsBadgeFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDetailJourneyDetailsBadgeFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", flightsDetailJourneyDetailsBadgeFragment=" + this.flightsDetailJourneyDetailsBadgeFragment + ")";
        }
    }

    /* compiled from: FlightsDetailConnectionInformationFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhp/r$c;", "", "", "__typename", "Lhp/b0;", "flightsDetailCoordinateInformationSearch", "<init>", "(Ljava/lang/String;Lhp/b0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lhp/b0;", "()Lhp/b0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp.r$c, reason: from toString */
    public static final /* data */ class ConnectionArrival {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDetailCoordinateInformationSearch flightsDetailCoordinateInformationSearch;

        public ConnectionArrival(@NotNull String __typename, @NotNull FlightsDetailCoordinateInformationSearch flightsDetailCoordinateInformationSearch) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDetailCoordinateInformationSearch, "flightsDetailCoordinateInformationSearch");
            this.__typename = __typename;
            this.flightsDetailCoordinateInformationSearch = flightsDetailCoordinateInformationSearch;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDetailCoordinateInformationSearch getFlightsDetailCoordinateInformationSearch() {
            return this.flightsDetailCoordinateInformationSearch;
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
            if (!(other instanceof ConnectionArrival)) {
                return false;
            }
            ConnectionArrival connectionArrival = (ConnectionArrival) other;
            return Intrinsics.m123810e(this.__typename, connectionArrival.__typename) && Intrinsics.m123810e(this.flightsDetailCoordinateInformationSearch, connectionArrival.flightsDetailCoordinateInformationSearch);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDetailCoordinateInformationSearch.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConnectionArrival(__typename=" + this.__typename + ", flightsDetailCoordinateInformationSearch=" + this.flightsDetailCoordinateInformationSearch + ")";
        }
    }

    /* compiled from: FlightsDetailConnectionInformationFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhp/r$d;", "", "", "__typename", "Lhp/b0;", "flightsDetailCoordinateInformationSearch", "<init>", "(Ljava/lang/String;Lhp/b0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lhp/b0;", "()Lhp/b0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp.r$d, reason: from toString */
    public static final /* data */ class ConnectionDeparture {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDetailCoordinateInformationSearch flightsDetailCoordinateInformationSearch;

        public ConnectionDeparture(@NotNull String __typename, @NotNull FlightsDetailCoordinateInformationSearch flightsDetailCoordinateInformationSearch) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDetailCoordinateInformationSearch, "flightsDetailCoordinateInformationSearch");
            this.__typename = __typename;
            this.flightsDetailCoordinateInformationSearch = flightsDetailCoordinateInformationSearch;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDetailCoordinateInformationSearch getFlightsDetailCoordinateInformationSearch() {
            return this.flightsDetailCoordinateInformationSearch;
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
            if (!(other instanceof ConnectionDeparture)) {
                return false;
            }
            ConnectionDeparture connectionDeparture = (ConnectionDeparture) other;
            return Intrinsics.m123810e(this.__typename, connectionDeparture.__typename) && Intrinsics.m123810e(this.flightsDetailCoordinateInformationSearch, connectionDeparture.flightsDetailCoordinateInformationSearch);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDetailCoordinateInformationSearch.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConnectionDeparture(__typename=" + this.__typename + ", flightsDetailCoordinateInformationSearch=" + this.flightsDetailCoordinateInformationSearch + ")";
        }
    }

    /* compiled from: FlightsDetailConnectionInformationFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhp/r$e;", "", "", "__typename", "Lhp/x2;", "flightsDetailLabelAndValueFragment", "<init>", "(Ljava/lang/String;Lhp/x2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lhp/x2;", "()Lhp/x2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp.r$e, reason: from toString */
    public static final /* data */ class DetailList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDetailLabelAndValueFragment flightsDetailLabelAndValueFragment;

        public DetailList(@NotNull String __typename, @NotNull FlightsDetailLabelAndValueFragment flightsDetailLabelAndValueFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDetailLabelAndValueFragment, "flightsDetailLabelAndValueFragment");
            this.__typename = __typename;
            this.flightsDetailLabelAndValueFragment = flightsDetailLabelAndValueFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDetailLabelAndValueFragment getFlightsDetailLabelAndValueFragment() {
            return this.flightsDetailLabelAndValueFragment;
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
            if (!(other instanceof DetailList)) {
                return false;
            }
            DetailList detailList = (DetailList) other;
            return Intrinsics.m123810e(this.__typename, detailList.__typename) && Intrinsics.m123810e(this.flightsDetailLabelAndValueFragment, detailList.flightsDetailLabelAndValueFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDetailLabelAndValueFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DetailList(__typename=" + this.__typename + ", flightsDetailLabelAndValueFragment=" + this.flightsDetailLabelAndValueFragment + ")";
        }
    }

    /* compiled from: FlightsDetailConnectionInformationFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhp/r$f;", "", "", "__typename", "Lwr/ga;", "flightsLabelAndLinkFragment", "<init>", "(Ljava/lang/String;Lwr/ga;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/ga;", "()Lwr/ga;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp.r$f, reason: from toString */
    public static final /* data */ class FlightInfoLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsLabelAndLinkFragment flightsLabelAndLinkFragment;

        public FlightInfoLink(@NotNull String __typename, @NotNull FlightsLabelAndLinkFragment flightsLabelAndLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsLabelAndLinkFragment, "flightsLabelAndLinkFragment");
            this.__typename = __typename;
            this.flightsLabelAndLinkFragment = flightsLabelAndLinkFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsLabelAndLinkFragment getFlightsLabelAndLinkFragment() {
            return this.flightsLabelAndLinkFragment;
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
            if (!(other instanceof FlightInfoLink)) {
                return false;
            }
            FlightInfoLink flightInfoLink = (FlightInfoLink) other;
            return Intrinsics.m123810e(this.__typename, flightInfoLink.__typename) && Intrinsics.m123810e(this.flightsLabelAndLinkFragment, flightInfoLink.flightsLabelAndLinkFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsLabelAndLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightInfoLink(__typename=" + this.__typename + ", flightsLabelAndLinkFragment=" + this.flightsLabelAndLinkFragment + ")";
        }
    }

    /* compiled from: FlightsDetailConnectionInformationFragment.kt */
    @Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\n\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b+\u0010\u0018R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010(\u001a\u0004\b#\u0010\u0018R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b)\u00100\u001a\u0004\b*\u00101R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n8\u0006¢\u0006\f\n\u0004\b+\u0010-\u001a\u0004\b,\u0010/R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\n8\u0006¢\u0006\f\n\u0004\b.\u0010-\u001a\u0004\b'\u0010/R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u00104¨\u00065"}, m122960d2 = {"Lhp/r$g;", "", "Lhp/r$a;", "airlineDetails", "Lhp/r$d;", "connectionDeparture", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "durationAccessibilityMessage", "airlineInfo", "", "Lhp/r$f;", "flightInfoLinks", "Lhp/r$c;", "connectionArrival", "Lhp/r$e;", "detailList", "Lhp/r$b;", "badge", "Lhp/r$h;", "journeyAmenities", "<init>", "(Lhp/r$a;Lhp/r$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lhp/r$c;Ljava/util/List;Ljava/util/List;Lhp/r$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lhp/r$a;", "()Lhp/r$a;", "b", "Lhp/r$d;", "e", "()Lhp/r$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "g", "d", "h", PhoneLaunchActivity.TAG, "Ljava/util/List;", "i", "()Ljava/util/List;", "Lhp/r$c;", "()Lhp/r$c;", "j", "Lhp/r$h;", "()Lhp/r$h;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp.r$g, reason: from toString */
    public static final /* data */ class FlightsConnection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final AirlineDetails airlineDetails;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ConnectionDeparture connectionDeparture;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String duration;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String durationAccessibilityMessage;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String airlineInfo;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<FlightInfoLink> flightInfoLinks;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final ConnectionArrival connectionArrival;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<DetailList> detailList;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Badge> badge;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final JourneyAmenities journeyAmenities;

        public FlightsConnection(AirlineDetails airlineDetails, @NotNull ConnectionDeparture connectionDeparture, @NotNull String duration, @NotNull String durationAccessibilityMessage, @NotNull String airlineInfo, @NotNull List<FlightInfoLink> flightInfoLinks, @NotNull ConnectionArrival connectionArrival, @NotNull List<DetailList> detailList, @NotNull List<Badge> badge, JourneyAmenities journeyAmenities) {
            Intrinsics.checkNotNullParameter(connectionDeparture, "connectionDeparture");
            Intrinsics.checkNotNullParameter(duration, "duration");
            Intrinsics.checkNotNullParameter(durationAccessibilityMessage, "durationAccessibilityMessage");
            Intrinsics.checkNotNullParameter(airlineInfo, "airlineInfo");
            Intrinsics.checkNotNullParameter(flightInfoLinks, "flightInfoLinks");
            Intrinsics.checkNotNullParameter(connectionArrival, "connectionArrival");
            Intrinsics.checkNotNullParameter(detailList, "detailList");
            Intrinsics.checkNotNullParameter(badge, "badge");
            this.airlineDetails = airlineDetails;
            this.connectionDeparture = connectionDeparture;
            this.duration = duration;
            this.durationAccessibilityMessage = durationAccessibilityMessage;
            this.airlineInfo = airlineInfo;
            this.flightInfoLinks = flightInfoLinks;
            this.connectionArrival = connectionArrival;
            this.detailList = detailList;
            this.badge = badge;
            this.journeyAmenities = journeyAmenities;
        }

        /* renamed from: a, reason: from getter */
        public final AirlineDetails getAirlineDetails() {
            return this.airlineDetails;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getAirlineInfo() {
            return this.airlineInfo;
        }

        @NotNull
        /* renamed from: c */
        public final List<Badge> m96712c() {
            return this.badge;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final ConnectionArrival getConnectionArrival() {
            return this.connectionArrival;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final ConnectionDeparture getConnectionDeparture() {
            return this.connectionDeparture;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsConnection)) {
                return false;
            }
            FlightsConnection flightsConnection = (FlightsConnection) other;
            return Intrinsics.m123810e(this.airlineDetails, flightsConnection.airlineDetails) && Intrinsics.m123810e(this.connectionDeparture, flightsConnection.connectionDeparture) && Intrinsics.m123810e(this.duration, flightsConnection.duration) && Intrinsics.m123810e(this.durationAccessibilityMessage, flightsConnection.durationAccessibilityMessage) && Intrinsics.m123810e(this.airlineInfo, flightsConnection.airlineInfo) && Intrinsics.m123810e(this.flightInfoLinks, flightsConnection.flightInfoLinks) && Intrinsics.m123810e(this.connectionArrival, flightsConnection.connectionArrival) && Intrinsics.m123810e(this.detailList, flightsConnection.detailList) && Intrinsics.m123810e(this.badge, flightsConnection.badge) && Intrinsics.m123810e(this.journeyAmenities, flightsConnection.journeyAmenities);
        }

        @NotNull
        /* renamed from: f */
        public final List<DetailList> m96715f() {
            return this.detailList;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String getDuration() {
            return this.duration;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final String getDurationAccessibilityMessage() {
            return this.durationAccessibilityMessage;
        }

        public int hashCode() {
            AirlineDetails airlineDetails = this.airlineDetails;
            int iHashCode = (((((((((((((((((airlineDetails == null ? 0 : airlineDetails.hashCode()) * 31) + this.connectionDeparture.hashCode()) * 31) + this.duration.hashCode()) * 31) + this.durationAccessibilityMessage.hashCode()) * 31) + this.airlineInfo.hashCode()) * 31) + this.flightInfoLinks.hashCode()) * 31) + this.connectionArrival.hashCode()) * 31) + this.detailList.hashCode()) * 31) + this.badge.hashCode()) * 31;
            JourneyAmenities journeyAmenities = this.journeyAmenities;
            return iHashCode + (journeyAmenities != null ? journeyAmenities.hashCode() : 0);
        }

        @NotNull
        /* renamed from: i */
        public final List<FlightInfoLink> m96718i() {
            return this.flightInfoLinks;
        }

        /* renamed from: j, reason: from getter */
        public final JourneyAmenities getJourneyAmenities() {
            return this.journeyAmenities;
        }

        @NotNull
        public String toString() {
            return "FlightsConnection(airlineDetails=" + this.airlineDetails + ", connectionDeparture=" + this.connectionDeparture + ", duration=" + this.duration + ", durationAccessibilityMessage=" + this.durationAccessibilityMessage + ", airlineInfo=" + this.airlineInfo + ", flightInfoLinks=" + this.flightInfoLinks + ", connectionArrival=" + this.connectionArrival + ", detailList=" + this.detailList + ", badge=" + this.badge + ", journeyAmenities=" + this.journeyAmenities + ")";
        }
    }

    /* compiled from: FlightsDetailConnectionInformationFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhp/r$h;", "", "", "__typename", "Lwr/u5;", "flightsDetailJourneyAmenitiesFragment", "<init>", "(Ljava/lang/String;Lwr/u5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/u5;", "()Lwr/u5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp.r$h, reason: from toString */
    public static final /* data */ class JourneyAmenities {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDetailJourneyAmenitiesFragment flightsDetailJourneyAmenitiesFragment;

        public JourneyAmenities(@NotNull String __typename, @NotNull FlightsDetailJourneyAmenitiesFragment flightsDetailJourneyAmenitiesFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDetailJourneyAmenitiesFragment, "flightsDetailJourneyAmenitiesFragment");
            this.__typename = __typename;
            this.flightsDetailJourneyAmenitiesFragment = flightsDetailJourneyAmenitiesFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDetailJourneyAmenitiesFragment getFlightsDetailJourneyAmenitiesFragment() {
            return this.flightsDetailJourneyAmenitiesFragment;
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
            if (!(other instanceof JourneyAmenities)) {
                return false;
            }
            JourneyAmenities journeyAmenities = (JourneyAmenities) other;
            return Intrinsics.m123810e(this.__typename, journeyAmenities.__typename) && Intrinsics.m123810e(this.flightsDetailJourneyAmenitiesFragment, journeyAmenities.flightsDetailJourneyAmenitiesFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDetailJourneyAmenitiesFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneyAmenities(__typename=" + this.__typename + ", flightsDetailJourneyAmenitiesFragment=" + this.flightsDetailJourneyAmenitiesFragment + ")";
        }
    }

    public FlightsDetailConnectionInformationFragment(@NotNull FlightsConnection flightsConnection) {
        Intrinsics.checkNotNullParameter(flightsConnection, "flightsConnection");
        this.flightsConnection = flightsConnection;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final FlightsConnection getFlightsConnection() {
        return this.flightsConnection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FlightsDetailConnectionInformationFragment) && Intrinsics.m123810e(this.flightsConnection, ((FlightsDetailConnectionInformationFragment) other).flightsConnection);
    }

    public int hashCode() {
        return this.flightsConnection.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsDetailConnectionInformationFragment(flightsConnection=" + this.flightsConnection + ")";
    }
}
