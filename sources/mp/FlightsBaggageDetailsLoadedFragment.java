package mp;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsBaggageDetailsLoadedFragment.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0016\u001aB\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lmp/f3;", "Lma/m0;", "Lmp/f3$a;", "baggageInformation", "", "Lmp/f3$b;", "egcsDisplayAnalytics", "<init>", "(Lmp/f3$a;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmp/f3$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmp/f3$a;", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.f3, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsBaggageDetailsLoadedFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final BaggageInformation baggageInformation;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EgcsDisplayAnalytic> egcsDisplayAnalytics;

    /* compiled from: FlightsBaggageDetailsLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmp/f3$a;", "", "", "__typename", "Lmp/b3;", "flightsBaggageDetailsInformationSuccessFragment", "Lmp/y2;", "flightsBaggageDetailsInformationErrorFragment", "<init>", "(Ljava/lang/String;Lmp/b3;Lmp/y2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lmp/b3;", "()Lmp/b3;", "Lmp/y2;", "()Lmp/y2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.f3$a, reason: from toString */
    public static final /* data */ class BaggageInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsBaggageDetailsInformationSuccessFragment flightsBaggageDetailsInformationSuccessFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsBaggageDetailsInformationErrorFragment flightsBaggageDetailsInformationErrorFragment;

        public BaggageInformation(@NotNull String __typename, FlightsBaggageDetailsInformationSuccessFragment flightsBaggageDetailsInformationSuccessFragment, FlightsBaggageDetailsInformationErrorFragment flightsBaggageDetailsInformationErrorFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightsBaggageDetailsInformationSuccessFragment = flightsBaggageDetailsInformationSuccessFragment;
            this.flightsBaggageDetailsInformationErrorFragment = flightsBaggageDetailsInformationErrorFragment;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsBaggageDetailsInformationErrorFragment getFlightsBaggageDetailsInformationErrorFragment() {
            return this.flightsBaggageDetailsInformationErrorFragment;
        }

        /* renamed from: b, reason: from getter */
        public final FlightsBaggageDetailsInformationSuccessFragment getFlightsBaggageDetailsInformationSuccessFragment() {
            return this.flightsBaggageDetailsInformationSuccessFragment;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BaggageInformation)) {
                return false;
            }
            BaggageInformation baggageInformation = (BaggageInformation) other;
            return Intrinsics.m123810e(this.__typename, baggageInformation.__typename) && Intrinsics.m123810e(this.flightsBaggageDetailsInformationSuccessFragment, baggageInformation.flightsBaggageDetailsInformationSuccessFragment) && Intrinsics.m123810e(this.flightsBaggageDetailsInformationErrorFragment, baggageInformation.flightsBaggageDetailsInformationErrorFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightsBaggageDetailsInformationSuccessFragment flightsBaggageDetailsInformationSuccessFragment = this.flightsBaggageDetailsInformationSuccessFragment;
            int iHashCode2 = (iHashCode + (flightsBaggageDetailsInformationSuccessFragment == null ? 0 : flightsBaggageDetailsInformationSuccessFragment.hashCode())) * 31;
            FlightsBaggageDetailsInformationErrorFragment flightsBaggageDetailsInformationErrorFragment = this.flightsBaggageDetailsInformationErrorFragment;
            return iHashCode2 + (flightsBaggageDetailsInformationErrorFragment != null ? flightsBaggageDetailsInformationErrorFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BaggageInformation(__typename=" + this.__typename + ", flightsBaggageDetailsInformationSuccessFragment=" + this.flightsBaggageDetailsInformationSuccessFragment + ", flightsBaggageDetailsInformationErrorFragment=" + this.flightsBaggageDetailsInformationErrorFragment + ")";
        }
    }

    /* compiled from: FlightsBaggageDetailsLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/f3$b;", "", "", "__typename", "Lmp/s4;", "flightsClickStreamAnalyticsFragment", "<init>", "(Ljava/lang/String;Lmp/s4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/s4;", "()Lmp/s4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.f3$b, reason: from toString */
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

    public FlightsBaggageDetailsLoadedFragment(@NotNull BaggageInformation baggageInformation, @NotNull List<EgcsDisplayAnalytic> egcsDisplayAnalytics) {
        Intrinsics.checkNotNullParameter(baggageInformation, "baggageInformation");
        Intrinsics.checkNotNullParameter(egcsDisplayAnalytics, "egcsDisplayAnalytics");
        this.baggageInformation = baggageInformation;
        this.egcsDisplayAnalytics = egcsDisplayAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final BaggageInformation getBaggageInformation() {
        return this.baggageInformation;
    }

    @NotNull
    /* renamed from: b */
    public final List<EgcsDisplayAnalytic> m165762b() {
        return this.egcsDisplayAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBaggageDetailsLoadedFragment)) {
            return false;
        }
        FlightsBaggageDetailsLoadedFragment flightsBaggageDetailsLoadedFragment = (FlightsBaggageDetailsLoadedFragment) other;
        return Intrinsics.m123810e(this.baggageInformation, flightsBaggageDetailsLoadedFragment.baggageInformation) && Intrinsics.m123810e(this.egcsDisplayAnalytics, flightsBaggageDetailsLoadedFragment.egcsDisplayAnalytics);
    }

    public int hashCode() {
        return (this.baggageInformation.hashCode() * 31) + this.egcsDisplayAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsBaggageDetailsLoadedFragment(baggageInformation=" + this.baggageInformation + ", egcsDisplayAnalytics=" + this.egcsDisplayAnalytics + ")";
    }
}
