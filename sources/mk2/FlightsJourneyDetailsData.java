package mk2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.BaggageInformation;
import p714wr.FlightsCategorizedList;
import p714wr.FlightsChangeAndCancellationFeesFragment;
import p714wr.FlightsDetailsAndFaresPresentation;

/* compiled from: FlightsCardData.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001a\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lmk2/g;", "Ljava/io/Serializable;", "Lmk2/a;", "expandoSection", "", "fareSummarySection", "Lwr/p4;", "additionalDetails", "Lwr/k6;", "detailsAndFares", "Llq/a;", "defaultBaggageInformation", "Lwr/d5;", "changeAndCancellationFees", "<init>", "(Lmk2/a;Ljava/lang/String;Lwr/p4;Lwr/k6;Llq/a;Lwr/d5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmk2/a;", "e", "()Lmk2/a;", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "Lwr/p4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwr/p4;", "g", "Lwr/k6;", "()Lwr/k6;", "h", "Llq/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llq/a;", "i", "Lwr/d5;", "b", "()Lwr/d5;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mk2.g, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class FlightsJourneyDetailsData implements Serializable {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FlightDetailsSection expandoSection;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String fareSummarySection;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FlightsCategorizedList additionalDetails;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final FlightsDetailsAndFaresPresentation detailsAndFares;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final BaggageInformation defaultBaggageInformation;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final FlightsChangeAndCancellationFeesFragment changeAndCancellationFees;

    public FlightsJourneyDetailsData(FlightDetailsSection flightDetailsSection, String str, FlightsCategorizedList flightsCategorizedList, FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, BaggageInformation baggageInformation, FlightsChangeAndCancellationFeesFragment flightsChangeAndCancellationFeesFragment) {
        this.expandoSection = flightDetailsSection;
        this.fareSummarySection = str;
        this.additionalDetails = flightsCategorizedList;
        this.detailsAndFares = flightsDetailsAndFaresPresentation;
        this.defaultBaggageInformation = baggageInformation;
        this.changeAndCancellationFees = flightsChangeAndCancellationFeesFragment;
    }

    /* renamed from: a, reason: from getter */
    public final FlightsCategorizedList getAdditionalDetails() {
        return this.additionalDetails;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsChangeAndCancellationFeesFragment getChangeAndCancellationFees() {
        return this.changeAndCancellationFees;
    }

    /* renamed from: c, reason: from getter */
    public final BaggageInformation getDefaultBaggageInformation() {
        return this.defaultBaggageInformation;
    }

    /* renamed from: d, reason: from getter */
    public final FlightsDetailsAndFaresPresentation getDetailsAndFares() {
        return this.detailsAndFares;
    }

    /* renamed from: e, reason: from getter */
    public final FlightDetailsSection getExpandoSection() {
        return this.expandoSection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsJourneyDetailsData)) {
            return false;
        }
        FlightsJourneyDetailsData flightsJourneyDetailsData = (FlightsJourneyDetailsData) other;
        return Intrinsics.m123810e(this.expandoSection, flightsJourneyDetailsData.expandoSection) && Intrinsics.m123810e(this.fareSummarySection, flightsJourneyDetailsData.fareSummarySection) && Intrinsics.m123810e(this.additionalDetails, flightsJourneyDetailsData.additionalDetails) && Intrinsics.m123810e(this.detailsAndFares, flightsJourneyDetailsData.detailsAndFares) && Intrinsics.m123810e(this.defaultBaggageInformation, flightsJourneyDetailsData.defaultBaggageInformation) && Intrinsics.m123810e(this.changeAndCancellationFees, flightsJourneyDetailsData.changeAndCancellationFees);
    }

    /* renamed from: f, reason: from getter */
    public final String getFareSummarySection() {
        return this.fareSummarySection;
    }

    public int hashCode() {
        FlightDetailsSection flightDetailsSection = this.expandoSection;
        int iHashCode = (flightDetailsSection == null ? 0 : flightDetailsSection.hashCode()) * 31;
        String str = this.fareSummarySection;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        FlightsCategorizedList flightsCategorizedList = this.additionalDetails;
        int iHashCode3 = (iHashCode2 + (flightsCategorizedList == null ? 0 : flightsCategorizedList.hashCode())) * 31;
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation = this.detailsAndFares;
        int iHashCode4 = (iHashCode3 + (flightsDetailsAndFaresPresentation == null ? 0 : flightsDetailsAndFaresPresentation.hashCode())) * 31;
        BaggageInformation baggageInformation = this.defaultBaggageInformation;
        int iHashCode5 = (iHashCode4 + (baggageInformation == null ? 0 : baggageInformation.hashCode())) * 31;
        FlightsChangeAndCancellationFeesFragment flightsChangeAndCancellationFeesFragment = this.changeAndCancellationFees;
        return iHashCode5 + (flightsChangeAndCancellationFeesFragment != null ? flightsChangeAndCancellationFeesFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsJourneyDetailsData(expandoSection=" + this.expandoSection + ", fareSummarySection=" + this.fareSummarySection + ", additionalDetails=" + this.additionalDetails + ", detailsAndFares=" + this.detailsAndFares + ", defaultBaggageInformation=" + this.defaultBaggageInformation + ", changeAndCancellationFees=" + this.changeAndCancellationFees + ")";
    }
}
