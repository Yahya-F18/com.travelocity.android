package com.expedia.bookings.itin.confirmation.flight;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.flight.FlightItinConfirmationTimingInfoViewModelImpl;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel;
import com.expedia.bookings.itin.tripstore.data.AirportInfo;
import com.expedia.bookings.itin.tripstore.data.Flight;
import com.expedia.bookings.itin.tripstore.data.FlightType;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.tripstore.data.ItinLeg;
import com.expedia.bookings.itin.tripstore.data.ItinTime;
import com.expedia.bookings.itin.tripstore.data.Passengers;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.time.BaseJodaUtils;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.egds.tokens.C18515R;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: FlightItinConfirmationTimingInfoViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u00104\u001a\u00020\u000fH\u0016J\u0010\u00105\u001a\u00020\u000f2\u0006\u00106\u001a\u000203H\u0002J\u0010\u00107\u001a\u00020\u000f2\u0006\u00106\u001a\u000203H\u0002J\u0010\u00108\u001a\u00020\u000f2\u0006\u00106\u001a\u000203H\u0002J\u0010\u00109\u001a\u00020\u000f2\u0006\u00106\u001a\u000203H\u0002J\u0010\u0010:\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020<H\u0002J\u0018\u0010=\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?H\u0002J\u0010\u0010A\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020<H\u0002J\u0010\u0010C\u001a\u00020\u000f2\u0006\u00106\u001a\u000203H\u0002J \u0010D\u001a\u00020\u000f2\u0006\u0010E\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u000eH\u0002J\u0010\u0010H\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020\u0005H\u0002J\u0012\u0010J\u001a\u0004\u0018\u00010\u000e2\u0006\u00106\u001a\u000203H\u0002J$\u0010K\u001a\u0004\u0018\u00010\u000e2\u0018\u0010L\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0N0MH\u0002J\u001a\u0010O\u001a\u0004\u0018\u00010\u000e2\u0006\u0010P\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020\u000eH\u0002J\"\u0010R\u001a\u00020\u000e2\b\u0010S\u001a\u0004\u0018\u00010\u000e2\u0006\u0010Q\u001a\u00020\u000e2\u0006\u0010T\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R&\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R&\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R&\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R&\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R&\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0011\"\u0004\b\"\u0010\u0013R&\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013R&\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010\u0013R&\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0011\"\u0004\b+\u0010\u0013R&\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0011\"\u0004\b.\u0010\u0013R&\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0011\"\u0004\b1\u0010\u0013R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006U"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/flight/FlightItinConfirmationTimingInfoViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/timingInfo/ItinConfirmationTimingInfoViewModel;", Constants.PRODUCT_FLIGHT, "Lcom/expedia/bookings/itin/tripstore/data/ItinFlight;", FlightsConstants.LEG_NUMBER, "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "resourceSource", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/ItinFlight;ILcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;)V", "setStartDate", "Lkotlin/Function1;", "", "", "getSetStartDate", "()Lkotlin/jvm/functions/Function1;", "setSetStartDate", "(Lkotlin/jvm/functions/Function1;)V", "setEndDate", "getSetEndDate", "setSetEndDate", "setStartTime", "getSetStartTime", "setSetStartTime", "setEndTime", "getSetEndTime", "setSetEndTime", "setEndTitle", "getSetEndTitle", "setSetEndTitle", "setStartTitle", "getSetStartTitle", "setSetStartTitle", "setHeaderText", "getSetHeaderText", "setSetHeaderText", "setBookingInfoText", "getSetBookingInfoText", "setSetBookingInfoText", "setEndDateTextColor", "getSetEndDateTextColor", "setSetEndDateTextColor", "setEndTimeAuxillaryText", "getSetEndTimeAuxillaryText", "setSetEndTimeAuxillaryText", "setEndTimeAuxillaryTextContDesc", "getSetEndTimeAuxillaryTextContDesc", "setSetEndTimeAuxillaryTextContDesc", "flightLeg", "Lcom/expedia/bookings/itin/tripstore/data/ItinLeg;", "bindView", "setHeader", "leg", "setTitles", "setDepartureData", "setArrivalData", "setArrivalTimes", "arrivalTime", "Lcom/expedia/bookings/itin/tripstore/data/ItinTime;", "setRedEyeInfoIfApplicable", "departureDateTime", "Lorg/joda/time/DateTime;", "arrivalDateTime", "setDepartureTimes", "departureTime", "setBookingInfo", "setBookingText", "airlineString", "travelers", "stopCountString", "getStopCountString", "stops", "getAirlineString", "getAirlineBookingString", "airlineAndCarrierPairs", "", "Lkotlin/Pair;", "getCarrierString", "carrier", "airline", "getMultiAirlineString", "operatedByCarrier", "otherAirlineCount", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FlightItinConfirmationTimingInfoViewModelImpl implements ItinConfirmationTimingInfoViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ItinFlight flight;
    private final ItinLeg flightLeg;

    @NotNull
    private final IFetchResources resourceSource;

    @NotNull
    private Function1<? super String, Unit> setBookingInfoText;

    @NotNull
    private Function1<? super String, Unit> setEndDate;

    @NotNull
    private Function1<? super Integer, Unit> setEndDateTextColor;

    @NotNull
    private Function1<? super String, Unit> setEndTime;

    @NotNull
    private Function1<? super String, Unit> setEndTimeAuxillaryText;

    @NotNull
    private Function1<? super String, Unit> setEndTimeAuxillaryTextContDesc;

    @NotNull
    private Function1<? super String, Unit> setEndTitle;

    @NotNull
    private Function1<? super String, Unit> setHeaderText;

    @NotNull
    private Function1<? super String, Unit> setStartDate;

    @NotNull
    private Function1<? super String, Unit> setStartTime;

    @NotNull
    private Function1<? super String, Unit> setStartTitle;

    @NotNull
    private final StringSource stringSource;

    public FlightItinConfirmationTimingInfoViewModelImpl(@NotNull ItinFlight flight, int i14, @NotNull StringSource stringSource, @NotNull IFetchResources resourceSource) {
        Intrinsics.checkNotNullParameter(flight, "flight");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(resourceSource, "resourceSource");
        this.flight = flight;
        this.stringSource = stringSource;
        this.resourceSource = resourceSource;
        this.setStartDate = new Function1() { // from class: p63.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightItinConfirmationTimingInfoViewModelImpl.setStartDate$lambda$0((String) obj);
            }
        };
        this.setEndDate = new Function1() { // from class: p63.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightItinConfirmationTimingInfoViewModelImpl.setEndDate$lambda$1((String) obj);
            }
        };
        this.setStartTime = new Function1() { // from class: p63.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightItinConfirmationTimingInfoViewModelImpl.setStartTime$lambda$2((String) obj);
            }
        };
        this.setEndTime = new Function1() { // from class: p63.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightItinConfirmationTimingInfoViewModelImpl.setEndTime$lambda$3((String) obj);
            }
        };
        this.setEndTitle = new Function1() { // from class: p63.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightItinConfirmationTimingInfoViewModelImpl.setEndTitle$lambda$4((String) obj);
            }
        };
        this.setStartTitle = new Function1() { // from class: p63.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightItinConfirmationTimingInfoViewModelImpl.setStartTitle$lambda$5((String) obj);
            }
        };
        this.setHeaderText = new Function1() { // from class: p63.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightItinConfirmationTimingInfoViewModelImpl.setHeaderText$lambda$6((String) obj);
            }
        };
        this.setBookingInfoText = new Function1() { // from class: p63.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightItinConfirmationTimingInfoViewModelImpl.setBookingInfoText$lambda$7((String) obj);
            }
        };
        this.setEndDateTextColor = new Function1() { // from class: p63.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightItinConfirmationTimingInfoViewModelImpl.setEndDateTextColor$lambda$8(((Integer) obj).intValue());
            }
        };
        this.setEndTimeAuxillaryText = new Function1() { // from class: p63.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightItinConfirmationTimingInfoViewModelImpl.setEndTimeAuxillaryText$lambda$9((String) obj);
            }
        };
        this.setEndTimeAuxillaryTextContDesc = new Function1() { // from class: p63.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightItinConfirmationTimingInfoViewModelImpl.setEndTimeAuxillaryTextContDesc$lambda$10((String) obj);
            }
        };
        this.flightLeg = TripExtensionsKt.getLegMatchingLegIndexOrFirstLegIfPresent(flight, String.valueOf(i14));
    }

    private final String getAirlineBookingString(List<Pair<String, String>> airlineAndCarrierPairs) {
        List<Pair<String, String>> list = airlineAndCarrierPairs;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Pair) it.next()).m122970e());
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it4 = list.iterator();
        while (it4.hasNext()) {
            arrayList2.add((String) ((Pair) it4.next()).m122971f());
        }
        String str = (String) CollectionsKt.m123361v0(arrayList);
        String carrierString = getCarrierString((String) CollectionsKt.m123361v0(arrayList2), str);
        int size = arrayList.size();
        if (str.length() == 0) {
            return null;
        }
        return size == 1 ? carrierString == null ? str : carrierString : getMultiAirlineString(carrierString, str, size - 1);
    }

    private final String getAirlineString(ItinLeg leg) {
        List<Flight> segments = leg.getSegments();
        ArrayList<Pair<String, String>> arrayList = new ArrayList(C41064g.m123540y(segments, 10));
        for (Flight flight : segments) {
            String airlineName = flight.getAirlineName();
            String str = "";
            if (airlineName == null) {
                airlineName = "";
            }
            String operatedByAirCarrierName = flight.getOperatedByAirCarrierName();
            if (operatedByAirCarrierName != null) {
                str = operatedByAirCarrierName;
            }
            arrayList.add(new Pair(airlineName, str));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            if (!arrayList2.contains(pair)) {
                arrayList2.add(pair);
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return getAirlineBookingString(arrayList2);
    }

    private final String getCarrierString(String carrier, String airline) {
        if (carrier.length() == 0) {
            return null;
        }
        return this.stringSource.fetchWithPhrase(C9867R.string.itin_flight_confirmation_airline_operated_by_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("airline", airline), TuplesKt.m122991a("carrier", carrier)));
    }

    private final String getMultiAirlineString(String operatedByCarrier, String airline, int otherAirlineCount) {
        if (operatedByCarrier == null) {
            operatedByCarrier = airline;
        }
        return this.stringSource.fetchWithPhrase(C9867R.string.itin_flight_confirmation_airline_and_other_carriers_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("airlinecarrier", operatedByCarrier), TuplesKt.m122991a("carriercount", this.stringSource.fetchQuantityString(C9867R.plurals.itin_number_of_other_carriers_TEMPLATE, otherAirlineCount, Integer.valueOf(otherAirlineCount)))));
    }

    private final String getStopCountString(int stops) {
        return stops == 0 ? this.stringSource.fetch(C9867R.string.itin_flight_non_stop) : this.stringSource.fetchQuantityString(C9867R.plurals.itin_number_of_stops_TEMPLATE, stops, Integer.valueOf(stops));
    }

    private final void setArrivalData(ItinLeg leg) {
        ItinTime legArrivaltime = leg.getLegArrivaltime();
        if (legArrivaltime != null) {
            setArrivalTimes(legArrivaltime);
        }
        ItinTime legDepartureTime = leg.getLegDepartureTime();
        DateTime dateTime = legDepartureTime != null ? legDepartureTime.getDateTime() : null;
        ItinTime legArrivaltime2 = leg.getLegArrivaltime();
        DateTime dateTime2 = legArrivaltime2 != null ? legArrivaltime2.getDateTime() : null;
        if (dateTime == null || dateTime2 == null) {
            return;
        }
        setRedEyeInfoIfApplicable(dateTime, dateTime2);
    }

    private final void setArrivalTimes(ItinTime arrivalTime) {
        String localizedFullDate = arrivalTime.getLocalizedFullDate();
        String localizedShortTime = arrivalTime.getLocalizedShortTime();
        if (localizedFullDate == null || localizedShortTime == null) {
            return;
        }
        getSetEndDate().invoke(localizedFullDate);
        getSetEndTime().invoke(localizedShortTime);
    }

    private final void setBookingInfo(ItinLeg leg) {
        String airlineString = getAirlineString(leg);
        String numberOfStops = leg.getNumberOfStops();
        Integer numValueOf = numberOfStops != null ? Integer.valueOf(Integer.parseInt(numberOfStops)) : null;
        List<Passengers> passengers = this.flight.getPassengers();
        int size = passengers != null ? passengers.size() : 0;
        if (airlineString == null || numValueOf == null) {
            return;
        }
        int iIntValue = numValueOf.intValue();
        if (size > 0) {
            setBookingText(airlineString, size, getStopCountString(iIntValue));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setBookingInfoText$lambda$7(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    private final void setBookingText(String airlineString, int travelers, String stopCountString) {
        getSetBookingInfoText().invoke(CollectionsKt.m123302E0(C41063f.m123530q(airlineString, this.stringSource.fetchQuantityString(C9867R.plurals.itin_number_of_travelers_TEMPLATE, travelers, Integer.valueOf(travelers)), stopCountString), " • ", null, null, 0, null, null, 62, null));
    }

    private final void setDepartureData(ItinLeg leg) {
        ItinTime legDepartureTime = leg.getLegDepartureTime();
        if (legDepartureTime != null) {
            setDepartureTimes(legDepartureTime);
        }
    }

    private final void setDepartureTimes(ItinTime departureTime) {
        String localizedFullDate = departureTime.getLocalizedFullDate();
        String localizedShortTime = departureTime.getLocalizedShortTime();
        if (localizedFullDate == null || localizedShortTime == null) {
            return;
        }
        getSetStartTime().invoke(localizedShortTime);
        getSetStartDate().invoke(localizedFullDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setEndDate$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setEndDateTextColor$lambda$8(int i14) {
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setEndTime$lambda$3(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setEndTimeAuxillaryText$lambda$9(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setEndTimeAuxillaryTextContDesc$lambda$10(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setEndTitle$lambda$4(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    private final void setHeader(ItinLeg leg) {
        AirportInfo arrivalAirport = leg.getArrivalAirport();
        String city = arrivalAirport != null ? arrivalAirport.getCity() : null;
        FlightType flightType = this.flight.getFlightType();
        if (city == null || flightType == null || flightType == FlightType.ONE_WAY) {
            return;
        }
        getSetHeaderText().invoke(this.stringSource.fetchWithPhrase(C9867R.string.itin_confirmation_product_description_flight_to_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("destination", city))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setHeaderText$lambda$6(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    private final void setRedEyeInfoIfApplicable(DateTime departureDateTime, DateTime arrivalDateTime) {
        int iDaysBetween = BaseJodaUtils.daysBetween(departureDateTime, arrivalDateTime);
        if (iDaysBetween > 0) {
            getSetEndDateTextColor().invoke(Integer.valueOf(this.resourceSource.color(C18515R.color.error_msg__text_color)));
            getSetEndTimeAuxillaryText().invoke(this.stringSource.fetchQuantityString(C9867R.plurals.itin_flight_confirmation_red_eye_days_TEMPLATE, iDaysBetween, Integer.valueOf(iDaysBetween)));
            getSetEndTimeAuxillaryTextContDesc().invoke(this.stringSource.fetchQuantityString(C9867R.plurals.red_eye_num_of_days_cont_desc_TEMPLATE, iDaysBetween, Integer.valueOf(iDaysBetween)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setStartDate$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setStartTime$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setStartTitle$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    private final void setTitles(ItinLeg leg) {
        AirportInfo arrivalAirport = leg.getArrivalAirport();
        String code = arrivalAirport != null ? arrivalAirport.getCode() : null;
        AirportInfo departingAirport = leg.getDepartingAirport();
        String code2 = departingAirport != null ? departingAirport.getCode() : null;
        if (code == null || code2 == null) {
            return;
        }
        getSetEndTitle().invoke(this.stringSource.fetchWithPhrase(C9867R.string.itin_flight_confirmation_arrive_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a(PlaceTypes.AIRPORT, code))));
        getSetStartTitle().invoke(this.stringSource.fetchWithPhrase(C9867R.string.itin_flight_confirmation_depart_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a(PlaceTypes.AIRPORT, code2))));
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void bindView() {
        ItinLeg itinLeg = this.flightLeg;
        if (itinLeg != null) {
            setHeader(itinLeg);
            setTitles(itinLeg);
            setArrivalData(itinLeg);
            setDepartureData(itinLeg);
            setBookingInfo(itinLeg);
        }
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<String, Unit> getSetBookingInfoText() {
        return this.setBookingInfoText;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<String, Unit> getSetEndDate() {
        return this.setEndDate;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<Integer, Unit> getSetEndDateTextColor() {
        return this.setEndDateTextColor;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<String, Unit> getSetEndTime() {
        return this.setEndTime;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<String, Unit> getSetEndTimeAuxillaryText() {
        return this.setEndTimeAuxillaryText;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<String, Unit> getSetEndTimeAuxillaryTextContDesc() {
        return this.setEndTimeAuxillaryTextContDesc;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<String, Unit> getSetEndTitle() {
        return this.setEndTitle;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<String, Unit> getSetHeaderText() {
        return this.setHeaderText;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<String, Unit> getSetStartDate() {
        return this.setStartDate;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<String, Unit> getSetStartTime() {
        return this.setStartTime;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<String, Unit> getSetStartTitle() {
        return this.setStartTitle;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetBookingInfoText(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setBookingInfoText = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetEndDate(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setEndDate = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetEndDateTextColor(@NotNull Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setEndDateTextColor = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetEndTime(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setEndTime = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetEndTimeAuxillaryText(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setEndTimeAuxillaryText = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetEndTimeAuxillaryTextContDesc(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setEndTimeAuxillaryTextContDesc = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetEndTitle(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setEndTitle = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetHeaderText(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setHeaderText = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetStartDate(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setStartDate = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetStartTime(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setStartTime = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetStartTitle(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setStartTitle = function1;
    }
}
