package l62;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC50792ty;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneClickFareUpgradeLoadedDataHelper.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0081\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001e\u0010+R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b#\u0010,\u001a\u0004\b)\u0010\u0017R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b'\u00100\u001a\u0004\b%\u00101¨\u00062"}, m122960d2 = {"Ll62/y;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Ll62/r;", "journeyInfoSectionData", "Ll62/g;", "selectedFareSection", "Ll62/h;", "upgradeFareSection", "Lmd0/ty;", "cardStatus", "", "scrollIndex", "Lmd0/c81;", "selectedOfferToken", "Ll62/e;", "maxSectionsCount", "<init>", "(Ljava/lang/String;Ll62/r;Ll62/g;Ll62/h;Lmd0/ty;ILmd0/c81;Ll62/e;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll62/r;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ll62/r;", "Ll62/g;", PhoneLaunchActivity.TAG, "()Ll62/g;", "d", "Ll62/h;", "h", "()Ll62/h;", "e", "Lmd0/ty;", "()Lmd0/ty;", "I", "g", "Lmd0/c81;", "()Lmd0/c81;", "Ll62/e;", "()Ll62/e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l62.y, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class OneClickFareUpgradeLoadedCard {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final JourneyInfoSectionData journeyInfoSectionData;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final FlightsOneClickFareUpgradeSelectedFareSection selectedFareSection;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FlightsOneClickFareUpgradedFareSection upgradeFareSection;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EnumC50792ty cardStatus;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int scrollIndex;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final FlightsOneClickFareLastSelectedTokensInput selectedOfferToken;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsOneClickFareUpgradeMaxFareSection maxSectionsCount;

    public OneClickFareUpgradeLoadedCard(String str, JourneyInfoSectionData journeyInfoSectionData, FlightsOneClickFareUpgradeSelectedFareSection flightsOneClickFareUpgradeSelectedFareSection, FlightsOneClickFareUpgradedFareSection flightsOneClickFareUpgradedFareSection, EnumC50792ty enumC50792ty, int i14, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, @NotNull FlightsOneClickFareUpgradeMaxFareSection maxSectionsCount) {
        Intrinsics.checkNotNullParameter(maxSectionsCount, "maxSectionsCount");
        this.accessibility = str;
        this.journeyInfoSectionData = journeyInfoSectionData;
        this.selectedFareSection = flightsOneClickFareUpgradeSelectedFareSection;
        this.upgradeFareSection = flightsOneClickFareUpgradedFareSection;
        this.cardStatus = enumC50792ty;
        this.scrollIndex = i14;
        this.selectedOfferToken = flightsOneClickFareLastSelectedTokensInput;
        this.maxSectionsCount = maxSectionsCount;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final EnumC50792ty getCardStatus() {
        return this.cardStatus;
    }

    /* renamed from: c, reason: from getter */
    public final JourneyInfoSectionData getJourneyInfoSectionData() {
        return this.journeyInfoSectionData;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final FlightsOneClickFareUpgradeMaxFareSection getMaxSectionsCount() {
        return this.maxSectionsCount;
    }

    /* renamed from: e, reason: from getter */
    public final int getScrollIndex() {
        return this.scrollIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneClickFareUpgradeLoadedCard)) {
            return false;
        }
        OneClickFareUpgradeLoadedCard oneClickFareUpgradeLoadedCard = (OneClickFareUpgradeLoadedCard) other;
        return Intrinsics.m123810e(this.accessibility, oneClickFareUpgradeLoadedCard.accessibility) && Intrinsics.m123810e(this.journeyInfoSectionData, oneClickFareUpgradeLoadedCard.journeyInfoSectionData) && Intrinsics.m123810e(this.selectedFareSection, oneClickFareUpgradeLoadedCard.selectedFareSection) && Intrinsics.m123810e(this.upgradeFareSection, oneClickFareUpgradeLoadedCard.upgradeFareSection) && this.cardStatus == oneClickFareUpgradeLoadedCard.cardStatus && this.scrollIndex == oneClickFareUpgradeLoadedCard.scrollIndex && Intrinsics.m123810e(this.selectedOfferToken, oneClickFareUpgradeLoadedCard.selectedOfferToken) && Intrinsics.m123810e(this.maxSectionsCount, oneClickFareUpgradeLoadedCard.maxSectionsCount);
    }

    /* renamed from: f, reason: from getter */
    public final FlightsOneClickFareUpgradeSelectedFareSection getSelectedFareSection() {
        return this.selectedFareSection;
    }

    /* renamed from: g, reason: from getter */
    public final FlightsOneClickFareLastSelectedTokensInput getSelectedOfferToken() {
        return this.selectedOfferToken;
    }

    /* renamed from: h, reason: from getter */
    public final FlightsOneClickFareUpgradedFareSection getUpgradeFareSection() {
        return this.upgradeFareSection;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        JourneyInfoSectionData journeyInfoSectionData = this.journeyInfoSectionData;
        int iHashCode2 = (iHashCode + (journeyInfoSectionData == null ? 0 : journeyInfoSectionData.hashCode())) * 31;
        FlightsOneClickFareUpgradeSelectedFareSection flightsOneClickFareUpgradeSelectedFareSection = this.selectedFareSection;
        int iHashCode3 = (iHashCode2 + (flightsOneClickFareUpgradeSelectedFareSection == null ? 0 : flightsOneClickFareUpgradeSelectedFareSection.hashCode())) * 31;
        FlightsOneClickFareUpgradedFareSection flightsOneClickFareUpgradedFareSection = this.upgradeFareSection;
        int iHashCode4 = (iHashCode3 + (flightsOneClickFareUpgradedFareSection == null ? 0 : flightsOneClickFareUpgradedFareSection.hashCode())) * 31;
        EnumC50792ty enumC50792ty = this.cardStatus;
        int iHashCode5 = (((iHashCode4 + (enumC50792ty == null ? 0 : enumC50792ty.hashCode())) * 31) + Integer.hashCode(this.scrollIndex)) * 31;
        FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput = this.selectedOfferToken;
        return ((iHashCode5 + (flightsOneClickFareLastSelectedTokensInput != null ? flightsOneClickFareLastSelectedTokensInput.hashCode() : 0)) * 31) + this.maxSectionsCount.hashCode();
    }

    @NotNull
    public String toString() {
        return "OneClickFareUpgradeLoadedCard(accessibility=" + this.accessibility + ", journeyInfoSectionData=" + this.journeyInfoSectionData + ", selectedFareSection=" + this.selectedFareSection + ", upgradeFareSection=" + this.upgradeFareSection + ", cardStatus=" + this.cardStatus + ", scrollIndex=" + this.scrollIndex + ", selectedOfferToken=" + this.selectedOfferToken + ", maxSectionsCount=" + this.maxSectionsCount + ")";
    }
}
