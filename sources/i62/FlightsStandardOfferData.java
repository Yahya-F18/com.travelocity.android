package i62;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.ListingFlightsStandardOffer;

/* compiled from: FlightsStandardOfferView.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u0010(\u001a\u0004\b)\u0010\u0015R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b+\u0010\u0015R\u0019\u0010\f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b,\u0010\u0015R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b&\u0010-\u001a\u0004\b$\u0010.R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0006¢\u0006\f\n\u0004\b/\u0010\u001e\u001a\u0004\b*\u0010 R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b0\u0010(\u001a\u0004\b\u001d\u0010\u0015¨\u00061"}, m122960d2 = {"Li62/d;", "", "", "Lwr/ai$b;", "badgesList", "Li62/a;", "journey", "Lwr/ai$j;", "pricingInformation", "", "hygieneAmenitiesMessage", "urgencyMessage", "pinnedOfferMessage", "Lwr/ai$d;", "flightsOfferAnalytics", "Lwr/ai$g;", "onClickAnalyticsList", "accessibilityMessage", "<init>", "(Ljava/util/List;Li62/a;Lwr/ai$j;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lwr/ai$d;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "Li62/a;", "d", "()Li62/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwr/ai$j;", "g", "()Lwr/ai$j;", "Ljava/lang/String;", "getHygieneAmenitiesMessage", "e", "getUrgencyMessage", PhoneLaunchActivity.TAG, "Lwr/ai$d;", "()Lwr/ai$d;", "h", "i", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i62.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsStandardOfferData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List<ListingFlightsStandardOffer.BadgesList> badgesList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final FlightsOfferJourneyViewData journey;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ListingFlightsStandardOffer.PricingInformation pricingInformation;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String hygieneAmenitiesMessage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String urgencyMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String pinnedOfferMessage;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final ListingFlightsStandardOffer.FlightsOfferAnalytics flightsOfferAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ListingFlightsStandardOffer.OnClickAnalyticsList> onClickAnalyticsList;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String accessibilityMessage;

    public FlightsStandardOfferData(List<ListingFlightsStandardOffer.BadgesList> list, FlightsOfferJourneyViewData flightsOfferJourneyViewData, @NotNull ListingFlightsStandardOffer.PricingInformation pricingInformation, String str, String str2, String str3, @NotNull ListingFlightsStandardOffer.FlightsOfferAnalytics flightsOfferAnalytics, @NotNull List<ListingFlightsStandardOffer.OnClickAnalyticsList> onClickAnalyticsList, String str4) {
        Intrinsics.checkNotNullParameter(pricingInformation, "pricingInformation");
        Intrinsics.checkNotNullParameter(flightsOfferAnalytics, "flightsOfferAnalytics");
        Intrinsics.checkNotNullParameter(onClickAnalyticsList, "onClickAnalyticsList");
        this.badgesList = list;
        this.journey = flightsOfferJourneyViewData;
        this.pricingInformation = pricingInformation;
        this.hygieneAmenitiesMessage = str;
        this.urgencyMessage = str2;
        this.pinnedOfferMessage = str3;
        this.flightsOfferAnalytics = flightsOfferAnalytics;
        this.onClickAnalyticsList = onClickAnalyticsList;
        this.accessibilityMessage = str4;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibilityMessage() {
        return this.accessibilityMessage;
    }

    /* renamed from: b */
    public final List<ListingFlightsStandardOffer.BadgesList> m99998b() {
        return this.badgesList;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ListingFlightsStandardOffer.FlightsOfferAnalytics getFlightsOfferAnalytics() {
        return this.flightsOfferAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final FlightsOfferJourneyViewData getJourney() {
        return this.journey;
    }

    @NotNull
    /* renamed from: e */
    public final List<ListingFlightsStandardOffer.OnClickAnalyticsList> m100001e() {
        return this.onClickAnalyticsList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsStandardOfferData)) {
            return false;
        }
        FlightsStandardOfferData flightsStandardOfferData = (FlightsStandardOfferData) other;
        return Intrinsics.m123810e(this.badgesList, flightsStandardOfferData.badgesList) && Intrinsics.m123810e(this.journey, flightsStandardOfferData.journey) && Intrinsics.m123810e(this.pricingInformation, flightsStandardOfferData.pricingInformation) && Intrinsics.m123810e(this.hygieneAmenitiesMessage, flightsStandardOfferData.hygieneAmenitiesMessage) && Intrinsics.m123810e(this.urgencyMessage, flightsStandardOfferData.urgencyMessage) && Intrinsics.m123810e(this.pinnedOfferMessage, flightsStandardOfferData.pinnedOfferMessage) && Intrinsics.m123810e(this.flightsOfferAnalytics, flightsStandardOfferData.flightsOfferAnalytics) && Intrinsics.m123810e(this.onClickAnalyticsList, flightsStandardOfferData.onClickAnalyticsList) && Intrinsics.m123810e(this.accessibilityMessage, flightsStandardOfferData.accessibilityMessage);
    }

    /* renamed from: f, reason: from getter */
    public final String getPinnedOfferMessage() {
        return this.pinnedOfferMessage;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final ListingFlightsStandardOffer.PricingInformation getPricingInformation() {
        return this.pricingInformation;
    }

    public int hashCode() {
        List<ListingFlightsStandardOffer.BadgesList> list = this.badgesList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        FlightsOfferJourneyViewData flightsOfferJourneyViewData = this.journey;
        int iHashCode2 = (((iHashCode + (flightsOfferJourneyViewData == null ? 0 : flightsOfferJourneyViewData.hashCode())) * 31) + this.pricingInformation.hashCode()) * 31;
        String str = this.hygieneAmenitiesMessage;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.urgencyMessage;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pinnedOfferMessage;
        int iHashCode5 = (((((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.flightsOfferAnalytics.hashCode()) * 31) + this.onClickAnalyticsList.hashCode()) * 31;
        String str4 = this.accessibilityMessage;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsStandardOfferData(badgesList=" + this.badgesList + ", journey=" + this.journey + ", pricingInformation=" + this.pricingInformation + ", hygieneAmenitiesMessage=" + this.hygieneAmenitiesMessage + ", urgencyMessage=" + this.urgencyMessage + ", pinnedOfferMessage=" + this.pinnedOfferMessage + ", flightsOfferAnalytics=" + this.flightsOfferAnalytics + ", onClickAnalyticsList=" + this.onClickAnalyticsList + ", accessibilityMessage=" + this.accessibilityMessage + ")";
    }
}
