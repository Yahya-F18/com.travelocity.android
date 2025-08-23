package com.expedia.bookings.data.payment;

import com.expedia.bookings.platformfeatures.Money;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltyInformation.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/payment/LoyaltyBurnInfo;", "", "type", "Lcom/expedia/bookings/data/payment/LoyaltyType;", "amount", "Lcom/expedia/bookings/platformfeatures/Money;", "<init>", "(Lcom/expedia/bookings/data/payment/LoyaltyType;Lcom/expedia/bookings/platformfeatures/Money;)V", "getType", "()Lcom/expedia/bookings/data/payment/LoyaltyType;", "getAmount", "()Lcom/expedia/bookings/platformfeatures/Money;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LoyaltyBurnInfo {

    @NotNull
    private final Money amount;

    @NotNull
    private final LoyaltyType type;

    public LoyaltyBurnInfo(@NotNull LoyaltyType type, @NotNull Money amount) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        this.type = type;
        this.amount = amount;
    }

    public static /* synthetic */ LoyaltyBurnInfo copy$default(LoyaltyBurnInfo loyaltyBurnInfo, LoyaltyType loyaltyType, Money money, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            loyaltyType = loyaltyBurnInfo.type;
        }
        if ((i14 & 2) != 0) {
            money = loyaltyBurnInfo.amount;
        }
        return loyaltyBurnInfo.copy(loyaltyType, money);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final LoyaltyType getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Money getAmount() {
        return this.amount;
    }

    @NotNull
    public final LoyaltyBurnInfo copy(@NotNull LoyaltyType type, @NotNull Money amount) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        return new LoyaltyBurnInfo(type, amount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyBurnInfo)) {
            return false;
        }
        LoyaltyBurnInfo loyaltyBurnInfo = (LoyaltyBurnInfo) other;
        return this.type == loyaltyBurnInfo.type && Intrinsics.m123810e(this.amount, loyaltyBurnInfo.amount);
    }

    @NotNull
    public final Money getAmount() {
        return this.amount;
    }

    @NotNull
    public final LoyaltyType getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.amount.hashCode();
    }

    @NotNull
    public String toString() {
        return "LoyaltyBurnInfo(type=" + this.type + ", amount=" + this.amount + ")";
    }
}
