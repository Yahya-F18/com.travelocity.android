package com.expedia.hotels.infosite.pricebreakdown;

import com.expedia.bookings.data.hotels.HotelOffersResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDetailData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/hotels/infosite/pricebreakdown/PriceDetailData;", "", "hotelRoomResponse", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "roomIndex", "", "hotelId", "", "<init>", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;ILjava/lang/String;)V", "getHotelRoomResponse", "()Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "getRoomIndex", "()I", "getHotelId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PriceDetailData {
    public static final int $stable = 8;

    @NotNull
    private final String hotelId;

    @NotNull
    private final HotelOffersResponse.HotelRoomResponse hotelRoomResponse;
    private final int roomIndex;

    public PriceDetailData(@NotNull HotelOffersResponse.HotelRoomResponse hotelRoomResponse, int i14, @NotNull String hotelId) {
        Intrinsics.checkNotNullParameter(hotelRoomResponse, "hotelRoomResponse");
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        this.hotelRoomResponse = hotelRoomResponse;
        this.roomIndex = i14;
        this.hotelId = hotelId;
    }

    public static /* synthetic */ PriceDetailData copy$default(PriceDetailData priceDetailData, HotelOffersResponse.HotelRoomResponse hotelRoomResponse, int i14, String str, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            hotelRoomResponse = priceDetailData.hotelRoomResponse;
        }
        if ((i15 & 2) != 0) {
            i14 = priceDetailData.roomIndex;
        }
        if ((i15 & 4) != 0) {
            str = priceDetailData.hotelId;
        }
        return priceDetailData.copy(hotelRoomResponse, i14, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final HotelOffersResponse.HotelRoomResponse getHotelRoomResponse() {
        return this.hotelRoomResponse;
    }

    /* renamed from: component2, reason: from getter */
    public final int getRoomIndex() {
        return this.roomIndex;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getHotelId() {
        return this.hotelId;
    }

    @NotNull
    public final PriceDetailData copy(@NotNull HotelOffersResponse.HotelRoomResponse hotelRoomResponse, int roomIndex, @NotNull String hotelId) {
        Intrinsics.checkNotNullParameter(hotelRoomResponse, "hotelRoomResponse");
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        return new PriceDetailData(hotelRoomResponse, roomIndex, hotelId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceDetailData)) {
            return false;
        }
        PriceDetailData priceDetailData = (PriceDetailData) other;
        return Intrinsics.m123810e(this.hotelRoomResponse, priceDetailData.hotelRoomResponse) && this.roomIndex == priceDetailData.roomIndex && Intrinsics.m123810e(this.hotelId, priceDetailData.hotelId);
    }

    @NotNull
    public final String getHotelId() {
        return this.hotelId;
    }

    @NotNull
    public final HotelOffersResponse.HotelRoomResponse getHotelRoomResponse() {
        return this.hotelRoomResponse;
    }

    public final int getRoomIndex() {
        return this.roomIndex;
    }

    public int hashCode() {
        return (((this.hotelRoomResponse.hashCode() * 31) + Integer.hashCode(this.roomIndex)) * 31) + this.hotelId.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceDetailData(hotelRoomResponse=" + this.hotelRoomResponse + ", roomIndex=" + this.roomIndex + ", hotelId=" + this.hotelId + ")";
    }
}
