package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigateToTripOverviewFromHomeCarouselAction.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/NavigateToTripOverviewFromHomeCarouselAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateToTripsScreenAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "tripViewId", "", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)V", "getTripViewId", "()Ljava/lang/String;", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class NavigateToTripOverviewFromHomeCarouselAction implements NavigateToTripsScreenAction, NavigateFromStorefrontAction {
    public static final int $stable = 8;

    @NotNull
    private final SDUIAnalytics analytics;

    @NotNull
    private final String tripViewId;

    public NavigateToTripOverviewFromHomeCarouselAction(@NotNull String tripViewId, @NotNull SDUIAnalytics analytics) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.tripViewId = tripViewId;
        this.analytics = analytics;
    }

    public static /* synthetic */ NavigateToTripOverviewFromHomeCarouselAction copy$default(NavigateToTripOverviewFromHomeCarouselAction navigateToTripOverviewFromHomeCarouselAction, String str, SDUIAnalytics sDUIAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = navigateToTripOverviewFromHomeCarouselAction.tripViewId;
        }
        if ((i14 & 2) != 0) {
            sDUIAnalytics = navigateToTripOverviewFromHomeCarouselAction.analytics;
        }
        return navigateToTripOverviewFromHomeCarouselAction.copy(str, sDUIAnalytics);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final NavigateToTripOverviewFromHomeCarouselAction copy(@NotNull String tripViewId, @NotNull SDUIAnalytics analytics) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new NavigateToTripOverviewFromHomeCarouselAction(tripViewId, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigateToTripOverviewFromHomeCarouselAction)) {
            return false;
        }
        NavigateToTripOverviewFromHomeCarouselAction navigateToTripOverviewFromHomeCarouselAction = (NavigateToTripOverviewFromHomeCarouselAction) other;
        return Intrinsics.m123810e(this.tripViewId, navigateToTripOverviewFromHomeCarouselAction.tripViewId) && Intrinsics.m123810e(this.analytics, navigateToTripOverviewFromHomeCarouselAction.analytics);
    }

    @Override // com.expedia.bookings.androidcommon.action.TrackableAction
    @NotNull
    public SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getTripViewId() {
        return this.tripViewId;
    }

    public int hashCode() {
        return (this.tripViewId.hashCode() * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "NavigateToTripOverviewFromHomeCarouselAction(tripViewId=" + this.tripViewId + ", analytics=" + this.analytics + ")";
    }
}
