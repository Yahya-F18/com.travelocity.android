package com.expedia.bookingservicing.changeBooking.flight.utils;

import com.expedia.bookings.data.SuggestionBuilder;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.FlightMultiDestinationSearchParam;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookingservicing.changeBooking.flight.data.BookingServicingUrlParams;
import com.expedia.flights.shared.FlightsConstants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.BookingChangeFlightInput;
import md0.BookingServicingChangeSelectionInput;
import md0.FlightSearchCriteriaInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchPreferencesInput;
import md0.PrimaryFlightCriteriaInput;
import md0.TravelerDetailsInput;
import md0.fp3;
import md0.t11;
import md0.ud1;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: Extensions.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\u0003\u001a\u00020\u0002*\u00020\t¢\u0006\u0004\b\u0003\u0010\n\u001a\u0011\u0010\r\u001a\u00020\f*\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013\u001a5\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00002\u0006\u0010\u0014\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0011\u0010\u001b\u001a\u00020\u000f*\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"", "Lmd0/np;", "", "toLegNumber", "(Ljava/util/List;)I", "", "Lcom/expedia/bookings/data/SuggestionV4;", "toAirportSuggestion", "(Ljava/lang/String;)Lcom/expedia/bookings/data/SuggestionV4;", "Lmd0/nn;", "(Lmd0/nn;)I", "Lmd0/j51;", "Lorg/joda/time/LocalDate;", "getDepartDate", "(Lmd0/j51;)Lorg/joda/time/LocalDate;", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", UrlParamsAndKeys.tripParam, "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "toFlightSearchParams", "(Lmd0/nn;Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;)Lcom/expedia/bookings/data/flights/FlightSearchParams;", "tripType", "journeyCriterias", FlightsConstants.LEG_NUMBER, "Lcom/expedia/bookings/data/flights/FlightMultiDestinationSearchParam;", "getMultiDestTrips", "(Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;Ljava/util/List;I)Ljava/util/List;", "Lcom/expedia/bookingservicing/changeBooking/flight/data/BookingServicingUrlParams;", "getTripType", "(Lcom/expedia/bookingservicing/changeBooking/flight/data/BookingServicingUrlParams;)Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "BookingServicing_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ExtensionsKt {

    /* compiled from: Extensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ud1.values().length];
            try {
                iArr[ud1.f202151i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ud1.f202150h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ud1.f202149g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final LocalDate getDepartDate(@NotNull FlightsJourneyCriteriaInput flightsJourneyCriteriaInput) {
        Intrinsics.checkNotNullParameter(flightsJourneyCriteriaInput, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.set(flightsJourneyCriteriaInput.getDepartureDate().getYear(), flightsJourneyCriteriaInput.getDepartureDate().getMonth() - 1, flightsJourneyCriteriaInput.getDepartureDate().getDay());
        LocalDate localDateFromCalendarFields = LocalDate.fromCalendarFields(calendar);
        Intrinsics.checkNotNullExpressionValue(localDateFromCalendarFields, "fromCalendarFields(...)");
        return localDateFromCalendarFields;
    }

    private static final List<FlightMultiDestinationSearchParam> getMultiDestTrips(FlightSearchParams.TripType tripType, List<FlightsJourneyCriteriaInput> list, int i14) {
        FlightMultiDestinationSearchParam flightMultiDestinationSearchParam = null;
        if (tripType != FlightSearchParams.TripType.MULTI_DEST) {
            return null;
        }
        FlightsJourneyCriteriaInput flightsJourneyCriteriaInput = list.get(i14);
        FlightsJourneyCriteriaInput flightsJourneyCriteriaInput2 = (FlightsJourneyCriteriaInput) CollectionsKt.m123365x0(list, i14 ^ 1);
        FlightMultiDestinationSearchParam flightMultiDestinationSearchParam2 = new FlightMultiDestinationSearchParam(toAirportSuggestion(flightsJourneyCriteriaInput.getDestination()), toAirportSuggestion(flightsJourneyCriteriaInput.getOrigin()), getDepartDate(flightsJourneyCriteriaInput));
        if (flightsJourneyCriteriaInput2 != null) {
            flightMultiDestinationSearchParam = new FlightMultiDestinationSearchParam(toAirportSuggestion(flightsJourneyCriteriaInput2.getDestination()), toAirportSuggestion(flightsJourneyCriteriaInput2.getOrigin()), getDepartDate(flightsJourneyCriteriaInput2));
        }
        return C41063f.m123532s(flightMultiDestinationSearchParam2, flightMultiDestinationSearchParam);
    }

    @NotNull
    public static final FlightSearchParams.TripType getTripType(@NotNull BookingServicingUrlParams bookingServicingUrlParams) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(bookingServicingUrlParams, "<this>");
        String trip = bookingServicingUrlParams.getTrip();
        if (trip != null) {
            lowerCase = trip.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -1012417847) {
                if (iHashCode != -4084045) {
                    if (iHashCode == 104256825 && lowerCase.equals("multi")) {
                        return FlightSearchParams.TripType.MULTI_DEST;
                    }
                } else if (lowerCase.equals("roundtrip")) {
                    return FlightSearchParams.TripType.RETURN;
                }
            } else if (lowerCase.equals("oneway")) {
                return FlightSearchParams.TripType.ONE_WAY;
            }
        }
        return FlightSearchParams.TripType.RETURN;
    }

    @NotNull
    public static final SuggestionV4 toAirportSuggestion(String str) {
        return new SuggestionBuilder().gaiaId("").displayName(str).fullName(str).shortName(str).lastSearchName(str).airportCode(str).build();
    }

    public static final FlightSearchParams toFlightSearchParams(@NotNull BookingChangeFlightInput bookingChangeFlightInput, FlightSearchParams.TripType tripType) {
        FlightSearchParams.TripType tripType2;
        ArrayList arrayList;
        boolean z14;
        ArrayList arrayList2;
        List listM123527n;
        String rawValue;
        PrimaryFlightCriteriaInput primary;
        PrimaryFlightCriteriaInput primary2;
        PrimaryFlightCriteriaInput primary3;
        Intrinsics.checkNotNullParameter(bookingChangeFlightInput, "<this>");
        FlightSearchCriteriaInput flightSearchCriteriaInputM146515a = bookingChangeFlightInput.m154500d().m146515a();
        List<FlightsJourneyCriteriaInput> listM149097a = (flightSearchCriteriaInputM146515a == null || (primary3 = flightSearchCriteriaInputM146515a.getPrimary()) == null) ? null : primary3.m149097a();
        List<TravelerDetailsInput> listM149099c = (flightSearchCriteriaInputM146515a == null || (primary2 = flightSearchCriteriaInputM146515a.getPrimary()) == null) ? null : primary2.m149099c();
        boolean z15 = true;
        if (tripType == null) {
            ud1 tripType3 = (flightSearchCriteriaInputM146515a == null || (primary = flightSearchCriteriaInputM146515a.getPrimary()) == null) ? null : primary.getTripType();
            int i14 = tripType3 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[tripType3.ordinal()];
            tripType2 = i14 != 1 ? i14 != 2 ? i14 != 3 ? FlightSearchParams.TripType.RETURN : FlightSearchParams.TripType.MULTI_DEST : FlightSearchParams.TripType.ONE_WAY : FlightSearchParams.TripType.RETURN;
        } else {
            tripType2 = tripType;
        }
        int legNumber = toLegNumber(bookingChangeFlightInput.m154502f().m146515a());
        if ((listM149097a != null ? (FlightsJourneyCriteriaInput) CollectionsKt.m123365x0(listM149097a, legNumber) : null) == null) {
            return null;
        }
        FlightsJourneyCriteriaInput flightsJourneyCriteriaInput = listM149097a.get(legNumber);
        FlightsSearchPreferencesInput flightsSearchPreferencesInputM146515a = flightSearchCriteriaInputM146515a.getPrimary().m149098b().m146515a();
        t11 cabinClass = flightsSearchPreferencesInputM146515a != null ? flightsSearchPreferencesInputM146515a.getCabinClass() : null;
        FlightsJourneyCriteriaInput flightsJourneyCriteriaInput2 = (FlightsJourneyCriteriaInput) CollectionsKt.m123365x0(listM149097a, legNumber ^ 1);
        SuggestionV4 airportSuggestion = toAirportSuggestion(flightsJourneyCriteriaInput.getOrigin());
        SuggestionV4 airportSuggestion2 = toAirportSuggestion(flightsJourneyCriteriaInput.getDestination());
        LocalDate departDate = getDepartDate(flightsJourneyCriteriaInput);
        LocalDate departDate2 = flightsJourneyCriteriaInput2 != null ? getDepartDate(flightsJourneyCriteriaInput2) : null;
        if (listM149099c != null) {
            arrayList = new ArrayList();
            for (Object obj : listM149099c) {
                if (((TravelerDetailsInput) obj).getType() == fp3.f191230g) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (listM149099c != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listM149099c) {
                boolean z16 = z15;
                if (((TravelerDetailsInput) obj2).getType() == fp3.f191231h) {
                    arrayList3.add(obj2);
                }
                z15 = z16;
            }
            z14 = z15;
            arrayList2 = null;
            listM123527n = new ArrayList(C41064g.m123540y(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                Integer numM146515a = ((TravelerDetailsInput) it.next()).m149000a().m146515a();
                listM123527n.add(Integer.valueOf(numM146515a != null ? numM146515a.intValue() : 0));
            }
        } else {
            z14 = true;
            arrayList2 = null;
            listM123527n = null;
        }
        if (listM149099c != null) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : listM149099c) {
                if (((TravelerDetailsInput) obj3).getType() == fp3.f191232i) {
                    arrayList4.add(obj3);
                }
            }
            arrayList2 = arrayList4;
        }
        int size = arrayList != null ? arrayList.size() : 0;
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List list = listM123527n;
        boolean z17 = !((arrayList2 == null || arrayList2.isEmpty()) ? z14 : false);
        if (cabinClass == null || (rawValue = cabinClass.getRawValue()) == null) {
            rawValue = t11.f201226i.getRawValue();
        }
        return new FlightSearchParams(airportSuggestion, airportSuggestion2, departDate, departDate2, size, list, z17, rawValue, Integer.valueOf(legNumber), null, null, null, getMultiDestTrips(tripType2, listM149097a, legNumber), tripType2);
    }

    public static final int toLegNumber(List<BookingServicingChangeSelectionInput> list) {
        BookingServicingChangeSelectionInput bookingServicingChangeSelectionInput;
        String value;
        List listS0 = (list == null || (bookingServicingChangeSelectionInput = (BookingServicingChangeSelectionInput) CollectionsKt.m123365x0(list, 0)) == null || (value = bookingServicingChangeSelectionInput.getValue()) == null) ? null : StringsKt.m130298S0(value, new char[]{'/'}, false, 0, 6, null);
        return (listS0 == null || listS0.size() <= 1 || !Intrinsics.m123810e(listS0.get(2), "0")) ? 1 : 0;
    }

    public static final int toLegNumber(@NotNull BookingChangeFlightInput bookingChangeFlightInput) {
        Intrinsics.checkNotNullParameter(bookingChangeFlightInput, "<this>");
        return toLegNumber(bookingChangeFlightInput.m154502f().m146515a());
    }
}
