package w32;

import a42.FlightsBagSizeAndWeightLimitSheetData;
import a42.FlightsBagsSizeAndWeightInfoLink;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mp.FlightsBagEGDSStandardMessagingCardFragment;
import mp.FlightsBagExperienceActionButtonFragment;
import mp.FlightsBaggageAvailableJourneySelectionFragment;
import mp.FlightsStandardSwitchFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: BagDetailsResult.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b$\u00101R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b*\u00102\u001a\u0004\b/\u00103R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001f\u001a\u0004\b(\u0010 ¨\u00064"}, m122960d2 = {"Lw32/m;", "", "", "Lmp/c2$a;", "ancillariesPerTravelerList", "Lmp/h6;", "applySameAncillarySwitch", "Lmp/x0;", "nextFlightButton", "La42/b;", "sizeAndWeightLimitLink", "La42/a;", "sizeAndWeightLimitSheetData", "Lmp/u0;", "bagAvailabilityMessageCard", "", "shouldApplyBagDisableLogic", "Lmp/c2$d;", "egcsDisplayAnalytics", "<init>", "(Ljava/util/List;Lmp/h6;Lmp/x0;La42/b;La42/a;Lmp/u0;ZLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lmp/h6;", "()Lmp/h6;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmp/x0;", "e", "()Lmp/x0;", "d", "La42/b;", "g", "()La42/b;", "La42/a;", "h", "()La42/a;", PhoneLaunchActivity.TAG, "Lmp/u0;", "()Lmp/u0;", "Z", "()Z", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w32.m, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class JourneyAncillaryDetails {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List<FlightsBaggageAvailableJourneySelectionFragment.AncillariesPerTravelerList> ancillariesPerTravelerList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final FlightsStandardSwitchFragment applySameAncillarySwitch;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final FlightsBagExperienceActionButtonFragment nextFlightButton;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FlightsBagsSizeAndWeightInfoLink sizeAndWeightLimitLink;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final FlightsBagSizeAndWeightLimitSheetData sizeAndWeightLimitSheetData;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FlightsBagEGDSStandardMessagingCardFragment bagAvailabilityMessageCard;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean shouldApplyBagDisableLogic;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<FlightsBaggageAvailableJourneySelectionFragment.EgcsDisplayAnalytic> egcsDisplayAnalytics;

    public JourneyAncillaryDetails(List<FlightsBaggageAvailableJourneySelectionFragment.AncillariesPerTravelerList> list, FlightsStandardSwitchFragment flightsStandardSwitchFragment, FlightsBagExperienceActionButtonFragment flightsBagExperienceActionButtonFragment, FlightsBagsSizeAndWeightInfoLink flightsBagsSizeAndWeightInfoLink, FlightsBagSizeAndWeightLimitSheetData flightsBagSizeAndWeightLimitSheetData, FlightsBagEGDSStandardMessagingCardFragment flightsBagEGDSStandardMessagingCardFragment, boolean z14, List<FlightsBaggageAvailableJourneySelectionFragment.EgcsDisplayAnalytic> list2) {
        this.ancillariesPerTravelerList = list;
        this.applySameAncillarySwitch = flightsStandardSwitchFragment;
        this.nextFlightButton = flightsBagExperienceActionButtonFragment;
        this.sizeAndWeightLimitLink = flightsBagsSizeAndWeightInfoLink;
        this.sizeAndWeightLimitSheetData = flightsBagSizeAndWeightLimitSheetData;
        this.bagAvailabilityMessageCard = flightsBagEGDSStandardMessagingCardFragment;
        this.shouldApplyBagDisableLogic = z14;
        this.egcsDisplayAnalytics = list2;
    }

    /* renamed from: a */
    public final List<FlightsBaggageAvailableJourneySelectionFragment.AncillariesPerTravelerList> m247527a() {
        return this.ancillariesPerTravelerList;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsStandardSwitchFragment getApplySameAncillarySwitch() {
        return this.applySameAncillarySwitch;
    }

    /* renamed from: c, reason: from getter */
    public final FlightsBagEGDSStandardMessagingCardFragment getBagAvailabilityMessageCard() {
        return this.bagAvailabilityMessageCard;
    }

    /* renamed from: d */
    public final List<FlightsBaggageAvailableJourneySelectionFragment.EgcsDisplayAnalytic> m247530d() {
        return this.egcsDisplayAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final FlightsBagExperienceActionButtonFragment getNextFlightButton() {
        return this.nextFlightButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyAncillaryDetails)) {
            return false;
        }
        JourneyAncillaryDetails journeyAncillaryDetails = (JourneyAncillaryDetails) other;
        return Intrinsics.m123810e(this.ancillariesPerTravelerList, journeyAncillaryDetails.ancillariesPerTravelerList) && Intrinsics.m123810e(this.applySameAncillarySwitch, journeyAncillaryDetails.applySameAncillarySwitch) && Intrinsics.m123810e(this.nextFlightButton, journeyAncillaryDetails.nextFlightButton) && Intrinsics.m123810e(this.sizeAndWeightLimitLink, journeyAncillaryDetails.sizeAndWeightLimitLink) && Intrinsics.m123810e(this.sizeAndWeightLimitSheetData, journeyAncillaryDetails.sizeAndWeightLimitSheetData) && Intrinsics.m123810e(this.bagAvailabilityMessageCard, journeyAncillaryDetails.bagAvailabilityMessageCard) && this.shouldApplyBagDisableLogic == journeyAncillaryDetails.shouldApplyBagDisableLogic && Intrinsics.m123810e(this.egcsDisplayAnalytics, journeyAncillaryDetails.egcsDisplayAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getShouldApplyBagDisableLogic() {
        return this.shouldApplyBagDisableLogic;
    }

    /* renamed from: g, reason: from getter */
    public final FlightsBagsSizeAndWeightInfoLink getSizeAndWeightLimitLink() {
        return this.sizeAndWeightLimitLink;
    }

    /* renamed from: h, reason: from getter */
    public final FlightsBagSizeAndWeightLimitSheetData getSizeAndWeightLimitSheetData() {
        return this.sizeAndWeightLimitSheetData;
    }

    public int hashCode() {
        List<FlightsBaggageAvailableJourneySelectionFragment.AncillariesPerTravelerList> list = this.ancillariesPerTravelerList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        FlightsStandardSwitchFragment flightsStandardSwitchFragment = this.applySameAncillarySwitch;
        int iHashCode2 = (iHashCode + (flightsStandardSwitchFragment == null ? 0 : flightsStandardSwitchFragment.hashCode())) * 31;
        FlightsBagExperienceActionButtonFragment flightsBagExperienceActionButtonFragment = this.nextFlightButton;
        int iHashCode3 = (iHashCode2 + (flightsBagExperienceActionButtonFragment == null ? 0 : flightsBagExperienceActionButtonFragment.hashCode())) * 31;
        FlightsBagsSizeAndWeightInfoLink flightsBagsSizeAndWeightInfoLink = this.sizeAndWeightLimitLink;
        int iHashCode4 = (iHashCode3 + (flightsBagsSizeAndWeightInfoLink == null ? 0 : flightsBagsSizeAndWeightInfoLink.hashCode())) * 31;
        FlightsBagSizeAndWeightLimitSheetData flightsBagSizeAndWeightLimitSheetData = this.sizeAndWeightLimitSheetData;
        int iHashCode5 = (iHashCode4 + (flightsBagSizeAndWeightLimitSheetData == null ? 0 : flightsBagSizeAndWeightLimitSheetData.hashCode())) * 31;
        FlightsBagEGDSStandardMessagingCardFragment flightsBagEGDSStandardMessagingCardFragment = this.bagAvailabilityMessageCard;
        int iHashCode6 = (((iHashCode5 + (flightsBagEGDSStandardMessagingCardFragment == null ? 0 : flightsBagEGDSStandardMessagingCardFragment.hashCode())) * 31) + Boolean.hashCode(this.shouldApplyBagDisableLogic)) * 31;
        List<FlightsBaggageAvailableJourneySelectionFragment.EgcsDisplayAnalytic> list2 = this.egcsDisplayAnalytics;
        return iHashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "JourneyAncillaryDetails(ancillariesPerTravelerList=" + this.ancillariesPerTravelerList + ", applySameAncillarySwitch=" + this.applySameAncillarySwitch + ", nextFlightButton=" + this.nextFlightButton + ", sizeAndWeightLimitLink=" + this.sizeAndWeightLimitLink + ", sizeAndWeightLimitSheetData=" + this.sizeAndWeightLimitSheetData + ", bagAvailabilityMessageCard=" + this.bagAvailabilityMessageCard + ", shouldApplyBagDisableLogic=" + this.shouldApplyBagDisableLogic + ", egcsDisplayAnalytics=" + this.egcsDisplayAnalytics + ")";
    }
}
