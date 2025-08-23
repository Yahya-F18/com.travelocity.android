package com.expedia.flights.flightsInfoSite.data;

import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.flights.search.params.FlightsRateDetailsMetaParams;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.ToolbarData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import md0.InsuranceCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsInfoSiteQueryInput.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJn\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\"\u0010\u0017J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b0\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010.\u001a\u0004\b1\u0010\u0017R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b3\u0010\u001bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u00104\u001a\u0004\b5\u0010\u001dR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b7\u0010\u001f¨\u00068"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInputProvider;", "", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "flightSearchParams", "Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;", "flightMetaParams", "", "detailsJCID", CancelUrlParams.obid, FlightsConstants.UPSELL_OFFER_TOKEN, "Lmd0/c81;", "lastSelectedOfferToken", "Lcom/expedia/flights/shared/ToolbarData;", "toolbarData", "Lmd0/hq1;", "insuranceCriteriaInput", "<init>", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/c81;Lcom/expedia/flights/shared/ToolbarData;Lmd0/hq1;)V", "component1", "()Lcom/expedia/bookings/data/flights/FlightSearchParams;", "component2", "()Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "()Lmd0/c81;", "component7", "()Lcom/expedia/flights/shared/ToolbarData;", "component8", "()Lmd0/hq1;", "copy", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/c81;Lcom/expedia/flights/shared/ToolbarData;Lmd0/hq1;)Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInputProvider;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "getFlightSearchParams", "Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;", "getFlightMetaParams", "Ljava/lang/String;", "getDetailsJCID", "getObid", "getUpsellOfferToken", "Lmd0/c81;", "getLastSelectedOfferToken", "Lcom/expedia/flights/shared/ToolbarData;", "getToolbarData", "Lmd0/hq1;", "getInsuranceCriteriaInput", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightsInfoSiteQueryInputProvider {
    public static final int $stable = 8;

    @NotNull
    private final String detailsJCID;
    private final FlightsRateDetailsMetaParams flightMetaParams;
    private final FlightSearchParams flightSearchParams;
    private final InsuranceCriteriaInput insuranceCriteriaInput;
    private final FlightsOneClickFareLastSelectedTokensInput lastSelectedOfferToken;
    private final String obid;
    private final ToolbarData toolbarData;
    private final String upsellOfferToken;

    public FlightsInfoSiteQueryInputProvider(FlightSearchParams flightSearchParams, FlightsRateDetailsMetaParams flightsRateDetailsMetaParams, @NotNull String detailsJCID, String str, String str2, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, ToolbarData toolbarData, InsuranceCriteriaInput insuranceCriteriaInput) {
        Intrinsics.checkNotNullParameter(detailsJCID, "detailsJCID");
        this.flightSearchParams = flightSearchParams;
        this.flightMetaParams = flightsRateDetailsMetaParams;
        this.detailsJCID = detailsJCID;
        this.obid = str;
        this.upsellOfferToken = str2;
        this.lastSelectedOfferToken = flightsOneClickFareLastSelectedTokensInput;
        this.toolbarData = toolbarData;
        this.insuranceCriteriaInput = insuranceCriteriaInput;
    }

    public static /* synthetic */ FlightsInfoSiteQueryInputProvider copy$default(FlightsInfoSiteQueryInputProvider flightsInfoSiteQueryInputProvider, FlightSearchParams flightSearchParams, FlightsRateDetailsMetaParams flightsRateDetailsMetaParams, String str, String str2, String str3, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, ToolbarData toolbarData, InsuranceCriteriaInput insuranceCriteriaInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            flightSearchParams = flightsInfoSiteQueryInputProvider.flightSearchParams;
        }
        if ((i14 & 2) != 0) {
            flightsRateDetailsMetaParams = flightsInfoSiteQueryInputProvider.flightMetaParams;
        }
        if ((i14 & 4) != 0) {
            str = flightsInfoSiteQueryInputProvider.detailsJCID;
        }
        if ((i14 & 8) != 0) {
            str2 = flightsInfoSiteQueryInputProvider.obid;
        }
        if ((i14 & 16) != 0) {
            str3 = flightsInfoSiteQueryInputProvider.upsellOfferToken;
        }
        if ((i14 & 32) != 0) {
            flightsOneClickFareLastSelectedTokensInput = flightsInfoSiteQueryInputProvider.lastSelectedOfferToken;
        }
        if ((i14 & 64) != 0) {
            toolbarData = flightsInfoSiteQueryInputProvider.toolbarData;
        }
        if ((i14 & 128) != 0) {
            insuranceCriteriaInput = flightsInfoSiteQueryInputProvider.insuranceCriteriaInput;
        }
        ToolbarData toolbarData2 = toolbarData;
        InsuranceCriteriaInput insuranceCriteriaInput2 = insuranceCriteriaInput;
        String str4 = str3;
        FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput2 = flightsOneClickFareLastSelectedTokensInput;
        return flightsInfoSiteQueryInputProvider.copy(flightSearchParams, flightsRateDetailsMetaParams, str, str2, str4, flightsOneClickFareLastSelectedTokensInput2, toolbarData2, insuranceCriteriaInput2);
    }

    /* renamed from: component1, reason: from getter */
    public final FlightSearchParams getFlightSearchParams() {
        return this.flightSearchParams;
    }

    /* renamed from: component2, reason: from getter */
    public final FlightsRateDetailsMetaParams getFlightMetaParams() {
        return this.flightMetaParams;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getDetailsJCID() {
        return this.detailsJCID;
    }

    /* renamed from: component4, reason: from getter */
    public final String getObid() {
        return this.obid;
    }

    /* renamed from: component5, reason: from getter */
    public final String getUpsellOfferToken() {
        return this.upsellOfferToken;
    }

    /* renamed from: component6, reason: from getter */
    public final FlightsOneClickFareLastSelectedTokensInput getLastSelectedOfferToken() {
        return this.lastSelectedOfferToken;
    }

    /* renamed from: component7, reason: from getter */
    public final ToolbarData getToolbarData() {
        return this.toolbarData;
    }

    /* renamed from: component8, reason: from getter */
    public final InsuranceCriteriaInput getInsuranceCriteriaInput() {
        return this.insuranceCriteriaInput;
    }

    @NotNull
    public final FlightsInfoSiteQueryInputProvider copy(FlightSearchParams flightSearchParams, FlightsRateDetailsMetaParams flightMetaParams, @NotNull String detailsJCID, String obid, String upsellOfferToken, FlightsOneClickFareLastSelectedTokensInput lastSelectedOfferToken, ToolbarData toolbarData, InsuranceCriteriaInput insuranceCriteriaInput) {
        Intrinsics.checkNotNullParameter(detailsJCID, "detailsJCID");
        return new FlightsInfoSiteQueryInputProvider(flightSearchParams, flightMetaParams, detailsJCID, obid, upsellOfferToken, lastSelectedOfferToken, toolbarData, insuranceCriteriaInput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsInfoSiteQueryInputProvider)) {
            return false;
        }
        FlightsInfoSiteQueryInputProvider flightsInfoSiteQueryInputProvider = (FlightsInfoSiteQueryInputProvider) other;
        return Intrinsics.m123810e(this.flightSearchParams, flightsInfoSiteQueryInputProvider.flightSearchParams) && Intrinsics.m123810e(this.flightMetaParams, flightsInfoSiteQueryInputProvider.flightMetaParams) && Intrinsics.m123810e(this.detailsJCID, flightsInfoSiteQueryInputProvider.detailsJCID) && Intrinsics.m123810e(this.obid, flightsInfoSiteQueryInputProvider.obid) && Intrinsics.m123810e(this.upsellOfferToken, flightsInfoSiteQueryInputProvider.upsellOfferToken) && Intrinsics.m123810e(this.lastSelectedOfferToken, flightsInfoSiteQueryInputProvider.lastSelectedOfferToken) && Intrinsics.m123810e(this.toolbarData, flightsInfoSiteQueryInputProvider.toolbarData) && Intrinsics.m123810e(this.insuranceCriteriaInput, flightsInfoSiteQueryInputProvider.insuranceCriteriaInput);
    }

    @NotNull
    public final String getDetailsJCID() {
        return this.detailsJCID;
    }

    public final FlightsRateDetailsMetaParams getFlightMetaParams() {
        return this.flightMetaParams;
    }

    public final FlightSearchParams getFlightSearchParams() {
        return this.flightSearchParams;
    }

    public final InsuranceCriteriaInput getInsuranceCriteriaInput() {
        return this.insuranceCriteriaInput;
    }

    public final FlightsOneClickFareLastSelectedTokensInput getLastSelectedOfferToken() {
        return this.lastSelectedOfferToken;
    }

    public final String getObid() {
        return this.obid;
    }

    public final ToolbarData getToolbarData() {
        return this.toolbarData;
    }

    public final String getUpsellOfferToken() {
        return this.upsellOfferToken;
    }

    public int hashCode() {
        FlightSearchParams flightSearchParams = this.flightSearchParams;
        int iHashCode = (flightSearchParams == null ? 0 : flightSearchParams.hashCode()) * 31;
        FlightsRateDetailsMetaParams flightsRateDetailsMetaParams = this.flightMetaParams;
        int iHashCode2 = (((iHashCode + (flightsRateDetailsMetaParams == null ? 0 : flightsRateDetailsMetaParams.hashCode())) * 31) + this.detailsJCID.hashCode()) * 31;
        String str = this.obid;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.upsellOfferToken;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput = this.lastSelectedOfferToken;
        int iHashCode5 = (iHashCode4 + (flightsOneClickFareLastSelectedTokensInput == null ? 0 : flightsOneClickFareLastSelectedTokensInput.hashCode())) * 31;
        ToolbarData toolbarData = this.toolbarData;
        int iHashCode6 = (iHashCode5 + (toolbarData == null ? 0 : toolbarData.hashCode())) * 31;
        InsuranceCriteriaInput insuranceCriteriaInput = this.insuranceCriteriaInput;
        return iHashCode6 + (insuranceCriteriaInput != null ? insuranceCriteriaInput.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsInfoSiteQueryInputProvider(flightSearchParams=" + this.flightSearchParams + ", flightMetaParams=" + this.flightMetaParams + ", detailsJCID=" + this.detailsJCID + ", obid=" + this.obid + ", upsellOfferToken=" + this.upsellOfferToken + ", lastSelectedOfferToken=" + this.lastSelectedOfferToken + ", toolbarData=" + this.toolbarData + ", insuranceCriteriaInput=" + this.insuranceCriteriaInput + ")";
    }

    public /* synthetic */ FlightsInfoSiteQueryInputProvider(FlightSearchParams flightSearchParams, FlightsRateDetailsMetaParams flightsRateDetailsMetaParams, String str, String str2, String str3, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, ToolbarData toolbarData, InsuranceCriteriaInput insuranceCriteriaInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(flightSearchParams, flightsRateDetailsMetaParams, str, str2, str3, flightsOneClickFareLastSelectedTokensInput, (i14 & 64) != 0 ? null : toolbarData, (i14 & 128) != 0 ? null : insuranceCriteriaInput);
    }
}
