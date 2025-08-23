package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.data.sdui.SDUIImpressionEventTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImpressionAction.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/ImpressionAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "impressionAnalytics", "Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;)V", "getImpressionAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ImpressionAction implements NavigateFromStorefrontAction {
    public static final int $stable = 8;

    @NotNull
    private final SDUIImpressionEventTracking impressionAnalytics;

    public ImpressionAction(@NotNull SDUIImpressionEventTracking impressionAnalytics) {
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        this.impressionAnalytics = impressionAnalytics;
    }

    public static /* synthetic */ ImpressionAction copy$default(ImpressionAction impressionAction, SDUIImpressionEventTracking sDUIImpressionEventTracking, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUIImpressionEventTracking = impressionAction.impressionAnalytics;
        }
        return impressionAction.copy(sDUIImpressionEventTracking);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SDUIImpressionEventTracking getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    public final ImpressionAction copy(@NotNull SDUIImpressionEventTracking impressionAnalytics) {
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        return new ImpressionAction(impressionAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ImpressionAction) && Intrinsics.m123810e(this.impressionAnalytics, ((ImpressionAction) other).impressionAnalytics);
    }

    @NotNull
    public final SDUIImpressionEventTracking getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    public int hashCode() {
        return this.impressionAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImpressionAction(impressionAnalytics=" + this.impressionAnalytics + ")";
    }
}
