package com.expedia.bookings.itin.tripstore.data.extensions;

import com.expedia.bookings.data.trips.FlightStatsDate;
import com.expedia.bookings.itin.tripstore.data.BookingStatus;
import com.expedia.bookings.itin.tripstore.data.Flight;
import com.expedia.bookings.itin.tripstore.data.FlightLocation;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinCar;
import com.expedia.bookings.itin.tripstore.data.ItinCruise;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.tripstore.data.ItinLeg;
import com.expedia.bookings.itin.tripstore.data.ItinLx;
import com.expedia.bookings.itin.tripstore.data.ItinPackage;
import com.expedia.bookings.itin.tripstore.data.ItinRail;
import com.expedia.bookings.itin.tripstore.data.ItinTime;
import com.expedia.bookings.itin.tripstore.data.PaymentDetails;
import com.expedia.bookings.itin.tripstore.data.Price;
import com.expedia.bookings.itin.tripstore.data.Time;
import com.expedia.bookings.itin.tripstore.data.TotalPriceDetails;
import com.expedia.bookings.itin.tripstore.data.TripProducts;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.bookings.utils.DateTimeSourceImpl;
import com.expedia.bookingservicing.genericBooking.headsUp.tracking.BookingServicingHeadsUpTrackingKt;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.HotelErrorTrackingConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.Days;

/* compiled from: TripExtensions.kt */
@Metadata(m122959d1 = {"\u0000¼\u0001\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0002\u001a\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u001a\u0016\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u001a\u0016\u0010\u000b\u001a\u0004\u0018\u00010\f*\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u001a\u0016\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u001a\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u001a\u0012\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011*\u00020\u0002H\u0002\u001a\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0013*\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\b\u001a\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0001*\u00020\f¢\u0006\u0002\u0010\u0016\u001a\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u0018*\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u001a\f\u0010\u0019\u001a\u0004\u0018\u00010\u001a*\u00020\u0002\u001a\f\u0010\u001b\u001a\u0004\u0018\u00010\u001a*\u00020\u0002\u001a\n\u0010\u001c\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u001d\u001a\u0004\u0018\u00010\b*\u00020\u0002\u001a\n\u0010\u001e\u001a\u00020\u001a*\u00020\u001f\u001a\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00112\u0006\u0010\"\u001a\u00020#\u001a.\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020!0'2\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u00112\u0006\u0010*\u001a\u00020!H\u0002\u001a\u001c\u0010+\u001a\u0004\u0018\u00010,*\u00020\u00022\u0006\u0010-\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b\u001a$\u0010.\u001a\u0004\u0018\u00010/*\u00020\u00022\u0006\u0010-\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u00100\u001a\u00020\b\u001a\u0014\u00101\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u00102\u001a\u000203\u001a\u0014\u00104\u001a\u0004\u0018\u000105*\u00020\u00022\u0006\u00102\u001a\u000203\u001a\u0014\u00106\u001a\u0004\u0018\u00010\u000e*\u00020\u00022\u0006\u00102\u001a\u000203\u001a\u0014\u00107\u001a\u0004\u0018\u00010\u000e*\u00020\u00022\u0006\u00102\u001a\u000203\u001a\u0012\u00108\u001a\u00020\u0001*\u00020\u00022\u0006\u00109\u001a\u00020:\u001a\n\u0010;\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010<\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u001a\u0016\u0010=\u001a\u0004\u0018\u00010\b*\u00020\u00022\b\u0010>\u001a\u0004\u0018\u00010?\u001a\u0012\u0010@\u001a\u00020A*\u00020\u00022\u0006\u0010B\u001a\u000203\u001a\u0014\u0010C\u001a\u00020\u0001*\u00020\u001a2\u0006\u00102\u001a\u000203H\u0002\u001a0\u0010D\u001a\u0012\u0012\u0004\u0012\u00020F0Ej\b\u0012\u0004\u0012\u00020F`G2\u000e\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00112\u0006\u0010B\u001a\u000203H\u0002\u001a0\u0010I\u001a\u0012\u0012\u0004\u0012\u00020F0Ej\b\u0012\u0004\u0012\u00020F`G2\u000e\u0010J\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010\u00112\u0006\u0010B\u001a\u000203H\u0002\u001a0\u0010L\u001a\u0012\u0012\u0004\u0012\u00020F0Ej\b\u0012\u0004\u0012\u00020F`G2\u000e\u0010M\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00112\u0006\u0010B\u001a\u000203H\u0002\u001a0\u0010N\u001a\u0012\u0012\u0004\u0012\u00020F0Ej\b\u0012\u0004\u0012\u00020F`G2\u000e\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00112\u0006\u0010B\u001a\u000203H\u0002\u001a0\u0010P\u001a\u0012\u0012\u0004\u0012\u00020F0Ej\b\u0012\u0004\u0012\u00020F`G2\u000e\u0010Q\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00112\u0006\u0010B\u001a\u000203H\u0002\u001a0\u0010R\u001a\u0012\u0012\u0004\u0012\u00020F0Ej\b\u0012\u0004\u0012\u00020F`G2\u000e\u0010S\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00112\u0006\u0010B\u001a\u000203H\u0002\u001a$\u0010T\u001a\u00020F2\b\u0010U\u001a\u0004\u0018\u00010/2\b\u0010V\u001a\u0004\u0018\u00010/2\u0006\u0010B\u001a\u000203H\u0002¨\u0006W"}, m122960d2 = {"isMultiItemCheckout", "", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "isBundle", "isPackage", "getCruiseMatchingUniqueIdOrFirstCruiseIfPresent", "Lcom/expedia/bookings/itin/tripstore/data/ItinCruise;", "uniqueId", "", "getCarMatchingUniqueIdOrFirstCarIfPresent", "Lcom/expedia/bookings/itin/tripstore/data/ItinCar;", "getFlightMatchingUniqueIdOrFirstFlightIfPresent", "Lcom/expedia/bookings/itin/tripstore/data/ItinFlight;", "getHotelMatchingUniqueIdOrFirstHotelIfPresent", "Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;", "getHotelMatchingUniqueId", "getUnifiedHotelList", "", "getLegMatchingLegIndexOrFirstLegIfPresent", "Lcom/expedia/bookings/itin/tripstore/data/ItinLeg;", "legIndex", "isSwissDomestic", "(Lcom/expedia/bookings/itin/tripstore/data/ItinFlight;)Ljava/lang/Boolean;", "getLxMatchingUniqueIdOrFirstLxIfPresent", "Lcom/expedia/bookings/itin/tripstore/data/ItinLx;", "tripStartDate", "Lorg/joda/time/DateTime;", "tripEndDate", "eligibleForRewards", "packagePrice", "getDateTime", "Lcom/expedia/bookings/data/trips/FlightStatsDate;", "makeListOfTripProducts", "Lcom/expedia/bookings/itin/tripstore/data/TripProducts;", "productsContainer", "Lcom/expedia/bookings/itin/tripstore/data/extensions/HasProducts;", "addProductIfExists", "", "tripProductsList", "", "lobList", "", "product", "getProductBookingStatus", "Lcom/expedia/bookings/itin/tripstore/data/BookingStatus;", "itinType", "getProductEndTime", "Lcom/expedia/bookings/itin/tripstore/data/ItinTime;", FlightsConstants.LEG_NUMBER, "isUpcomingOrCurrent", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "getNext24HoursFlight", "Lcom/expedia/bookings/itin/tripstore/data/Flight;", "getNextCheckInHotel", "getNextCheckOutHotel", "isItinWithinThresholdOrCurrent", "thresholdInDays", "", "isGuestOrShared", "normalizeUniqueId", "getHotelTotalPaidToExpedia", "hotelTotalPriceDetails", "Lcom/expedia/bookings/itin/tripstore/data/TotalPriceDetails;", "getAllLOBsStartAndEndDateFromNow", "Lcom/expedia/bookings/itin/tripstore/data/extensions/ItinAllLobsStartAndEndTime;", "dateTimeNow", "isWithin24HoursFromNow", "getAllCruiseStartAndEndFromNow", "Ljava/util/ArrayList;", "Lcom/expedia/bookings/itin/tripstore/data/extensions/ItinLobStartAndEndTimeFromNow;", "Lkotlin/collections/ArrayList;", "cruises", "getAllRailsStartAndEndFromNow", "rails", "Lcom/expedia/bookings/itin/tripstore/data/ItinRail;", "getAllCarStartAndEndFromNow", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "getAllLxStartAndEndFromNow", "activities", "getAllFlightStartAndEndFromNow", "flights", "getAllHotelStartAndEndFromNow", HotelErrorTrackingConstantsKt.HOTELV2_LOB, "getStartAndEndDateFromNow", "checkInDate", "checkoutTime", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TripExtensionsKt {
    private static final void addProductIfExists(List<TripProducts> list, List<? extends Object> list2, TripProducts tripProducts) {
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        list.add(tripProducts);
    }

    public static final boolean eligibleForRewards(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "<this>");
        return (itin.getRewardList() == null || itin.getRewardList().isEmpty()) ? false : true;
    }

    private static final ArrayList<ItinLobStartAndEndTimeFromNow> getAllCarStartAndEndFromNow(List<ItinCar> list, DateTimeSource dateTimeSource) {
        ArrayList<ItinLobStartAndEndTimeFromNow> arrayList = new ArrayList<>();
        if (list != null) {
            for (ItinCar itinCar : list) {
                arrayList.add(getStartAndEndDateFromNow(itinCar.getPickupTime(), itinCar.getDropOffTime(), dateTimeSource));
            }
        }
        return arrayList;
    }

    private static final ArrayList<ItinLobStartAndEndTimeFromNow> getAllCruiseStartAndEndFromNow(List<ItinCruise> list, DateTimeSource dateTimeSource) {
        ArrayList<ItinLobStartAndEndTimeFromNow> arrayList = new ArrayList<>();
        if (list != null) {
            for (ItinCruise itinCruise : list) {
                arrayList.add(getStartAndEndDateFromNow(itinCruise.getStartTime(), itinCruise.getEndTime(), dateTimeSource));
            }
        }
        return arrayList;
    }

    private static final ArrayList<ItinLobStartAndEndTimeFromNow> getAllFlightStartAndEndFromNow(List<ItinFlight> list, DateTimeSource dateTimeSource) {
        ItinLeg itinLeg;
        ItinLeg itinLeg2;
        ArrayList<ItinLobStartAndEndTimeFromNow> arrayList = new ArrayList<>();
        if (list != null) {
            for (ItinFlight itinFlight : list) {
                List<ItinLeg> legs = itinFlight.getLegs();
                ItinTime legArrivaltime = null;
                ItinTime legDepartureTime = (legs == null || (itinLeg2 = (ItinLeg) CollectionsKt.m123361v0(legs)) == null) ? null : itinLeg2.getLegDepartureTime();
                List<ItinLeg> legs2 = itinFlight.getLegs();
                if (legs2 != null && (itinLeg = (ItinLeg) CollectionsKt.m123304G0(legs2)) != null) {
                    legArrivaltime = itinLeg.getLegArrivaltime();
                }
                arrayList.add(getStartAndEndDateFromNow(legDepartureTime, legArrivaltime, dateTimeSource));
            }
        }
        return arrayList;
    }

    private static final ArrayList<ItinLobStartAndEndTimeFromNow> getAllHotelStartAndEndFromNow(List<ItinHotel> list, DateTimeSource dateTimeSource) {
        ArrayList<ItinLobStartAndEndTimeFromNow> arrayList = new ArrayList<>();
        if (list != null) {
            for (ItinHotel itinHotel : list) {
                arrayList.add(getStartAndEndDateFromNow(itinHotel.getCheckInDateTime(), itinHotel.getCheckOutDateTime(), dateTimeSource));
            }
        }
        return arrayList;
    }

    @NotNull
    public static final ItinAllLobsStartAndEndTime getAllLOBsStartAndEndDateFromNow(@NotNull Itin itin, @NotNull DateTimeSource dateTimeNow) {
        Intrinsics.checkNotNullParameter(itin, "<this>");
        Intrinsics.checkNotNullParameter(dateTimeNow, "dateTimeNow");
        return new ItinAllLobsStartAndEndTime(getAllHotelStartAndEndFromNow(itin.getAllHotels(), dateTimeNow), getAllFlightStartAndEndFromNow(itin.getAllFlights(), dateTimeNow), getAllLxStartAndEndFromNow(itin.getAllActivities(), dateTimeNow), getAllCarStartAndEndFromNow(itin.getAllCars(), dateTimeNow), getAllCruiseStartAndEndFromNow(itin.getAllCruise(), dateTimeNow), getAllRailsStartAndEndFromNow(itin.getAllRails(), dateTimeNow));
    }

    private static final ArrayList<ItinLobStartAndEndTimeFromNow> getAllLxStartAndEndFromNow(List<ItinLx> list, DateTimeSource dateTimeSource) {
        ArrayList<ItinLobStartAndEndTimeFromNow> arrayList = new ArrayList<>();
        if (list != null) {
            for (ItinLx itinLx : list) {
                arrayList.add(getStartAndEndDateFromNow(itinLx.getStartTime(), itinLx.getEndTime(), dateTimeSource));
            }
        }
        return arrayList;
    }

    private static final ArrayList<ItinLobStartAndEndTimeFromNow> getAllRailsStartAndEndFromNow(List<ItinRail> list, DateTimeSource dateTimeSource) {
        ArrayList<ItinLobStartAndEndTimeFromNow> arrayList = new ArrayList<>();
        if (list != null) {
            for (ItinRail itinRail : list) {
                arrayList.add(getStartAndEndDateFromNow(itinRail.getStartTime(), itinRail.getEndTime(), dateTimeSource));
            }
        }
        return arrayList;
    }

    public static final ItinCar getCarMatchingUniqueIdOrFirstCarIfPresent(@NotNull Itin itin, String str) {
        List<ItinCar> listM123527n;
        Object next;
        ItinPackage itinPackage;
        Intrinsics.checkNotNullParameter(itin, "<this>");
        List<ItinPackage> packages = itin.getPackages();
        if (packages == null || (itinPackage = (ItinPackage) CollectionsKt.firstOrNull(packages)) == null || (listM123527n = itinPackage.getCars()) == null) {
            listM123527n = C41063f.m123527n();
        }
        List<ItinCar> cars = itin.getCars();
        if (cars == null) {
            cars = C41063f.m123527n();
        }
        List listV0 = CollectionsKt.m123319V0(listM123527n, cars);
        Iterator it = listV0.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((ItinCar) next).getUniqueID(), str)) {
                break;
            }
        }
        ItinCar itinCar = (ItinCar) next;
        return itinCar == null ? (ItinCar) CollectionsKt.firstOrNull(listV0) : itinCar;
    }

    public static final ItinCruise getCruiseMatchingUniqueIdOrFirstCruiseIfPresent(@NotNull Itin itin, String str) {
        List<ItinCruise> listM123527n;
        Object next;
        ItinPackage itinPackage;
        Intrinsics.checkNotNullParameter(itin, "<this>");
        List<ItinPackage> packages = itin.getPackages();
        if (packages == null || (itinPackage = (ItinPackage) CollectionsKt.firstOrNull(packages)) == null || (listM123527n = itinPackage.getCruises()) == null) {
            listM123527n = C41063f.m123527n();
        }
        List<ItinCruise> cruises = itin.getCruises();
        if (cruises == null) {
            cruises = C41063f.m123527n();
        }
        List listV0 = CollectionsKt.m123319V0(listM123527n, cruises);
        Iterator it = listV0.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((ItinCruise) next).getUniqueID(), str)) {
                break;
            }
        }
        ItinCruise itinCruise = (ItinCruise) next;
        return itinCruise == null ? (ItinCruise) CollectionsKt.firstOrNull(listV0) : itinCruise;
    }

    @NotNull
    public static final DateTime getDateTime(@NotNull FlightStatsDate flightStatsDate) {
        Intrinsics.checkNotNullParameter(flightStatsDate, "<this>");
        DateTime dateTime = DateTime.parse(flightStatsDate.getDateLocal());
        Intrinsics.checkNotNullExpressionValue(dateTime, "parse(...)");
        return dateTime;
    }

    public static final ItinFlight getFlightMatchingUniqueIdOrFirstFlightIfPresent(@NotNull Itin itin, String str) {
        List<ItinFlight> listM123527n;
        Object next;
        ItinPackage itinPackage;
        Intrinsics.checkNotNullParameter(itin, "<this>");
        List<ItinPackage> packages = itin.getPackages();
        if (packages == null || (itinPackage = (ItinPackage) CollectionsKt.firstOrNull(packages)) == null || (listM123527n = itinPackage.getFlights()) == null) {
            listM123527n = C41063f.m123527n();
        }
        List<ItinFlight> flights = itin.getFlights();
        if (flights == null) {
            flights = C41063f.m123527n();
        }
        List listV0 = CollectionsKt.m123319V0(listM123527n, flights);
        Iterator it = listV0.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((ItinFlight) next).getUniqueID(), str)) {
                break;
            }
        }
        ItinFlight itinFlight = (ItinFlight) next;
        return itinFlight == null ? (ItinFlight) CollectionsKt.firstOrNull(listV0) : itinFlight;
    }

    public static final ItinHotel getHotelMatchingUniqueId(@NotNull Itin itin, String str) {
        Object next;
        Intrinsics.checkNotNullParameter(itin, "<this>");
        Iterator<T> it = getUnifiedHotelList(itin).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((ItinHotel) next).getUniqueID(), str)) {
                break;
            }
        }
        return (ItinHotel) next;
    }

    public static final ItinHotel getHotelMatchingUniqueIdOrFirstHotelIfPresent(@NotNull Itin itin, String str) {
        Object next;
        Intrinsics.checkNotNullParameter(itin, "<this>");
        List<ItinHotel> unifiedHotelList = getUnifiedHotelList(itin);
        Iterator<T> it = unifiedHotelList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((ItinHotel) next).getUniqueID(), str)) {
                break;
            }
        }
        ItinHotel itinHotel = (ItinHotel) next;
        return itinHotel == null ? (ItinHotel) CollectionsKt.firstOrNull(unifiedHotelList) : itinHotel;
    }

    public static final String getHotelTotalPaidToExpedia(@NotNull Itin itin, TotalPriceDetails totalPriceDetails) {
        String localizedNetPricePaidForThisBooking;
        Intrinsics.checkNotNullParameter(itin, "<this>");
        PaymentDetails paymentDetails = itin.getPaymentDetails();
        if (paymentDetails != null && (localizedNetPricePaidForThisBooking = paymentDetails.getLocalizedNetPricePaidForThisBooking()) != null) {
            return localizedNetPricePaidForThisBooking;
        }
        String chargedTotalFormatted = totalPriceDetails != null ? totalPriceDetails.getChargedTotalFormatted() : null;
        if (chargedTotalFormatted != null) {
            return chargedTotalFormatted;
        }
        if (totalPriceDetails != null) {
            return totalPriceDetails.getTotalFormatted();
        }
        return null;
    }

    public static final ItinLeg getLegMatchingLegIndexOrFirstLegIfPresent(@NotNull ItinFlight itinFlight, String str) {
        ItinLeg itinLeg;
        Intrinsics.checkNotNullParameter(itinFlight, "<this>");
        Integer intOrNull = str != null ? StringsKt.toIntOrNull(str) : null;
        if (intOrNull == null) {
            List<ItinLeg> legs = itinFlight.getLegs();
            if (legs != null) {
                return (ItinLeg) CollectionsKt.firstOrNull(legs);
            }
            return null;
        }
        List<ItinLeg> legs2 = itinFlight.getLegs();
        if (legs2 != null && (itinLeg = (ItinLeg) CollectionsKt.m123365x0(legs2, intOrNull.intValue())) != null) {
            return itinLeg;
        }
        List<ItinLeg> legs3 = itinFlight.getLegs();
        if (legs3 != null) {
            return (ItinLeg) CollectionsKt.firstOrNull(legs3);
        }
        return null;
    }

    public static final ItinLx getLxMatchingUniqueIdOrFirstLxIfPresent(@NotNull Itin itin, String str) {
        List<ItinLx> listM123527n;
        Object next;
        ItinPackage itinPackage;
        Intrinsics.checkNotNullParameter(itin, "<this>");
        List<ItinPackage> packages = itin.getPackages();
        if (packages == null || (itinPackage = (ItinPackage) CollectionsKt.firstOrNull(packages)) == null || (listM123527n = itinPackage.getActivities()) == null) {
            listM123527n = C41063f.m123527n();
        }
        List<ItinLx> activities = itin.getActivities();
        if (activities == null) {
            activities = C41063f.m123527n();
        }
        List listV0 = CollectionsKt.m123319V0(listM123527n, activities);
        Iterator it = listV0.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((ItinLx) next).getUniqueID(), str)) {
                break;
            }
        }
        ItinLx itinLx = (ItinLx) next;
        return itinLx == null ? (ItinLx) CollectionsKt.firstOrNull(listV0) : itinLx;
    }

    public static final Flight getNext24HoursFlight(@NotNull Itin itin, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(itin, "<this>");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Iterator<T> it = itin.getAllFlights().iterator();
        while (it.hasNext()) {
            List<ItinLeg> legs = ((ItinFlight) it.next()).getLegs();
            if (legs != null) {
                Iterator<T> it4 = legs.iterator();
                while (it4.hasNext()) {
                    for (Flight flight : ((ItinLeg) it4.next()).getSegments()) {
                        ItinTime departureTime = flight.getDepartureTime();
                        DateTime dateTime = departureTime != null ? departureTime.getDateTime() : null;
                        if (dateTime != null && isWithin24HoursFromNow(dateTime, dateTimeSource)) {
                            return flight;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static final ItinHotel getNextCheckInHotel(@NotNull Itin itin, @NotNull DateTimeSource dateTimeSource) {
        Object obj;
        Intrinsics.checkNotNullParameter(itin, "<this>");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Iterator<T> it = itin.getAllHotels().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ItinTime checkInDateTime = ((ItinHotel) next).getCheckInDateTime();
            DateTime dateTime = checkInDateTime != null ? checkInDateTime.getDateTime() : null;
            DateTime dateTimeNow = dateTimeSource.now();
            if (dateTime != null) {
                DateTime dateTimeWithTimeAtStartOfDay = dateTime.plusDays(1).withTimeAtStartOfDay();
                if (dateTime.isBefore(dateTimeNow.plusHours(24)) && dateTimeWithTimeAtStartOfDay.isAfter(dateTimeNow)) {
                    obj = next;
                    break;
                }
            }
        }
        return (ItinHotel) obj;
    }

    public static final ItinHotel getNextCheckOutHotel(@NotNull Itin itin, @NotNull DateTimeSource dateTimeSource) {
        Object obj;
        Intrinsics.checkNotNullParameter(itin, "<this>");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Iterator<T> it = itin.getAllHotels().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ItinHotel itinHotel = (ItinHotel) next;
            ItinTime checkInDateTime = itinHotel.getCheckInDateTime();
            DateTime dateTime = checkInDateTime != null ? checkInDateTime.getDateTime() : null;
            ItinTime checkOutDateTime = itinHotel.getCheckOutDateTime();
            DateTime dateTime2 = checkOutDateTime != null ? checkOutDateTime.getDateTime() : null;
            DateTime dateTimeNow = dateTimeSource.now();
            if (dateTime != null && dateTime2 != null && dateTime.plusDays(1).withTimeAtStartOfDay().isBefore(dateTimeNow) && dateTime2.isAfter(dateTimeNow)) {
                obj = next;
                break;
            }
        }
        return (ItinHotel) obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final BookingStatus getProductBookingStatus(@NotNull Itin itin, @NotNull String itinType, @NotNull String uniqueId) {
        ItinLx lxMatchingUniqueIdOrFirstLxIfPresent;
        ItinCar carMatchingUniqueIdOrFirstCarIfPresent;
        ItinHotel hotelMatchingUniqueIdOrFirstHotelIfPresent;
        ItinCruise cruiseMatchingUniqueIdOrFirstCruiseIfPresent;
        ItinFlight flightMatchingUniqueIdOrFirstFlightIfPresent;
        Intrinsics.checkNotNullParameter(itin, "<this>");
        Intrinsics.checkNotNullParameter(itinType, "itinType");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        switch (itinType.hashCode()) {
            case 2444:
                if (itinType.equals("LX") && (lxMatchingUniqueIdOrFirstLxIfPresent = getLxMatchingUniqueIdOrFirstLxIfPresent(itin, uniqueId)) != null) {
                    return lxMatchingUniqueIdOrFirstLxIfPresent.getBookingStatus();
                }
                return null;
            case 66484:
                if (itinType.equals("CAR") && (carMatchingUniqueIdOrFirstCarIfPresent = getCarMatchingUniqueIdOrFirstCarIfPresent(itin, uniqueId)) != null) {
                    return carMatchingUniqueIdOrFirstCarIfPresent.getBookingStatus();
                }
                return null;
            case 68929940:
                if (!itinType.equals("HOTEL") || (hotelMatchingUniqueIdOrFirstHotelIfPresent = getHotelMatchingUniqueIdOrFirstHotelIfPresent(itin, uniqueId)) == null) {
                    return null;
                }
                return hotelMatchingUniqueIdOrFirstHotelIfPresent.getBookingStatus();
            case 1996486869:
                if (itinType.equals("CRUISE") && (cruiseMatchingUniqueIdOrFirstCruiseIfPresent = getCruiseMatchingUniqueIdOrFirstCruiseIfPresent(itin, uniqueId)) != null) {
                    return cruiseMatchingUniqueIdOrFirstCruiseIfPresent.getBookingStatus();
                }
                return null;
            case 2076473456:
                if (itinType.equals(BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS) && (flightMatchingUniqueIdOrFirstFlightIfPresent = getFlightMatchingUniqueIdOrFirstFlightIfPresent(itin, uniqueId)) != null) {
                    return flightMatchingUniqueIdOrFirstFlightIfPresent.getBookingStatus();
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final ItinTime getProductEndTime(@NotNull Itin itin, @NotNull String itinType, @NotNull String uniqueId, @NotNull String legNumber) {
        ItinLx lxMatchingUniqueIdOrFirstLxIfPresent;
        ItinCar carMatchingUniqueIdOrFirstCarIfPresent;
        ItinHotel hotelMatchingUniqueIdOrFirstHotelIfPresent;
        ItinCruise cruiseMatchingUniqueIdOrFirstCruiseIfPresent;
        ItinFlight flightMatchingUniqueIdOrFirstFlightIfPresent;
        ItinLeg legMatchingLegIndexOrFirstLegIfPresent;
        List<Flight> segments;
        Flight flight;
        Intrinsics.checkNotNullParameter(itin, "<this>");
        Intrinsics.checkNotNullParameter(itinType, "itinType");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(legNumber, "legNumber");
        switch (itinType.hashCode()) {
            case 2444:
                if (itinType.equals("LX") && (lxMatchingUniqueIdOrFirstLxIfPresent = getLxMatchingUniqueIdOrFirstLxIfPresent(itin, uniqueId)) != null) {
                    return lxMatchingUniqueIdOrFirstLxIfPresent.getEndTime();
                }
                return null;
            case 66484:
                if (itinType.equals("CAR") && (carMatchingUniqueIdOrFirstCarIfPresent = getCarMatchingUniqueIdOrFirstCarIfPresent(itin, uniqueId)) != null) {
                    return carMatchingUniqueIdOrFirstCarIfPresent.getDropOffTime();
                }
                return null;
            case 68929940:
                if (!itinType.equals("HOTEL") || (hotelMatchingUniqueIdOrFirstHotelIfPresent = getHotelMatchingUniqueIdOrFirstHotelIfPresent(itin, uniqueId)) == null) {
                    return null;
                }
                return hotelMatchingUniqueIdOrFirstHotelIfPresent.getCheckOutDateTime();
            case 1996486869:
                if (itinType.equals("CRUISE") && (cruiseMatchingUniqueIdOrFirstCruiseIfPresent = getCruiseMatchingUniqueIdOrFirstCruiseIfPresent(itin, uniqueId)) != null) {
                    return cruiseMatchingUniqueIdOrFirstCruiseIfPresent.getEndTime();
                }
                return null;
            case 2076473456:
                if (!itinType.equals(BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS) || (flightMatchingUniqueIdOrFirstFlightIfPresent = getFlightMatchingUniqueIdOrFirstFlightIfPresent(itin, uniqueId)) == null || (legMatchingLegIndexOrFirstLegIfPresent = getLegMatchingLegIndexOrFirstLegIfPresent(flightMatchingUniqueIdOrFirstFlightIfPresent, legNumber)) == null || (segments = legMatchingLegIndexOrFirstLegIfPresent.getSegments()) == null || (flight = (Flight) CollectionsKt.m123306I0(segments)) == null) {
                    return null;
                }
                return flight.getArrivalTime();
            default:
                return null;
        }
    }

    private static final ItinLobStartAndEndTimeFromNow getStartAndEndDateFromNow(ItinTime itinTime, ItinTime itinTime2, DateTimeSource dateTimeSource) {
        DateTime dateTime;
        DateTime dateTime2;
        DateTime dateTimeWithTimeAtStartOfDay = null;
        DateTime dateTimeWithTimeAtStartOfDay2 = (itinTime == null || (dateTime2 = itinTime.getDateTime()) == null) ? null : dateTime2.withTimeAtStartOfDay();
        if (itinTime2 != null && (dateTime = itinTime2.getDateTime()) != null) {
            dateTimeWithTimeAtStartOfDay = dateTime.withTimeAtStartOfDay();
        }
        DateTime dateTimeWithTimeAtStartOfDay3 = dateTimeSource.now().withTimeAtStartOfDay();
        return new ItinLobStartAndEndTimeFromNow(Days.daysBetween(dateTimeWithTimeAtStartOfDay3, dateTimeWithTimeAtStartOfDay2).getDays(), Days.daysBetween(dateTimeWithTimeAtStartOfDay3, dateTimeWithTimeAtStartOfDay).getDays());
    }

    private static final List<ItinHotel> getUnifiedHotelList(Itin itin) {
        List<ItinHotel> listM123527n;
        ItinPackage itinPackage;
        List<ItinPackage> packages = itin.getPackages();
        if (packages == null || (itinPackage = (ItinPackage) CollectionsKt.firstOrNull(packages)) == null || (listM123527n = itinPackage.getHotels()) == null) {
            listM123527n = C41063f.m123527n();
        }
        List<ItinHotel> hotels = itin.getHotels();
        if (hotels == null) {
            hotels = C41063f.m123527n();
        }
        return CollectionsKt.m123319V0(listM123527n, hotels);
    }

    public static final boolean isBundle(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "<this>");
        List<ItinHotel> hotels = itin.getHotels();
        if (hotels == null) {
            hotels = C41063f.m123527n();
        }
        int size = hotels.size();
        List<ItinFlight> flights = itin.getFlights();
        if (flights == null) {
            flights = C41063f.m123527n();
        }
        int size2 = size + flights.size();
        List<ItinCar> cars = itin.getCars();
        if (cars == null) {
            cars = C41063f.m123527n();
        }
        int size3 = size2 + cars.size();
        List<ItinLx> activities = itin.getActivities();
        if (activities == null) {
            activities = C41063f.m123527n();
        }
        int size4 = size3 + activities.size();
        List<ItinRail> rails = itin.getRails();
        if (rails == null) {
            rails = C41063f.m123527n();
        }
        int size5 = size4 + rails.size();
        List<ItinCruise> cruises = itin.getCruises();
        if (cruises == null) {
            cruises = C41063f.m123527n();
        }
        return size5 + cruises.size() > (itin.getSplitTicketDetail() != null ? 2 : 1);
    }

    public static final boolean isGuestOrShared(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "<this>");
        return itin.isGuest() || itin.isShared();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean isItinWithinThresholdOrCurrent(@org.jetbrains.annotations.NotNull com.expedia.bookings.itin.tripstore.data.Itin r4, int r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            org.joda.time.DateTime r0 = tripStartDate(r4)
            org.joda.time.DateTime r1 = tripStartDate(r4)
            r2 = 0
            if (r1 == 0) goto L15
            boolean r1 = r1.isBeforeNow()
            goto L16
        L15:
            r1 = r2
        L16:
            r3 = 1
            if (r1 == 0) goto L29
            org.joda.time.DateTime r4 = tripEndDate(r4)
            if (r4 == 0) goto L24
            boolean r4 = r4.isAfterNow()
            goto L25
        L24:
            r4 = r2
        L25:
            if (r4 == 0) goto L29
            r4 = r3
            goto L2a
        L29:
            r4 = r2
        L2a:
            org.joda.time.DateTime r1 = org.joda.time.DateTime.now()
            org.joda.time.Days r0 = org.joda.time.Days.daysBetween(r1, r0)
            int r0 = r0.getDays()
            if (r0 <= r5) goto L3c
            if (r4 == 0) goto L3b
            goto L3c
        L3b:
            return r2
        L3c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt.isItinWithinThresholdOrCurrent(com.expedia.bookings.itin.tripstore.data.Itin, int):boolean");
    }

    public static final boolean isMultiItemCheckout(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "<this>");
        List<ItinHotel> hotels = itin.getHotels();
        if (hotels == null) {
            hotels = C41063f.m123527n();
        }
        int size = hotels.size();
        List<ItinFlight> flights = itin.getFlights();
        if (flights == null) {
            flights = C41063f.m123527n();
        }
        int size2 = size + flights.size();
        List<ItinCar> cars = itin.getCars();
        if (cars == null) {
            cars = C41063f.m123527n();
        }
        int size3 = size2 + cars.size();
        List<ItinLx> activities = itin.getActivities();
        if (activities == null) {
            activities = C41063f.m123527n();
        }
        int size4 = size3 + activities.size();
        List<ItinRail> rails = itin.getRails();
        if (rails == null) {
            rails = C41063f.m123527n();
        }
        int size5 = size4 + rails.size();
        List<ItinCruise> cruises = itin.getCruises();
        if (cruises == null) {
            cruises = C41063f.m123527n();
        }
        int size6 = size5 + cruises.size();
        if (isPackage(itin)) {
            return false;
        }
        return size6 > (itin.getSplitTicketDetail() != null ? 2 : 1);
    }

    public static final boolean isPackage(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "<this>");
        return itin.getPackages() != null;
    }

    public static final Boolean isSwissDomestic(@NotNull ItinFlight itinFlight) {
        Intrinsics.checkNotNullParameter(itinFlight, "<this>");
        List<ItinLeg> legs = itinFlight.getLegs();
        if (legs == null) {
            return null;
        }
        ArrayList<Flight> arrayList = new ArrayList();
        Iterator<T> it = legs.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, ((ItinLeg) it.next()).getSegments());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Flight flight : arrayList) {
            C41068k.m123544E(arrayList2, C41063f.m123532s(flight.getDepartureLocation(), flight.getArrivalLocation()));
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            String countryCode = ((FlightLocation) it4.next()).getCountryCode();
            if (countryCode != null) {
                arrayList3.add(countryCode);
            }
        }
        boolean z14 = true;
        if (!arrayList3.isEmpty()) {
            Iterator it5 = arrayList3.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                String str = (String) it5.next();
                if (!C41405k.m130398A(str, "CHE", true) && !C41405k.m130398A(str, "LIE", true)) {
                    z14 = false;
                    break;
                }
            }
        }
        return Boolean.valueOf(z14);
    }

    public static final boolean isUpcomingOrCurrent(@NotNull Itin itin, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(itin, "<this>");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        DateTime dateTimeTripEndDate = tripEndDate(itin);
        return dateTimeTripEndDate != null && itin.getBookingStatus() == BookingStatus.BOOKED && dateTimeTripEndDate.isAfter(dateTimeSource.now());
    }

    public static /* synthetic */ boolean isUpcomingOrCurrent$default(Itin itin, DateTimeSource dateTimeSource, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dateTimeSource = new DateTimeSourceImpl();
        }
        return isUpcomingOrCurrent(itin, dateTimeSource);
    }

    private static final boolean isWithin24HoursFromNow(DateTime dateTime, DateTimeSource dateTimeSource) {
        DateTime dateTimeNow = dateTimeSource.now();
        return dateTime.isAfter(dateTimeNow) && dateTime.isBefore(dateTimeNow.plusHours(24));
    }

    @NotNull
    public static final List<TripProducts> makeListOfTripProducts(@NotNull HasProducts productsContainer) {
        Intrinsics.checkNotNullParameter(productsContainer, "productsContainer");
        ArrayList arrayList = new ArrayList();
        addProductIfExists(arrayList, productsContainer.getHotels(), TripProducts.HOTEL);
        addProductIfExists(arrayList, productsContainer.getFlights(), TripProducts.FLIGHT);
        addProductIfExists(arrayList, productsContainer.getCars(), TripProducts.CAR);
        addProductIfExists(arrayList, productsContainer.getActivities(), TripProducts.f48576LX);
        addProductIfExists(arrayList, productsContainer.getRails(), TripProducts.RAIL);
        addProductIfExists(arrayList, productsContainer.getCruises(), TripProducts.CRUISE);
        return arrayList;
    }

    public static final String normalizeUniqueId(String str) {
        String strK0;
        String strM130407J;
        if (str == null || (strK0 = StringsKt.m130287K0(str, "_", "", null, 4, null)) == null || (strM130407J = C41405k.m130407J(strK0, "_", "", false, 4, null)) == null) {
            return null;
        }
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = strM130407J.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static final String packagePrice(@NotNull Itin itin) {
        ItinPackage itinPackage;
        Price price;
        Intrinsics.checkNotNullParameter(itin, "<this>");
        List<ItinPackage> packages = itin.getPackages();
        if (packages == null || (itinPackage = (ItinPackage) CollectionsKt.firstOrNull(packages)) == null || (price = itinPackage.getPrice()) == null) {
            return null;
        }
        return price.getTotalFormatted();
    }

    public static final DateTime tripEndDate(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "<this>");
        Time endTime = itin.getEndTime();
        String raw = endTime != null ? endTime.getRaw() : null;
        if (raw != null) {
            return DateTime.parse(raw);
        }
        return null;
    }

    public static final DateTime tripStartDate(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "<this>");
        Time startTime = itin.getStartTime();
        String raw = startTime != null ? startTime.getRaw() : null;
        if (raw != null) {
            return DateTime.parse(raw);
        }
        return null;
    }
}
