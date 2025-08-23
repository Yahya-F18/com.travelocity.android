package mp;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsBaggageDetailsContentFragment.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0018\u001b\u001dB1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019¨\u0006\u001e"}, m122960d2 = {"Lmp/t2;", "Lma/m0;", "", "Lmp/t2$b;", "flightsJourneyPills", "Lmp/t2$c;", "journeyAncillaryDetails", "Lmp/t2$a;", "egcsDisplayAnalytics", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", "b", "()Ljava/util/List;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.t2, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsBaggageDetailsContentFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsJourneyPill> flightsJourneyPills;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<JourneyAncillaryDetail> journeyAncillaryDetails;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EgcsDisplayAnalytic> egcsDisplayAnalytics;

    /* compiled from: FlightsBaggageDetailsContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/t2$a;", "", "", "__typename", "Lmp/s4;", "flightsClickStreamAnalyticsFragment", "<init>", "(Ljava/lang/String;Lmp/s4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/s4;", "()Lmp/s4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.t2$a, reason: from toString */
    public static final /* data */ class EgcsDisplayAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment;

        public EgcsDisplayAnalytic(@NotNull String __typename, @NotNull FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsClickStreamAnalyticsFragment, "flightsClickStreamAnalyticsFragment");
            this.__typename = __typename;
            this.flightsClickStreamAnalyticsFragment = flightsClickStreamAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsClickStreamAnalyticsFragment getFlightsClickStreamAnalyticsFragment() {
            return this.flightsClickStreamAnalyticsFragment;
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
            if (!(other instanceof EgcsDisplayAnalytic)) {
                return false;
            }
            EgcsDisplayAnalytic egcsDisplayAnalytic = (EgcsDisplayAnalytic) other;
            return Intrinsics.m123810e(this.__typename, egcsDisplayAnalytic.__typename) && Intrinsics.m123810e(this.flightsClickStreamAnalyticsFragment, egcsDisplayAnalytic.flightsClickStreamAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsClickStreamAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "EgcsDisplayAnalytic(__typename=" + this.__typename + ", flightsClickStreamAnalyticsFragment=" + this.flightsClickStreamAnalyticsFragment + ")";
        }
    }

    /* compiled from: FlightsBaggageDetailsContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/t2$b;", "", "", "__typename", "Lmp/y5;", "flightsPillFragment", "<init>", "(Ljava/lang/String;Lmp/y5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/y5;", "()Lmp/y5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.t2$b, reason: from toString */
    public static final /* data */ class FlightsJourneyPill {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsPillFragment flightsPillFragment;

        public FlightsJourneyPill(@NotNull String __typename, @NotNull FlightsPillFragment flightsPillFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsPillFragment, "flightsPillFragment");
            this.__typename = __typename;
            this.flightsPillFragment = flightsPillFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsPillFragment getFlightsPillFragment() {
            return this.flightsPillFragment;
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
            if (!(other instanceof FlightsJourneyPill)) {
                return false;
            }
            FlightsJourneyPill flightsJourneyPill = (FlightsJourneyPill) other;
            return Intrinsics.m123810e(this.__typename, flightsJourneyPill.__typename) && Intrinsics.m123810e(this.flightsPillFragment, flightsJourneyPill.flightsPillFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsPillFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsJourneyPill(__typename=" + this.__typename + ", flightsPillFragment=" + this.flightsPillFragment + ")";
        }
    }

    /* compiled from: FlightsBaggageDetailsContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/t2$c;", "", "", "__typename", "Lmp/y4;", "flightsJourneyBaggageSelectionContentFragment", "<init>", "(Ljava/lang/String;Lmp/y4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/y4;", "()Lmp/y4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.t2$c, reason: from toString */
    public static final /* data */ class JourneyAncillaryDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsJourneyBaggageSelectionContentFragment flightsJourneyBaggageSelectionContentFragment;

        public JourneyAncillaryDetail(@NotNull String __typename, FlightsJourneyBaggageSelectionContentFragment flightsJourneyBaggageSelectionContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightsJourneyBaggageSelectionContentFragment = flightsJourneyBaggageSelectionContentFragment;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsJourneyBaggageSelectionContentFragment getFlightsJourneyBaggageSelectionContentFragment() {
            return this.flightsJourneyBaggageSelectionContentFragment;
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
            if (!(other instanceof JourneyAncillaryDetail)) {
                return false;
            }
            JourneyAncillaryDetail journeyAncillaryDetail = (JourneyAncillaryDetail) other;
            return Intrinsics.m123810e(this.__typename, journeyAncillaryDetail.__typename) && Intrinsics.m123810e(this.flightsJourneyBaggageSelectionContentFragment, journeyAncillaryDetail.flightsJourneyBaggageSelectionContentFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightsJourneyBaggageSelectionContentFragment flightsJourneyBaggageSelectionContentFragment = this.flightsJourneyBaggageSelectionContentFragment;
            return iHashCode + (flightsJourneyBaggageSelectionContentFragment == null ? 0 : flightsJourneyBaggageSelectionContentFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "JourneyAncillaryDetail(__typename=" + this.__typename + ", flightsJourneyBaggageSelectionContentFragment=" + this.flightsJourneyBaggageSelectionContentFragment + ")";
        }
    }

    public FlightsBaggageDetailsContentFragment(@NotNull List<FlightsJourneyPill> flightsJourneyPills, @NotNull List<JourneyAncillaryDetail> journeyAncillaryDetails, @NotNull List<EgcsDisplayAnalytic> egcsDisplayAnalytics) {
        Intrinsics.checkNotNullParameter(flightsJourneyPills, "flightsJourneyPills");
        Intrinsics.checkNotNullParameter(journeyAncillaryDetails, "journeyAncillaryDetails");
        Intrinsics.checkNotNullParameter(egcsDisplayAnalytics, "egcsDisplayAnalytics");
        this.flightsJourneyPills = flightsJourneyPills;
        this.journeyAncillaryDetails = journeyAncillaryDetails;
        this.egcsDisplayAnalytics = egcsDisplayAnalytics;
    }

    @NotNull
    /* renamed from: a */
    public final List<EgcsDisplayAnalytic> m166140a() {
        return this.egcsDisplayAnalytics;
    }

    @NotNull
    /* renamed from: b */
    public final List<FlightsJourneyPill> m166141b() {
        return this.flightsJourneyPills;
    }

    @NotNull
    /* renamed from: c */
    public final List<JourneyAncillaryDetail> m166142c() {
        return this.journeyAncillaryDetails;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBaggageDetailsContentFragment)) {
            return false;
        }
        FlightsBaggageDetailsContentFragment flightsBaggageDetailsContentFragment = (FlightsBaggageDetailsContentFragment) other;
        return Intrinsics.m123810e(this.flightsJourneyPills, flightsBaggageDetailsContentFragment.flightsJourneyPills) && Intrinsics.m123810e(this.journeyAncillaryDetails, flightsBaggageDetailsContentFragment.journeyAncillaryDetails) && Intrinsics.m123810e(this.egcsDisplayAnalytics, flightsBaggageDetailsContentFragment.egcsDisplayAnalytics);
    }

    public int hashCode() {
        return (((this.flightsJourneyPills.hashCode() * 31) + this.journeyAncillaryDetails.hashCode()) * 31) + this.egcsDisplayAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsBaggageDetailsContentFragment(flightsJourneyPills=" + this.flightsJourneyPills + ", journeyAncillaryDetails=" + this.journeyAncillaryDetails + ", egcsDisplayAnalytics=" + this.egcsDisplayAnalytics + ")";
    }
}
