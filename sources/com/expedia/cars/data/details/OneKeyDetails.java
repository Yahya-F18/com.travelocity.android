package com.expedia.cars.data.details;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/cars/data/details/OneKeyDetails;", "", "earnBanner", "Lcom/expedia/cars/data/details/OfferBadge;", "isOfferEligibleForBurn", "", "isOneKeyEnrolled", "<init>", "(Lcom/expedia/cars/data/details/OfferBadge;ZZ)V", "getEarnBanner", "()Lcom/expedia/cars/data/details/OfferBadge;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class OneKeyDetails {
    public static final int $stable = 8;
    private final OfferBadge earnBanner;
    private final boolean isOfferEligibleForBurn;
    private final boolean isOneKeyEnrolled;

    public OneKeyDetails(OfferBadge offerBadge, boolean z14, boolean z15) {
        this.earnBanner = offerBadge;
        this.isOfferEligibleForBurn = z14;
        this.isOneKeyEnrolled = z15;
    }

    public static /* synthetic */ OneKeyDetails copy$default(OneKeyDetails oneKeyDetails, OfferBadge offerBadge, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            offerBadge = oneKeyDetails.earnBanner;
        }
        if ((i14 & 2) != 0) {
            z14 = oneKeyDetails.isOfferEligibleForBurn;
        }
        if ((i14 & 4) != 0) {
            z15 = oneKeyDetails.isOneKeyEnrolled;
        }
        return oneKeyDetails.copy(offerBadge, z14, z15);
    }

    /* renamed from: component1, reason: from getter */
    public final OfferBadge getEarnBanner() {
        return this.earnBanner;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsOfferEligibleForBurn() {
        return this.isOfferEligibleForBurn;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsOneKeyEnrolled() {
        return this.isOneKeyEnrolled;
    }

    @NotNull
    public final OneKeyDetails copy(OfferBadge earnBanner, boolean isOfferEligibleForBurn, boolean isOneKeyEnrolled) {
        return new OneKeyDetails(earnBanner, isOfferEligibleForBurn, isOneKeyEnrolled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneKeyDetails)) {
            return false;
        }
        OneKeyDetails oneKeyDetails = (OneKeyDetails) other;
        return Intrinsics.m123810e(this.earnBanner, oneKeyDetails.earnBanner) && this.isOfferEligibleForBurn == oneKeyDetails.isOfferEligibleForBurn && this.isOneKeyEnrolled == oneKeyDetails.isOneKeyEnrolled;
    }

    public final OfferBadge getEarnBanner() {
        return this.earnBanner;
    }

    public int hashCode() {
        OfferBadge offerBadge = this.earnBanner;
        return ((((offerBadge == null ? 0 : offerBadge.hashCode()) * 31) + Boolean.hashCode(this.isOfferEligibleForBurn)) * 31) + Boolean.hashCode(this.isOneKeyEnrolled);
    }

    public final boolean isOfferEligibleForBurn() {
        return this.isOfferEligibleForBurn;
    }

    public final boolean isOneKeyEnrolled() {
        return this.isOneKeyEnrolled;
    }

    @NotNull
    public String toString() {
        return "OneKeyDetails(earnBanner=" + this.earnBanner + ", isOfferEligibleForBurn=" + this.isOfferEligibleForBurn + ", isOneKeyEnrolled=" + this.isOneKeyEnrolled + ")";
    }
}
