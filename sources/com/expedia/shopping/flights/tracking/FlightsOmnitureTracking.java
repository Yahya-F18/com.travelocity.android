package com.expedia.shopping.flights.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.p063eg.clickstream.serde.Key;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsOmnitureTracking.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J\u0014\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0012H\u0007J\u0006\u0010\u0013\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u000fJ\u000e\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001e\u001a\u00020\u000fJ$\u0010\u001f\u001a\u00020\u000f2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\"0!2\u0006\u0010#\u001a\u00020\u001cJ,\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\"0!2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\"0!H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006%"}, m122960d2 = {"Lcom/expedia/shopping/flights/tracking/FlightsOmnitureTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "TAG", "", "FLIGHT_SEATING_CLASS_SELECT", "FLIGHTS_SEARCH_FORM_CHANGE_PREFIX", "FLIGHTS_TRAVELER_LINK_NAME", "FLIGHTS_PRICE_ALERT_AVAILABLE", "FLIGHTS_PRICE_ALERT_IMPRESSION_ON", "FLIGHTS_PRICE_ALERT_IMPRESSION_OFF", "FLIGHTS_PRICE_ALERT_NOTIFICATION_OFF", "FLIGHTS_PRICE_ALERT_TOGGLE_TEMPLATE", "trackFlightTravelerPickerClick", "", "actionLabel", "getFlightSearchDepartureAndArrivalAirportCodes", "Lkotlin/Pair;", "trackFlightCabinClassViewDisplayed", "trackFlightCabinClassSelect", "cabinClass", "trackFlexSearchResponseTime", "timeInMillis", "", "trackPriceAlertAvailable", "trackPriceAlertWidgetImpression", "enabled", "", "trackPriceWidgetStateChange", "trackPriceAlertOnNotificationOff", "trackBEXAPIResults", "analyticsData", "", "", "shouldCallMerge", "getFormattedEvents", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightsOmnitureTracking extends OmnitureTracking {
    public static final int $stable = 0;

    @NotNull
    private static final String FLIGHTS_PRICE_ALERT_AVAILABLE = "App.Flights.PriceAlert.Available";

    @NotNull
    private static final String FLIGHTS_PRICE_ALERT_IMPRESSION_OFF = "App.Flights.PriceAlert.Impression.Off";

    @NotNull
    private static final String FLIGHTS_PRICE_ALERT_IMPRESSION_ON = "App.Flights.PriceAlert.Impression.On";

    @NotNull
    private static final String FLIGHTS_PRICE_ALERT_NOTIFICATION_OFF = "App.Flights.PriceAlert.Toggle.NotificationOff";

    @NotNull
    private static final String FLIGHTS_PRICE_ALERT_TOGGLE_TEMPLATE = "App.Flights.PriceAlert.Toggle.";

    @NotNull
    private static final String FLIGHTS_SEARCH_FORM_CHANGE_PREFIX = "App.Flight.DS.";

    @NotNull
    private static final String FLIGHTS_TRAVELER_LINK_NAME = "Search Results Update";

    @NotNull
    private static final String FLIGHT_SEATING_CLASS_SELECT = "App.Flight.DS.SeatingClass";

    @NotNull
    public static final FlightsOmnitureTracking INSTANCE = new FlightsOmnitureTracking();

    @NotNull
    private static final String TAG = "FlightsOmnitureTracking";

    private FlightsOmnitureTracking() {
    }

    private final Map<String, Object> getFormattedEvents(Map<String, ? extends Object> analyticsData) {
        Object obj = analyticsData.get("adobeMappedData");
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(analyticsData);
        linkedHashMap.putAll((HashMap) obj);
        String str = (String) linkedHashMap.get(Key.EVENTS);
        if (str != null) {
            linkedHashMap.put(RewardsTrackingProviderFactoryKt.EVENTS, str);
        }
        linkedHashMap2.put("adobeMappedData", linkedHashMap);
        return linkedHashMap2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002c  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.String, java.lang.String> getFlightSearchDepartureAndArrivalAirportCodes() {
        /*
            r3 = this;
            com.expedia.bookings.data.flights.FlightSearchParams r3 = com.expedia.bookings.androidcommon.data.C10185Db.getFlightSearchParams()
            com.expedia.bookings.data.SuggestionV4 r0 = r3.getDepartureAirport()
            com.expedia.bookings.data.SuggestionV4$HierarchyInfo r0 = r0.hierarchyInfo
            java.lang.String r1 = "nil"
            if (r0 == 0) goto L2c
            com.expedia.bookings.data.SuggestionV4 r0 = r3.getDepartureAirport()
            com.expedia.bookings.data.SuggestionV4$HierarchyInfo r0 = r0.hierarchyInfo
            kotlin.jvm.internal.Intrinsics.m123812g(r0)
            com.expedia.bookings.data.SuggestionV4$Airport r0 = r0.airport
            if (r0 == 0) goto L2c
            com.expedia.bookings.data.SuggestionV4 r0 = r3.getDepartureAirport()
            com.expedia.bookings.data.SuggestionV4$HierarchyInfo r0 = r0.hierarchyInfo
            kotlin.jvm.internal.Intrinsics.m123812g(r0)
            com.expedia.bookings.data.SuggestionV4$Airport r0 = r0.airport
            kotlin.jvm.internal.Intrinsics.m123812g(r0)
            java.lang.String r0 = r0.airportCode
            goto L2d
        L2c:
            r0 = r1
        L2d:
            com.expedia.bookings.data.SuggestionV4 r2 = r3.getArrivalAirport()
            com.expedia.bookings.data.SuggestionV4$HierarchyInfo r2 = r2.hierarchyInfo
            if (r2 == 0) goto L52
            com.expedia.bookings.data.SuggestionV4 r2 = r3.getArrivalAirport()
            com.expedia.bookings.data.SuggestionV4$HierarchyInfo r2 = r2.hierarchyInfo
            kotlin.jvm.internal.Intrinsics.m123812g(r2)
            com.expedia.bookings.data.SuggestionV4$Airport r2 = r2.airport
            if (r2 == 0) goto L52
            com.expedia.bookings.data.SuggestionV4 r3 = r3.getArrivalAirport()
            com.expedia.bookings.data.SuggestionV4$HierarchyInfo r3 = r3.hierarchyInfo
            kotlin.jvm.internal.Intrinsics.m123812g(r3)
            com.expedia.bookings.data.SuggestionV4$Airport r3 = r3.airport
            kotlin.jvm.internal.Intrinsics.m123812g(r3)
            java.lang.String r1 = r3.airportCode
        L52:
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.shopping.flights.tracking.FlightsOmnitureTracking.getFlightSearchDepartureAndArrivalAirportCodes():kotlin.Pair");
    }

    public final void trackBEXAPIResults(@NotNull Map<String, ? extends Object> analyticsData, boolean shouldCallMerge) {
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        OmnitureTracking.adobeDataToAnalyticsMapper.trackBEXResponse(getFormattedEvents(analyticsData), shouldCallMerge);
    }

    public final void trackFlexSearchResponseTime(long timeInMillis) {
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent("App.ACT.Flight.Search");
        appAnalyticsCreateTrackLinkEvent.appendEvents("event237,event238=" + timeInMillis);
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, "Flex OW Search Response Time", null, false, null, 14, null);
    }

    public final void trackFlightCabinClassSelect(@NotNull String cabinClass) {
        Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(FLIGHT_SEATING_CLASS_SELECT + TypeaheadConstants.DOT_VALUE + cabinClass), FLIGHTS_TRAVELER_LINK_NAME, null, false, null, 14, null);
    }

    public final void trackFlightCabinClassViewDisplayed() {
        Log.m40552d(TAG, "Tracking \"" + FLIGHT_SEATING_CLASS_SELECT + "\" page load...");
        AppAnalytics appAnalyticsCreateTrackPageLoadEventBase = OmnitureTracking.createTrackPageLoadEventBase(FLIGHT_SEATING_CLASS_SELECT);
        appAnalyticsCreateTrackPageLoadEventBase.setEvar(18, FLIGHT_SEATING_CLASS_SELECT);
        appAnalyticsCreateTrackPageLoadEventBase.track();
    }

    public final void trackFlightTravelerPickerClick(@NotNull String actionLabel) {
        Intrinsics.checkNotNullParameter(actionLabel, "actionLabel");
        AppAnalytics freshTrackingObject = OmnitureTracking.getFreshTrackingObject();
        freshTrackingObject.setEvar(28, "App.Flight.DS." + actionLabel);
        freshTrackingObject.setProp(16, "App.Flight.DS." + actionLabel);
        AppAnalytics.trackLink$default(freshTrackingObject, FLIGHTS_TRAVELER_LINK_NAME, null, false, null, 14, null);
    }

    public final void trackPriceAlertAvailable() {
        AppAnalytics freshTrackingObject = OmnitureTracking.getFreshTrackingObject();
        freshTrackingObject.setEvar(28, FLIGHTS_PRICE_ALERT_AVAILABLE);
        freshTrackingObject.setProp(16, FLIGHTS_PRICE_ALERT_AVAILABLE);
        AppAnalytics.trackLink$default(freshTrackingObject, "Flights Price Alert Available", null, false, null, 14, null);
    }

    public final void trackPriceAlertOnNotificationOff() {
        AppAnalytics freshTrackingObject = OmnitureTracking.getFreshTrackingObject();
        freshTrackingObject.setEvar(28, FLIGHTS_PRICE_ALERT_NOTIFICATION_OFF);
        freshTrackingObject.setProp(16, FLIGHTS_PRICE_ALERT_NOTIFICATION_OFF);
        AppAnalytics.trackLink$default(freshTrackingObject, "Flights Price Alert Notification Off", null, false, null, 14, null);
    }

    public final void trackPriceAlertWidgetImpression(boolean enabled) {
        String str = enabled ? FLIGHTS_PRICE_ALERT_IMPRESSION_ON : FLIGHTS_PRICE_ALERT_IMPRESSION_OFF;
        String str2 = enabled ? "Flights Price Alert Impression On" : "Flights Price Alert Impression Off";
        AppAnalytics freshTrackingObject = OmnitureTracking.getFreshTrackingObject();
        freshTrackingObject.setEvar(28, str);
        freshTrackingObject.setProp(16, str);
        AppAnalytics.trackLink$default(freshTrackingObject, str2, null, false, null, 14, null);
    }

    public final void trackPriceWidgetStateChange(boolean enabled) {
        String str;
        Pair<String, String> flightSearchDepartureAndArrivalAirportCodes = getFlightSearchDepartureAndArrivalAirportCodes();
        if (enabled) {
            str = "App.Flights.PriceAlert.Toggle.On." + ((Object) flightSearchDepartureAndArrivalAirportCodes.m122970e()) + TypeaheadConstants.DOT_VALUE + ((Object) flightSearchDepartureAndArrivalAirportCodes.m122971f());
        } else {
            str = "App.Flights.PriceAlert.Toggle.Off." + ((Object) flightSearchDepartureAndArrivalAirportCodes.m122970e()) + TypeaheadConstants.DOT_VALUE + ((Object) flightSearchDepartureAndArrivalAirportCodes.m122971f());
        }
        String str2 = enabled ? "Flights Price Alert Toggle On" : "Flights Price Alert Toggle Off";
        AppAnalytics freshTrackingObject = OmnitureTracking.getFreshTrackingObject();
        freshTrackingObject.setEvar(28, str);
        freshTrackingObject.setProp(16, str);
        AppAnalytics.trackLink$default(freshTrackingObject, str2, null, false, null, 14, null);
    }
}
