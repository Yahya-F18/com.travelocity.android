package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsClientSideAnalyticsFragment;
import p714wr.FlightsStandardBadgeFragment;
import p714wr.FlightsStandardLinkFragment;
import p714wr.FlightsToggle;

/* compiled from: BookingServicingJourneyDetailsExpandableFragment.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001c\u001f\"\u001a\u001eBA\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001a\u0010&R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001e\u0010)¨\u0006*"}, m122960d2 = {"Lre/q8;", "Lma/m0;", "", "Lre/q8$c;", "displayAnalytics", "Lre/q8$a;", "badges", "Lre/q8$b;", "details", "Lre/q8$d;", "flightJourneyDetails", "Lre/q8$e;", "link", "<init>", "(Ljava/util/List;Ljava/util/List;Lre/q8$b;Lre/q8$d;Lre/q8$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "Lre/q8$b;", "b", "()Lre/q8$b;", "g", "Lre/q8$d;", "()Lre/q8$d;", "h", "Lre/q8$e;", "()Lre/q8$e;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.q8, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingJourneyDetailsExpandableFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<DisplayAnalytic> displayAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<Badge> badges;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Details details;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightJourneyDetails flightJourneyDetails;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Link link;

    /* compiled from: BookingServicingJourneyDetailsExpandableFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/q8$a;", "", "", "__typename", "Lwr/zd;", "flightsStandardBadgeFragment", "<init>", "(Ljava/lang/String;Lwr/zd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/zd;", "()Lwr/zd;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.q8$a, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsStandardBadgeFragment flightsStandardBadgeFragment;

        public Badge(@NotNull String __typename, @NotNull FlightsStandardBadgeFragment flightsStandardBadgeFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsStandardBadgeFragment, "flightsStandardBadgeFragment");
            this.__typename = __typename;
            this.flightsStandardBadgeFragment = flightsStandardBadgeFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsStandardBadgeFragment getFlightsStandardBadgeFragment() {
            return this.flightsStandardBadgeFragment;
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
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.flightsStandardBadgeFragment, badge.flightsStandardBadgeFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsStandardBadgeFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", flightsStandardBadgeFragment=" + this.flightsStandardBadgeFragment + ")";
        }
    }

    /* compiled from: BookingServicingJourneyDetailsExpandableFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/q8$b;", "", "", "__typename", "Lwr/pg;", "flightsToggle", "<init>", "(Ljava/lang/String;Lwr/pg;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/pg;", "()Lwr/pg;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.q8$b, reason: from toString */
    public static final /* data */ class Details {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsToggle flightsToggle;

        public Details(@NotNull String __typename, @NotNull FlightsToggle flightsToggle) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsToggle, "flightsToggle");
            this.__typename = __typename;
            this.flightsToggle = flightsToggle;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsToggle getFlightsToggle() {
            return this.flightsToggle;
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
            if (!(other instanceof Details)) {
                return false;
            }
            Details details = (Details) other;
            return Intrinsics.m123810e(this.__typename, details.__typename) && Intrinsics.m123810e(this.flightsToggle, details.flightsToggle);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsToggle.hashCode();
        }

        @NotNull
        public String toString() {
            return "Details(__typename=" + this.__typename + ", flightsToggle=" + this.flightsToggle + ")";
        }
    }

    /* compiled from: BookingServicingJourneyDetailsExpandableFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/q8$c;", "", "", "__typename", "Lwr/m5;", "flightsClientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Lwr/m5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/m5;", "()Lwr/m5;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.q8$c, reason: from toString */
    public static final /* data */ class DisplayAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsClientSideAnalyticsFragment flightsClientSideAnalyticsFragment;

        public DisplayAnalytic(@NotNull String __typename, @NotNull FlightsClientSideAnalyticsFragment flightsClientSideAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsClientSideAnalyticsFragment, "flightsClientSideAnalyticsFragment");
            this.__typename = __typename;
            this.flightsClientSideAnalyticsFragment = flightsClientSideAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsClientSideAnalyticsFragment getFlightsClientSideAnalyticsFragment() {
            return this.flightsClientSideAnalyticsFragment;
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
            if (!(other instanceof DisplayAnalytic)) {
                return false;
            }
            DisplayAnalytic displayAnalytic = (DisplayAnalytic) other;
            return Intrinsics.m123810e(this.__typename, displayAnalytic.__typename) && Intrinsics.m123810e(this.flightsClientSideAnalyticsFragment, displayAnalytic.flightsClientSideAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsClientSideAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytic(__typename=" + this.__typename + ", flightsClientSideAnalyticsFragment=" + this.flightsClientSideAnalyticsFragment + ")";
        }
    }

    /* compiled from: BookingServicingJourneyDetailsExpandableFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/q8$d;", "", "", "__typename", "Lre/h5;", "bookingServicingFlightJourneyDetailsFragment", "<init>", "(Ljava/lang/String;Lre/h5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/h5;", "()Lre/h5;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.q8$d, reason: from toString */
    public static final /* data */ class FlightJourneyDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingFlightJourneyDetailsFragment bookingServicingFlightJourneyDetailsFragment;

        public FlightJourneyDetails(@NotNull String __typename, @NotNull BookingServicingFlightJourneyDetailsFragment bookingServicingFlightJourneyDetailsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingFlightJourneyDetailsFragment, "bookingServicingFlightJourneyDetailsFragment");
            this.__typename = __typename;
            this.bookingServicingFlightJourneyDetailsFragment = bookingServicingFlightJourneyDetailsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingFlightJourneyDetailsFragment getBookingServicingFlightJourneyDetailsFragment() {
            return this.bookingServicingFlightJourneyDetailsFragment;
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
            if (!(other instanceof FlightJourneyDetails)) {
                return false;
            }
            FlightJourneyDetails flightJourneyDetails = (FlightJourneyDetails) other;
            return Intrinsics.m123810e(this.__typename, flightJourneyDetails.__typename) && Intrinsics.m123810e(this.bookingServicingFlightJourneyDetailsFragment, flightJourneyDetails.bookingServicingFlightJourneyDetailsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingFlightJourneyDetailsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightJourneyDetails(__typename=" + this.__typename + ", bookingServicingFlightJourneyDetailsFragment=" + this.bookingServicingFlightJourneyDetailsFragment + ")";
        }
    }

    /* compiled from: BookingServicingJourneyDetailsExpandableFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/q8$e;", "", "", "__typename", "Lwr/ye;", "flightsStandardLinkFragment", "<init>", "(Ljava/lang/String;Lwr/ye;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/ye;", "()Lwr/ye;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.q8$e, reason: from toString */
    public static final /* data */ class Link {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsStandardLinkFragment flightsStandardLinkFragment;

        public Link(@NotNull String __typename, @NotNull FlightsStandardLinkFragment flightsStandardLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsStandardLinkFragment, "flightsStandardLinkFragment");
            this.__typename = __typename;
            this.flightsStandardLinkFragment = flightsStandardLinkFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsStandardLinkFragment getFlightsStandardLinkFragment() {
            return this.flightsStandardLinkFragment;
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
            if (!(other instanceof Link)) {
                return false;
            }
            Link link = (Link) other;
            return Intrinsics.m123810e(this.__typename, link.__typename) && Intrinsics.m123810e(this.flightsStandardLinkFragment, link.flightsStandardLinkFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsStandardLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Link(__typename=" + this.__typename + ", flightsStandardLinkFragment=" + this.flightsStandardLinkFragment + ")";
        }
    }

    public BookingServicingJourneyDetailsExpandableFragment(List<DisplayAnalytic> list, List<Badge> list2, @NotNull Details details, @NotNull FlightJourneyDetails flightJourneyDetails, Link link) {
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(flightJourneyDetails, "flightJourneyDetails");
        this.displayAnalytics = list;
        this.badges = list2;
        this.details = details;
        this.flightJourneyDetails = flightJourneyDetails;
        this.link = link;
    }

    /* renamed from: a */
    public final List<Badge> m202455a() {
        return this.badges;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Details getDetails() {
        return this.details;
    }

    /* renamed from: c */
    public final List<DisplayAnalytic> m202457c() {
        return this.displayAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final FlightJourneyDetails getFlightJourneyDetails() {
        return this.flightJourneyDetails;
    }

    /* renamed from: e, reason: from getter */
    public final Link getLink() {
        return this.link;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingJourneyDetailsExpandableFragment)) {
            return false;
        }
        BookingServicingJourneyDetailsExpandableFragment bookingServicingJourneyDetailsExpandableFragment = (BookingServicingJourneyDetailsExpandableFragment) other;
        return Intrinsics.m123810e(this.displayAnalytics, bookingServicingJourneyDetailsExpandableFragment.displayAnalytics) && Intrinsics.m123810e(this.badges, bookingServicingJourneyDetailsExpandableFragment.badges) && Intrinsics.m123810e(this.details, bookingServicingJourneyDetailsExpandableFragment.details) && Intrinsics.m123810e(this.flightJourneyDetails, bookingServicingJourneyDetailsExpandableFragment.flightJourneyDetails) && Intrinsics.m123810e(this.link, bookingServicingJourneyDetailsExpandableFragment.link);
    }

    public int hashCode() {
        List<DisplayAnalytic> list = this.displayAnalytics;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Badge> list2 = this.badges;
        int iHashCode2 = (((((iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31) + this.details.hashCode()) * 31) + this.flightJourneyDetails.hashCode()) * 31;
        Link link = this.link;
        return iHashCode2 + (link != null ? link.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookingServicingJourneyDetailsExpandableFragment(displayAnalytics=" + this.displayAnalytics + ", badges=" + this.badges + ", details=" + this.details + ", flightJourneyDetails=" + this.flightJourneyDetails + ", link=" + this.link + ")";
    }
}
