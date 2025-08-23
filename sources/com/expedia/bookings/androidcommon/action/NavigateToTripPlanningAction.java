package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigateToTripPlanningAction.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B9\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JG\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/NavigateToTripPlanningAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateToTripsScreenAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "tripName", "", "gaiaId", "startDate", "endDate", "regionType", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)V", "getTripName", "()Ljava/lang/String;", "getGaiaId", "getStartDate", "getEndDate", "getRegionType", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class NavigateToTripPlanningAction implements NavigateToTripsScreenAction, NavigateFromStorefrontAction {
    public static final int $stable = 8;

    @NotNull
    private final SDUIAnalytics analytics;

    @NotNull
    private final String endDate;

    @NotNull
    private final String gaiaId;
    private final String regionType;

    @NotNull
    private final String startDate;

    @NotNull
    private final String tripName;

    public NavigateToTripPlanningAction(@NotNull String tripName, @NotNull String gaiaId, @NotNull String startDate, @NotNull String endDate, String str, @NotNull SDUIAnalytics analytics) {
        Intrinsics.checkNotNullParameter(tripName, "tripName");
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.tripName = tripName;
        this.gaiaId = gaiaId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.regionType = str;
        this.analytics = analytics;
    }

    public static /* synthetic */ NavigateToTripPlanningAction copy$default(NavigateToTripPlanningAction navigateToTripPlanningAction, String str, String str2, String str3, String str4, String str5, SDUIAnalytics sDUIAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = navigateToTripPlanningAction.tripName;
        }
        if ((i14 & 2) != 0) {
            str2 = navigateToTripPlanningAction.gaiaId;
        }
        if ((i14 & 4) != 0) {
            str3 = navigateToTripPlanningAction.startDate;
        }
        if ((i14 & 8) != 0) {
            str4 = navigateToTripPlanningAction.endDate;
        }
        if ((i14 & 16) != 0) {
            str5 = navigateToTripPlanningAction.regionType;
        }
        if ((i14 & 32) != 0) {
            sDUIAnalytics = navigateToTripPlanningAction.analytics;
        }
        String str6 = str5;
        SDUIAnalytics sDUIAnalytics2 = sDUIAnalytics;
        return navigateToTripPlanningAction.copy(str, str2, str3, str4, str6, sDUIAnalytics2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTripName() {
        return this.tripName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getGaiaId() {
        return this.gaiaId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    /* renamed from: component5, reason: from getter */
    public final String getRegionType() {
        return this.regionType;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final NavigateToTripPlanningAction copy(@NotNull String tripName, @NotNull String gaiaId, @NotNull String startDate, @NotNull String endDate, String regionType, @NotNull SDUIAnalytics analytics) {
        Intrinsics.checkNotNullParameter(tripName, "tripName");
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new NavigateToTripPlanningAction(tripName, gaiaId, startDate, endDate, regionType, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigateToTripPlanningAction)) {
            return false;
        }
        NavigateToTripPlanningAction navigateToTripPlanningAction = (NavigateToTripPlanningAction) other;
        return Intrinsics.m123810e(this.tripName, navigateToTripPlanningAction.tripName) && Intrinsics.m123810e(this.gaiaId, navigateToTripPlanningAction.gaiaId) && Intrinsics.m123810e(this.startDate, navigateToTripPlanningAction.startDate) && Intrinsics.m123810e(this.endDate, navigateToTripPlanningAction.endDate) && Intrinsics.m123810e(this.regionType, navigateToTripPlanningAction.regionType) && Intrinsics.m123810e(this.analytics, navigateToTripPlanningAction.analytics);
    }

    @Override // com.expedia.bookings.androidcommon.action.TrackableAction
    @NotNull
    public SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getEndDate() {
        return this.endDate;
    }

    @NotNull
    public final String getGaiaId() {
        return this.gaiaId;
    }

    public final String getRegionType() {
        return this.regionType;
    }

    @NotNull
    public final String getStartDate() {
        return this.startDate;
    }

    @NotNull
    public final String getTripName() {
        return this.tripName;
    }

    public int hashCode() {
        int iHashCode = ((((((this.tripName.hashCode() * 31) + this.gaiaId.hashCode()) * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode()) * 31;
        String str = this.regionType;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "NavigateToTripPlanningAction(tripName=" + this.tripName + ", gaiaId=" + this.gaiaId + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", regionType=" + this.regionType + ", analytics=" + this.analytics + ")";
    }
}
