package er;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import mp.FlightsClickStreamAnalyticsFragment;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsCategorizedListFragment;
import p714wr.EGDSSpannableTextFragment;

/* compiled from: FlightsBaggageAvailableFlightLegSelectionFragment.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0005'\u001b\u001d\u001e BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010$R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\"\u0010+R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b8\u0006¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b\u001b\u0010(¨\u0006-"}, m122960d2 = {"Ler/a0;", "Lma/m0;", "", "additionalInfo", "Ler/a0$b;", "applySameAncillaryCheckBox", "Ler/a0$d;", "staticAncillaries", "", "Ler/a0$a;", "ancillariesPerTravelerList", "Ler/a0$e;", "weightConceptMessage", "Ler/a0$c;", "egcsDisplayAnalytics", "<init>", "(Ljava/lang/String;Ler/a0$b;Ler/a0$d;Ljava/util/List;Ler/a0$e;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ler/a0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ler/a0$b;", PhoneLaunchActivity.TAG, "Ler/a0$d;", "()Ler/a0$d;", "g", "Ljava/util/List;", "b", "()Ljava/util/List;", "h", "Ler/a0$e;", "()Ler/a0$e;", "i", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: er.a0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsBaggageAvailableFlightLegSelectionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String additionalInfo;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ApplySameAncillaryCheckBox applySameAncillaryCheckBox;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final StaticAncillaries staticAncillaries;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<AncillariesPerTravelerList> ancillariesPerTravelerList;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final WeightConceptMessage weightConceptMessage;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EgcsDisplayAnalytic> egcsDisplayAnalytics;

    /* compiled from: FlightsBaggageAvailableFlightLegSelectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ler/a0$a;", "", "", "__typename", "Ler/r;", "flightsBaggageAncillariesPerTravelerFragment", "<init>", "(Ljava/lang/String;Ler/r;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ler/r;", "()Ler/r;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: er.a0$a, reason: from toString */
    public static final /* data */ class AncillariesPerTravelerList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsBaggageAncillariesPerTravelerFragment flightsBaggageAncillariesPerTravelerFragment;

        public AncillariesPerTravelerList(@NotNull String __typename, @NotNull FlightsBaggageAncillariesPerTravelerFragment flightsBaggageAncillariesPerTravelerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsBaggageAncillariesPerTravelerFragment, "flightsBaggageAncillariesPerTravelerFragment");
            this.__typename = __typename;
            this.flightsBaggageAncillariesPerTravelerFragment = flightsBaggageAncillariesPerTravelerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsBaggageAncillariesPerTravelerFragment getFlightsBaggageAncillariesPerTravelerFragment() {
            return this.flightsBaggageAncillariesPerTravelerFragment;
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
            if (!(other instanceof AncillariesPerTravelerList)) {
                return false;
            }
            AncillariesPerTravelerList ancillariesPerTravelerList = (AncillariesPerTravelerList) other;
            return Intrinsics.m123810e(this.__typename, ancillariesPerTravelerList.__typename) && Intrinsics.m123810e(this.flightsBaggageAncillariesPerTravelerFragment, ancillariesPerTravelerList.flightsBaggageAncillariesPerTravelerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsBaggageAncillariesPerTravelerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AncillariesPerTravelerList(__typename=" + this.__typename + ", flightsBaggageAncillariesPerTravelerFragment=" + this.flightsBaggageAncillariesPerTravelerFragment + ")";
        }
    }

    /* compiled from: FlightsBaggageAvailableFlightLegSelectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ler/a0$b;", "", "", "__typename", "Ler/f;", "flightsActionCheckboxFragment", "<init>", "(Ljava/lang/String;Ler/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ler/f;", "()Ler/f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: er.a0$b, reason: from toString */
    public static final /* data */ class ApplySameAncillaryCheckBox {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsActionCheckboxFragment flightsActionCheckboxFragment;

        public ApplySameAncillaryCheckBox(@NotNull String __typename, @NotNull FlightsActionCheckboxFragment flightsActionCheckboxFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsActionCheckboxFragment, "flightsActionCheckboxFragment");
            this.__typename = __typename;
            this.flightsActionCheckboxFragment = flightsActionCheckboxFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsActionCheckboxFragment getFlightsActionCheckboxFragment() {
            return this.flightsActionCheckboxFragment;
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
            if (!(other instanceof ApplySameAncillaryCheckBox)) {
                return false;
            }
            ApplySameAncillaryCheckBox applySameAncillaryCheckBox = (ApplySameAncillaryCheckBox) other;
            return Intrinsics.m123810e(this.__typename, applySameAncillaryCheckBox.__typename) && Intrinsics.m123810e(this.flightsActionCheckboxFragment, applySameAncillaryCheckBox.flightsActionCheckboxFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsActionCheckboxFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ApplySameAncillaryCheckBox(__typename=" + this.__typename + ", flightsActionCheckboxFragment=" + this.flightsActionCheckboxFragment + ")";
        }
    }

    /* compiled from: FlightsBaggageAvailableFlightLegSelectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ler/a0$c;", "", "", "__typename", "Lmp/s4;", "flightsClickStreamAnalyticsFragment", "<init>", "(Ljava/lang/String;Lmp/s4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/s4;", "()Lmp/s4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: er.a0$c, reason: from toString */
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

    /* compiled from: FlightsBaggageAvailableFlightLegSelectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ler/a0$d;", "", "", "__typename", "Llq/u3;", "flightsCategorizedListFragment", "<init>", "(Ljava/lang/String;Llq/u3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/u3;", "()Llq/u3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: er.a0$d, reason: from toString */
    public static final /* data */ class StaticAncillaries {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsCategorizedListFragment flightsCategorizedListFragment;

        public StaticAncillaries(@NotNull String __typename, @NotNull FlightsCategorizedListFragment flightsCategorizedListFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsCategorizedListFragment, "flightsCategorizedListFragment");
            this.__typename = __typename;
            this.flightsCategorizedListFragment = flightsCategorizedListFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsCategorizedListFragment getFlightsCategorizedListFragment() {
            return this.flightsCategorizedListFragment;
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
            if (!(other instanceof StaticAncillaries)) {
                return false;
            }
            StaticAncillaries staticAncillaries = (StaticAncillaries) other;
            return Intrinsics.m123810e(this.__typename, staticAncillaries.__typename) && Intrinsics.m123810e(this.flightsCategorizedListFragment, staticAncillaries.flightsCategorizedListFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsCategorizedListFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "StaticAncillaries(__typename=" + this.__typename + ", flightsCategorizedListFragment=" + this.flightsCategorizedListFragment + ")";
        }
    }

    /* compiled from: FlightsBaggageAvailableFlightLegSelectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ler/a0$e;", "", "", "__typename", "Lwr/k0;", "eGDSSpannableTextFragment", "<init>", "(Ljava/lang/String;Lwr/k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/k0;", "()Lwr/k0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: er.a0$e, reason: from toString */
    public static final /* data */ class WeightConceptMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSSpannableTextFragment eGDSSpannableTextFragment;

        public WeightConceptMessage(@NotNull String __typename, @NotNull EGDSSpannableTextFragment eGDSSpannableTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSSpannableTextFragment, "eGDSSpannableTextFragment");
            this.__typename = __typename;
            this.eGDSSpannableTextFragment = eGDSSpannableTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSSpannableTextFragment getEGDSSpannableTextFragment() {
            return this.eGDSSpannableTextFragment;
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
            if (!(other instanceof WeightConceptMessage)) {
                return false;
            }
            WeightConceptMessage weightConceptMessage = (WeightConceptMessage) other;
            return Intrinsics.m123810e(this.__typename, weightConceptMessage.__typename) && Intrinsics.m123810e(this.eGDSSpannableTextFragment, weightConceptMessage.eGDSSpannableTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSSpannableTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "WeightConceptMessage(__typename=" + this.__typename + ", eGDSSpannableTextFragment=" + this.eGDSSpannableTextFragment + ")";
        }
    }

    public FlightsBaggageAvailableFlightLegSelectionFragment(String str, ApplySameAncillaryCheckBox applySameAncillaryCheckBox, StaticAncillaries staticAncillaries, List<AncillariesPerTravelerList> list, WeightConceptMessage weightConceptMessage, @NotNull List<EgcsDisplayAnalytic> egcsDisplayAnalytics) {
        Intrinsics.checkNotNullParameter(egcsDisplayAnalytics, "egcsDisplayAnalytics");
        this.additionalInfo = str;
        this.applySameAncillaryCheckBox = applySameAncillaryCheckBox;
        this.staticAncillaries = staticAncillaries;
        this.ancillariesPerTravelerList = list;
        this.weightConceptMessage = weightConceptMessage;
        this.egcsDisplayAnalytics = egcsDisplayAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final String getAdditionalInfo() {
        return this.additionalInfo;
    }

    /* renamed from: b */
    public final List<AncillariesPerTravelerList> m75584b() {
        return this.ancillariesPerTravelerList;
    }

    /* renamed from: c, reason: from getter */
    public final ApplySameAncillaryCheckBox getApplySameAncillaryCheckBox() {
        return this.applySameAncillaryCheckBox;
    }

    @NotNull
    /* renamed from: d */
    public final List<EgcsDisplayAnalytic> m75586d() {
        return this.egcsDisplayAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final StaticAncillaries getStaticAncillaries() {
        return this.staticAncillaries;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBaggageAvailableFlightLegSelectionFragment)) {
            return false;
        }
        FlightsBaggageAvailableFlightLegSelectionFragment flightsBaggageAvailableFlightLegSelectionFragment = (FlightsBaggageAvailableFlightLegSelectionFragment) other;
        return Intrinsics.m123810e(this.additionalInfo, flightsBaggageAvailableFlightLegSelectionFragment.additionalInfo) && Intrinsics.m123810e(this.applySameAncillaryCheckBox, flightsBaggageAvailableFlightLegSelectionFragment.applySameAncillaryCheckBox) && Intrinsics.m123810e(this.staticAncillaries, flightsBaggageAvailableFlightLegSelectionFragment.staticAncillaries) && Intrinsics.m123810e(this.ancillariesPerTravelerList, flightsBaggageAvailableFlightLegSelectionFragment.ancillariesPerTravelerList) && Intrinsics.m123810e(this.weightConceptMessage, flightsBaggageAvailableFlightLegSelectionFragment.weightConceptMessage) && Intrinsics.m123810e(this.egcsDisplayAnalytics, flightsBaggageAvailableFlightLegSelectionFragment.egcsDisplayAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final WeightConceptMessage getWeightConceptMessage() {
        return this.weightConceptMessage;
    }

    public int hashCode() {
        String str = this.additionalInfo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ApplySameAncillaryCheckBox applySameAncillaryCheckBox = this.applySameAncillaryCheckBox;
        int iHashCode2 = (iHashCode + (applySameAncillaryCheckBox == null ? 0 : applySameAncillaryCheckBox.hashCode())) * 31;
        StaticAncillaries staticAncillaries = this.staticAncillaries;
        int iHashCode3 = (iHashCode2 + (staticAncillaries == null ? 0 : staticAncillaries.hashCode())) * 31;
        List<AncillariesPerTravelerList> list = this.ancillariesPerTravelerList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        WeightConceptMessage weightConceptMessage = this.weightConceptMessage;
        return ((iHashCode4 + (weightConceptMessage != null ? weightConceptMessage.hashCode() : 0)) * 31) + this.egcsDisplayAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsBaggageAvailableFlightLegSelectionFragment(additionalInfo=" + this.additionalInfo + ", applySameAncillaryCheckBox=" + this.applySameAncillaryCheckBox + ", staticAncillaries=" + this.staticAncillaries + ", ancillariesPerTravelerList=" + this.ancillariesPerTravelerList + ", weightConceptMessage=" + this.weightConceptMessage + ", egcsDisplayAnalytics=" + this.egcsDisplayAnalytics + ")";
    }
}
