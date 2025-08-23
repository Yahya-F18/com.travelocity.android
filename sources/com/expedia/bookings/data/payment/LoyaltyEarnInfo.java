package com.expedia.bookings.data.payment;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.platformfeatures.Money;
import java.math.BigDecimal;
import java.text.NumberFormat;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltyInformation.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u0011J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0019\u001a\u00020\u000fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/data/payment/LoyaltyEarnInfo;", "", "points", "Lcom/expedia/bookings/data/payment/PointsEarnInfo;", AppsFlyerConstants.PRICE, "Lcom/expedia/bookings/data/payment/PriceEarnInfo;", "<init>", "(Lcom/expedia/bookings/data/payment/PointsEarnInfo;Lcom/expedia/bookings/data/payment/PriceEarnInfo;)V", "getPoints", "()Lcom/expedia/bookings/data/payment/PointsEarnInfo;", "getPrice", "()Lcom/expedia/bookings/data/payment/PriceEarnInfo;", "loyaltyEarnInfoType", "Lcom/expedia/bookings/data/payment/LoyaltyEarnInfoType;", "getEarnMessagePointsOrPriceWithNonZeroValue", "", "getEarnMessagePointsAsInt", "", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final /* data */ class LoyaltyEarnInfo {
    private final PointsEarnInfo points;
    private final PriceEarnInfo price;

    /* compiled from: LoyaltyInformation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoyaltyEarnInfoType.values().length];
            try {
                iArr[LoyaltyEarnInfoType.POINTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoyaltyEarnInfoType.MONEY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoyaltyEarnInfoType.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LoyaltyEarnInfo(PointsEarnInfo pointsEarnInfo, PriceEarnInfo priceEarnInfo) {
        this.points = pointsEarnInfo;
        this.price = priceEarnInfo;
    }

    public static /* synthetic */ LoyaltyEarnInfo copy$default(LoyaltyEarnInfo loyaltyEarnInfo, PointsEarnInfo pointsEarnInfo, PriceEarnInfo priceEarnInfo, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            pointsEarnInfo = loyaltyEarnInfo.points;
        }
        if ((i14 & 2) != 0) {
            priceEarnInfo = loyaltyEarnInfo.price;
        }
        return loyaltyEarnInfo.copy(pointsEarnInfo, priceEarnInfo);
    }

    /* renamed from: component1, reason: from getter */
    public final PointsEarnInfo getPoints() {
        return this.points;
    }

    /* renamed from: component2, reason: from getter */
    public final PriceEarnInfo getPrice() {
        return this.price;
    }

    @NotNull
    public final LoyaltyEarnInfo copy(PointsEarnInfo points, PriceEarnInfo price) {
        return new LoyaltyEarnInfo(points, price);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyEarnInfo)) {
            return false;
        }
        LoyaltyEarnInfo loyaltyEarnInfo = (LoyaltyEarnInfo) other;
        return Intrinsics.m123810e(this.points, loyaltyEarnInfo.points) && Intrinsics.m123810e(this.price, loyaltyEarnInfo.price);
    }

    public final int getEarnMessagePointsAsInt() {
        PointsEarnInfo pointsEarnInfo;
        if (WhenMappings.$EnumSwitchMapping$0[loyaltyEarnInfoType().ordinal()] == 1 && (pointsEarnInfo = this.points) != null) {
            Integer numValueOf = Integer.valueOf(pointsEarnInfo.getTotal());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return 0;
    }

    @NotNull
    public final String getEarnMessagePointsOrPriceWithNonZeroValue() {
        int i14 = WhenMappings.$EnumSwitchMapping$0[loyaltyEarnInfoType().ordinal()];
        if (i14 == 1) {
            PointsEarnInfo pointsEarnInfo = this.points;
            if (pointsEarnInfo != null && pointsEarnInfo.getTotal() > 0) {
                String str = NumberFormat.getInstance().format(Integer.valueOf(this.points.getTotal()));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
        } else {
            if (i14 != 2) {
                if (i14 == 3) {
                    return "";
                }
                throw new NoWhenBranchMatchedException();
            }
            PriceEarnInfo priceEarnInfo = this.price;
            if (priceEarnInfo != null && priceEarnInfo.getTotal().getAmount().compareTo(BigDecimal.ZERO) > 0) {
                String formattedMoneyFromAmountAndCurrencyCode = this.price.getTotal().getFormattedMoneyFromAmountAndCurrencyCode(2);
                Intrinsics.checkNotNullExpressionValue(formattedMoneyFromAmountAndCurrencyCode, "getFormattedMoneyFromAmountAndCurrencyCode(...)");
                return formattedMoneyFromAmountAndCurrencyCode;
            }
        }
        return "";
    }

    public final PointsEarnInfo getPoints() {
        return this.points;
    }

    public final PriceEarnInfo getPrice() {
        return this.price;
    }

    public int hashCode() {
        PointsEarnInfo pointsEarnInfo = this.points;
        int iHashCode = (pointsEarnInfo == null ? 0 : pointsEarnInfo.hashCode()) * 31;
        PriceEarnInfo priceEarnInfo = this.price;
        return iHashCode + (priceEarnInfo != null ? priceEarnInfo.hashCode() : 0);
    }

    @NotNull
    public final LoyaltyEarnInfoType loyaltyEarnInfoType() {
        Money total;
        PointsEarnInfo pointsEarnInfo = this.points;
        BigDecimal bigDecimal = null;
        if ((pointsEarnInfo != null ? Integer.valueOf(pointsEarnInfo.getTotal()) : null) != null) {
            return LoyaltyEarnInfoType.POINTS;
        }
        PriceEarnInfo priceEarnInfo = this.price;
        if (priceEarnInfo != null && (total = priceEarnInfo.getTotal()) != null) {
            bigDecimal = total.amount;
        }
        return bigDecimal != null ? LoyaltyEarnInfoType.MONEY : LoyaltyEarnInfoType.NONE;
    }

    @NotNull
    public String toString() {
        return "LoyaltyEarnInfo(points=" + this.points + ", price=" + this.price + ")";
    }
}
