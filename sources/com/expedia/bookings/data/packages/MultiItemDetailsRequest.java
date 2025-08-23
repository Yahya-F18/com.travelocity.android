package com.expedia.bookings.data.packages;

import com.expedia.hotels.constants.HotelErrorTrackingConstantsKt;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultiItemDetailsBodyModels.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\nHÆ\u0003JC\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/MultiItemDetailsRequest;", "", "clientid", "", "flights", "", "Lcom/expedia/bookings/data/packages/MultiItemApiDetailsFlight;", HotelErrorTrackingConstantsKt.HOTELV2_LOB, "Lcom/expedia/bookings/data/packages/MultiItemApiDetailsHotel;", "totalPrice", "Ljava/math/BigDecimal;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/math/BigDecimal;)V", "getClientid", "()Ljava/lang/String;", "getFlights", "()Ljava/util/List;", "getHotels", "getTotalPrice", "()Ljava/math/BigDecimal;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MultiItemDetailsRequest {

    @NotNull
    private final String clientid;
    private final List<MultiItemApiDetailsFlight> flights;
    private final List<MultiItemApiDetailsHotel> hotels;
    private final BigDecimal totalPrice;

    public MultiItemDetailsRequest(@NotNull String clientid, List<MultiItemApiDetailsFlight> list, List<MultiItemApiDetailsHotel> list2, BigDecimal bigDecimal) {
        Intrinsics.checkNotNullParameter(clientid, "clientid");
        this.clientid = clientid;
        this.flights = list;
        this.hotels = list2;
        this.totalPrice = bigDecimal;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultiItemDetailsRequest copy$default(MultiItemDetailsRequest multiItemDetailsRequest, String str, List list, List list2, BigDecimal bigDecimal, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = multiItemDetailsRequest.clientid;
        }
        if ((i14 & 2) != 0) {
            list = multiItemDetailsRequest.flights;
        }
        if ((i14 & 4) != 0) {
            list2 = multiItemDetailsRequest.hotels;
        }
        if ((i14 & 8) != 0) {
            bigDecimal = multiItemDetailsRequest.totalPrice;
        }
        return multiItemDetailsRequest.copy(str, list, list2, bigDecimal);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getClientid() {
        return this.clientid;
    }

    public final List<MultiItemApiDetailsFlight> component2() {
        return this.flights;
    }

    public final List<MultiItemApiDetailsHotel> component3() {
        return this.hotels;
    }

    /* renamed from: component4, reason: from getter */
    public final BigDecimal getTotalPrice() {
        return this.totalPrice;
    }

    @NotNull
    public final MultiItemDetailsRequest copy(@NotNull String clientid, List<MultiItemApiDetailsFlight> flights, List<MultiItemApiDetailsHotel> hotels, BigDecimal totalPrice) {
        Intrinsics.checkNotNullParameter(clientid, "clientid");
        return new MultiItemDetailsRequest(clientid, flights, hotels, totalPrice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiItemDetailsRequest)) {
            return false;
        }
        MultiItemDetailsRequest multiItemDetailsRequest = (MultiItemDetailsRequest) other;
        return Intrinsics.m123810e(this.clientid, multiItemDetailsRequest.clientid) && Intrinsics.m123810e(this.flights, multiItemDetailsRequest.flights) && Intrinsics.m123810e(this.hotels, multiItemDetailsRequest.hotels) && Intrinsics.m123810e(this.totalPrice, multiItemDetailsRequest.totalPrice);
    }

    @NotNull
    public final String getClientid() {
        return this.clientid;
    }

    public final List<MultiItemApiDetailsFlight> getFlights() {
        return this.flights;
    }

    public final List<MultiItemApiDetailsHotel> getHotels() {
        return this.hotels;
    }

    public final BigDecimal getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        int iHashCode = this.clientid.hashCode() * 31;
        List<MultiItemApiDetailsFlight> list = this.flights;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<MultiItemApiDetailsHotel> list2 = this.hotels;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        BigDecimal bigDecimal = this.totalPrice;
        return iHashCode3 + (bigDecimal != null ? bigDecimal.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MultiItemDetailsRequest(clientid=" + this.clientid + ", flights=" + this.flights + ", hotels=" + this.hotels + ", totalPrice=" + this.totalPrice + ")";
    }
}
