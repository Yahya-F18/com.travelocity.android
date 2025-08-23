package com.expedia.bookings.data.hotels;

import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Hotel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/HotelSelectedData;", "", "hotelId", "", Constants.HOTEL_FILTER_HOTEL_NAME, "feeType", "Lcom/expedia/bookings/data/hotels/HotelFeeType;", Constants.TRACKING_INFO, "Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;", "searchOfferData", "Lcom/expedia/bookings/data/hotels/SearchOfferData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/hotels/HotelFeeType;Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;Lcom/expedia/bookings/data/hotels/SearchOfferData;)V", "getHotelId", "()Ljava/lang/String;", "getHotelName", "getFeeType", "()Lcom/expedia/bookings/data/hotels/HotelFeeType;", "getTrackingInfo", "()Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;", "getSearchOfferData", "()Lcom/expedia/bookings/data/hotels/SearchOfferData;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class HotelSelectedData {
    private final HotelFeeType feeType;

    @NotNull
    private final String hotelId;

    @NotNull
    private final String hotelName;
    private final SearchOfferData searchOfferData;
    private final HotelTrackingInfo trackingInfo;

    public HotelSelectedData(@NotNull String hotelId, @NotNull String hotelName, HotelFeeType hotelFeeType, HotelTrackingInfo hotelTrackingInfo, SearchOfferData searchOfferData) {
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        Intrinsics.checkNotNullParameter(hotelName, "hotelName");
        this.hotelId = hotelId;
        this.hotelName = hotelName;
        this.feeType = hotelFeeType;
        this.trackingInfo = hotelTrackingInfo;
        this.searchOfferData = searchOfferData;
    }

    public static /* synthetic */ HotelSelectedData copy$default(HotelSelectedData hotelSelectedData, String str, String str2, HotelFeeType hotelFeeType, HotelTrackingInfo hotelTrackingInfo, SearchOfferData searchOfferData, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = hotelSelectedData.hotelId;
        }
        if ((i14 & 2) != 0) {
            str2 = hotelSelectedData.hotelName;
        }
        if ((i14 & 4) != 0) {
            hotelFeeType = hotelSelectedData.feeType;
        }
        if ((i14 & 8) != 0) {
            hotelTrackingInfo = hotelSelectedData.trackingInfo;
        }
        if ((i14 & 16) != 0) {
            searchOfferData = hotelSelectedData.searchOfferData;
        }
        SearchOfferData searchOfferData2 = searchOfferData;
        HotelFeeType hotelFeeType2 = hotelFeeType;
        return hotelSelectedData.copy(str, str2, hotelFeeType2, hotelTrackingInfo, searchOfferData2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getHotelId() {
        return this.hotelId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getHotelName() {
        return this.hotelName;
    }

    /* renamed from: component3, reason: from getter */
    public final HotelFeeType getFeeType() {
        return this.feeType;
    }

    /* renamed from: component4, reason: from getter */
    public final HotelTrackingInfo getTrackingInfo() {
        return this.trackingInfo;
    }

    /* renamed from: component5, reason: from getter */
    public final SearchOfferData getSearchOfferData() {
        return this.searchOfferData;
    }

    @NotNull
    public final HotelSelectedData copy(@NotNull String hotelId, @NotNull String hotelName, HotelFeeType feeType, HotelTrackingInfo trackingInfo, SearchOfferData searchOfferData) {
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        Intrinsics.checkNotNullParameter(hotelName, "hotelName");
        return new HotelSelectedData(hotelId, hotelName, feeType, trackingInfo, searchOfferData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelSelectedData)) {
            return false;
        }
        HotelSelectedData hotelSelectedData = (HotelSelectedData) other;
        return Intrinsics.m123810e(this.hotelId, hotelSelectedData.hotelId) && Intrinsics.m123810e(this.hotelName, hotelSelectedData.hotelName) && this.feeType == hotelSelectedData.feeType && Intrinsics.m123810e(this.trackingInfo, hotelSelectedData.trackingInfo) && Intrinsics.m123810e(this.searchOfferData, hotelSelectedData.searchOfferData);
    }

    public final HotelFeeType getFeeType() {
        return this.feeType;
    }

    @NotNull
    public final String getHotelId() {
        return this.hotelId;
    }

    @NotNull
    public final String getHotelName() {
        return this.hotelName;
    }

    public final SearchOfferData getSearchOfferData() {
        return this.searchOfferData;
    }

    public final HotelTrackingInfo getTrackingInfo() {
        return this.trackingInfo;
    }

    public int hashCode() {
        int iHashCode = ((this.hotelId.hashCode() * 31) + this.hotelName.hashCode()) * 31;
        HotelFeeType hotelFeeType = this.feeType;
        int iHashCode2 = (iHashCode + (hotelFeeType == null ? 0 : hotelFeeType.hashCode())) * 31;
        HotelTrackingInfo hotelTrackingInfo = this.trackingInfo;
        int iHashCode3 = (iHashCode2 + (hotelTrackingInfo == null ? 0 : hotelTrackingInfo.hashCode())) * 31;
        SearchOfferData searchOfferData = this.searchOfferData;
        return iHashCode3 + (searchOfferData != null ? searchOfferData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HotelSelectedData(hotelId=" + this.hotelId + ", hotelName=" + this.hotelName + ", feeType=" + this.feeType + ", trackingInfo=" + this.trackingInfo + ", searchOfferData=" + this.searchOfferData + ")";
    }

    public /* synthetic */ HotelSelectedData(String str, String str2, HotelFeeType hotelFeeType, HotelTrackingInfo hotelTrackingInfo, SearchOfferData searchOfferData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? "" : str2, (i14 & 4) != 0 ? null : hotelFeeType, (i14 & 8) != 0 ? null : hotelTrackingInfo, (i14 & 16) != 0 ? null : searchOfferData);
    }
}
