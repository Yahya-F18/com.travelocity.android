package com.expedia.flights.rateDetails.ancillary;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsAncillaryData.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryData;", "", "journeyContinuationId", "", "selectedOfferToken", "ancillaryId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getJourneyContinuationId", "()Ljava/lang/String;", "getSelectedOfferToken", "getAncillaryId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightsAncillaryData {
    public static final int $stable = 0;
    private final String ancillaryId;

    @NotNull
    private final String journeyContinuationId;
    private final String selectedOfferToken;

    public FlightsAncillaryData(@NotNull String journeyContinuationId, String str, String str2) {
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        this.journeyContinuationId = journeyContinuationId;
        this.selectedOfferToken = str;
        this.ancillaryId = str2;
    }

    public static /* synthetic */ FlightsAncillaryData copy$default(FlightsAncillaryData flightsAncillaryData, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = flightsAncillaryData.journeyContinuationId;
        }
        if ((i14 & 2) != 0) {
            str2 = flightsAncillaryData.selectedOfferToken;
        }
        if ((i14 & 4) != 0) {
            str3 = flightsAncillaryData.ancillaryId;
        }
        return flightsAncillaryData.copy(str, str2, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSelectedOfferToken() {
        return this.selectedOfferToken;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAncillaryId() {
        return this.ancillaryId;
    }

    @NotNull
    public final FlightsAncillaryData copy(@NotNull String journeyContinuationId, String selectedOfferToken, String ancillaryId) {
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        return new FlightsAncillaryData(journeyContinuationId, selectedOfferToken, ancillaryId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsAncillaryData)) {
            return false;
        }
        FlightsAncillaryData flightsAncillaryData = (FlightsAncillaryData) other;
        return Intrinsics.m123810e(this.journeyContinuationId, flightsAncillaryData.journeyContinuationId) && Intrinsics.m123810e(this.selectedOfferToken, flightsAncillaryData.selectedOfferToken) && Intrinsics.m123810e(this.ancillaryId, flightsAncillaryData.ancillaryId);
    }

    public final String getAncillaryId() {
        return this.ancillaryId;
    }

    @NotNull
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    public final String getSelectedOfferToken() {
        return this.selectedOfferToken;
    }

    public int hashCode() {
        int iHashCode = this.journeyContinuationId.hashCode() * 31;
        String str = this.selectedOfferToken;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ancillaryId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsAncillaryData(journeyContinuationId=" + this.journeyContinuationId + ", selectedOfferToken=" + this.selectedOfferToken + ", ancillaryId=" + this.ancillaryId + ")";
    }

    public /* synthetic */ FlightsAncillaryData(String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3);
    }
}
