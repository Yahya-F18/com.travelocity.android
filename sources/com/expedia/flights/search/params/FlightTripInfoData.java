package com.expedia.flights.search.params;

import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightTripInfoData.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J:\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/flights/search/params/FlightTripInfoData;", "", "ancillaryType", "", FlightsConstants.LEG_NUMBER, "", "productId", "tripViewId", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getAncillaryType", "()Ljava/lang/String;", "getLegNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getProductId", "getTripViewId", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/flights/search/params/FlightTripInfoData;", "equals", "", "other", "hashCode", "toString", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightTripInfoData {
    public static final int $stable = 0;
    private final String ancillaryType;
    private final Integer legNumber;

    @NotNull
    private final String productId;

    @NotNull
    private final String tripViewId;

    public FlightTripInfoData(String str, Integer num, @NotNull String productId, @NotNull String tripViewId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        this.ancillaryType = str;
        this.legNumber = num;
        this.productId = productId;
        this.tripViewId = tripViewId;
    }

    public static /* synthetic */ FlightTripInfoData copy$default(FlightTripInfoData flightTripInfoData, String str, Integer num, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = flightTripInfoData.ancillaryType;
        }
        if ((i14 & 2) != 0) {
            num = flightTripInfoData.legNumber;
        }
        if ((i14 & 4) != 0) {
            str2 = flightTripInfoData.productId;
        }
        if ((i14 & 8) != 0) {
            str3 = flightTripInfoData.tripViewId;
        }
        return flightTripInfoData.copy(str, num, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAncillaryType() {
        return this.ancillaryType;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getLegNumber() {
        return this.legNumber;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    @NotNull
    public final FlightTripInfoData copy(String ancillaryType, Integer legNumber, @NotNull String productId, @NotNull String tripViewId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        return new FlightTripInfoData(ancillaryType, legNumber, productId, tripViewId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightTripInfoData)) {
            return false;
        }
        FlightTripInfoData flightTripInfoData = (FlightTripInfoData) other;
        return Intrinsics.m123810e(this.ancillaryType, flightTripInfoData.ancillaryType) && Intrinsics.m123810e(this.legNumber, flightTripInfoData.legNumber) && Intrinsics.m123810e(this.productId, flightTripInfoData.productId) && Intrinsics.m123810e(this.tripViewId, flightTripInfoData.tripViewId);
    }

    public final String getAncillaryType() {
        return this.ancillaryType;
    }

    public final Integer getLegNumber() {
        return this.legNumber;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final String getTripViewId() {
        return this.tripViewId;
    }

    public int hashCode() {
        String str = this.ancillaryType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.legNumber;
        return ((((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + this.productId.hashCode()) * 31) + this.tripViewId.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightTripInfoData(ancillaryType=" + this.ancillaryType + ", legNumber=" + this.legNumber + ", productId=" + this.productId + ", tripViewId=" + this.tripViewId + ")";
    }
}
