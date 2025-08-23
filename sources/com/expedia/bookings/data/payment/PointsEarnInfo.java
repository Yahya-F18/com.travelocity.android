package com.expedia.bookings.data.payment;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltyInformation.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/payment/PointsEarnInfo;", "", "base", "", "bonus", "total", "<init>", "(III)V", "getBase", "()I", "getBonus", "getTotal", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PointsEarnInfo {
    private final int base;
    private final int bonus;
    private final int total;

    public PointsEarnInfo(int i14, int i15, int i16) {
        this.base = i14;
        this.bonus = i15;
        this.total = i16;
    }

    public static /* synthetic */ PointsEarnInfo copy$default(PointsEarnInfo pointsEarnInfo, int i14, int i15, int i16, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            i14 = pointsEarnInfo.base;
        }
        if ((i17 & 2) != 0) {
            i15 = pointsEarnInfo.bonus;
        }
        if ((i17 & 4) != 0) {
            i16 = pointsEarnInfo.total;
        }
        return pointsEarnInfo.copy(i14, i15, i16);
    }

    /* renamed from: component1, reason: from getter */
    public final int getBase() {
        return this.base;
    }

    /* renamed from: component2, reason: from getter */
    public final int getBonus() {
        return this.bonus;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    @NotNull
    public final PointsEarnInfo copy(int base, int bonus, int total) {
        return new PointsEarnInfo(base, bonus, total);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointsEarnInfo)) {
            return false;
        }
        PointsEarnInfo pointsEarnInfo = (PointsEarnInfo) other;
        return this.base == pointsEarnInfo.base && this.bonus == pointsEarnInfo.bonus && this.total == pointsEarnInfo.total;
    }

    public final int getBase() {
        return this.base;
    }

    public final int getBonus() {
        return this.bonus;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.base) * 31) + Integer.hashCode(this.bonus)) * 31) + Integer.hashCode(this.total);
    }

    @NotNull
    public String toString() {
        return "PointsEarnInfo(base=" + this.base + ", bonus=" + this.bonus + ", total=" + this.total + ")";
    }
}
