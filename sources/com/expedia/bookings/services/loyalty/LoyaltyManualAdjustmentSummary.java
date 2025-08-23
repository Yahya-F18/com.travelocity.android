package com.expedia.bookings.services.loyalty;

import kotlin.Metadata;

/* compiled from: LoyaltyManualAdjustmentSummary.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/services/loyalty/LoyaltyManualAdjustmentSummary;", "", "tierUpgraded", "", "rewardsSeeded", "<init>", "(ZZ)V", "getTierUpgraded", "()Z", "getRewardsSeeded", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LoyaltyManualAdjustmentSummary {
    private final boolean rewardsSeeded;
    private final boolean tierUpgraded;

    public LoyaltyManualAdjustmentSummary(boolean z14, boolean z15) {
        this.tierUpgraded = z14;
        this.rewardsSeeded = z15;
    }

    public final boolean getRewardsSeeded() {
        return this.rewardsSeeded;
    }

    public final boolean getTierUpgraded() {
        return this.tierUpgraded;
    }
}
