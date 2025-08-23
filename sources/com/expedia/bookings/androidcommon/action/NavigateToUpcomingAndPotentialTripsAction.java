package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.androidcommon.sharedui.TripsFullBleedImageCardItem;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigateToUpcomingAndPotentialTripsAction.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\tHÆ\u0003J-\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/NavigateToUpcomingAndPotentialTripsAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateToTripsScreenAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "searchedTrips", "", "Lcom/expedia/bookings/androidcommon/sharedui/TripsFullBleedImageCardItem;", "hasBookedTrip", "", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "<init>", "(Ljava/util/List;ZLcom/expedia/bookings/data/sdui/SDUIAnalytics;)V", "getSearchedTrips", "()Ljava/util/List;", "getHasBookedTrip", "()Z", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class NavigateToUpcomingAndPotentialTripsAction implements NavigateToTripsScreenAction, NavigateFromStorefrontAction {
    public static final int $stable = 8;

    @NotNull
    private final SDUIAnalytics analytics;
    private final boolean hasBookedTrip;

    @NotNull
    private final List<TripsFullBleedImageCardItem> searchedTrips;

    public NavigateToUpcomingAndPotentialTripsAction(@NotNull List<TripsFullBleedImageCardItem> searchedTrips, boolean z14, @NotNull SDUIAnalytics analytics) {
        Intrinsics.checkNotNullParameter(searchedTrips, "searchedTrips");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.searchedTrips = searchedTrips;
        this.hasBookedTrip = z14;
        this.analytics = analytics;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NavigateToUpcomingAndPotentialTripsAction copy$default(NavigateToUpcomingAndPotentialTripsAction navigateToUpcomingAndPotentialTripsAction, List list, boolean z14, SDUIAnalytics sDUIAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = navigateToUpcomingAndPotentialTripsAction.searchedTrips;
        }
        if ((i14 & 2) != 0) {
            z14 = navigateToUpcomingAndPotentialTripsAction.hasBookedTrip;
        }
        if ((i14 & 4) != 0) {
            sDUIAnalytics = navigateToUpcomingAndPotentialTripsAction.analytics;
        }
        return navigateToUpcomingAndPotentialTripsAction.copy(list, z14, sDUIAnalytics);
    }

    @NotNull
    public final List<TripsFullBleedImageCardItem> component1() {
        return this.searchedTrips;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getHasBookedTrip() {
        return this.hasBookedTrip;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final NavigateToUpcomingAndPotentialTripsAction copy(@NotNull List<TripsFullBleedImageCardItem> searchedTrips, boolean hasBookedTrip, @NotNull SDUIAnalytics analytics) {
        Intrinsics.checkNotNullParameter(searchedTrips, "searchedTrips");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new NavigateToUpcomingAndPotentialTripsAction(searchedTrips, hasBookedTrip, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigateToUpcomingAndPotentialTripsAction)) {
            return false;
        }
        NavigateToUpcomingAndPotentialTripsAction navigateToUpcomingAndPotentialTripsAction = (NavigateToUpcomingAndPotentialTripsAction) other;
        return Intrinsics.m123810e(this.searchedTrips, navigateToUpcomingAndPotentialTripsAction.searchedTrips) && this.hasBookedTrip == navigateToUpcomingAndPotentialTripsAction.hasBookedTrip && Intrinsics.m123810e(this.analytics, navigateToUpcomingAndPotentialTripsAction.analytics);
    }

    @Override // com.expedia.bookings.androidcommon.action.TrackableAction
    @NotNull
    public SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    public final boolean getHasBookedTrip() {
        return this.hasBookedTrip;
    }

    @NotNull
    public final List<TripsFullBleedImageCardItem> getSearchedTrips() {
        return this.searchedTrips;
    }

    public int hashCode() {
        return (((this.searchedTrips.hashCode() * 31) + Boolean.hashCode(this.hasBookedTrip)) * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "NavigateToUpcomingAndPotentialTripsAction(searchedTrips=" + this.searchedTrips + ", hasBookedTrip=" + this.hasBookedTrip + ", analytics=" + this.analytics + ")";
    }
}
