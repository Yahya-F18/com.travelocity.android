package com.expedia.bookings.data.couponcredits;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUICouponAndCredits.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/data/couponcredits/SDUICouponAndCredits;", "", "isActive", "", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "<init>", "(ZLcom/expedia/bookings/data/sdui/SDUIAnalytics;)V", "()Z", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUICouponAndCredits {
    private final SDUIAnalytics analytics;
    private final boolean isActive;

    public SDUICouponAndCredits(boolean z14, SDUIAnalytics sDUIAnalytics) {
        this.isActive = z14;
        this.analytics = sDUIAnalytics;
    }

    public static /* synthetic */ SDUICouponAndCredits copy$default(SDUICouponAndCredits sDUICouponAndCredits, boolean z14, SDUIAnalytics sDUIAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = sDUICouponAndCredits.isActive;
        }
        if ((i14 & 2) != 0) {
            sDUIAnalytics = sDUICouponAndCredits.analytics;
        }
        return sDUICouponAndCredits.copy(z14, sDUIAnalytics);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final SDUICouponAndCredits copy(boolean isActive, SDUIAnalytics analytics) {
        return new SDUICouponAndCredits(isActive, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUICouponAndCredits)) {
            return false;
        }
        SDUICouponAndCredits sDUICouponAndCredits = (SDUICouponAndCredits) other;
        return this.isActive == sDUICouponAndCredits.isActive && Intrinsics.m123810e(this.analytics, sDUICouponAndCredits.analytics);
    }

    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isActive) * 31;
        SDUIAnalytics sDUIAnalytics = this.analytics;
        return iHashCode + (sDUIAnalytics == null ? 0 : sDUIAnalytics.hashCode());
    }

    public final boolean isActive() {
        return this.isActive;
    }

    @NotNull
    public String toString() {
        return "SDUICouponAndCredits(isActive=" + this.isActive + ", analytics=" + this.analytics + ")";
    }
}
