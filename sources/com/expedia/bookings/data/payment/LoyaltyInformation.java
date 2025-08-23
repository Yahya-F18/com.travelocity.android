package com.expedia.bookings.data.payment;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltyInformation.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/data/payment/LoyaltyInformation;", "", "burn", "Lcom/expedia/bookings/data/payment/LoyaltyBurnInfo;", "earn", "Lcom/expedia/bookings/data/payment/LoyaltyEarnInfo;", "isBurnApplied", "", "<init>", "(Lcom/expedia/bookings/data/payment/LoyaltyBurnInfo;Lcom/expedia/bookings/data/payment/LoyaltyEarnInfo;Z)V", "getBurn", "()Lcom/expedia/bookings/data/payment/LoyaltyBurnInfo;", "getEarn", "()Lcom/expedia/bookings/data/payment/LoyaltyEarnInfo;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LoyaltyInformation {
    private final LoyaltyBurnInfo burn;

    @NotNull
    private final LoyaltyEarnInfo earn;
    private final boolean isBurnApplied;

    public LoyaltyInformation(LoyaltyBurnInfo loyaltyBurnInfo, @NotNull LoyaltyEarnInfo earn, boolean z14) {
        Intrinsics.checkNotNullParameter(earn, "earn");
        this.burn = loyaltyBurnInfo;
        this.earn = earn;
        this.isBurnApplied = z14;
    }

    public static /* synthetic */ LoyaltyInformation copy$default(LoyaltyInformation loyaltyInformation, LoyaltyBurnInfo loyaltyBurnInfo, LoyaltyEarnInfo loyaltyEarnInfo, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            loyaltyBurnInfo = loyaltyInformation.burn;
        }
        if ((i14 & 2) != 0) {
            loyaltyEarnInfo = loyaltyInformation.earn;
        }
        if ((i14 & 4) != 0) {
            z14 = loyaltyInformation.isBurnApplied;
        }
        return loyaltyInformation.copy(loyaltyBurnInfo, loyaltyEarnInfo, z14);
    }

    /* renamed from: component1, reason: from getter */
    public final LoyaltyBurnInfo getBurn() {
        return this.burn;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final LoyaltyEarnInfo getEarn() {
        return this.earn;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsBurnApplied() {
        return this.isBurnApplied;
    }

    @NotNull
    public final LoyaltyInformation copy(LoyaltyBurnInfo burn, @NotNull LoyaltyEarnInfo earn, boolean isBurnApplied) {
        Intrinsics.checkNotNullParameter(earn, "earn");
        return new LoyaltyInformation(burn, earn, isBurnApplied);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyInformation)) {
            return false;
        }
        LoyaltyInformation loyaltyInformation = (LoyaltyInformation) other;
        return Intrinsics.m123810e(this.burn, loyaltyInformation.burn) && Intrinsics.m123810e(this.earn, loyaltyInformation.earn) && this.isBurnApplied == loyaltyInformation.isBurnApplied;
    }

    public final LoyaltyBurnInfo getBurn() {
        return this.burn;
    }

    @NotNull
    public final LoyaltyEarnInfo getEarn() {
        return this.earn;
    }

    public int hashCode() {
        LoyaltyBurnInfo loyaltyBurnInfo = this.burn;
        return ((((loyaltyBurnInfo == null ? 0 : loyaltyBurnInfo.hashCode()) * 31) + this.earn.hashCode()) * 31) + Boolean.hashCode(this.isBurnApplied);
    }

    public final boolean isBurnApplied() {
        return this.isBurnApplied;
    }

    @NotNull
    public String toString() {
        return "LoyaltyInformation(burn=" + this.burn + ", earn=" + this.earn + ", isBurnApplied=" + this.isBurnApplied + ")";
    }
}
