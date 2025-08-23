package com.expedia.analytics.legacy.carnival;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.analytics.legacy.carnival.model.CarnivalNotificationTypeConstants;
import com.expedia.analytics.legacy.marketing.model.PushProviderAttributeMap;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.FlightLeg;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.time.BaseJodaUtils;
import com.expedia.hotels.deeplink.HotelExtras;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.Days;
import org.joda.time.LocalDate;
import org.joda.time.Period;

/* compiled from: CarnivalTracking.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ.\u0010\u000e\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\u001e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tJ\u0016\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0019J\u000e\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0019J\u0010\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0019H\u0002Jk\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010\t2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\t0(2\b\u0010)\u001a\u0004\u0018\u00010\t2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\t¢\u0006\u0002\u0010/J&\u00100\u001a\u0012\u0012\u0004\u0012\u00020\t01j\b\u0012\u0004\u0012\u00020\t`22\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J&\u00103\u001a\u0012\u0012\u0004\u0012\u00020\t01j\b\u0012\u0004\u0012\u00020\t`22\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0016\u00104\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0018\u00105\u001a\u00020\u00072\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\tH\u0002J\b\u00109\u001a\u000207H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, m122960d2 = {"Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;", "", "pushProviderAttributeTracker", "Lcom/expedia/analytics/legacy/carnival/PushProviderAttributeTracker;", "<init>", "(Lcom/expedia/analytics/legacy/carnival/PushProviderAttributeTracker;)V", "trackFlightSearch", "", "destination", "", "adults", "", "departureDate", "Lorg/joda/time/LocalDate;", "trackFlightCheckoutStart", "legs", "", "Lcom/expedia/bookings/data/flights/FlightLeg;", "trackPackagesConfirmation", "startTime", "endTime", "destinationName", "trackHotelCheckoutStart", Constants.HOTEL_FILTER_HOTEL_NAME, HotelExtras.EXTRA_HOTEL_SEARCH_PARAMS, "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "trackHotelInfoSite", "hotelOffersResponse", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse;", "searchParams", "trackHotelSearch", "getRegionName", "trackLaunch", "isLocationEnabled", "", "isSignedIn", "tuid", "", "email", "bookedTripLobNames", "", "loyaltyTier", C20311h.a.f69492b, "", C20311h.a.f69493c, "posUrl", CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, "(ZZLjava/lang/Long;Ljava/lang/String;Ljava/util/Collection;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)V", "getAllAirlinesFromFlightLegs", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getAllFlightNumbersFromFlightLeg", "calculateTotalTravelFromFlightLegs", "setAttributes", C20314k.a.f69536h, "Lcom/expedia/analytics/legacy/marketing/model/PushProviderAttributeMap;", "eventName", "getAttributeMap", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class CarnivalTracking {

    @NotNull
    private final PushProviderAttributeTracker pushProviderAttributeTracker;

    public CarnivalTracking(@NotNull PushProviderAttributeTracker pushProviderAttributeTracker) {
        Intrinsics.checkNotNullParameter(pushProviderAttributeTracker, "pushProviderAttributeTracker");
        this.pushProviderAttributeTracker = pushProviderAttributeTracker;
    }

    private final String calculateTotalTravelFromFlightLegs(List<? extends FlightLeg> legs) {
        int hours = 0;
        int minutes = 0;
        for (FlightLeg flightLeg : legs) {
            List<FlightLeg.FlightSegment> segments = flightLeg.segments;
            Intrinsics.checkNotNullExpressionValue(segments, "segments");
            DateTime dateTime = DateTime.parse(((FlightLeg.FlightSegment) CollectionsKt.m123361v0(segments)).departureTimeRaw);
            List<FlightLeg.FlightSegment> segments2 = flightLeg.segments;
            Intrinsics.checkNotNullExpressionValue(segments2, "segments");
            Period period = new Period(dateTime, DateTime.parse(((FlightLeg.FlightSegment) CollectionsKt.m123304G0(segments2)).arrivalTimeRaw));
            hours += period.getHours();
            minutes += period.getMinutes();
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format(Locale.ROOT, "%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(hours), Integer.valueOf(minutes % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final ArrayList<String> getAllAirlinesFromFlightLegs(List<? extends FlightLeg> legs) {
        HashSet hashSet = new HashSet();
        Iterator<T> it = legs.iterator();
        while (it.hasNext()) {
            List<FlightLeg.FlightSegment> segments = ((FlightLeg) it.next()).segments;
            Intrinsics.checkNotNullExpressionValue(segments, "segments");
            Iterator<T> it4 = segments.iterator();
            while (it4.hasNext()) {
                hashSet.add(((FlightLeg.FlightSegment) it4.next()).airlineName);
            }
        }
        return new ArrayList<>(CollectionsKt.m123341l0(hashSet));
    }

    private final ArrayList<String> getAllFlightNumbersFromFlightLeg(List<? extends FlightLeg> legs) {
        HashSet hashSet = new HashSet();
        Iterator<T> it = legs.iterator();
        while (it.hasNext()) {
            List<FlightLeg.FlightSegment> segments = ((FlightLeg) it.next()).segments;
            Intrinsics.checkNotNullExpressionValue(segments, "segments");
            Iterator<T> it4 = segments.iterator();
            while (it4.hasNext()) {
                hashSet.add(((FlightLeg.FlightSegment) it4.next()).flightNumber);
            }
        }
        return new ArrayList<>(CollectionsKt.m123341l0(hashSet));
    }

    private final PushProviderAttributeMap getAttributeMap() {
        return new PushProviderAttributeMap();
    }

    private final String getRegionName(HotelSearchParams searchParams) {
        String str;
        SuggestionV4.RegionNames regionNames = searchParams.getSuggestion().regionNames;
        if (regionNames != null) {
            str = regionNames.fullName;
            if (str == null) {
                str = regionNames.displayName;
            }
        } else {
            str = null;
        }
        return str == null ? "" : str;
    }

    private final void setAttributes(PushProviderAttributeMap attributes, String eventName) {
        this.pushProviderAttributeTracker.trackAttributes(attributes, eventName);
    }

    public final void trackFlightCheckoutStart(String destination, int adults, @NotNull LocalDate departureDate, @NotNull List<? extends FlightLeg> legs) {
        Intrinsics.checkNotNullParameter(departureDate, "departureDate");
        Intrinsics.checkNotNullParameter(legs, "legs");
        PushProviderAttributeMap attributeMap = getAttributeMap();
        if (destination != null) {
            attributeMap.putString(CarnivalConstants.CHECKOUT_START_FLIGHT_DESTINATION, destination);
        }
        attributeMap.putStringArray(CarnivalConstants.CHECKOUT_START_FLIGHT_AIRLINE, getAllAirlinesFromFlightLegs(legs));
        attributeMap.putStringArray(CarnivalConstants.CHECKOUT_START_FLIGHT_FLIGHT_NUMBER, getAllFlightNumbersFromFlightLeg(legs));
        attributeMap.putInt(CarnivalConstants.CHECKOUT_START_FLIGHT_NUMBER_OF_ADULTS, adults);
        Date date = departureDate.toDate();
        Intrinsics.checkNotNullExpressionValue(date, "toDate(...)");
        attributeMap.putDate(CarnivalConstants.CHECKOUT_START_FLIGHT_DEPARTURE_DATE, date);
        attributeMap.putString(CarnivalConstants.CHECKOUT_START_FLIGHT_LENGTH_OF_FLIGHT, calculateTotalTravelFromFlightLegs(legs));
        setAttributes(attributeMap, CarnivalConstants.CHECKOUT_START_FLIGHT);
    }

    public final void trackFlightSearch(String destination, int adults, @NotNull LocalDate departureDate) {
        Intrinsics.checkNotNullParameter(departureDate, "departureDate");
        PushProviderAttributeMap attributeMap = getAttributeMap();
        if (destination != null) {
            attributeMap.putString(CarnivalConstants.SEARCH_FLIGHT_DESTINATION, destination);
        }
        attributeMap.putInt(CarnivalConstants.SEARCH_FLIGHT_NUMBER_OF_ADULTS, adults);
        Date date = departureDate.toDate();
        Intrinsics.checkNotNullExpressionValue(date, "toDate(...)");
        attributeMap.putDate(CarnivalConstants.SEARCH_FLIGHT_DEPARTURE_DATE, date);
        setAttributes(attributeMap, CarnivalConstants.SEARCH_FLIGHT);
    }

    public final void trackHotelCheckoutStart(@NotNull String hotelName, @NotNull HotelSearchParams hotelSearchParams) {
        Intrinsics.checkNotNullParameter(hotelName, "hotelName");
        Intrinsics.checkNotNullParameter(hotelSearchParams, "hotelSearchParams");
        PushProviderAttributeMap attributeMap = getAttributeMap();
        SuggestionV4.RegionNames regionNames = hotelSearchParams.getSuggestion().regionNames;
        if (regionNames != null) {
            String str = regionNames.fullName;
            if (str == null && (str = regionNames.displayName) == null) {
                str = "";
            }
            attributeMap.putString(CarnivalConstants.CHECKOUT_START_HOTEL_DESTINATION, str);
        }
        attributeMap.putString(CarnivalConstants.CHECKOUT_START_HOTEL_HOTEL_NAME, hotelName);
        attributeMap.putInt(CarnivalConstants.CHECKOUT_START_HOTEL_NUMBER_OF_ADULTS, hotelSearchParams.getAdults());
        LocalDate checkIn = hotelSearchParams.getCheckIn();
        LocalDate checkOut = hotelSearchParams.getCheckOut();
        if (checkIn != null && checkOut != null) {
            Date date = checkIn.toDate();
            Intrinsics.checkNotNullExpressionValue(date, "toDate(...)");
            attributeMap.putDate(CarnivalConstants.CHECKOUT_START_HOTEL_CHECK_IN_DATE, date);
            attributeMap.putInt(CarnivalConstants.CHECKOUT_START_HOTEL_LENGTH_OF_STAY, BaseJodaUtils.daysBetween(checkIn, checkOut));
        }
        setAttributes(attributeMap, CarnivalConstants.CHECKOUT_START_HOTEL);
    }

    public final void trackHotelInfoSite(@NotNull HotelOffersResponse hotelOffersResponse, @NotNull HotelSearchParams searchParams) {
        Intrinsics.checkNotNullParameter(hotelOffersResponse, "hotelOffersResponse");
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        PushProviderAttributeMap attributeMap = getAttributeMap();
        String str = searchParams.getSuggestion().regionNames.fullName;
        if (str == null && (str = searchParams.getSuggestion().regionNames.displayName) == null) {
            str = "";
        }
        attributeMap.putString(CarnivalConstants.PRODUCT_VIEW_HOTEL_DESTINATION, str);
        String str2 = hotelOffersResponse.hotelName;
        attributeMap.putString(CarnivalConstants.PRODUCT_VIEW_HOTEL_HOTEL_NAME, str2 != null ? str2 : "");
        attributeMap.putInt(CarnivalConstants.PRODUCT_VIEW_HOTEL_NUMBER_OF_ADULTS, searchParams.getAdults());
        LocalDate checkIn = searchParams.getCheckIn();
        LocalDate checkOut = searchParams.getCheckOut();
        if (checkIn != null && checkOut != null) {
            Date date = checkIn.toDate();
            Intrinsics.checkNotNullExpressionValue(date, "toDate(...)");
            attributeMap.putDate(CarnivalConstants.PRODUCT_VIEW_HOTEL_CHECK_IN_DATE, date);
            attributeMap.putInt(CarnivalConstants.PRODUCT_VIEW_HOTEL_LENGTH_OF_STAY, BaseJodaUtils.daysBetween(checkIn, checkOut));
        }
        setAttributes(attributeMap, CarnivalConstants.PRODUCT_VIEW_HOTEL);
    }

    public final void trackHotelSearch(@NotNull HotelSearchParams searchParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        PushProviderAttributeMap attributeMap = getAttributeMap();
        attributeMap.putString(CarnivalConstants.SEARCH_HOTEL_DESTINATION, getRegionName(searchParams));
        attributeMap.putInt(CarnivalConstants.SEARCH_HOTEL_NUMBER_OF_ADULTS, searchParams.getAdults());
        LocalDate checkIn = searchParams.getCheckIn();
        LocalDate checkOut = searchParams.getCheckOut();
        if (checkIn != null && checkOut != null) {
            Date date = checkIn.toDate();
            Intrinsics.checkNotNullExpressionValue(date, "toDate(...)");
            attributeMap.putDate(CarnivalConstants.SEARCH_HOTEL_CHECK_IN_DATE, date);
            attributeMap.putInt(CarnivalConstants.SEARCH_HOTEL_LENGTH_OF_STAY, BaseJodaUtils.daysBetween(checkIn, checkOut));
        }
        setAttributes(attributeMap, CarnivalConstants.SEARCH_HOTEL);
    }

    public final void trackLaunch(boolean isLocationEnabled, boolean isSignedIn, Long tuid, String email, @NotNull Collection<String> bookedTripLobNames, String loyaltyTier, Double latitude, Double longitude, @NotNull String posUrl, @NotNull String duaid) {
        Intrinsics.checkNotNullParameter(bookedTripLobNames, "bookedTripLobNames");
        Intrinsics.checkNotNullParameter(posUrl, "posUrl");
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        PushProviderAttributeMap attributeMap = getAttributeMap();
        String str = latitude + ", " + longitude;
        attributeMap.putBoolean(CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_LOCATION_ENABLED, isLocationEnabled);
        if (tuid != null) {
            attributeMap.putInt(CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_USERID, (int) tuid.longValue());
        }
        if (email != null) {
            attributeMap.putString(CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_USER_EMAIL, email);
        }
        attributeMap.putBoolean(CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_SIGN_IN, isSignedIn);
        attributeMap.putStringArray(CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_BOOKED_PRODUCT, new ArrayList<>(CollectionsKt.m123341l0(bookedTripLobNames)));
        if (loyaltyTier != null) {
            attributeMap.putString(CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_LOYALTY_TIER, loyaltyTier);
        }
        attributeMap.putString(CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_LAST_LOCATION, str);
        attributeMap.putStringArray(CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_NOTIFICATION_TYPE, C41063f.m123521h(CarnivalNotificationTypeConstants.MKTG, CarnivalNotificationTypeConstants.SERV, CarnivalNotificationTypeConstants.PROMO));
        attributeMap.putString(CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_POS, posUrl);
        attributeMap.putString(CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, duaid);
        setAttributes(attributeMap, CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH);
    }

    public final void trackPackagesConfirmation(@NotNull String startTime, @NotNull String endTime, @NotNull String destinationName) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(destinationName, "destinationName");
        LocalDate localDate = new LocalDate(DateTime.parse(startTime));
        LocalDate localDate2 = new LocalDate(DateTime.parse(endTime));
        PushProviderAttributeMap attributeMap = getAttributeMap();
        attributeMap.putString(CarnivalConstants.CONFIRMATION_PKG_DESTINATION, destinationName);
        Date date = localDate.toDate();
        Intrinsics.checkNotNullExpressionValue(date, "toDate(...)");
        attributeMap.putDate(CarnivalConstants.CONFIRMATION_PKG_DEPARTURE_DATE, date);
        attributeMap.putInt(CarnivalConstants.CONFIRMATION_PKG_LENGTH_OF_STAY, Days.daysBetween(localDate, localDate2).getDays());
        setAttributes(attributeMap, CarnivalConstants.CONFIRMATION_PKG);
    }
}
