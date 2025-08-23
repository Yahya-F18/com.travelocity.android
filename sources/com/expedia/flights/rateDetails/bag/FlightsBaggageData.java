package com.expedia.flights.rateDetails.bag;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;

/* compiled from: FlightsBaggageAncillaryDataProvider.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JH\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0011¨\u0006#"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/bag/FlightsBaggageData;", "", "", "toolbarTitle", "journeyContinuationId", "selectedOfferToken", "ancillaryId", "Lro/b$b;", "baggageAncillaryDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lro/b$b;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lro/b$b;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lro/b$b;)Lcom/expedia/flights/rateDetails/bag/FlightsBaggageData;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getToolbarTitle", "getJourneyContinuationId", "getSelectedOfferToken", "getAncillaryId", "Lro/b$b;", "getBaggageAncillaryDetails", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightsBaggageData {
    public static final int $stable = AndroidFlightsAncillarySummaryLoadingQuery.BaggageDetails.f263881c;
    private final String ancillaryId;
    private final AndroidFlightsAncillarySummaryLoadingQuery.BaggageDetails baggageAncillaryDetails;

    @NotNull
    private final String journeyContinuationId;
    private final String selectedOfferToken;

    @NotNull
    private final String toolbarTitle;

    public FlightsBaggageData(@NotNull String toolbarTitle, @NotNull String journeyContinuationId, String str, String str2, AndroidFlightsAncillarySummaryLoadingQuery.BaggageDetails baggageDetails) {
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        this.toolbarTitle = toolbarTitle;
        this.journeyContinuationId = journeyContinuationId;
        this.selectedOfferToken = str;
        this.ancillaryId = str2;
        this.baggageAncillaryDetails = baggageDetails;
    }

    public static /* synthetic */ FlightsBaggageData copy$default(FlightsBaggageData flightsBaggageData, String str, String str2, String str3, String str4, AndroidFlightsAncillarySummaryLoadingQuery.BaggageDetails baggageDetails, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = flightsBaggageData.toolbarTitle;
        }
        if ((i14 & 2) != 0) {
            str2 = flightsBaggageData.journeyContinuationId;
        }
        if ((i14 & 4) != 0) {
            str3 = flightsBaggageData.selectedOfferToken;
        }
        if ((i14 & 8) != 0) {
            str4 = flightsBaggageData.ancillaryId;
        }
        if ((i14 & 16) != 0) {
            baggageDetails = flightsBaggageData.baggageAncillaryDetails;
        }
        AndroidFlightsAncillarySummaryLoadingQuery.BaggageDetails baggageDetails2 = baggageDetails;
        String str5 = str3;
        return flightsBaggageData.copy(str, str2, str5, str4, baggageDetails2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSelectedOfferToken() {
        return this.selectedOfferToken;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAncillaryId() {
        return this.ancillaryId;
    }

    /* renamed from: component5, reason: from getter */
    public final AndroidFlightsAncillarySummaryLoadingQuery.BaggageDetails getBaggageAncillaryDetails() {
        return this.baggageAncillaryDetails;
    }

    @NotNull
    public final FlightsBaggageData copy(@NotNull String toolbarTitle, @NotNull String journeyContinuationId, String selectedOfferToken, String ancillaryId, AndroidFlightsAncillarySummaryLoadingQuery.BaggageDetails baggageAncillaryDetails) {
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        return new FlightsBaggageData(toolbarTitle, journeyContinuationId, selectedOfferToken, ancillaryId, baggageAncillaryDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBaggageData)) {
            return false;
        }
        FlightsBaggageData flightsBaggageData = (FlightsBaggageData) other;
        return Intrinsics.m123810e(this.toolbarTitle, flightsBaggageData.toolbarTitle) && Intrinsics.m123810e(this.journeyContinuationId, flightsBaggageData.journeyContinuationId) && Intrinsics.m123810e(this.selectedOfferToken, flightsBaggageData.selectedOfferToken) && Intrinsics.m123810e(this.ancillaryId, flightsBaggageData.ancillaryId) && Intrinsics.m123810e(this.baggageAncillaryDetails, flightsBaggageData.baggageAncillaryDetails);
    }

    public final String getAncillaryId() {
        return this.ancillaryId;
    }

    public final AndroidFlightsAncillarySummaryLoadingQuery.BaggageDetails getBaggageAncillaryDetails() {
        return this.baggageAncillaryDetails;
    }

    @NotNull
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    public final String getSelectedOfferToken() {
        return this.selectedOfferToken;
    }

    @NotNull
    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    public int hashCode() {
        int iHashCode = ((this.toolbarTitle.hashCode() * 31) + this.journeyContinuationId.hashCode()) * 31;
        String str = this.selectedOfferToken;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ancillaryId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        AndroidFlightsAncillarySummaryLoadingQuery.BaggageDetails baggageDetails = this.baggageAncillaryDetails;
        return iHashCode3 + (baggageDetails != null ? baggageDetails.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsBaggageData(toolbarTitle=" + this.toolbarTitle + ", journeyContinuationId=" + this.journeyContinuationId + ", selectedOfferToken=" + this.selectedOfferToken + ", ancillaryId=" + this.ancillaryId + ", baggageAncillaryDetails=" + this.baggageAncillaryDetails + ")";
    }

    public /* synthetic */ FlightsBaggageData(String str, String str2, String str3, String str4, AndroidFlightsAncillarySummaryLoadingQuery.BaggageDetails baggageDetails, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : baggageDetails);
    }
}
