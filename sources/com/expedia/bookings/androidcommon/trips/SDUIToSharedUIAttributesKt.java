package com.expedia.bookings.androidcommon.trips;

import com.expedia.bookings.data.sdui.SDUIDate;
import com.expedia.bookings.data.sdui.SDUIImpressionUISPrimeAnalytics;
import com.expedia.bookings.data.sdui.trips.BooleanData;
import com.expedia.bookings.data.sdui.trips.CountData;
import com.expedia.bookings.data.sdui.trips.DateData;
import com.expedia.bookings.data.sdui.trips.RangeData;
import com.expedia.bookings.data.sdui.trips.SDUIAirportLocationTypeEnum;
import com.expedia.bookings.data.sdui.trips.SDUIFlightsAdvancedFilterTypeEnum;
import com.expedia.bookings.data.sdui.trips.SDUIFlightsJourneyCriteriaData;
import com.expedia.bookings.data.sdui.trips.SDUIFlightsSearchPreferencesData;
import com.expedia.bookings.data.sdui.trips.SDUIPrimaryFlightCriteriaData;
import com.expedia.bookings.data.sdui.trips.SDUISecondaryFlightCriteriaData;
import com.expedia.bookings.data.sdui.trips.SDUITravelerDetailsData;
import com.expedia.bookings.data.sdui.trips.SDUITripsSaveItemAttributes;
import com.expedia.bookings.data.sdui.trips.SelectionData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kb2.AbstractC39099o1;
import kb2.BooleanValue;
import kb2.CountValue;
import kb2.DateFragment;
import kb2.DateValue;
import kb2.EnumC39042a;
import kb2.EnumC39067g0;
import kb2.EnumC39100p;
import kb2.EnumC39103q;
import kb2.EnumC39112t;
import kb2.FlightSearchCriteriaData;
import kb2.FlightsJourneyCriteriaData;
import kb2.FlightsSearchPreferencesData;
import kb2.PrimaryFlightCriteriaData;
import kb2.RangeValue;
import kb2.SelectedValue;
import kb2.ShoppingSearchCriteria;
import kb2.TravelerDetailsData;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import za2.ClientSideImpressionAnalytics;
import za2.UisPrimeClientSideAnalytics;

/* compiled from: SDUIToSharedUIAttributes.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\u0006\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\u0006\u0010\n\u001a\u0013\u0010\u0006\u001a\u00020\f*\u00020\u000bH\u0002¢\u0006\u0004\b\u0006\u0010\r\u001a\u0013\u0010\u0006\u001a\u00020\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0006\u0010\u0010\u001a\u0013\u0010\u0006\u001a\u00020\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0006\u0010\u0013\u001a\u0013\u0010\u0006\u001a\u00020\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0006\u0010\u0016\u001a\u0013\u0010\u0006\u001a\u00020\u0018*\u00020\u0017H\u0002¢\u0006\u0004\b\u0006\u0010\u0019\u001a\u0013\u0010\u0002\u001a\u00020\u001b*\u00020\u001aH\u0002¢\u0006\u0004\b\u0002\u0010\u001c\u001a\u0013\u0010\u0002\u001a\u00020\u001e*\u00020\u001dH\u0002¢\u0006\u0004\b\u0002\u0010\u001f\u001a\u0013\u0010\u0002\u001a\u00020!*\u00020 H\u0002¢\u0006\u0004\b\u0002\u0010\"\u001a\u0011\u0010%\u001a\u00020$*\u00020#¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveFlightSearchAttributes;", "Lkb2/o1$b;", "toSharedData", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveFlightSearchAttributes;)Lkb2/o1$b;", "Lcom/expedia/bookings/data/sdui/trips/SDUIPrimaryFlightCriteriaData;", "Lkb2/y;", "map", "(Lcom/expedia/bookings/data/sdui/trips/SDUIPrimaryFlightCriteriaData;)Lkb2/y;", "Lcom/expedia/bookings/data/sdui/trips/SDUISecondaryFlightCriteriaData;", "Lkb2/d0;", "(Lcom/expedia/bookings/data/sdui/trips/SDUISecondaryFlightCriteriaData;)Lkb2/d0;", "Lcom/expedia/bookings/data/sdui/trips/BooleanData;", "Lkb2/b;", "(Lcom/expedia/bookings/data/sdui/trips/BooleanData;)Lkb2/b;", "Lcom/expedia/bookings/data/sdui/trips/CountData;", "Lkb2/h;", "(Lcom/expedia/bookings/data/sdui/trips/CountData;)Lkb2/h;", "Lcom/expedia/bookings/data/sdui/trips/RangeData;", "Lkb2/z;", "(Lcom/expedia/bookings/data/sdui/trips/RangeData;)Lkb2/z;", "Lcom/expedia/bookings/data/sdui/trips/SelectionData;", "Lkb2/c0;", "(Lcom/expedia/bookings/data/sdui/trips/SelectionData;)Lkb2/c0;", "Lcom/expedia/bookings/data/sdui/trips/DateData;", "Lkb2/j;", "(Lcom/expedia/bookings/data/sdui/trips/DateData;)Lkb2/j;", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsSearchPreferencesData;", "Lkb2/s;", "(Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsSearchPreferencesData;)Lkb2/s;", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsJourneyCriteriaData;", "Lkb2/r;", "(Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsJourneyCriteriaData;)Lkb2/r;", "Lcom/expedia/bookings/data/sdui/trips/SDUITravelerDetailsData;", "Lkb2/f0;", "(Lcom/expedia/bookings/data/sdui/trips/SDUITravelerDetailsData;)Lkb2/f0;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionUISPrimeAnalytics;", "Lza2/c;", "toClientSideImpressionAnalytics", "(Lcom/expedia/bookings/data/sdui/SDUIImpressionUISPrimeAnalytics;)Lza2/c;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class SDUIToSharedUIAttributesKt {
    private static final PrimaryFlightCriteriaData map(SDUIPrimaryFlightCriteriaData sDUIPrimaryFlightCriteriaData) {
        List<SDUIFlightsJourneyCriteriaData> journeyCriterias = sDUIPrimaryFlightCriteriaData.getJourneyCriterias();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(journeyCriterias, 10));
        Iterator<T> it = journeyCriterias.iterator();
        while (it.hasNext()) {
            arrayList.add(toSharedData((SDUIFlightsJourneyCriteriaData) it.next()));
        }
        List<SDUITravelerDetailsData> travelers = sDUIPrimaryFlightCriteriaData.getTravelers();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(travelers, 10));
        Iterator<T> it4 = travelers.iterator();
        while (it4.hasNext()) {
            arrayList2.add(toSharedData((SDUITravelerDetailsData) it4.next()));
        }
        EnumC39112t enumC39112tM116863a = EnumC39112t.INSTANCE.m116863a(sDUIPrimaryFlightCriteriaData.getTripType().getRawValue());
        SDUIFlightsSearchPreferencesData searchPreferences = sDUIPrimaryFlightCriteriaData.getSearchPreferences();
        return new PrimaryFlightCriteriaData(arrayList, searchPreferences != null ? toSharedData(searchPreferences) : null, arrayList2, enumC39112tM116863a);
    }

    @NotNull
    public static final ClientSideImpressionAnalytics toClientSideImpressionAnalytics(@NotNull SDUIImpressionUISPrimeAnalytics sDUIImpressionUISPrimeAnalytics) {
        Intrinsics.checkNotNullParameter(sDUIImpressionUISPrimeAnalytics, "<this>");
        return new ClientSideImpressionAnalytics(vr0.INSTANCE.m161354b(sDUIImpressionUISPrimeAnalytics.getEventType().getValue()), new UisPrimeClientSideAnalytics(sDUIImpressionUISPrimeAnalytics.getLinkName(), sDUIImpressionUISPrimeAnalytics.getReferrerId(), C41063f.m123527n()));
    }

    @NotNull
    public static final AbstractC39099o1.FlightSearchAttributes toSharedData(@NotNull SDUITripsSaveItemAttributes.TripsSaveFlightSearchAttributes tripsSaveFlightSearchAttributes) {
        Intrinsics.checkNotNullParameter(tripsSaveFlightSearchAttributes, "<this>");
        PrimaryFlightCriteriaData map = map(tripsSaveFlightSearchAttributes.getSearchCriteria().getPrimary());
        SDUISecondaryFlightCriteriaData secondary = tripsSaveFlightSearchAttributes.getSearchCriteria().getSecondary();
        return new AbstractC39099o1.FlightSearchAttributes(new FlightSearchCriteriaData(map, secondary != null ? map(secondary) : null));
    }

    private static final FlightsSearchPreferencesData toSharedData(SDUIFlightsSearchPreferencesData sDUIFlightsSearchPreferencesData) {
        ArrayList arrayList;
        String airline = sDUIFlightsSearchPreferencesData.getAirline();
        EnumC39103q enumC39103qM116806a = EnumC39103q.INSTANCE.m116806a(sDUIFlightsSearchPreferencesData.getCabinClass().getRawValue());
        List<SDUIFlightsAdvancedFilterTypeEnum> advancedFilters = sDUIFlightsSearchPreferencesData.getAdvancedFilters();
        if (advancedFilters != null) {
            List<SDUIFlightsAdvancedFilterTypeEnum> list = advancedFilters;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(EnumC39100p.INSTANCE.m116801a(((SDUIFlightsAdvancedFilterTypeEnum) it.next()).getRawValue()));
            }
        } else {
            arrayList = null;
        }
        return new FlightsSearchPreferencesData(arrayList, airline, enumC39103qM116806a);
    }

    private static final ShoppingSearchCriteria map(SDUISecondaryFlightCriteriaData sDUISecondaryFlightCriteriaData) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        List<SelectionData> selections = sDUISecondaryFlightCriteriaData.getSelections();
        ArrayList arrayList5 = null;
        if (selections != null) {
            List<SelectionData> list = selections;
            ArrayList arrayList6 = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList6.add(map((SelectionData) it.next()));
            }
            arrayList = arrayList6;
        } else {
            arrayList = null;
        }
        List<BooleanData> booleans = sDUISecondaryFlightCriteriaData.getBooleans();
        if (booleans != null) {
            List<BooleanData> list2 = booleans;
            ArrayList arrayList7 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList7.add(map((BooleanData) it4.next()));
            }
            arrayList2 = arrayList7;
        } else {
            arrayList2 = null;
        }
        List<RangeData> ranges = sDUISecondaryFlightCriteriaData.getRanges();
        if (ranges != null) {
            List<RangeData> list3 = ranges;
            ArrayList arrayList8 = new ArrayList(C41064g.m123540y(list3, 10));
            Iterator<T> it5 = list3.iterator();
            while (it5.hasNext()) {
                arrayList8.add(map((RangeData) it5.next()));
            }
            arrayList3 = arrayList8;
        } else {
            arrayList3 = null;
        }
        List<CountData> counts = sDUISecondaryFlightCriteriaData.getCounts();
        if (counts != null) {
            List<CountData> list4 = counts;
            ArrayList arrayList9 = new ArrayList(C41064g.m123540y(list4, 10));
            Iterator<T> it6 = list4.iterator();
            while (it6.hasNext()) {
                arrayList9.add(map((CountData) it6.next()));
            }
            arrayList4 = arrayList9;
        } else {
            arrayList4 = null;
        }
        List<DateData> dates = sDUISecondaryFlightCriteriaData.getDates();
        if (dates != null) {
            List<DateData> list5 = dates;
            arrayList5 = new ArrayList(C41064g.m123540y(list5, 10));
            Iterator<T> it7 = list5.iterator();
            while (it7.hasNext()) {
                arrayList5.add(map((DateData) it7.next()));
            }
        }
        return new ShoppingSearchCriteria(arrayList2, arrayList4, arrayList5, arrayList3, arrayList);
    }

    private static final FlightsJourneyCriteriaData toSharedData(SDUIFlightsJourneyCriteriaData sDUIFlightsJourneyCriteriaData) {
        String origin = sDUIFlightsJourneyCriteriaData.getOrigin();
        String destination = sDUIFlightsJourneyCriteriaData.getDestination();
        SDUIDate arrivalDate = sDUIFlightsJourneyCriteriaData.getArrivalDate();
        za2.DateData dateData = arrivalDate != null ? SaveTripItemKt.toDateData(arrivalDate) : null;
        za2.DateData dateData2 = SaveTripItemKt.toDateData(sDUIFlightsJourneyCriteriaData.getDepartureDate());
        EnumC39042a.Companion companion = EnumC39042a.INSTANCE;
        SDUIAirportLocationTypeEnum originAirportLocationType = sDUIFlightsJourneyCriteriaData.getOriginAirportLocationType();
        EnumC39042a enumC39042aM116582a = companion.m116582a(originAirportLocationType != null ? originAirportLocationType.getRawValue() : null);
        SDUIAirportLocationTypeEnum destinationAirportLocationType = sDUIFlightsJourneyCriteriaData.getDestinationAirportLocationType();
        return new FlightsJourneyCriteriaData(dateData, dateData2, destination, companion.m116582a(destinationAirportLocationType != null ? destinationAirportLocationType.getRawValue() : null), origin, enumC39042aM116582a);
    }

    private static final TravelerDetailsData toSharedData(SDUITravelerDetailsData sDUITravelerDetailsData) {
        return new TravelerDetailsData(sDUITravelerDetailsData.getAge(), EnumC39067g0.INSTANCE.m116657a(sDUITravelerDetailsData.getType().getRawValue()));
    }

    private static final BooleanValue map(BooleanData booleanData) {
        return new BooleanValue(booleanData.getId(), booleanData.getValue());
    }

    private static final CountValue map(CountData countData) {
        return new CountValue(countData.getId(), countData.getValue());
    }

    private static final RangeValue map(RangeData rangeData) {
        return new RangeValue(rangeData.getId(), rangeData.getMin(), rangeData.getMax());
    }

    private static final SelectedValue map(SelectionData selectionData) {
        return new SelectedValue(selectionData.getId(), selectionData.getValue());
    }

    private static final DateValue map(DateData dateData) {
        return new DateValue(dateData.getId(), new DateFragment(dateData.getDay(), dateData.getMonth(), dateData.getYear()));
    }
}
