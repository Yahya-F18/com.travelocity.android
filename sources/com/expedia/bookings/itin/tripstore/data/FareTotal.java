package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinFlight.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/FareTotal;", "", "expediaServiceFeeFormatted", "", "airlineCardFeeFormatted", "couponDiscountFormatted", "expediaDiscountFormatted", "total", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExpediaServiceFeeFormatted", "()Ljava/lang/String;", "getAirlineCardFeeFormatted", "getCouponDiscountFormatted", "getExpediaDiscountFormatted", "getTotal", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FareTotal {
    private final String airlineCardFeeFormatted;
    private final String couponDiscountFormatted;
    private final String expediaDiscountFormatted;
    private final String expediaServiceFeeFormatted;
    private final String total;

    public FareTotal(String str, String str2, String str3, String str4, String str5) {
        this.expediaServiceFeeFormatted = str;
        this.airlineCardFeeFormatted = str2;
        this.couponDiscountFormatted = str3;
        this.expediaDiscountFormatted = str4;
        this.total = str5;
    }

    public static /* synthetic */ FareTotal copy$default(FareTotal fareTotal, String str, String str2, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = fareTotal.expediaServiceFeeFormatted;
        }
        if ((i14 & 2) != 0) {
            str2 = fareTotal.airlineCardFeeFormatted;
        }
        if ((i14 & 4) != 0) {
            str3 = fareTotal.couponDiscountFormatted;
        }
        if ((i14 & 8) != 0) {
            str4 = fareTotal.expediaDiscountFormatted;
        }
        if ((i14 & 16) != 0) {
            str5 = fareTotal.total;
        }
        String str6 = str5;
        String str7 = str3;
        return fareTotal.copy(str, str2, str7, str4, str6);
    }

    /* renamed from: component1, reason: from getter */
    public final String getExpediaServiceFeeFormatted() {
        return this.expediaServiceFeeFormatted;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAirlineCardFeeFormatted() {
        return this.airlineCardFeeFormatted;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCouponDiscountFormatted() {
        return this.couponDiscountFormatted;
    }

    /* renamed from: component4, reason: from getter */
    public final String getExpediaDiscountFormatted() {
        return this.expediaDiscountFormatted;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTotal() {
        return this.total;
    }

    @NotNull
    public final FareTotal copy(String expediaServiceFeeFormatted, String airlineCardFeeFormatted, String couponDiscountFormatted, String expediaDiscountFormatted, String total) {
        return new FareTotal(expediaServiceFeeFormatted, airlineCardFeeFormatted, couponDiscountFormatted, expediaDiscountFormatted, total);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FareTotal)) {
            return false;
        }
        FareTotal fareTotal = (FareTotal) other;
        return Intrinsics.m123810e(this.expediaServiceFeeFormatted, fareTotal.expediaServiceFeeFormatted) && Intrinsics.m123810e(this.airlineCardFeeFormatted, fareTotal.airlineCardFeeFormatted) && Intrinsics.m123810e(this.couponDiscountFormatted, fareTotal.couponDiscountFormatted) && Intrinsics.m123810e(this.expediaDiscountFormatted, fareTotal.expediaDiscountFormatted) && Intrinsics.m123810e(this.total, fareTotal.total);
    }

    public final String getAirlineCardFeeFormatted() {
        return this.airlineCardFeeFormatted;
    }

    public final String getCouponDiscountFormatted() {
        return this.couponDiscountFormatted;
    }

    public final String getExpediaDiscountFormatted() {
        return this.expediaDiscountFormatted;
    }

    public final String getExpediaServiceFeeFormatted() {
        return this.expediaServiceFeeFormatted;
    }

    public final String getTotal() {
        return this.total;
    }

    public int hashCode() {
        String str = this.expediaServiceFeeFormatted;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.airlineCardFeeFormatted;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.couponDiscountFormatted;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.expediaDiscountFormatted;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.total;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FareTotal(expediaServiceFeeFormatted=" + this.expediaServiceFeeFormatted + ", airlineCardFeeFormatted=" + this.airlineCardFeeFormatted + ", couponDiscountFormatted=" + this.couponDiscountFormatted + ", expediaDiscountFormatted=" + this.expediaDiscountFormatted + ", total=" + this.total + ")";
    }
}
