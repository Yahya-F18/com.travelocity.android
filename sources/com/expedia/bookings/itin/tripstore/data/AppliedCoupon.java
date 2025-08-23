package com.expedia.bookings.itin.tripstore.data;

import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0002\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/AppliedCoupon;", "", "isCouponWithBalance", "", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "", "couponValue", "Lcom/expedia/bookings/itin/tripstore/data/CouponValue;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/CouponValue;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCode", "()Ljava/lang/String;", "getCouponValue", "()Lcom/expedia/bookings/itin/tripstore/data/CouponValue;", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/CouponValue;)Lcom/expedia/bookings/itin/tripstore/data/AppliedCoupon;", "equals", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AppliedCoupon {
    private final String code;
    private final CouponValue couponValue;
    private final Boolean isCouponWithBalance;

    public AppliedCoupon(Boolean bool, String str, CouponValue couponValue) {
        this.isCouponWithBalance = bool;
        this.code = str;
        this.couponValue = couponValue;
    }

    public static /* synthetic */ AppliedCoupon copy$default(AppliedCoupon appliedCoupon, Boolean bool, String str, CouponValue couponValue, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            bool = appliedCoupon.isCouponWithBalance;
        }
        if ((i14 & 2) != 0) {
            str = appliedCoupon.code;
        }
        if ((i14 & 4) != 0) {
            couponValue = appliedCoupon.couponValue;
        }
        return appliedCoupon.copy(bool, str, couponValue);
    }

    /* renamed from: component1, reason: from getter */
    public final Boolean getIsCouponWithBalance() {
        return this.isCouponWithBalance;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* renamed from: component3, reason: from getter */
    public final CouponValue getCouponValue() {
        return this.couponValue;
    }

    @NotNull
    public final AppliedCoupon copy(Boolean isCouponWithBalance, String code, CouponValue couponValue) {
        return new AppliedCoupon(isCouponWithBalance, code, couponValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppliedCoupon)) {
            return false;
        }
        AppliedCoupon appliedCoupon = (AppliedCoupon) other;
        return Intrinsics.m123810e(this.isCouponWithBalance, appliedCoupon.isCouponWithBalance) && Intrinsics.m123810e(this.code, appliedCoupon.code) && Intrinsics.m123810e(this.couponValue, appliedCoupon.couponValue);
    }

    public final String getCode() {
        return this.code;
    }

    public final CouponValue getCouponValue() {
        return this.couponValue;
    }

    public int hashCode() {
        Boolean bool = this.isCouponWithBalance;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.code;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CouponValue couponValue = this.couponValue;
        return iHashCode2 + (couponValue != null ? couponValue.hashCode() : 0);
    }

    public final Boolean isCouponWithBalance() {
        return this.isCouponWithBalance;
    }

    @NotNull
    public String toString() {
        return "AppliedCoupon(isCouponWithBalance=" + this.isCouponWithBalance + ", code=" + this.code + ", couponValue=" + this.couponValue + ")";
    }
}
