package com.expedia.p148vm;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountLoyaltySectionNewViewModel.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006 "}, m122960d2 = {"Lcom/expedia/vm/NightsStayedAndLoyaltyInfo;", "", "nightsStayedOnCurrentTier", "", "nightsNeededForNextTier", "totalNightsRequiredForNextTier", "nextTierName", "", "loyaltyProgress", "nightsAwayText", "<init>", "(IIILjava/lang/String;ILjava/lang/String;)V", "getNightsStayedOnCurrentTier", "()I", "getNightsNeededForNextTier", "getTotalNightsRequiredForNextTier", "getNextTierName", "()Ljava/lang/String;", "getLoyaltyProgress", "getNightsAwayText", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class NightsStayedAndLoyaltyInfo {
    public static final int $stable = 0;
    private final int loyaltyProgress;

    @NotNull
    private final String nextTierName;

    @NotNull
    private final String nightsAwayText;
    private final int nightsNeededForNextTier;
    private final int nightsStayedOnCurrentTier;
    private final int totalNightsRequiredForNextTier;

    public NightsStayedAndLoyaltyInfo(int i14, int i15, int i16, @NotNull String nextTierName, int i17, @NotNull String nightsAwayText) {
        Intrinsics.checkNotNullParameter(nextTierName, "nextTierName");
        Intrinsics.checkNotNullParameter(nightsAwayText, "nightsAwayText");
        this.nightsStayedOnCurrentTier = i14;
        this.nightsNeededForNextTier = i15;
        this.totalNightsRequiredForNextTier = i16;
        this.nextTierName = nextTierName;
        this.loyaltyProgress = i17;
        this.nightsAwayText = nightsAwayText;
    }

    public static /* synthetic */ NightsStayedAndLoyaltyInfo copy$default(NightsStayedAndLoyaltyInfo nightsStayedAndLoyaltyInfo, int i14, int i15, int i16, String str, int i17, String str2, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            i14 = nightsStayedAndLoyaltyInfo.nightsStayedOnCurrentTier;
        }
        if ((i18 & 2) != 0) {
            i15 = nightsStayedAndLoyaltyInfo.nightsNeededForNextTier;
        }
        if ((i18 & 4) != 0) {
            i16 = nightsStayedAndLoyaltyInfo.totalNightsRequiredForNextTier;
        }
        if ((i18 & 8) != 0) {
            str = nightsStayedAndLoyaltyInfo.nextTierName;
        }
        if ((i18 & 16) != 0) {
            i17 = nightsStayedAndLoyaltyInfo.loyaltyProgress;
        }
        if ((i18 & 32) != 0) {
            str2 = nightsStayedAndLoyaltyInfo.nightsAwayText;
        }
        int i19 = i17;
        String str3 = str2;
        return nightsStayedAndLoyaltyInfo.copy(i14, i15, i16, str, i19, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getNightsStayedOnCurrentTier() {
        return this.nightsStayedOnCurrentTier;
    }

    /* renamed from: component2, reason: from getter */
    public final int getNightsNeededForNextTier() {
        return this.nightsNeededForNextTier;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTotalNightsRequiredForNextTier() {
        return this.totalNightsRequiredForNextTier;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getNextTierName() {
        return this.nextTierName;
    }

    /* renamed from: component5, reason: from getter */
    public final int getLoyaltyProgress() {
        return this.loyaltyProgress;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getNightsAwayText() {
        return this.nightsAwayText;
    }

    @NotNull
    public final NightsStayedAndLoyaltyInfo copy(int nightsStayedOnCurrentTier, int nightsNeededForNextTier, int totalNightsRequiredForNextTier, @NotNull String nextTierName, int loyaltyProgress, @NotNull String nightsAwayText) {
        Intrinsics.checkNotNullParameter(nextTierName, "nextTierName");
        Intrinsics.checkNotNullParameter(nightsAwayText, "nightsAwayText");
        return new NightsStayedAndLoyaltyInfo(nightsStayedOnCurrentTier, nightsNeededForNextTier, totalNightsRequiredForNextTier, nextTierName, loyaltyProgress, nightsAwayText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NightsStayedAndLoyaltyInfo)) {
            return false;
        }
        NightsStayedAndLoyaltyInfo nightsStayedAndLoyaltyInfo = (NightsStayedAndLoyaltyInfo) other;
        return this.nightsStayedOnCurrentTier == nightsStayedAndLoyaltyInfo.nightsStayedOnCurrentTier && this.nightsNeededForNextTier == nightsStayedAndLoyaltyInfo.nightsNeededForNextTier && this.totalNightsRequiredForNextTier == nightsStayedAndLoyaltyInfo.totalNightsRequiredForNextTier && Intrinsics.m123810e(this.nextTierName, nightsStayedAndLoyaltyInfo.nextTierName) && this.loyaltyProgress == nightsStayedAndLoyaltyInfo.loyaltyProgress && Intrinsics.m123810e(this.nightsAwayText, nightsStayedAndLoyaltyInfo.nightsAwayText);
    }

    public final int getLoyaltyProgress() {
        return this.loyaltyProgress;
    }

    @NotNull
    public final String getNextTierName() {
        return this.nextTierName;
    }

    @NotNull
    public final String getNightsAwayText() {
        return this.nightsAwayText;
    }

    public final int getNightsNeededForNextTier() {
        return this.nightsNeededForNextTier;
    }

    public final int getNightsStayedOnCurrentTier() {
        return this.nightsStayedOnCurrentTier;
    }

    public final int getTotalNightsRequiredForNextTier() {
        return this.totalNightsRequiredForNextTier;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.nightsStayedOnCurrentTier) * 31) + Integer.hashCode(this.nightsNeededForNextTier)) * 31) + Integer.hashCode(this.totalNightsRequiredForNextTier)) * 31) + this.nextTierName.hashCode()) * 31) + Integer.hashCode(this.loyaltyProgress)) * 31) + this.nightsAwayText.hashCode();
    }

    @NotNull
    public String toString() {
        return "NightsStayedAndLoyaltyInfo(nightsStayedOnCurrentTier=" + this.nightsStayedOnCurrentTier + ", nightsNeededForNextTier=" + this.nightsNeededForNextTier + ", totalNightsRequiredForNextTier=" + this.totalNightsRequiredForNextTier + ", nextTierName=" + this.nextTierName + ", loyaltyProgress=" + this.loyaltyProgress + ", nightsAwayText=" + this.nightsAwayText + ")";
    }
}
