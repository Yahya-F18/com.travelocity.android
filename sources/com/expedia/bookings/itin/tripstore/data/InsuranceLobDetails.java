package com.expedia.bookings.itin.tripstore.data;

import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/InsuranceLobDetails;", "", "air", "Lcom/expedia/bookings/itin/tripstore/data/InsuranceLobDetailsInfo;", Constants.PRODUCT_HOTEL, "car", "cruise", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/InsuranceLobDetailsInfo;Lcom/expedia/bookings/itin/tripstore/data/InsuranceLobDetailsInfo;Lcom/expedia/bookings/itin/tripstore/data/InsuranceLobDetailsInfo;Lcom/expedia/bookings/itin/tripstore/data/InsuranceLobDetailsInfo;)V", "getAir", "()Lcom/expedia/bookings/itin/tripstore/data/InsuranceLobDetailsInfo;", "getHotel", "getCar", "getCruise", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class InsuranceLobDetails {
    private final InsuranceLobDetailsInfo air;
    private final InsuranceLobDetailsInfo car;
    private final InsuranceLobDetailsInfo cruise;
    private final InsuranceLobDetailsInfo hotel;

    public InsuranceLobDetails(InsuranceLobDetailsInfo insuranceLobDetailsInfo, InsuranceLobDetailsInfo insuranceLobDetailsInfo2, InsuranceLobDetailsInfo insuranceLobDetailsInfo3, InsuranceLobDetailsInfo insuranceLobDetailsInfo4) {
        this.air = insuranceLobDetailsInfo;
        this.hotel = insuranceLobDetailsInfo2;
        this.car = insuranceLobDetailsInfo3;
        this.cruise = insuranceLobDetailsInfo4;
    }

    public static /* synthetic */ InsuranceLobDetails copy$default(InsuranceLobDetails insuranceLobDetails, InsuranceLobDetailsInfo insuranceLobDetailsInfo, InsuranceLobDetailsInfo insuranceLobDetailsInfo2, InsuranceLobDetailsInfo insuranceLobDetailsInfo3, InsuranceLobDetailsInfo insuranceLobDetailsInfo4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            insuranceLobDetailsInfo = insuranceLobDetails.air;
        }
        if ((i14 & 2) != 0) {
            insuranceLobDetailsInfo2 = insuranceLobDetails.hotel;
        }
        if ((i14 & 4) != 0) {
            insuranceLobDetailsInfo3 = insuranceLobDetails.car;
        }
        if ((i14 & 8) != 0) {
            insuranceLobDetailsInfo4 = insuranceLobDetails.cruise;
        }
        return insuranceLobDetails.copy(insuranceLobDetailsInfo, insuranceLobDetailsInfo2, insuranceLobDetailsInfo3, insuranceLobDetailsInfo4);
    }

    /* renamed from: component1, reason: from getter */
    public final InsuranceLobDetailsInfo getAir() {
        return this.air;
    }

    /* renamed from: component2, reason: from getter */
    public final InsuranceLobDetailsInfo getHotel() {
        return this.hotel;
    }

    /* renamed from: component3, reason: from getter */
    public final InsuranceLobDetailsInfo getCar() {
        return this.car;
    }

    /* renamed from: component4, reason: from getter */
    public final InsuranceLobDetailsInfo getCruise() {
        return this.cruise;
    }

    @NotNull
    public final InsuranceLobDetails copy(InsuranceLobDetailsInfo air, InsuranceLobDetailsInfo hotel, InsuranceLobDetailsInfo car, InsuranceLobDetailsInfo cruise) {
        return new InsuranceLobDetails(air, hotel, car, cruise);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsuranceLobDetails)) {
            return false;
        }
        InsuranceLobDetails insuranceLobDetails = (InsuranceLobDetails) other;
        return Intrinsics.m123810e(this.air, insuranceLobDetails.air) && Intrinsics.m123810e(this.hotel, insuranceLobDetails.hotel) && Intrinsics.m123810e(this.car, insuranceLobDetails.car) && Intrinsics.m123810e(this.cruise, insuranceLobDetails.cruise);
    }

    public final InsuranceLobDetailsInfo getAir() {
        return this.air;
    }

    public final InsuranceLobDetailsInfo getCar() {
        return this.car;
    }

    public final InsuranceLobDetailsInfo getCruise() {
        return this.cruise;
    }

    public final InsuranceLobDetailsInfo getHotel() {
        return this.hotel;
    }

    public int hashCode() {
        InsuranceLobDetailsInfo insuranceLobDetailsInfo = this.air;
        int iHashCode = (insuranceLobDetailsInfo == null ? 0 : insuranceLobDetailsInfo.hashCode()) * 31;
        InsuranceLobDetailsInfo insuranceLobDetailsInfo2 = this.hotel;
        int iHashCode2 = (iHashCode + (insuranceLobDetailsInfo2 == null ? 0 : insuranceLobDetailsInfo2.hashCode())) * 31;
        InsuranceLobDetailsInfo insuranceLobDetailsInfo3 = this.car;
        int iHashCode3 = (iHashCode2 + (insuranceLobDetailsInfo3 == null ? 0 : insuranceLobDetailsInfo3.hashCode())) * 31;
        InsuranceLobDetailsInfo insuranceLobDetailsInfo4 = this.cruise;
        return iHashCode3 + (insuranceLobDetailsInfo4 != null ? insuranceLobDetailsInfo4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InsuranceLobDetails(air=" + this.air + ", hotel=" + this.hotel + ", car=" + this.car + ", cruise=" + this.cruise + ")";
    }
}
