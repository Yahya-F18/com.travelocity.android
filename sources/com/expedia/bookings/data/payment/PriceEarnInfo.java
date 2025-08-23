package com.expedia.bookings.data.payment;

import com.expedia.bookings.platformfeatures.Money;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltyInformation.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/data/payment/PriceEarnInfo;", "", "base", "Lcom/expedia/bookings/platformfeatures/Money;", "bonus", "total", "<init>", "(Lcom/expedia/bookings/platformfeatures/Money;Lcom/expedia/bookings/platformfeatures/Money;Lcom/expedia/bookings/platformfeatures/Money;)V", "getBase", "()Lcom/expedia/bookings/platformfeatures/Money;", "getBonus", "getTotal", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PriceEarnInfo {
    private final Money base;
    private final Money bonus;

    @NotNull
    private final Money total;

    public PriceEarnInfo(Money money, Money money2, @NotNull Money total) {
        Intrinsics.checkNotNullParameter(total, "total");
        this.base = money;
        this.bonus = money2;
        this.total = total;
    }

    public static /* synthetic */ PriceEarnInfo copy$default(PriceEarnInfo priceEarnInfo, Money money, Money money2, Money money3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            money = priceEarnInfo.base;
        }
        if ((i14 & 2) != 0) {
            money2 = priceEarnInfo.bonus;
        }
        if ((i14 & 4) != 0) {
            money3 = priceEarnInfo.total;
        }
        return priceEarnInfo.copy(money, money2, money3);
    }

    /* renamed from: component1, reason: from getter */
    public final Money getBase() {
        return this.base;
    }

    /* renamed from: component2, reason: from getter */
    public final Money getBonus() {
        return this.bonus;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Money getTotal() {
        return this.total;
    }

    @NotNull
    public final PriceEarnInfo copy(Money base, Money bonus, @NotNull Money total) {
        Intrinsics.checkNotNullParameter(total, "total");
        return new PriceEarnInfo(base, bonus, total);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceEarnInfo)) {
            return false;
        }
        PriceEarnInfo priceEarnInfo = (PriceEarnInfo) other;
        return Intrinsics.m123810e(this.base, priceEarnInfo.base) && Intrinsics.m123810e(this.bonus, priceEarnInfo.bonus) && Intrinsics.m123810e(this.total, priceEarnInfo.total);
    }

    public final Money getBase() {
        return this.base;
    }

    public final Money getBonus() {
        return this.bonus;
    }

    @NotNull
    public final Money getTotal() {
        return this.total;
    }

    public int hashCode() {
        Money money = this.base;
        int iHashCode = (money == null ? 0 : money.hashCode()) * 31;
        Money money2 = this.bonus;
        return ((iHashCode + (money2 != null ? money2.hashCode() : 0)) * 31) + this.total.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceEarnInfo(base=" + this.base + ", bonus=" + this.bonus + ", total=" + this.total + ")";
    }
}
