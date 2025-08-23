package com.expedia.bookings.itin.tripstore.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J,\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/UserCoupon;", "", "couponId", "", "lob", "", "", "<init>", "(Ljava/lang/Integer;Ljava/util/List;)V", "getCouponId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLob", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/util/List;)Lcom/expedia/bookings/itin/tripstore/data/UserCoupon;", "equals", "", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class UserCoupon {
    private final Integer couponId;
    private final List<String> lob;

    public UserCoupon(Integer num, List<String> list) {
        this.couponId = num;
        this.lob = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserCoupon copy$default(UserCoupon userCoupon, Integer num, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            num = userCoupon.couponId;
        }
        if ((i14 & 2) != 0) {
            list = userCoupon.lob;
        }
        return userCoupon.copy(num, list);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getCouponId() {
        return this.couponId;
    }

    public final List<String> component2() {
        return this.lob;
    }

    @NotNull
    public final UserCoupon copy(Integer couponId, List<String> lob) {
        return new UserCoupon(couponId, lob);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserCoupon)) {
            return false;
        }
        UserCoupon userCoupon = (UserCoupon) other;
        return Intrinsics.m123810e(this.couponId, userCoupon.couponId) && Intrinsics.m123810e(this.lob, userCoupon.lob);
    }

    public final Integer getCouponId() {
        return this.couponId;
    }

    public final List<String> getLob() {
        return this.lob;
    }

    public int hashCode() {
        Integer num = this.couponId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<String> list = this.lob;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UserCoupon(couponId=" + this.couponId + ", lob=" + this.lob + ")";
    }
}
