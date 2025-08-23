package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIDate;
import com.expedia.bookings.data.sdui.trips.SDUIAirportLocationTypeEnum;
import com.expedia.bookings.data.sdui.trips.SDUITripsSaveItemAttributes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l10.BooleanValueFragment;
import l10.DateValueFragment;
import l10.NumberValueFragment;
import l10.RangeValueFragment;
import l10.SelectedValueFragment;
import l10.ShoppingSearchCriteriaFragment;
import ma.AbstractC46506w0;
import md0.BooleanValueInput;
import md0.DateInput;
import md0.DateValueInput;
import md0.EnumC48645jk;
import md0.FlightSearchCriteriaInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchPreferencesInput;
import md0.NumberValueInput;
import md0.PrimaryFlightCriteriaInput;
import md0.RangeValueInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.TravelerDetailsInput;
import md0.fp3;
import md0.t11;
import md0.ud1;
import md0.uz0;
import org.jetbrains.annotations.NotNull;
import s30.FlightSearchCriteria;
import s30.FlightsJourneyCriteria;
import s30.FlightsSearchPreferences;
import s30.PrimaryFlightCriteria;
import s30.TripsOpenSaveToTripDrawerAction;
import s30.TripsSaveItemToTripAction;

/* compiled from: SDUIFlightSearchCriteriaData.kt */
@Metadata(m122959d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006\u001a\u0011\u0010\u0002\u001a\u00020\b*\u00020\u0007¢\u0006\u0004\b\u0002\u0010\t\u001a\u0011\u0010\u0002\u001a\u00020\u000b*\u00020\n¢\u0006\u0004\b\u0002\u0010\f\u001a\u0011\u0010\u0002\u001a\u00020\u000e*\u00020\r¢\u0006\u0004\b\u0002\u0010\u000f\u001a\u0011\u0010\u0012\u001a\u00020\u0011*\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0016\u001a\u00020\u0015*\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0011\u0010\u0016\u001a\u00020\u0015*\u00020\u0018¢\u0006\u0004\b\u0016\u0010\u0019\u001a\u0013\u0010\u0016\u001a\u00020\u0010*\u00020\u001aH\u0002¢\u0006\u0004\b\u0016\u0010\u001b\u001a\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010\u001e\u001a\u00020!*\u00020 H\u0002¢\u0006\u0004\b\u001e\u0010\"\u001a\u0013\u0010\u0016\u001a\u00020\u001c*\u00020#H\u0002¢\u0006\u0004\b\u0016\u0010$\u001a\u0013\u0010\u0016\u001a\u00020 *\u00020%H\u0002¢\u0006\u0004\b\u0016\u0010&\u001a\u0013\u0010\u0016\u001a\u00020\u0004*\u00020'H\u0002¢\u0006\u0004\b\u0016\u0010(\u001a\u0013\u0010\u0016\u001a\u00020\u0000*\u00020)H\u0002¢\u0006\u0004\b\u0016\u0010*\u001a\u0013\u0010\u0016\u001a\u00020\r*\u00020+H\u0002¢\u0006\u0004\b\u0016\u0010,\u001a\u0013\u0010\u0016\u001a\u00020\u0007*\u00020-H\u0002¢\u0006\u0004\b\u0016\u0010.\u001a\u0013\u0010\u0016\u001a\u00020\n*\u00020/H\u0002¢\u0006\u0004\b\u0016\u00100\u001a\u0013\u0010\u0016\u001a\u000202*\u000201H\u0002¢\u0006\u0004\b\u0016\u00103\u001a\u0013\u0010\u001e\u001a\u000204*\u000202H\u0002¢\u0006\u0004\b\u001e\u00105\u001a\u0013\u0010\u0016\u001a\u000207*\u000206H\u0002¢\u0006\u0004\b\u0016\u00108\u001a\u0013\u0010:\u001a\u000209*\u000207H\u0002¢\u0006\u0004\b:\u0010;\u001a\u0013\u0010>\u001a\u00020=*\u00020<H\u0002¢\u0006\u0004\b>\u0010?\u001a\u0013\u0010B\u001a\u00020A*\u00020@H\u0002¢\u0006\u0004\bB\u0010C¨\u0006D"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/CountData;", "Lmd0/vf2;", "toInput", "(Lcom/expedia/bookings/data/sdui/trips/CountData;)Lmd0/vf2;", "Lcom/expedia/bookings/data/sdui/trips/BooleanData;", "Lmd0/fu;", "(Lcom/expedia/bookings/data/sdui/trips/BooleanData;)Lmd0/fu;", "Lcom/expedia/bookings/data/sdui/trips/RangeData;", "Lmd0/i43;", "(Lcom/expedia/bookings/data/sdui/trips/RangeData;)Lmd0/i43;", "Lcom/expedia/bookings/data/sdui/trips/SelectionData;", "Lmd0/t93;", "(Lcom/expedia/bookings/data/sdui/trips/SelectionData;)Lmd0/t93;", "Lcom/expedia/bookings/data/sdui/trips/DateData;", "Lmd0/qc0;", "(Lcom/expedia/bookings/data/sdui/trips/DateData;)Lmd0/qc0;", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightSearchCriteriaData;", "Lmd0/uy0;", "toGraphType", "(Lcom/expedia/bookings/data/sdui/trips/SDUIFlightSearchCriteriaData;)Lmd0/uy0;", "Ls30/uh$h;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveFlightSearchAttributes;", "map", "(Ls30/uh$h;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveFlightSearchAttributes;", "Ls30/pk$h;", "(Ls30/pk$h;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes$TripsSaveFlightSearchAttributes;", "Ls30/w;", "(Ls30/w;)Lcom/expedia/bookings/data/sdui/trips/SDUIFlightSearchCriteriaData;", "Lcom/expedia/bookings/data/sdui/trips/SDUIPrimaryFlightCriteriaData;", "Lmd0/dw2;", "toCriteriaInput", "(Lcom/expedia/bookings/data/sdui/trips/SDUIPrimaryFlightCriteriaData;)Lmd0/dw2;", "Lcom/expedia/bookings/data/sdui/trips/SDUISecondaryFlightCriteriaData;", "Lmd0/ge3;", "(Lcom/expedia/bookings/data/sdui/trips/SDUISecondaryFlightCriteriaData;)Lmd0/ge3;", "Ls30/w$a;", "(Ls30/w$a;)Lcom/expedia/bookings/data/sdui/trips/SDUIPrimaryFlightCriteriaData;", "Ls30/w$b;", "(Ls30/w$b;)Lcom/expedia/bookings/data/sdui/trips/SDUISecondaryFlightCriteriaData;", "Ll10/j2$a;", "(Ll10/j2$a;)Lcom/expedia/bookings/data/sdui/trips/BooleanData;", "Ll10/j2$b;", "(Ll10/j2$b;)Lcom/expedia/bookings/data/sdui/trips/CountData;", "Ll10/j2$c;", "(Ll10/j2$c;)Lcom/expedia/bookings/data/sdui/trips/DateData;", "Ll10/j2$d;", "(Ll10/j2$d;)Lcom/expedia/bookings/data/sdui/trips/RangeData;", "Ll10/j2$e;", "(Ll10/j2$e;)Lcom/expedia/bookings/data/sdui/trips/SelectionData;", "Ls30/i0$a;", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsJourneyCriteriaData;", "(Ls30/i0$a;)Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsJourneyCriteriaData;", "Lmd0/j51;", "(Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsJourneyCriteriaData;)Lmd0/j51;", "Ls30/i0$b;", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsSearchPreferencesData;", "(Ls30/i0$b;)Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsSearchPreferencesData;", "Lmd0/v91;", "toPreferencesInput", "(Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsSearchPreferencesData;)Lmd0/v91;", "Lcom/expedia/bookings/data/sdui/trips/SDUITravelerDetailsData;", "Lmd0/dp3;", "toDetailInput", "(Lcom/expedia/bookings/data/sdui/trips/SDUITravelerDetailsData;)Lmd0/dp3;", "Lcom/expedia/bookings/data/sdui/SDUIDate;", "Lmd0/fc0;", "toDateInput", "(Lcom/expedia/bookings/data/sdui/SDUIDate;)Lmd0/fc0;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUIFlightSearchCriteriaDataKt {
    @NotNull
    public static final SDUITripsSaveItemAttributes.TripsSaveFlightSearchAttributes map(@NotNull TripsOpenSaveToTripDrawerAction.OnTripsSaveFlightSearchAttributes onTripsSaveFlightSearchAttributes) {
        Intrinsics.checkNotNullParameter(onTripsSaveFlightSearchAttributes, "<this>");
        return new SDUITripsSaveItemAttributes.TripsSaveFlightSearchAttributes(map(onTripsSaveFlightSearchAttributes.getSearchCriteria().getFlightSearchCriteria()));
    }

    private static final PrimaryFlightCriteriaInput toCriteriaInput(SDUIPrimaryFlightCriteriaData sDUIPrimaryFlightCriteriaData) {
        List<SDUIFlightsJourneyCriteriaData> journeyCriterias = sDUIPrimaryFlightCriteriaData.getJourneyCriterias();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(journeyCriterias, 10));
        Iterator<T> it = journeyCriterias.iterator();
        while (it.hasNext()) {
            arrayList.add(toCriteriaInput((SDUIFlightsJourneyCriteriaData) it.next()));
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        SDUIFlightsSearchPreferencesData searchPreferences = sDUIPrimaryFlightCriteriaData.getSearchPreferences();
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(searchPreferences != null ? toPreferencesInput(searchPreferences) : null);
        List<SDUITravelerDetailsData> travelers = sDUIPrimaryFlightCriteriaData.getTravelers();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(travelers, 10));
        Iterator<T> it4 = travelers.iterator();
        while (it4.hasNext()) {
            arrayList2.add(toDetailInput((SDUITravelerDetailsData) it4.next()));
        }
        return new PrimaryFlightCriteriaInput(arrayList, abstractC46506w0M146519c, arrayList2, ud1.INSTANCE.m159106c(sDUIPrimaryFlightCriteriaData.getTripType().getRawValue()));
    }

    private static final DateInput toDateInput(SDUIDate sDUIDate) {
        return new DateInput(sDUIDate.getDay(), sDUIDate.getMonth(), sDUIDate.getYear());
    }

    private static final TravelerDetailsInput toDetailInput(SDUITravelerDetailsData sDUITravelerDetailsData) {
        return new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146519c(sDUITravelerDetailsData.getAge()), fp3.INSTANCE.m150109b(sDUITravelerDetailsData.getType().getRawValue()));
    }

    @NotNull
    public static final FlightSearchCriteriaInput toGraphType(@NotNull SDUIFlightSearchCriteriaData sDUIFlightSearchCriteriaData) {
        Intrinsics.checkNotNullParameter(sDUIFlightSearchCriteriaData, "<this>");
        PrimaryFlightCriteriaInput criteriaInput = toCriteriaInput(sDUIFlightSearchCriteriaData.getPrimary());
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        SDUISecondaryFlightCriteriaData secondary = sDUIFlightSearchCriteriaData.getSecondary();
        return new FlightSearchCriteriaInput(criteriaInput, companion.m146519c(secondary != null ? toCriteriaInput(secondary) : null));
    }

    @NotNull
    public static final NumberValueInput toInput(@NotNull CountData countData) {
        Intrinsics.checkNotNullParameter(countData, "<this>");
        return new NumberValueInput(countData.getId(), countData.getValue());
    }

    private static final FlightsSearchPreferencesInput toPreferencesInput(SDUIFlightsSearchPreferencesData sDUIFlightsSearchPreferencesData) {
        ArrayList arrayList;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(sDUIFlightsSearchPreferencesData.getAirline());
        t11 t11VarM158329b = t11.INSTANCE.m158329b(sDUIFlightsSearchPreferencesData.getCabinClass().getRawValue());
        List<SDUIFlightsAdvancedFilterTypeEnum> advancedFilters = sDUIFlightsSearchPreferencesData.getAdvancedFilters();
        if (advancedFilters != null) {
            List<SDUIFlightsAdvancedFilterTypeEnum> list = advancedFilters;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(uz0.INSTANCE.m159450b(((SDUIFlightsAdvancedFilterTypeEnum) it.next()).getRawValue()));
            }
        } else {
            arrayList = null;
        }
        return new FlightsSearchPreferencesInput(companion.m146519c(arrayList), abstractC46506w0M146519c, t11VarM158329b);
    }

    @NotNull
    public static final BooleanValueInput toInput(@NotNull BooleanData booleanData) {
        Intrinsics.checkNotNullParameter(booleanData, "<this>");
        return new BooleanValueInput(booleanData.getId(), booleanData.getValue());
    }

    @NotNull
    public static final RangeValueInput toInput(@NotNull RangeData rangeData) {
        Intrinsics.checkNotNullParameter(rangeData, "<this>");
        return new RangeValueInput(rangeData.getId(), rangeData.getMax(), rangeData.getMin());
    }

    @NotNull
    public static final SDUITripsSaveItemAttributes.TripsSaveFlightSearchAttributes map(@NotNull TripsSaveItemToTripAction.OnTripsSaveFlightSearchAttributes onTripsSaveFlightSearchAttributes) {
        Intrinsics.checkNotNullParameter(onTripsSaveFlightSearchAttributes, "<this>");
        return new SDUITripsSaveItemAttributes.TripsSaveFlightSearchAttributes(map(onTripsSaveFlightSearchAttributes.getSearchCriteria().getFlightSearchCriteria()));
    }

    @NotNull
    public static final SelectedValueInput toInput(@NotNull SelectionData selectionData) {
        Intrinsics.checkNotNullParameter(selectionData, "<this>");
        return new SelectedValueInput(selectionData.getId(), selectionData.getValue());
    }

    @NotNull
    public static final DateValueInput toInput(@NotNull DateData dateData) {
        Intrinsics.checkNotNullParameter(dateData, "<this>");
        return new DateValueInput(dateData.getId(), new DateInput(dateData.getDay(), dateData.getMonth(), dateData.getYear()));
    }

    private static final SDUIFlightSearchCriteriaData map(FlightSearchCriteria flightSearchCriteria) {
        SDUIPrimaryFlightCriteriaData map = map(flightSearchCriteria.getPrimary());
        FlightSearchCriteria.Secondary secondary = flightSearchCriteria.getSecondary();
        return new SDUIFlightSearchCriteriaData(map, secondary != null ? map(secondary) : null);
    }

    private static final SDUIPrimaryFlightCriteriaData map(FlightSearchCriteria.Primary primary) {
        PrimaryFlightCriteria primaryFlightCriteria = primary.getPrimaryFlightCriteria();
        List<PrimaryFlightCriteria.JourneyCriteria> listM211421a = primaryFlightCriteria.m211421a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM211421a, 10));
        Iterator<T> it = listM211421a.iterator();
        while (it.hasNext()) {
            arrayList.add(map((PrimaryFlightCriteria.JourneyCriteria) it.next()));
        }
        PrimaryFlightCriteria.SearchPreferences searchPreferences = primaryFlightCriteria.getSearchPreferences();
        SDUIFlightsSearchPreferencesData map = searchPreferences != null ? map(searchPreferences) : null;
        List<PrimaryFlightCriteria.Traveler> listM211423c = primaryFlightCriteria.m211423c();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM211423c, 10));
        for (PrimaryFlightCriteria.Traveler traveler : listM211423c) {
            arrayList2.add(new SDUITravelerDetailsData(traveler.getAge(), SDUITravelerDetailsTypeEnum.INSTANCE.safeValueOf(traveler.getType().getRawValue())));
        }
        return new SDUIPrimaryFlightCriteriaData(arrayList, map, arrayList2, SDUIFlightsTripTypeEnum.INSTANCE.safeValueOf(primaryFlightCriteria.getTripType().getRawValue()));
    }

    private static final ShoppingSearchCriteriaInput toCriteriaInput(SDUISecondaryFlightCriteriaData sDUISecondaryFlightCriteriaData) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        List<SelectionData> selections = sDUISecondaryFlightCriteriaData.getSelections();
        ArrayList arrayList5 = null;
        if (selections != null) {
            List<SelectionData> list = selections;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(toInput((SelectionData) it.next()));
            }
        } else {
            arrayList = null;
        }
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(arrayList);
        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
        List<BooleanData> booleans = sDUISecondaryFlightCriteriaData.getBooleans();
        if (booleans != null) {
            List<BooleanData> list2 = booleans;
            arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList2.add(toInput((BooleanData) it4.next()));
            }
        } else {
            arrayList2 = null;
        }
        AbstractC46506w0 abstractC46506w0M146519c2 = companion2.m146519c(arrayList2);
        AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
        List<CountData> counts = sDUISecondaryFlightCriteriaData.getCounts();
        if (counts != null) {
            List<CountData> list3 = counts;
            arrayList3 = new ArrayList(C41064g.m123540y(list3, 10));
            Iterator<T> it5 = list3.iterator();
            while (it5.hasNext()) {
                arrayList3.add(toInput((CountData) it5.next()));
            }
        } else {
            arrayList3 = null;
        }
        AbstractC46506w0 abstractC46506w0M146519c3 = companion3.m146519c(arrayList3);
        AbstractC46506w0.Companion companion4 = AbstractC46506w0.INSTANCE;
        List<RangeData> ranges = sDUISecondaryFlightCriteriaData.getRanges();
        if (ranges != null) {
            List<RangeData> list4 = ranges;
            arrayList4 = new ArrayList(C41064g.m123540y(list4, 10));
            Iterator<T> it6 = list4.iterator();
            while (it6.hasNext()) {
                arrayList4.add(toInput((RangeData) it6.next()));
            }
        } else {
            arrayList4 = null;
        }
        AbstractC46506w0 abstractC46506w0M146519c4 = companion4.m146519c(arrayList4);
        AbstractC46506w0.Companion companion5 = AbstractC46506w0.INSTANCE;
        List<DateData> dates = sDUISecondaryFlightCriteriaData.getDates();
        if (dates != null) {
            List<DateData> list5 = dates;
            arrayList5 = new ArrayList(C41064g.m123540y(list5, 10));
            Iterator<T> it7 = list5.iterator();
            while (it7.hasNext()) {
                arrayList5.add(toInput((DateData) it7.next()));
            }
        }
        return new ShoppingSearchCriteriaInput(abstractC46506w0M146519c2, abstractC46506w0M146519c3, companion5.m146519c(arrayList5), abstractC46506w0M146519c4, abstractC46506w0M146519c);
    }

    private static final SDUISecondaryFlightCriteriaData map(FlightSearchCriteria.Secondary secondary) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ShoppingSearchCriteriaFragment shoppingSearchCriteriaFragment = secondary.getShoppingSearchCriteriaFragment();
        List<ShoppingSearchCriteriaFragment.Date> listM134456c = shoppingSearchCriteriaFragment.m134456c();
        ArrayList arrayList5 = null;
        if (listM134456c != null) {
            List<ShoppingSearchCriteriaFragment.Date> list = listM134456c;
            ArrayList arrayList6 = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList6.add(map((ShoppingSearchCriteriaFragment.Date) it.next()));
            }
            arrayList = arrayList6;
        } else {
            arrayList = null;
        }
        List<ShoppingSearchCriteriaFragment.Range> listM134457d = shoppingSearchCriteriaFragment.m134457d();
        if (listM134457d != null) {
            List<ShoppingSearchCriteriaFragment.Range> list2 = listM134457d;
            ArrayList arrayList7 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList7.add(map((ShoppingSearchCriteriaFragment.Range) it4.next()));
            }
            arrayList2 = arrayList7;
        } else {
            arrayList2 = null;
        }
        List<ShoppingSearchCriteriaFragment.Count> listM134455b = shoppingSearchCriteriaFragment.m134455b();
        if (listM134455b != null) {
            List<ShoppingSearchCriteriaFragment.Count> list3 = listM134455b;
            ArrayList arrayList8 = new ArrayList(C41064g.m123540y(list3, 10));
            Iterator<T> it5 = list3.iterator();
            while (it5.hasNext()) {
                arrayList8.add(map((ShoppingSearchCriteriaFragment.Count) it5.next()));
            }
            arrayList3 = arrayList8;
        } else {
            arrayList3 = null;
        }
        List<ShoppingSearchCriteriaFragment.Boolean> listM134454a = shoppingSearchCriteriaFragment.m134454a();
        if (listM134454a != null) {
            List<ShoppingSearchCriteriaFragment.Boolean> list4 = listM134454a;
            ArrayList arrayList9 = new ArrayList(C41064g.m123540y(list4, 10));
            Iterator<T> it6 = list4.iterator();
            while (it6.hasNext()) {
                arrayList9.add(map((ShoppingSearchCriteriaFragment.Boolean) it6.next()));
            }
            arrayList4 = arrayList9;
        } else {
            arrayList4 = null;
        }
        List<ShoppingSearchCriteriaFragment.Selection> listM134458e = shoppingSearchCriteriaFragment.m134458e();
        if (listM134458e != null) {
            List<ShoppingSearchCriteriaFragment.Selection> list5 = listM134458e;
            arrayList5 = new ArrayList(C41064g.m123540y(list5, 10));
            Iterator<T> it7 = list5.iterator();
            while (it7.hasNext()) {
                arrayList5.add(map((ShoppingSearchCriteriaFragment.Selection) it7.next()));
            }
        }
        return new SDUISecondaryFlightCriteriaData(arrayList4, arrayList3, arrayList, arrayList2, arrayList5);
    }

    private static final FlightsJourneyCriteriaInput toCriteriaInput(SDUIFlightsJourneyCriteriaData sDUIFlightsJourneyCriteriaData) {
        String rawValue;
        String rawValue2;
        String origin = sDUIFlightsJourneyCriteriaData.getOrigin();
        String destination = sDUIFlightsJourneyCriteriaData.getDestination();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.a aVarM146517a = companion.m146517a();
        DateInput dateInput = toDateInput(sDUIFlightsJourneyCriteriaData.getDepartureDate());
        SDUIDate arrivalDate = sDUIFlightsJourneyCriteriaData.getArrivalDate();
        EnumC48645jk enumC48645jkM152201b = null;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(arrivalDate != null ? toDateInput(arrivalDate) : null);
        SDUIAirportLocationTypeEnum originAirportLocationType = sDUIFlightsJourneyCriteriaData.getOriginAirportLocationType();
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c((originAirportLocationType == null || (rawValue2 = originAirportLocationType.getRawValue()) == null) ? null : EnumC48645jk.INSTANCE.m152201b(rawValue2));
        SDUIAirportLocationTypeEnum destinationAirportLocationType = sDUIFlightsJourneyCriteriaData.getDestinationAirportLocationType();
        if (destinationAirportLocationType != null && (rawValue = destinationAirportLocationType.getRawValue()) != null) {
            enumC48645jkM152201b = EnumC48645jk.INSTANCE.m152201b(rawValue);
        }
        return new FlightsJourneyCriteriaInput(abstractC46506w0M146519c, dateInput, destination, companion.m146519c(enumC48645jkM152201b), aVarM146517a, origin, abstractC46506w0M146519c2);
    }

    private static final BooleanData map(ShoppingSearchCriteriaFragment.Boolean r24) {
        BooleanValueFragment booleanValueFragment = r24.getBooleanValueFragment();
        return new BooleanData(booleanValueFragment.getId(), booleanValueFragment.getValue());
    }

    private static final CountData map(ShoppingSearchCriteriaFragment.Count count) {
        NumberValueFragment numberValueFragment = count.getNumberValueFragment();
        return new CountData(numberValueFragment.getId(), numberValueFragment.getValue());
    }

    private static final DateData map(ShoppingSearchCriteriaFragment.Date date) {
        DateValueFragment dateValueFragment = date.getDateValueFragment();
        return new DateData(dateValueFragment.getId(), dateValueFragment.getValue().getDate().getDay(), dateValueFragment.getValue().getDate().getMonth(), dateValueFragment.getValue().getDate().getYear());
    }

    private static final RangeData map(ShoppingSearchCriteriaFragment.Range range) {
        RangeValueFragment rangeValueFragment = range.getRangeValueFragment();
        return new RangeData(rangeValueFragment.getId(), rangeValueFragment.getMax(), rangeValueFragment.getMin());
    }

    private static final SelectionData map(ShoppingSearchCriteriaFragment.Selection selection) {
        SelectedValueFragment selectedValueFragment = selection.getSelectedValueFragment();
        return new SelectionData(selectedValueFragment.getId(), selectedValueFragment.getValue());
    }

    private static final SDUIFlightsJourneyCriteriaData map(PrimaryFlightCriteria.JourneyCriteria journeyCriteria) {
        FlightsJourneyCriteria flightsJourneyCriteria = journeyCriteria.getFlightsJourneyCriteria();
        String origin = flightsJourneyCriteria.getOrigin();
        String destination = flightsJourneyCriteria.getDestination();
        FlightsJourneyCriteria.ArrivalDate arrivalDate = flightsJourneyCriteria.getArrivalDate();
        SDUIDate sDUIDate = arrivalDate != null ? new SDUIDate(arrivalDate.getDay(), arrivalDate.getMonth(), arrivalDate.getYear()) : null;
        SDUIDate sDUIDate2 = new SDUIDate(flightsJourneyCriteria.getDepartureDate().getDay(), flightsJourneyCriteria.getDepartureDate().getMonth(), flightsJourneyCriteria.getDepartureDate().getYear());
        SDUIAirportLocationTypeEnum.Companion companion = SDUIAirportLocationTypeEnum.INSTANCE;
        EnumC48645jk destinationAirportLocationType = flightsJourneyCriteria.getDestinationAirportLocationType();
        SDUIAirportLocationTypeEnum sDUIAirportLocationTypeEnumSafeValueOf = companion.safeValueOf(destinationAirportLocationType != null ? destinationAirportLocationType.getRawValue() : null);
        EnumC48645jk originAirportLocationType = flightsJourneyCriteria.getOriginAirportLocationType();
        return new SDUIFlightsJourneyCriteriaData(origin, destination, sDUIDate, sDUIDate2, companion.safeValueOf(originAirportLocationType != null ? originAirportLocationType.getRawValue() : null), sDUIAirportLocationTypeEnumSafeValueOf);
    }

    private static final SDUIFlightsSearchPreferencesData map(PrimaryFlightCriteria.SearchPreferences searchPreferences) {
        ArrayList arrayList;
        FlightsSearchPreferences flightsSearchPreferences = searchPreferences.getFlightsSearchPreferences();
        String airline = flightsSearchPreferences.getAirline();
        SDUIFlightsCabinClassEnum sDUIFlightsCabinClassEnumSafeValueOf = SDUIFlightsCabinClassEnum.INSTANCE.safeValueOf(flightsSearchPreferences.getCabinClass().getRawValue());
        List<uz0> listM210933a = flightsSearchPreferences.m210933a();
        if (listM210933a != null) {
            List<uz0> list = listM210933a;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(SDUIFlightsAdvancedFilterTypeEnum.INSTANCE.safeValueOf(((uz0) it.next()).getRawValue()));
            }
        } else {
            arrayList = null;
        }
        return new SDUIFlightsSearchPreferencesData(airline, sDUIFlightsCabinClassEnumSafeValueOf, arrayList);
    }
}
