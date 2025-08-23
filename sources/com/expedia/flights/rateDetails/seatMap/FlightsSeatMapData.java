package com.expedia.flights.rateDetails.seatMap;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;

/* compiled from: FlightsSeatMapData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JT\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010\u0013R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010\u0015¨\u0006)"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/seatMap/FlightsSeatMapData;", "", "", "toolbarTitle", "journeyContinuationId", "selectedOfferToken", "ancillaryId", "Lro/b$r;", "seatAncillaryDetails", "Lro/b$s;", "seatCellDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lro/b$r;Lro/b$s;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lro/b$r;", "component6", "()Lro/b$s;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lro/b$r;Lro/b$s;)Lcom/expedia/flights/rateDetails/seatMap/FlightsSeatMapData;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getToolbarTitle", "getJourneyContinuationId", "getSelectedOfferToken", "getAncillaryId", "Lro/b$r;", "getSeatAncillaryDetails", "Lro/b$s;", "getSeatCellDetails", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightsSeatMapData {
    public static final int $stable = AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails.f263920c | AndroidFlightsAncillarySummaryLoadingQuery.SeatAncillaryDetails.f263917c;
    private final String ancillaryId;

    @NotNull
    private final String journeyContinuationId;
    private final AndroidFlightsAncillarySummaryLoadingQuery.SeatAncillaryDetails seatAncillaryDetails;
    private final AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails;
    private final String selectedOfferToken;

    @NotNull
    private final String toolbarTitle;

    public FlightsSeatMapData(@NotNull String toolbarTitle, @NotNull String journeyContinuationId, String str, String str2, AndroidFlightsAncillarySummaryLoadingQuery.SeatAncillaryDetails seatAncillaryDetails, AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails) {
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        this.toolbarTitle = toolbarTitle;
        this.journeyContinuationId = journeyContinuationId;
        this.selectedOfferToken = str;
        this.ancillaryId = str2;
        this.seatAncillaryDetails = seatAncillaryDetails;
        this.seatCellDetails = seatCellDetails;
    }

    public static /* synthetic */ FlightsSeatMapData copy$default(FlightsSeatMapData flightsSeatMapData, String str, String str2, String str3, String str4, AndroidFlightsAncillarySummaryLoadingQuery.SeatAncillaryDetails seatAncillaryDetails, AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = flightsSeatMapData.toolbarTitle;
        }
        if ((i14 & 2) != 0) {
            str2 = flightsSeatMapData.journeyContinuationId;
        }
        if ((i14 & 4) != 0) {
            str3 = flightsSeatMapData.selectedOfferToken;
        }
        if ((i14 & 8) != 0) {
            str4 = flightsSeatMapData.ancillaryId;
        }
        if ((i14 & 16) != 0) {
            seatAncillaryDetails = flightsSeatMapData.seatAncillaryDetails;
        }
        if ((i14 & 32) != 0) {
            seatCellDetails = flightsSeatMapData.seatCellDetails;
        }
        AndroidFlightsAncillarySummaryLoadingQuery.SeatAncillaryDetails seatAncillaryDetails2 = seatAncillaryDetails;
        AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails2 = seatCellDetails;
        return flightsSeatMapData.copy(str, str2, str3, str4, seatAncillaryDetails2, seatCellDetails2);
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
    public final AndroidFlightsAncillarySummaryLoadingQuery.SeatAncillaryDetails getSeatAncillaryDetails() {
        return this.seatAncillaryDetails;
    }

    /* renamed from: component6, reason: from getter */
    public final AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails getSeatCellDetails() {
        return this.seatCellDetails;
    }

    @NotNull
    public final FlightsSeatMapData copy(@NotNull String toolbarTitle, @NotNull String journeyContinuationId, String selectedOfferToken, String ancillaryId, AndroidFlightsAncillarySummaryLoadingQuery.SeatAncillaryDetails seatAncillaryDetails, AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails) {
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        return new FlightsSeatMapData(toolbarTitle, journeyContinuationId, selectedOfferToken, ancillaryId, seatAncillaryDetails, seatCellDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSeatMapData)) {
            return false;
        }
        FlightsSeatMapData flightsSeatMapData = (FlightsSeatMapData) other;
        return Intrinsics.m123810e(this.toolbarTitle, flightsSeatMapData.toolbarTitle) && Intrinsics.m123810e(this.journeyContinuationId, flightsSeatMapData.journeyContinuationId) && Intrinsics.m123810e(this.selectedOfferToken, flightsSeatMapData.selectedOfferToken) && Intrinsics.m123810e(this.ancillaryId, flightsSeatMapData.ancillaryId) && Intrinsics.m123810e(this.seatAncillaryDetails, flightsSeatMapData.seatAncillaryDetails) && Intrinsics.m123810e(this.seatCellDetails, flightsSeatMapData.seatCellDetails);
    }

    public final String getAncillaryId() {
        return this.ancillaryId;
    }

    @NotNull
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    public final AndroidFlightsAncillarySummaryLoadingQuery.SeatAncillaryDetails getSeatAncillaryDetails() {
        return this.seatAncillaryDetails;
    }

    public final AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails getSeatCellDetails() {
        return this.seatCellDetails;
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
        AndroidFlightsAncillarySummaryLoadingQuery.SeatAncillaryDetails seatAncillaryDetails = this.seatAncillaryDetails;
        int iHashCode4 = (iHashCode3 + (seatAncillaryDetails == null ? 0 : seatAncillaryDetails.hashCode())) * 31;
        AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails = this.seatCellDetails;
        return iHashCode4 + (seatCellDetails != null ? seatCellDetails.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsSeatMapData(toolbarTitle=" + this.toolbarTitle + ", journeyContinuationId=" + this.journeyContinuationId + ", selectedOfferToken=" + this.selectedOfferToken + ", ancillaryId=" + this.ancillaryId + ", seatAncillaryDetails=" + this.seatAncillaryDetails + ", seatCellDetails=" + this.seatCellDetails + ")";
    }

    public /* synthetic */ FlightsSeatMapData(String str, String str2, String str3, String str4, AndroidFlightsAncillarySummaryLoadingQuery.SeatAncillaryDetails seatAncillaryDetails, AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : seatAncillaryDetails, (i14 & 32) != 0 ? null : seatCellDetails);
    }
}
