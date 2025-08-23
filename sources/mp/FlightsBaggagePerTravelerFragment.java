package mp;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p783yo.FlightsSpannableText;

/* compiled from: FlightsBaggagePerTravelerFragment.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001e\" \u001c.BO\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b \u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001c\u0010+R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b&\u00102¨\u00063"}, m122960d2 = {"Lmp/j3;", "Lma/m0;", "Lmp/j3$a;", "additionalInfo", "", "Lmp/j3$b;", "ancillaryOptions", "", "travelerIndex", "Lmp/j3$e;", "travellerIdentifier", "Lmp/j3$d;", "sizeAndWeightLimitSheetTrigger", "Lmp/j3$c;", "bagAvailabilityMessageCard", "", "isSelectionAvailable", "<init>", "(Lmp/j3$a;Ljava/util/List;ILmp/j3$e;Lmp/j3$d;Lmp/j3$c;Z)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Lmp/j3$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmp/j3$a;", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "I", "g", "Lmp/j3$e;", "()Lmp/j3$e;", "h", "Lmp/j3$d;", "()Lmp/j3$d;", "i", "Lmp/j3$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmp/j3$c;", "j", "Z", "()Z", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.j3, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsBaggagePerTravelerFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AdditionalInfo additionalInfo;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<AncillaryOption> ancillaryOptions;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int travelerIndex;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TravellerIdentifier travellerIdentifier;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final SizeAndWeightLimitSheetTrigger sizeAndWeightLimitSheetTrigger;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final BagAvailabilityMessageCard bagAvailabilityMessageCard;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean isSelectionAvailable;

    /* compiled from: FlightsBaggagePerTravelerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/j3$a;", "", "", "__typename", "Lyo/a;", "flightsSpannableText", "<init>", "(Ljava/lang/String;Lyo/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lyo/a;", "()Lyo/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.j3$a, reason: from toString */
    public static final /* data */ class AdditionalInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSpannableText flightsSpannableText;

        public AdditionalInfo(@NotNull String __typename, @NotNull FlightsSpannableText flightsSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSpannableText, "flightsSpannableText");
            this.__typename = __typename;
            this.flightsSpannableText = flightsSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSpannableText getFlightsSpannableText() {
            return this.flightsSpannableText;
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
            if (!(other instanceof AdditionalInfo)) {
                return false;
            }
            AdditionalInfo additionalInfo = (AdditionalInfo) other;
            return Intrinsics.m123810e(this.__typename, additionalInfo.__typename) && Intrinsics.m123810e(this.flightsSpannableText, additionalInfo.flightsSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdditionalInfo(__typename=" + this.__typename + ", flightsSpannableText=" + this.flightsSpannableText + ")";
        }
    }

    /* compiled from: FlightsBaggagePerTravelerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/j3$b;", "", "", "__typename", "Lmp/k0;", "flightSelectableBaggageCardFragment", "<init>", "(Ljava/lang/String;Lmp/k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/k0;", "()Lmp/k0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.j3$b, reason: from toString */
    public static final /* data */ class AncillaryOption {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightSelectableBaggageCardFragment flightSelectableBaggageCardFragment;

        public AncillaryOption(@NotNull String __typename, @NotNull FlightSelectableBaggageCardFragment flightSelectableBaggageCardFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightSelectableBaggageCardFragment, "flightSelectableBaggageCardFragment");
            this.__typename = __typename;
            this.flightSelectableBaggageCardFragment = flightSelectableBaggageCardFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightSelectableBaggageCardFragment getFlightSelectableBaggageCardFragment() {
            return this.flightSelectableBaggageCardFragment;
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
            if (!(other instanceof AncillaryOption)) {
                return false;
            }
            AncillaryOption ancillaryOption = (AncillaryOption) other;
            return Intrinsics.m123810e(this.__typename, ancillaryOption.__typename) && Intrinsics.m123810e(this.flightSelectableBaggageCardFragment, ancillaryOption.flightSelectableBaggageCardFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightSelectableBaggageCardFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AncillaryOption(__typename=" + this.__typename + ", flightSelectableBaggageCardFragment=" + this.flightSelectableBaggageCardFragment + ")";
        }
    }

    /* compiled from: FlightsBaggagePerTravelerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/j3$c;", "", "", "__typename", "Lmp/u0;", "flightsBagEGDSStandardMessagingCardFragment", "<init>", "(Ljava/lang/String;Lmp/u0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/u0;", "()Lmp/u0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.j3$c, reason: from toString */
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

    /* compiled from: FlightsBaggagePerTravelerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/j3$d;", "", "", "__typename", "Lmp/c1;", "flightsBagExperienceActionLinkFragment", "<init>", "(Ljava/lang/String;Lmp/c1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/c1;", "()Lmp/c1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.j3$d, reason: from toString */
    public static final /* data */ class SizeAndWeightLimitSheetTrigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsBagExperienceActionLinkFragment flightsBagExperienceActionLinkFragment;

        public SizeAndWeightLimitSheetTrigger(@NotNull String __typename, @NotNull FlightsBagExperienceActionLinkFragment flightsBagExperienceActionLinkFragment) {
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
            if (!(other instanceof SizeAndWeightLimitSheetTrigger)) {
                return false;
            }
            SizeAndWeightLimitSheetTrigger sizeAndWeightLimitSheetTrigger = (SizeAndWeightLimitSheetTrigger) other;
            return Intrinsics.m123810e(this.__typename, sizeAndWeightLimitSheetTrigger.__typename) && Intrinsics.m123810e(this.flightsBagExperienceActionLinkFragment, sizeAndWeightLimitSheetTrigger.flightsBagExperienceActionLinkFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsBagExperienceActionLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SizeAndWeightLimitSheetTrigger(__typename=" + this.__typename + ", flightsBagExperienceActionLinkFragment=" + this.flightsBagExperienceActionLinkFragment + ")";
        }
    }

    /* compiled from: FlightsBaggagePerTravelerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/j3$e;", "", "", "__typename", "Lyo/a;", "flightsSpannableText", "<init>", "(Ljava/lang/String;Lyo/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lyo/a;", "()Lyo/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.j3$e, reason: from toString */
    public static final /* data */ class TravellerIdentifier {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSpannableText flightsSpannableText;

        public TravellerIdentifier(@NotNull String __typename, @NotNull FlightsSpannableText flightsSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSpannableText, "flightsSpannableText");
            this.__typename = __typename;
            this.flightsSpannableText = flightsSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSpannableText getFlightsSpannableText() {
            return this.flightsSpannableText;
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
            if (!(other instanceof TravellerIdentifier)) {
                return false;
            }
            TravellerIdentifier travellerIdentifier = (TravellerIdentifier) other;
            return Intrinsics.m123810e(this.__typename, travellerIdentifier.__typename) && Intrinsics.m123810e(this.flightsSpannableText, travellerIdentifier.flightsSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "TravellerIdentifier(__typename=" + this.__typename + ", flightsSpannableText=" + this.flightsSpannableText + ")";
        }
    }

    public FlightsBaggagePerTravelerFragment(AdditionalInfo additionalInfo, List<AncillaryOption> list, int i14, TravellerIdentifier travellerIdentifier, SizeAndWeightLimitSheetTrigger sizeAndWeightLimitSheetTrigger, BagAvailabilityMessageCard bagAvailabilityMessageCard, boolean z14) {
        this.additionalInfo = additionalInfo;
        this.ancillaryOptions = list;
        this.travelerIndex = i14;
        this.travellerIdentifier = travellerIdentifier;
        this.sizeAndWeightLimitSheetTrigger = sizeAndWeightLimitSheetTrigger;
        this.bagAvailabilityMessageCard = bagAvailabilityMessageCard;
        this.isSelectionAvailable = z14;
    }

    /* renamed from: a, reason: from getter */
    public final AdditionalInfo getAdditionalInfo() {
        return this.additionalInfo;
    }

    /* renamed from: b */
    public final List<AncillaryOption> m165858b() {
        return this.ancillaryOptions;
    }

    /* renamed from: c, reason: from getter */
    public final BagAvailabilityMessageCard getBagAvailabilityMessageCard() {
        return this.bagAvailabilityMessageCard;
    }

    /* renamed from: d, reason: from getter */
    public final SizeAndWeightLimitSheetTrigger getSizeAndWeightLimitSheetTrigger() {
        return this.sizeAndWeightLimitSheetTrigger;
    }

    /* renamed from: e, reason: from getter */
    public final int getTravelerIndex() {
        return this.travelerIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBaggagePerTravelerFragment)) {
            return false;
        }
        FlightsBaggagePerTravelerFragment flightsBaggagePerTravelerFragment = (FlightsBaggagePerTravelerFragment) other;
        return Intrinsics.m123810e(this.additionalInfo, flightsBaggagePerTravelerFragment.additionalInfo) && Intrinsics.m123810e(this.ancillaryOptions, flightsBaggagePerTravelerFragment.ancillaryOptions) && this.travelerIndex == flightsBaggagePerTravelerFragment.travelerIndex && Intrinsics.m123810e(this.travellerIdentifier, flightsBaggagePerTravelerFragment.travellerIdentifier) && Intrinsics.m123810e(this.sizeAndWeightLimitSheetTrigger, flightsBaggagePerTravelerFragment.sizeAndWeightLimitSheetTrigger) && Intrinsics.m123810e(this.bagAvailabilityMessageCard, flightsBaggagePerTravelerFragment.bagAvailabilityMessageCard) && this.isSelectionAvailable == flightsBaggagePerTravelerFragment.isSelectionAvailable;
    }

    /* renamed from: f, reason: from getter */
    public final TravellerIdentifier getTravellerIdentifier() {
        return this.travellerIdentifier;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsSelectionAvailable() {
        return this.isSelectionAvailable;
    }

    public int hashCode() {
        AdditionalInfo additionalInfo = this.additionalInfo;
        int iHashCode = (additionalInfo == null ? 0 : additionalInfo.hashCode()) * 31;
        List<AncillaryOption> list = this.ancillaryOptions;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.travelerIndex)) * 31;
        TravellerIdentifier travellerIdentifier = this.travellerIdentifier;
        int iHashCode3 = (iHashCode2 + (travellerIdentifier == null ? 0 : travellerIdentifier.hashCode())) * 31;
        SizeAndWeightLimitSheetTrigger sizeAndWeightLimitSheetTrigger = this.sizeAndWeightLimitSheetTrigger;
        int iHashCode4 = (iHashCode3 + (sizeAndWeightLimitSheetTrigger == null ? 0 : sizeAndWeightLimitSheetTrigger.hashCode())) * 31;
        BagAvailabilityMessageCard bagAvailabilityMessageCard = this.bagAvailabilityMessageCard;
        return ((iHashCode4 + (bagAvailabilityMessageCard != null ? bagAvailabilityMessageCard.hashCode() : 0)) * 31) + Boolean.hashCode(this.isSelectionAvailable);
    }

    @NotNull
    public String toString() {
        return "FlightsBaggagePerTravelerFragment(additionalInfo=" + this.additionalInfo + ", ancillaryOptions=" + this.ancillaryOptions + ", travelerIndex=" + this.travelerIndex + ", travellerIdentifier=" + this.travellerIdentifier + ", sizeAndWeightLimitSheetTrigger=" + this.sizeAndWeightLimitSheetTrigger + ", bagAvailabilityMessageCard=" + this.bagAvailabilityMessageCard + ", isSelectionAvailable=" + this.isSelectionAvailable + ")";
    }
}
