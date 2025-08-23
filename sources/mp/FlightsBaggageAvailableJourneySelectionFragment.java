package mp;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsBaggageAvailableJourneySelectionFragment.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001:\b#'!)-2%*Bi\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u000f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b!\u0010(R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b)\u0010,R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b/\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b-\u00106R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b%\u00109R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b*\u0010<¨\u0006="}, m122960d2 = {"Lmp/c2;", "Lma/m0;", "Lmp/c2$b;", "applySameAncillarySwitch", "", "Lmp/c2$a;", "ancillariesPerTravelerList", "Lmp/c2$d;", "egcsDisplayAnalytics", "Lmp/c2$f;", "nextFlightButton", "Lmp/c2$h;", "sizeAndWeightLimitSheet", "Lmp/c2$c;", "bagAvailabilityMessageCard", "", "shouldApplyBagDisableLogic", "Lmp/c2$e;", "infoLink", "Lmp/c2$g;", "sheetContent", "<init>", "(Lmp/c2$b;Ljava/util/List;Ljava/util/List;Lmp/c2$f;Lmp/c2$h;Lmp/c2$c;ZLmp/c2$e;Lmp/c2$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Lmp/c2$b;", "b", "()Lmp/c2$b;", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "g", "Lmp/c2$f;", "()Lmp/c2$f;", "h", "Lmp/c2$h;", "i", "()Lmp/c2$h;", "Lmp/c2$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmp/c2$c;", "j", "Z", "()Z", "k", "Lmp/c2$e;", "()Lmp/c2$e;", "l", "Lmp/c2$g;", "()Lmp/c2$g;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.c2, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsBaggageAvailableJourneySelectionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ApplySameAncillarySwitch applySameAncillarySwitch;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<AncillariesPerTravelerList> ancillariesPerTravelerList;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EgcsDisplayAnalytic> egcsDisplayAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final NextFlightButton nextFlightButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final SizeAndWeightLimitSheet sizeAndWeightLimitSheet;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final BagAvailabilityMessageCard bagAvailabilityMessageCard;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean shouldApplyBagDisableLogic;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final InfoLink infoLink;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final SheetContent sheetContent;

    /* compiled from: FlightsBaggageAvailableJourneySelectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/c2$a;", "", "", "__typename", "Lmp/j3;", "flightsBaggagePerTravelerFragment", "<init>", "(Ljava/lang/String;Lmp/j3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/j3;", "()Lmp/j3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.c2$a, reason: from toString */
    public static final /* data */ class AncillariesPerTravelerList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsBaggagePerTravelerFragment flightsBaggagePerTravelerFragment;

        public AncillariesPerTravelerList(@NotNull String __typename, @NotNull FlightsBaggagePerTravelerFragment flightsBaggagePerTravelerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsBaggagePerTravelerFragment, "flightsBaggagePerTravelerFragment");
            this.__typename = __typename;
            this.flightsBaggagePerTravelerFragment = flightsBaggagePerTravelerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsBaggagePerTravelerFragment getFlightsBaggagePerTravelerFragment() {
            return this.flightsBaggagePerTravelerFragment;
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
            return Intrinsics.m123810e(this.__typename, ancillariesPerTravelerList.__typename) && Intrinsics.m123810e(this.flightsBaggagePerTravelerFragment, ancillariesPerTravelerList.flightsBaggagePerTravelerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsBaggagePerTravelerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AncillariesPerTravelerList(__typename=" + this.__typename + ", flightsBaggagePerTravelerFragment=" + this.flightsBaggagePerTravelerFragment + ")";
        }
    }

    /* compiled from: FlightsBaggageAvailableJourneySelectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/c2$b;", "", "", "__typename", "Lmp/h6;", "flightsStandardSwitchFragment", "<init>", "(Ljava/lang/String;Lmp/h6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/h6;", "()Lmp/h6;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.c2$b, reason: from toString */
    public static final /* data */ class ApplySameAncillarySwitch {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsStandardSwitchFragment flightsStandardSwitchFragment;

        public ApplySameAncillarySwitch(@NotNull String __typename, @NotNull FlightsStandardSwitchFragment flightsStandardSwitchFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsStandardSwitchFragment, "flightsStandardSwitchFragment");
            this.__typename = __typename;
            this.flightsStandardSwitchFragment = flightsStandardSwitchFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsStandardSwitchFragment getFlightsStandardSwitchFragment() {
            return this.flightsStandardSwitchFragment;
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
            if (!(other instanceof ApplySameAncillarySwitch)) {
                return false;
            }
            ApplySameAncillarySwitch applySameAncillarySwitch = (ApplySameAncillarySwitch) other;
            return Intrinsics.m123810e(this.__typename, applySameAncillarySwitch.__typename) && Intrinsics.m123810e(this.flightsStandardSwitchFragment, applySameAncillarySwitch.flightsStandardSwitchFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsStandardSwitchFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ApplySameAncillarySwitch(__typename=" + this.__typename + ", flightsStandardSwitchFragment=" + this.flightsStandardSwitchFragment + ")";
        }
    }

    /* compiled from: FlightsBaggageAvailableJourneySelectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/c2$c;", "", "", "__typename", "Lmp/u0;", "flightsBagEGDSStandardMessagingCardFragment", "<init>", "(Ljava/lang/String;Lmp/u0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/u0;", "()Lmp/u0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.c2$c, reason: from toString */
    public static final /* data */ class BagAvailabilityMessageCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsBagEGDSStandardMessagingCardFragment flightsBagEGDSStandardMessagingCardFragment;

        public BagAvailabilityMessageCard(@NotNull String __typename, FlightsBagEGDSStandardMessagingCardFragment flightsBagEGDSStandardMessagingCardFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightsBagEGDSStandardMessagingCardFragment = flightsBagEGDSStandardMessagingCardFragment;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsBagEGDSStandardMessagingCardFragment getFlightsBagEGDSStandardMessagingCardFragment() {
            return this.flightsBagEGDSStandardMessagingCardFragment;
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
            if (!(other instanceof BagAvailabilityMessageCard)) {
                return false;
            }
            BagAvailabilityMessageCard bagAvailabilityMessageCard = (BagAvailabilityMessageCard) other;
            return Intrinsics.m123810e(this.__typename, bagAvailabilityMessageCard.__typename) && Intrinsics.m123810e(this.flightsBagEGDSStandardMessagingCardFragment, bagAvailabilityMessageCard.flightsBagEGDSStandardMessagingCardFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightsBagEGDSStandardMessagingCardFragment flightsBagEGDSStandardMessagingCardFragment = this.flightsBagEGDSStandardMessagingCardFragment;
            return iHashCode + (flightsBagEGDSStandardMessagingCardFragment == null ? 0 : flightsBagEGDSStandardMessagingCardFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "BagAvailabilityMessageCard(__typename=" + this.__typename + ", flightsBagEGDSStandardMessagingCardFragment=" + this.flightsBagEGDSStandardMessagingCardFragment + ")";
        }
    }

    /* compiled from: FlightsBaggageAvailableJourneySelectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/c2$d;", "", "", "__typename", "Lmp/s4;", "flightsClickStreamAnalyticsFragment", "<init>", "(Ljava/lang/String;Lmp/s4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/s4;", "()Lmp/s4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.c2$d, reason: from toString */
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

    /* compiled from: FlightsBaggageAvailableJourneySelectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/c2$e;", "", "", "__typename", "Lmp/c1;", "flightsBagExperienceActionLinkFragment", "<init>", "(Ljava/lang/String;Lmp/c1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/c1;", "()Lmp/c1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.c2$e, reason: from toString */
    public static final /* data */ class InfoLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsBagExperienceActionLinkFragment flightsBagExperienceActionLinkFragment;

        public InfoLink(@NotNull String __typename, @NotNull FlightsBagExperienceActionLinkFragment flightsBagExperienceActionLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsBagExperienceActionLinkFragment, "flightsBagExperienceActionLinkFragment");
            this.__typename = __typename;
            this.flightsBagExperienceActionLinkFragment = flightsBagExperienceActionLinkFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsBagExperienceActionLinkFragment getFlightsBagExperienceActionLinkFragment() {
            return this.flightsBagExperienceActionLinkFragment;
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
            if (!(other instanceof InfoLink)) {
                return false;
            }
            InfoLink infoLink = (InfoLink) other;
            return Intrinsics.m123810e(this.__typename, infoLink.__typename) && Intrinsics.m123810e(this.flightsBagExperienceActionLinkFragment, infoLink.flightsBagExperienceActionLinkFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsBagExperienceActionLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "InfoLink(__typename=" + this.__typename + ", flightsBagExperienceActionLinkFragment=" + this.flightsBagExperienceActionLinkFragment + ")";
        }
    }

    /* compiled from: FlightsBaggageAvailableJourneySelectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/c2$f;", "", "", "__typename", "Lmp/x0;", "flightsBagExperienceActionButtonFragment", "<init>", "(Ljava/lang/String;Lmp/x0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/x0;", "()Lmp/x0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.c2$f, reason: from toString */
    public static final /* data */ class NextFlightButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsBagExperienceActionButtonFragment flightsBagExperienceActionButtonFragment;

        public NextFlightButton(@NotNull String __typename, @NotNull FlightsBagExperienceActionButtonFragment flightsBagExperienceActionButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsBagExperienceActionButtonFragment, "flightsBagExperienceActionButtonFragment");
            this.__typename = __typename;
            this.flightsBagExperienceActionButtonFragment = flightsBagExperienceActionButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsBagExperienceActionButtonFragment getFlightsBagExperienceActionButtonFragment() {
            return this.flightsBagExperienceActionButtonFragment;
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
            if (!(other instanceof NextFlightButton)) {
                return false;
            }
            NextFlightButton nextFlightButton = (NextFlightButton) other;
            return Intrinsics.m123810e(this.__typename, nextFlightButton.__typename) && Intrinsics.m123810e(this.flightsBagExperienceActionButtonFragment, nextFlightButton.flightsBagExperienceActionButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsBagExperienceActionButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "NextFlightButton(__typename=" + this.__typename + ", flightsBagExperienceActionButtonFragment=" + this.flightsBagExperienceActionButtonFragment + ")";
        }
    }

    /* compiled from: FlightsBaggageAvailableJourneySelectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/c2$g;", "", "", "__typename", "Lmp/w1;", "flightsBagSizeAndWeightLimitSheetFragment", "<init>", "(Ljava/lang/String;Lmp/w1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/w1;", "()Lmp/w1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.c2$g, reason: from toString */
    public static final /* data */ class SheetContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsBagSizeAndWeightLimitSheetFragment flightsBagSizeAndWeightLimitSheetFragment;

        public SheetContent(@NotNull String __typename, @NotNull FlightsBagSizeAndWeightLimitSheetFragment flightsBagSizeAndWeightLimitSheetFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsBagSizeAndWeightLimitSheetFragment, "flightsBagSizeAndWeightLimitSheetFragment");
            this.__typename = __typename;
            this.flightsBagSizeAndWeightLimitSheetFragment = flightsBagSizeAndWeightLimitSheetFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsBagSizeAndWeightLimitSheetFragment getFlightsBagSizeAndWeightLimitSheetFragment() {
            return this.flightsBagSizeAndWeightLimitSheetFragment;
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
            if (!(other instanceof SheetContent)) {
                return false;
            }
            SheetContent sheetContent = (SheetContent) other;
            return Intrinsics.m123810e(this.__typename, sheetContent.__typename) && Intrinsics.m123810e(this.flightsBagSizeAndWeightLimitSheetFragment, sheetContent.flightsBagSizeAndWeightLimitSheetFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsBagSizeAndWeightLimitSheetFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SheetContent(__typename=" + this.__typename + ", flightsBagSizeAndWeightLimitSheetFragment=" + this.flightsBagSizeAndWeightLimitSheetFragment + ")";
        }
    }

    /* compiled from: FlightsBaggageAvailableJourneySelectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/c2$h;", "", "", "__typename", "Lmp/r1;", "flightsBagSheetTypeFragment", "<init>", "(Ljava/lang/String;Lmp/r1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/r1;", "()Lmp/r1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.c2$h, reason: from toString */
    public static final /* data */ class SizeAndWeightLimitSheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsBagSheetTypeFragment flightsBagSheetTypeFragment;

        public SizeAndWeightLimitSheet(@NotNull String __typename, @NotNull FlightsBagSheetTypeFragment flightsBagSheetTypeFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsBagSheetTypeFragment, "flightsBagSheetTypeFragment");
            this.__typename = __typename;
            this.flightsBagSheetTypeFragment = flightsBagSheetTypeFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsBagSheetTypeFragment getFlightsBagSheetTypeFragment() {
            return this.flightsBagSheetTypeFragment;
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
            if (!(other instanceof SizeAndWeightLimitSheet)) {
                return false;
            }
            SizeAndWeightLimitSheet sizeAndWeightLimitSheet = (SizeAndWeightLimitSheet) other;
            return Intrinsics.m123810e(this.__typename, sizeAndWeightLimitSheet.__typename) && Intrinsics.m123810e(this.flightsBagSheetTypeFragment, sizeAndWeightLimitSheet.flightsBagSheetTypeFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsBagSheetTypeFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SizeAndWeightLimitSheet(__typename=" + this.__typename + ", flightsBagSheetTypeFragment=" + this.flightsBagSheetTypeFragment + ")";
        }
    }

    public FlightsBaggageAvailableJourneySelectionFragment(ApplySameAncillarySwitch applySameAncillarySwitch, List<AncillariesPerTravelerList> list, @NotNull List<EgcsDisplayAnalytic> egcsDisplayAnalytics, NextFlightButton nextFlightButton, SizeAndWeightLimitSheet sizeAndWeightLimitSheet, BagAvailabilityMessageCard bagAvailabilityMessageCard, boolean z14, InfoLink infoLink, SheetContent sheetContent) {
        Intrinsics.checkNotNullParameter(egcsDisplayAnalytics, "egcsDisplayAnalytics");
        this.applySameAncillarySwitch = applySameAncillarySwitch;
        this.ancillariesPerTravelerList = list;
        this.egcsDisplayAnalytics = egcsDisplayAnalytics;
        this.nextFlightButton = nextFlightButton;
        this.sizeAndWeightLimitSheet = sizeAndWeightLimitSheet;
        this.bagAvailabilityMessageCard = bagAvailabilityMessageCard;
        this.shouldApplyBagDisableLogic = z14;
        this.infoLink = infoLink;
        this.sheetContent = sheetContent;
    }

    /* renamed from: a */
    public final List<AncillariesPerTravelerList> m165668a() {
        return this.ancillariesPerTravelerList;
    }

    /* renamed from: b, reason: from getter */
    public final ApplySameAncillarySwitch getApplySameAncillarySwitch() {
        return this.applySameAncillarySwitch;
    }

    /* renamed from: c, reason: from getter */
    public final BagAvailabilityMessageCard getBagAvailabilityMessageCard() {
        return this.bagAvailabilityMessageCard;
    }

    @NotNull
    /* renamed from: d */
    public final List<EgcsDisplayAnalytic> m165671d() {
        return this.egcsDisplayAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final InfoLink getInfoLink() {
        return this.infoLink;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBaggageAvailableJourneySelectionFragment)) {
            return false;
        }
        FlightsBaggageAvailableJourneySelectionFragment flightsBaggageAvailableJourneySelectionFragment = (FlightsBaggageAvailableJourneySelectionFragment) other;
        return Intrinsics.m123810e(this.applySameAncillarySwitch, flightsBaggageAvailableJourneySelectionFragment.applySameAncillarySwitch) && Intrinsics.m123810e(this.ancillariesPerTravelerList, flightsBaggageAvailableJourneySelectionFragment.ancillariesPerTravelerList) && Intrinsics.m123810e(this.egcsDisplayAnalytics, flightsBaggageAvailableJourneySelectionFragment.egcsDisplayAnalytics) && Intrinsics.m123810e(this.nextFlightButton, flightsBaggageAvailableJourneySelectionFragment.nextFlightButton) && Intrinsics.m123810e(this.sizeAndWeightLimitSheet, flightsBaggageAvailableJourneySelectionFragment.sizeAndWeightLimitSheet) && Intrinsics.m123810e(this.bagAvailabilityMessageCard, flightsBaggageAvailableJourneySelectionFragment.bagAvailabilityMessageCard) && this.shouldApplyBagDisableLogic == flightsBaggageAvailableJourneySelectionFragment.shouldApplyBagDisableLogic && Intrinsics.m123810e(this.infoLink, flightsBaggageAvailableJourneySelectionFragment.infoLink) && Intrinsics.m123810e(this.sheetContent, flightsBaggageAvailableJourneySelectionFragment.sheetContent);
    }

    /* renamed from: f, reason: from getter */
    public final NextFlightButton getNextFlightButton() {
        return this.nextFlightButton;
    }

    /* renamed from: g, reason: from getter */
    public final SheetContent getSheetContent() {
        return this.sheetContent;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getShouldApplyBagDisableLogic() {
        return this.shouldApplyBagDisableLogic;
    }

    public int hashCode() {
        ApplySameAncillarySwitch applySameAncillarySwitch = this.applySameAncillarySwitch;
        int iHashCode = (applySameAncillarySwitch == null ? 0 : applySameAncillarySwitch.hashCode()) * 31;
        List<AncillariesPerTravelerList> list = this.ancillariesPerTravelerList;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.egcsDisplayAnalytics.hashCode()) * 31;
        NextFlightButton nextFlightButton = this.nextFlightButton;
        int iHashCode3 = (iHashCode2 + (nextFlightButton == null ? 0 : nextFlightButton.hashCode())) * 31;
        SizeAndWeightLimitSheet sizeAndWeightLimitSheet = this.sizeAndWeightLimitSheet;
        int iHashCode4 = (iHashCode3 + (sizeAndWeightLimitSheet == null ? 0 : sizeAndWeightLimitSheet.hashCode())) * 31;
        BagAvailabilityMessageCard bagAvailabilityMessageCard = this.bagAvailabilityMessageCard;
        int iHashCode5 = (((iHashCode4 + (bagAvailabilityMessageCard == null ? 0 : bagAvailabilityMessageCard.hashCode())) * 31) + Boolean.hashCode(this.shouldApplyBagDisableLogic)) * 31;
        InfoLink infoLink = this.infoLink;
        int iHashCode6 = (iHashCode5 + (infoLink == null ? 0 : infoLink.hashCode())) * 31;
        SheetContent sheetContent = this.sheetContent;
        return iHashCode6 + (sheetContent != null ? sheetContent.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final SizeAndWeightLimitSheet getSizeAndWeightLimitSheet() {
        return this.sizeAndWeightLimitSheet;
    }

    @NotNull
    public String toString() {
        return "FlightsBaggageAvailableJourneySelectionFragment(applySameAncillarySwitch=" + this.applySameAncillarySwitch + ", ancillariesPerTravelerList=" + this.ancillariesPerTravelerList + ", egcsDisplayAnalytics=" + this.egcsDisplayAnalytics + ", nextFlightButton=" + this.nextFlightButton + ", sizeAndWeightLimitSheet=" + this.sizeAndWeightLimitSheet + ", bagAvailabilityMessageCard=" + this.bagAvailabilityMessageCard + ", shouldApplyBagDisableLogic=" + this.shouldApplyBagDisableLogic + ", infoLink=" + this.infoLink + ", sheetContent=" + this.sheetContent + ")";
    }
}
