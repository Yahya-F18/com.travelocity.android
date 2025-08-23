package com.expedia.analytics.legacy.branch;

import com.expedia.analytics.legacy.branch.data.BranchFlightPurchaseData;
import com.expedia.analytics.legacy.data.FlightSearchTrackingData;
import com.expedia.analytics.legacy.data.HotelSearchTrackingData;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.data.C10185Db;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.data.flights.FlightCreateTripResponse;
import com.expedia.bookings.data.flights.FlightLeg;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.hotels.Hotel;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.multiitem.BundleSearchResponse;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.platformfeatures.Money;
import com.expedia.bookings.utils.ApiDateUtils;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.Strings;
import com.expedia.bookings.utils.time.BaseJodaUtils;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.p125lx.common.MapConstants;
import ds3.C23110c;
import ds3.EnumC23108a;
import ds3.EnumC23111d;
import io.branch.indexing.BranchUniversalObject;
import java.util.Date;
import java.util.List;
import org.joda.time.LocalDate;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class BranchEventTrackingUtils {
    private static BranchEventSource branchEventSource;
    private static PointOfSaleSource pointOfSaleSource;
    private static BranchTrackingProvider trackingProvider;

    private static String getAdvertiserRefId(String str) {
        return String.format("%s:%s", str, Integer.toString(pointOfSaleSource.getPointOfSale().getTpid()));
    }

    private static String getCurrencyCode(List<FlightLeg> list) {
        return (list == null || list.isEmpty()) ? "" : list.get(0).packageOfferModel.price.packageTotalPrice.currencyCode;
    }

    private static int getLastIndex(int i14) {
        if (i14 < 5) {
            return i14 - 1;
        }
        return 4;
    }

    public static void init(BranchTrackingProvider branchTrackingProvider, PointOfSaleSource pointOfSaleSource2, ProductFlavourFeatureConfig productFlavourFeatureConfig, BranchEventSource branchEventSource2) {
        trackingProvider = branchTrackingProvider;
        pointOfSaleSource = pointOfSaleSource2;
        branchEventSource = branchEventSource2;
        updateSiteId(pointOfSaleSource2.getPointOfSale(), productFlavourFeatureConfig);
    }

    public static void setAdTrackingEnabled(boolean z14) {
        BranchTrackingProvider branchTrackingProvider = trackingProvider;
        if (branchTrackingProvider != null) {
            branchTrackingProvider.setAdTrackingEnabled(z14);
        }
    }

    public static void trackEvent(C23110c c23110c) throws JSONException {
        if (trackingProvider != null) {
            withTuidAndMembership(c23110c).m67657b("sub2", trackingProvider.isUserLoggedInValue());
            trackingProvider.trackEvent(c23110c);
        }
    }

    public static void trackFlightBooked(BranchFlightPurchaseData branchFlightPurchaseData) {
        if (trackingProvider != null) {
            BranchUniversalObject branchUniversalObject = branchEventSource.getBranchUniversalObject("flight_confirmation_item");
            branchUniversalObject.m104758c().m105234e(Double.valueOf(branchFlightPurchaseData.getTotalGuests())).m105230a("revenue", String.valueOf(branchFlightPurchaseData.getTotalPrice())).m105230a("currency", branchFlightPurchaseData.getCurrencyCode()).m105232c(Double.valueOf(branchFlightPurchaseData.getAveragePrice()), null).m105230a("sub2", branchFlightPurchaseData.getDepartureAirportId()).m105230a("sub3", branchFlightPurchaseData.getLastAirportId()).m105230a("sub4", branchFlightPurchaseData.getDepartureSegmentAirlineCode());
            C23110c branchEvent = branchEventSource.getBranchEvent(EnumC23108a.PURCHASE.name());
            withTuidAndMembership(branchEvent).m67663h("flight_confirmation").m67657b("sub2", trackingProvider.isUserLoggedInValue()).m67657b("date2", branchFlightPurchaseData.getReturnDate().toString()).m67664i(branchFlightPurchaseData.getTotalPrice()).m67662g(EnumC23111d.m67670b(branchFlightPurchaseData.getCurrencyCode())).m67657b("quantity", String.valueOf(branchFlightPurchaseData.getTotalGuests())).m67666k(getAdvertiserRefId(branchFlightPurchaseData.getTripNumber())).m67657b("date1", branchFlightPurchaseData.getDepartureDate().toString()).m67656a(branchUniversalObject);
            trackingProvider.trackEvent(branchEvent);
        }
    }

    public static void trackFlightV2InBoundResults(FlightSearchTrackingData flightSearchTrackingData) throws JSONException {
        if (trackingProvider != null) {
            C23110c branchEvent = branchEventSource.getBranchEvent("flight_inbound_result");
            BranchUniversalObject branchUniversalObject = branchEventSource.getBranchUniversalObject("flight_inbound_result_item");
            branchUniversalObject.m104758c().m105230a("sub2", flightSearchTrackingData.getDepartureAirport().hierarchyInfo.airport.airportCode).m105230a("sub3", flightSearchTrackingData.getArrivalAirport().hierarchyInfo.airport.airportCode);
            List<FlightLeg> flightLegList = flightSearchTrackingData.getFlightLegList();
            if (!flightLegList.isEmpty()) {
                int size = flightLegList.size();
                StringBuilder sb4 = new StringBuilder();
                int lastIndex = getLastIndex(size);
                if (size >= 0) {
                    for (int i14 = 0; i14 <= lastIndex; i14++) {
                        sb4.append(String.format("%s|%s|%s|%s|%s", flightLegList.get(i14).segments.get(0).airlineCode, flightLegList.get(i14).packageOfferModel.price.packageTotalPrice.currencyCode, flightLegList.get(i14).packageOfferModel.price.packageTotalPrice.amount.toString(), flightSearchTrackingData.getReturnDate() != null ? "RT" : "OW", String.format("%s-%s", flightSearchTrackingData.getDepartureAirport().gaiaId, flightSearchTrackingData.getArrivalAirport().gaiaId)));
                        if (i14 != lastIndex) {
                            sb4.append(":");
                        }
                    }
                }
                branchUniversalObject.m104758c().m105230a(BranchConstants.BRANCH_EVENT_ATTRIBUTE5, sb4.toString());
            }
            Date date = flightSearchTrackingData.getDepartureDate().toDate();
            if (flightSearchTrackingData.getReturnDate() != null) {
                branchEvent.m67657b("date2", flightSearchTrackingData.getReturnDate().toDate().toString());
            }
            withTuidAndMembership(branchEvent).m67657b("sub2", trackingProvider.isUserLoggedInValue()).m67665j(Constants.PRODUCT_FLIGHT).m67657b("date1", date.toString()).m67657b("currencyCode", getCurrencyCode(flightSearchTrackingData.getFlightLegList())).m67656a(branchUniversalObject);
            trackingProvider.trackEvent(branchEvent);
        }
    }

    public static void trackFlightV2OutBoundResults(FlightSearchTrackingData flightSearchTrackingData) throws JSONException {
        if (trackingProvider != null) {
            C23110c branchEvent = branchEventSource.getBranchEvent("flight_outbound_result");
            BranchUniversalObject branchUniversalObject = branchEventSource.getBranchUniversalObject("flight_outbound_result_item");
            branchUniversalObject.m104758c().m105230a("sub2", flightSearchTrackingData.getDepartureAirport().hierarchyInfo.airport.airportCode).m105230a("sub3", flightSearchTrackingData.getArrivalAirport().hierarchyInfo.airport.airportCode);
            if (flightSearchTrackingData.getFlightLegList() != null && !flightSearchTrackingData.getFlightLegList().isEmpty()) {
                int size = flightSearchTrackingData.getFlightLegList().size();
                StringBuilder sb4 = new StringBuilder();
                int lastIndex = getLastIndex(size);
                if (size >= 0) {
                    for (int i14 = 0; i14 <= lastIndex; i14++) {
                        FlightLeg flightLeg = flightSearchTrackingData.getFlightLegList().get(i14);
                        String str = flightLeg.segments.get(0).airlineCode;
                        Money money = flightLeg.packageOfferModel.price.packageTotalPrice;
                        sb4.append(String.format("%s|%s|%s|%s|%s", str, money.currencyCode, money.amount.toString(), flightSearchTrackingData.getReturnDate() != null ? "RT" : "OW", String.format("%s-%s", flightSearchTrackingData.getDepartureAirport().gaiaId, flightSearchTrackingData.getArrivalAirport().gaiaId)));
                        if (i14 != lastIndex) {
                            sb4.append(":");
                        }
                    }
                }
                branchUniversalObject.m104758c().m105230a(BranchConstants.BRANCH_EVENT_ATTRIBUTE5, sb4.toString());
            }
            Date date = flightSearchTrackingData.getDepartureDate().toDate();
            if (flightSearchTrackingData.getReturnDate() != null) {
                branchEvent.m67657b("date2", flightSearchTrackingData.getReturnDate().toDate().toString());
            }
            withTuidAndMembership(branchEvent).m67657b("sub2", trackingProvider.isUserLoggedInValue()).m67665j(Constants.PRODUCT_FLIGHT).m67657b("date1", date.toString()).m67657b("currencyCode", getCurrencyCode(flightSearchTrackingData.getFlightLegList())).m67656a(branchUniversalObject);
            trackingProvider.trackEvent(branchEvent);
        }
    }

    public static void trackFlightV2RateDetailOverview(FlightSearchParams flightSearchParams) throws JSONException {
        if (trackingProvider != null) {
            FlightCreateTripResponse flightCreateTripResponse = C10185Db.getTripBucket().getFlightV2().flightCreateTripResponse;
            C23110c branchEvent = branchEventSource.getBranchEvent("flight_rate_details");
            BranchUniversalObject branchUniversalObject = branchEventSource.getBranchUniversalObject("flight_rate_details_item");
            branchUniversalObject.m104758c().m105234e(Double.valueOf(flightSearchParams.getGuests())).m105230a("sub2", flightSearchParams.getDepartureAirport().hierarchyInfo.airport.airportCode).m105230a("sub3", flightSearchParams.getArrivalAirport().hierarchyInfo.airport.airportCode).m105230a("sub4", flightCreateTripResponse.getDetails().legs.get(0).segments.get(0).airlineCode);
            Date date = flightSearchParams.getDepartureDate().toDate();
            if (flightSearchParams.getReturnDate() != null) {
                branchEvent.m67657b("date2", flightSearchParams.getReturnDate().toDate().toString());
            }
            Money money = flightCreateTripResponse.getDetails().offer.totalPrice;
            withTuidAndMembership(branchEvent).m67664i(money.amount.doubleValue()).m67657b("currencyCode", money.currencyCode).m67657b("sub2", trackingProvider.isUserLoggedInValue()).m67657b("date1", date.toString()).m67656a(branchUniversalObject);
            trackingProvider.trackEvent(branchEvent);
        }
    }

    private static void trackHotelInfoSite(HotelOffersResponse hotelOffersResponse, String str, String str2) {
        float f14;
        String str3;
        String str4;
        LocalDate localDate = new LocalDate(hotelOffersResponse.checkInDate);
        LocalDate localDate2 = new LocalDate(hotelOffersResponse.checkOutDate);
        int iDaysBetween = BaseJodaUtils.daysBetween(localDate, localDate2);
        List<HotelOffersResponse.HotelRoomResponse> list = hotelOffersResponse.hotelRoomResponse;
        if (list == null || list.isEmpty()) {
            f14 = 0.0f;
            str3 = "";
            str4 = str3;
        } else {
            str3 = hotelOffersResponse.hotelRoomResponse.get(0).supplierType;
            f14 = hotelOffersResponse.hotelRoomResponse.get(0).rateInfo.chargeableRateInfo.averageRate;
            str4 = hotelOffersResponse.hotelRoomResponse.get(0).rateInfo.chargeableRateInfo.currencyCode;
        }
        String str5 = Strings.isEmpty(str3) ? "" : str3;
        BranchUniversalObject branchUniversalObject = branchEventSource.getBranchUniversalObject(str2);
        branchUniversalObject.m104758c().m105230a("sub1", hotelOffersResponse.hotelCity).m105234e(Double.valueOf(iDaysBetween)).m105230a("sub2", str5);
        C23110c branchEvent = branchEventSource.getBranchEvent(str);
        withTuidAndMembership(branchEvent).m67663h(str).m67657b("date1", localDate.toDate().toString()).m67657b("date2", localDate2.toDate().toString()).m67657b("sub2", trackingProvider.isUserLoggedInValue()).m67657b("quantity", String.valueOf(iDaysBetween)).m67657b("contentType", hotelOffersResponse.hotelName).m67657b("contentId", hotelOffersResponse.hotelId).m67664i(f14).m67657b("currencyCode", str4).m67656a(branchUniversalObject);
        trackingProvider.trackEvent(branchEvent);
    }

    public static void trackHotelV2InfoSite(HotelOffersResponse hotelOffersResponse) {
        if (trackingProvider != null) {
            trackHotelInfoSite(hotelOffersResponse, "hotel_infosite", "hotel_infosite_item");
        }
    }

    public static void trackHotelV2SearchResults(HotelSearchTrackingData hotelSearchTrackingData) throws JSONException {
        String str;
        if (trackingProvider != null) {
            StringBuilder sb4 = new StringBuilder();
            StringBuilder sb5 = new StringBuilder();
            List<Hotel> hotels = hotelSearchTrackingData.getHotels();
            int size = hotels.size();
            int lastIndex = getLastIndex(size);
            if (size >= 0) {
                for (int i14 = 0; i14 <= lastIndex; i14++) {
                    Hotel hotel = hotels.get(i14);
                    sb4.append(hotel.getHotelId());
                    String hotelId = hotel.getHotelId();
                    String localizedName = hotel.getLocalizedName();
                    String str2 = "";
                    if (hotel.getLowRateInfo() != null) {
                        str = hotel.getLowRateInfo().total + "";
                        str2 = hotel.getLowRateInfo().currencyCode;
                    } else {
                        str = "";
                    }
                    sb5.append(String.format("%s|%s|%s|%s|%s|%s", hotelId, localizedName, str2, str, Double.toString(hotel.getHotelStarRating()), hotel.getProximityDistanceInMiles() != MapConstants.DEFAULT_COORDINATE ? Double.toString(hotel.getProximityDistanceInMiles()) : "0"));
                    if (i14 != lastIndex) {
                        sb5.append(":");
                        sb4.append(",");
                    }
                }
            }
            BranchUniversalObject branchUniversalObject = branchEventSource.getBranchUniversalObject("hotel_search_results_item");
            if (size > 0) {
                branchUniversalObject.m104758c().m105230a("sub1", hotels.get(0).getCity());
            }
            branchUniversalObject.m104758c().m105230a("sub4", sb4.toString());
            branchUniversalObject.m104758c().m105230a(BranchConstants.BRANCH_EVENT_ATTRIBUTE5, sb5.toString());
            C23110c branchEvent = branchEventSource.getBranchEvent("hotel_search_results");
            withTuidAndMembership(branchEvent).m67663h("hotel_search_results").m67657b("sub2", trackingProvider.isUserLoggedInValue()).m67656a(branchUniversalObject).m67665j(Constants.PRODUCT_HOTEL).m67657b(BranchConstants.BRANCH_EVENT_LEVEL, String.valueOf(1));
            if (hotelSearchTrackingData.getCheckInDate() != null) {
                branchEvent.m67657b("date1", hotelSearchTrackingData.getCheckInDate().toDate().toString());
            }
            if (hotelSearchTrackingData.getCheckoutDate() != null) {
                branchEvent.m67657b("date2", hotelSearchTrackingData.getCheckoutDate().toDate().toString());
            }
            trackingProvider.trackEvent(branchEvent);
        }
    }

    public static void trackLXDetails(String str, Money money, String str2, int i14, String str3, String str4) {
        if (trackingProvider != null) {
            BranchUniversalObject branchUniversalObject = branchEventSource.getBranchUniversalObject("lx_details_item");
            branchUniversalObject.m104758c().m105230a("sub2", str).m105230a("sub3", str3);
            C23110c branchEvent = branchEventSource.getBranchEvent("lx_details");
            withTuidAndMembership(branchEvent).m67663h("lx_details").m67657b("quantity", String.valueOf(i14)).m67657b("sub2", trackingProvider.isUserLoggedInValue()).m67664i(money.getAmount().doubleValue()).m67657b("currencyCode", money.getCurrency()).m67657b("contentId", str4).m67657b("date1", ApiDateUtils.yyyyMMddHHmmssToDateTime(str2).toDate().toString()).m67656a(branchUniversalObject);
            trackingProvider.trackEvent(branchEvent);
        }
    }

    public static void trackLogin() throws JSONException {
        if (trackingProvider != null) {
            C23110c branchEvent = branchEventSource.getBranchEvent("login");
            branchEvent.m67663h("login").m67657b("sub1", trackingProvider.getTuid()).m67657b("sub2", trackingProvider.getMembershipTier());
            trackingProvider.trackEvent(branchEvent);
        }
    }

    public static void trackPackageHotelInfoSite(HotelOffersResponse hotelOffersResponse) {
        if (trackingProvider != null) {
            trackHotelInfoSite(hotelOffersResponse, "package_hotel_infosite", "package_hotel_infosite_item");
        }
    }

    public static void trackPackageHotelSearchResults(BundleSearchResponse bundleSearchResponse) {
        String str;
        if (trackingProvider != null) {
            Date date = LocalDate.parse(bundleSearchResponse.getHotelCheckInDate()).toDate();
            Date date2 = LocalDate.parse(bundleSearchResponse.getHotelCheckOutDate()).toDate();
            StringBuilder sb4 = new StringBuilder();
            StringBuilder sb5 = new StringBuilder();
            List<Hotel> hotels = bundleSearchResponse.getHotels();
            int size = hotels.size();
            int lastIndex = getLastIndex(size);
            int i14 = 0;
            while (i14 <= lastIndex) {
                Hotel hotel = hotels.get(i14);
                sb4.append(hotel.getHotelId());
                String hotelId = hotel.getHotelId();
                String localizedName = hotel.getLocalizedName();
                String str2 = "";
                if (hotel.getLowRateInfo() != null) {
                    str = hotel.getLowRateInfo().total + "";
                    str2 = hotel.getLowRateInfo().currencyCode;
                } else {
                    str = "";
                }
                int i15 = i14;
                sb5.append(String.format("%s|%s|%s|%s|%s|%s", hotelId, localizedName, str2, str, Double.toString(hotel.getHotelStarRating()), hotel.getProximityDistanceInMiles() != MapConstants.DEFAULT_COORDINATE ? Double.toString(hotel.getProximityDistanceInMiles()) : "0"));
                if (i15 != lastIndex) {
                    sb5.append(":");
                    sb4.append(",");
                }
                i14 = i15 + 1;
            }
            BranchUniversalObject branchUniversalObject = branchEventSource.getBranchUniversalObject("package_search_result_item");
            if (size > 0) {
                branchUniversalObject.m104758c().m105230a("sub1", hotels.get(0).getCity());
            }
            branchUniversalObject.m104758c().m105230a("sub4", sb4.toString()).m105230a(BranchConstants.BRANCH_EVENT_ATTRIBUTE5, sb5.toString());
            C23110c branchEvent = branchEventSource.getBranchEvent("package_search_results");
            withTuidAndMembership(branchEvent).m67663h("package_search_results").m67657b("sub2", trackingProvider.isUserLoggedInValue()).m67657b("date1", date.toString()).m67657b("date2", date2.toString()).m67665j(Constants.PRODUCT_HOTEL).m67657b("currencyCode", bundleSearchResponse.getCurrencyCode()).m67657b(BranchConstants.BRANCH_EVENT_LEVEL, String.valueOf(1)).m67656a(branchUniversalObject);
            trackingProvider.trackEvent(branchEvent);
        }
    }

    public static void trackPackageInBoundResults(PackageSearchParams packageSearchParams) throws JSONException {
        if (trackingProvider != null) {
            C23110c branchEvent = branchEventSource.getBranchEvent("package_inbound_search_results");
            BranchUniversalObject branchUniversalObject = branchEventSource.getBranchUniversalObject("package_inbound_search_item");
            branchUniversalObject.m104758c().m105230a("sub2", packageSearchParams.getOrigin().hierarchyInfo.airport.airportCode).m105230a("sub3", packageSearchParams.getDestination().hierarchyInfo.airport.airportCode);
            if (packageSearchParams.getFlightLegList() != null && !packageSearchParams.getFlightLegList().isEmpty()) {
                int size = packageSearchParams.getFlightLegList().size();
                StringBuilder sb4 = new StringBuilder();
                int lastIndex = getLastIndex(size);
                for (int i14 = 0; i14 <= lastIndex; i14++) {
                    FlightLeg flightLeg = packageSearchParams.getFlightLegList().get(i14);
                    String str = flightLeg.carrierCode;
                    Money money = flightLeg.packageOfferModel.price.packageTotalPrice;
                    sb4.append(String.format("%s|%s|%s|%s|%s", str, money.currencyCode, money.amount.toString(), "RT", String.format("%s-%s", packageSearchParams.getOrigin().gaiaId, packageSearchParams.getDestination().gaiaId)));
                    if (i14 != lastIndex) {
                        sb4.append(":");
                    }
                }
                branchUniversalObject.m104758c().m105230a(BranchConstants.BRANCH_EVENT_ATTRIBUTE5, sb4.toString());
            }
            Date date = packageSearchParams.getStartDate().toDate();
            if (packageSearchParams.getEndDate() != null) {
                branchEvent.m67657b("date2", packageSearchParams.getEndDate().toDate().toString());
            }
            withTuidAndMembership(branchEvent).m67663h("package_inbound_search_results").m67657b("sub2", trackingProvider.isUserLoggedInValue()).m67665j(Constants.PRODUCT_FLIGHT).m67657b("currencyCode", getCurrencyCode(packageSearchParams.getFlightLegList())).m67657b("date1", date.toString()).m67656a(branchUniversalObject);
            trackingProvider.trackEvent(branchEvent);
        }
    }

    public static void trackPackageOutBoundResults(PackageSearchParams packageSearchParams) throws JSONException {
        if (trackingProvider != null) {
            C23110c branchEvent = branchEventSource.getBranchEvent("package_outbound_search_results");
            BranchUniversalObject branchUniversalObject = branchEventSource.getBranchUniversalObject("package_outbound_search_item");
            branchUniversalObject.m104758c().m105230a("sub2", packageSearchParams.getOrigin().hierarchyInfo.airport.airportCode).m105230a("sub3", packageSearchParams.getDestination().hierarchyInfo.airport.airportCode);
            if (packageSearchParams.getFlightLegList() != null && !packageSearchParams.getFlightLegList().isEmpty()) {
                int size = packageSearchParams.getFlightLegList().size();
                StringBuilder sb4 = new StringBuilder();
                int lastIndex = getLastIndex(size);
                for (int i14 = 0; i14 <= lastIndex; i14++) {
                    FlightLeg flightLeg = packageSearchParams.getFlightLegList().get(i14);
                    String str = flightLeg.carrierCode;
                    Money money = flightLeg.packageOfferModel.price.packageTotalPrice;
                    sb4.append(String.format("%s|%s|%s|%s|%s", str, money.currencyCode, money.amount.toString(), "RT", String.format("%s-%s", packageSearchParams.getOrigin().gaiaId, packageSearchParams.getDestination().gaiaId)));
                    if (i14 != lastIndex) {
                        sb4.append(":");
                    }
                }
                branchUniversalObject.m104758c().m105230a(BranchConstants.BRANCH_EVENT_ATTRIBUTE5, sb4.toString());
            }
            Date date = packageSearchParams.getStartDate().toDate();
            if (packageSearchParams.getEndDate() != null) {
                branchEvent.m67657b("date2", packageSearchParams.getEndDate().toDate().toString());
            }
            withTuidAndMembership(branchEvent).m67663h("package_outbound_search_results").m67657b("sub2", trackingProvider.isUserLoggedInValue()).m67665j(Constants.PRODUCT_FLIGHT).m67657b("currencyCode", getCurrencyCode(packageSearchParams.getFlightLegList())).m67657b("date1", date.toString()).m67656a(branchUniversalObject);
            trackingProvider.trackEvent(branchEvent);
        }
    }

    public static void updateSiteId(IPointOfSale iPointOfSale, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        if (trackingProvider != null) {
            String string = Integer.toString(iPointOfSale.getTpid());
            String string2 = Integer.toString(iPointOfSale.getEAPID());
            if (productFlavourFeatureConfig.sendEapidToBranchTracking() && Strings.isNotEmpty(string2) && iPointOfSale.shouldLogEAPId(iPointOfSale.getEAPID())) {
                string = string + FlightsConstants.MINUS_OPERATOR + string2;
            }
            trackingProvider.setSiteId(string);
        }
    }

    private static C23110c withTuidAndMembership(C23110c c23110c) {
        return c23110c.m67657b("sub1", trackingProvider.getTuid()).m67657b("sub3", trackingProvider.getMembershipTier());
    }
}
