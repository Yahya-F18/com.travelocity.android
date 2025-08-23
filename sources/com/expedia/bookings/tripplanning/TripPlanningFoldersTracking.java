package com.expedia.bookings.tripplanning;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.launch.pullrefresh.PullRefreshTracking;
import com.expedia.bookings.tracking.RecentSearchCardTracking;
import com.expedia.bookings.tripplanning.crosssell.TripPlanningHotelXSellTracking;
import com.expedia.bookings.tripplanning.hotel.HotelSearchCardTracking;
import com.p063eg.clickstream.serde.Key;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningFoldersTracking.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001e2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u001eB\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0016\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\bH\u0016J\u0006\u0010\u0013\u001a\u00020\bJ\u0006\u0010\u0014\u001a\u00020\bJ\u001e\u0010\u0015\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010J\u000e\u0010\u0017\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0018\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u0019\u001a\u00020\bJ\b\u0010\u001a\u001a\u00020\bH\u0016J\u000e\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u000bJ\b\u0010\u001d\u001a\u00020\bH\u0016¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "Lcom/expedia/bookings/tracking/RecentSearchCardTracking;", "Lcom/expedia/bookings/tripplanning/hotel/HotelSearchCardTracking;", "Lcom/expedia/bookings/launch/pullrefresh/PullRefreshTracking;", "Lcom/expedia/bookings/tripplanning/crosssell/TripPlanningHotelXSellTracking;", "<init>", "()V", "trackModulesLoaded", "", Key.EVENTS, "", "", "trackLXCarouselItemClicked", "position", "", "isRecentlyViewed", "", "trackLXSearchCardClicked", "trackHotelSearchCardClicked", "trackFlightSearchCardClicked", "trackCarSearchCardClicked", "trackPropertyCarouselItemClicked", "isFavorite", "trackFlightDetailItemClicked", "trackCarRecentlyViewedCarouselItemClicked", "trackDirectWordClicked", "trackPullToRefresh", "trackTripPlanningFoldersPageLoad", "gaiaId", "trackHotelXSellClick", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TripPlanningFoldersTracking extends RecentSearchCardTracking implements HotelSearchCardTracking, PullRefreshTracking, TripPlanningHotelXSellTracking {
    public static final int $stable = 0;

    @NotNull
    public static final String ADD_FAVORITE = "event148";

    @NotNull
    public static final String CAR_INTENDED_CAROUSEL = "event559";

    @NotNull
    public static final String CAR_SEP = "event556";

    @NotNull
    public static final String COUPON_CARD = "event562";

    @NotNull
    public static final String FLIGHT_INTENDED = "event557";

    @NotNull
    public static final String FLIGHT_SEP = "event554";

    @NotNull
    public static final String HOTEL_INTENDED_CAROUSEL = "event551";

    @NotNull
    public static final String HOTEL_SEP = "event553";

    @NotNull
    public static final String HOTEL_UNINTENDED_CAROUSEL = "event560";

    @NotNull
    public static final String HOTEL_X_SELL = "event564";

    @NotNull
    public static final String LX_INTENDED_CAROUSEL = "event558";

    @NotNull
    public static final String LX_SEP = "event555";

    @NotNull
    public static final String LX_UNINTENDED_CAROUSEL = "event552";

    @NotNull
    public static final String REMOVE_FAVORITE = "event149";

    @NotNull
    public static final String TRAVEL_GUIDE = "event561";

    @NotNull
    public static final String TRIP_OVERVIEW_PAGE = "App.TripOverview";

    public final void trackCarRecentlyViewedCarouselItemClicked(int position) {
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent("App.TO.OV.CAR.RV.IS-Select." + (position + 1));
        appAnalyticsCreateTrackLinkEvent.setEvar(12, "TO.OV.CAR.RV.IS");
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, "trips interaction", null, false, null, 14, null);
    }

    public final void trackCarSearchCardClicked() {
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent("App.TO.OV.CAR.SEP.SR-Select");
        appAnalyticsCreateTrackLinkEvent.setEvar(12, "TO.OV.CAR.SEP.SR");
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, "trips interaction", null, false, null, 14, null);
    }

    public final void trackDirectWordClicked() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.TO.OV.Feedback"), "trips interaction", null, false, null, 14, null);
    }

    public final void trackFlightDetailItemClicked(int position) {
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent("App.TO.OV.FLT.RV.IS-Select." + (position + 1));
        appAnalyticsCreateTrackLinkEvent.setEvar(12, "TO.OV.FLT.RV.IS");
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, "trips interaction", null, false, null, 14, null);
    }

    public final void trackFlightSearchCardClicked() {
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent("App.TO.OV.FLT.SEP.SR-Select");
        appAnalyticsCreateTrackLinkEvent.setEvar(12, "TO.OV.FLT.SEP.SR");
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, "trips interaction", null, false, null, 14, null);
    }

    @Override // com.expedia.bookings.tripplanning.hotel.HotelSearchCardTracking
    public void trackHotelSearchCardClicked() {
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent("App.TO.OV.HOT.SEP.SR-Select");
        appAnalyticsCreateTrackLinkEvent.setEvar(12, "TO.OV.HOT.SEP.SR");
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, "trips interaction", null, false, null, 14, null);
    }

    @Override // com.expedia.bookings.tripplanning.crosssell.TripPlanningHotelXSellTracking
    public void trackHotelXSellClick() {
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent("App.TO.OV.HOT.XSELL.Select");
        appAnalyticsCreateTrackLinkEvent.setEvar(12, "TO.OV.HOT.XSELL.Select");
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, "trips interaction", null, false, null, 14, null);
    }

    public final void trackLXCarouselItemClicked(int position, boolean isRecentlyViewed) {
        String str = isRecentlyViewed ? "RV" : "REC";
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent("App.TO.OV.LX." + str + ".IS-Select." + (position + 1));
        StringBuilder sb4 = new StringBuilder();
        sb4.append("TO.OV.LX.");
        sb4.append(str);
        sb4.append(".IS");
        appAnalyticsCreateTrackLinkEvent.setEvar(12, sb4.toString());
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, "trips interaction", null, false, null, 14, null);
    }

    public final void trackLXSearchCardClicked() {
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent("App.TO.OV.LX.SEP.SR-Select");
        appAnalyticsCreateTrackLinkEvent.setEvar(12, "TO.OV.LX.SEP.SR");
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, "trips interaction", null, false, null, 14, null);
    }

    public final void trackModulesLoaded(@NotNull List<String> events) {
        Intrinsics.checkNotNullParameter(events, "events");
        if (events.isEmpty()) {
            return;
        }
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent("App.Trip.TO.Module.Load");
        Iterator<T> it = events.iterator();
        while (it.hasNext()) {
            appAnalyticsCreateTrackLinkEvent.appendEvents((String) it.next());
        }
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, "trips module impression", null, false, null, 14, null);
    }

    public final void trackPropertyCarouselItemClicked(int position, boolean isRecentlyViewed, boolean isFavorite) {
        String str = isFavorite ? "SI" : isRecentlyViewed ? "RV" : "REC";
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent("App.TO.OV.HOT." + str + ".IS-Select." + (position + 1));
        StringBuilder sb4 = new StringBuilder();
        sb4.append("TO.OV.HOT.");
        sb4.append(str);
        sb4.append(".IS");
        appAnalyticsCreateTrackLinkEvent.setEvar(12, sb4.toString());
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, "trips interaction", null, false, null, 14, null);
    }

    @Override // com.expedia.bookings.launch.pullrefresh.PullRefreshTracking
    public void trackPullToRefresh() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.TO.OV.Refresh"), "trips interaction", null, false, null, 14, null);
    }

    public final void trackTripPlanningFoldersPageLoad(@NotNull String gaiaId) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        AppAnalytics appAnalyticsCreateTrackPageLoadEventBase = OmnitureTracking.createTrackPageLoadEventBase(TRIP_OVERVIEW_PAGE);
        appAnalyticsCreateTrackPageLoadEventBase.appendEvents("event550");
        appAnalyticsCreateTrackPageLoadEventBase.setProp(2, "unknown.10");
        appAnalyticsCreateTrackPageLoadEventBase.setEvar(2, "unknown");
        appAnalyticsCreateTrackPageLoadEventBase.setEvar(4, gaiaId);
        appAnalyticsCreateTrackPageLoadEventBase.setEvar(18, "D=pageName");
        appAnalyticsCreateTrackPageLoadEventBase.track();
    }
}
