package com.expedia.bookings.data.flights;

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

/* compiled from: FlightSearchCriteriaExt.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0002\u0010\u0006\u001a\u0013\u0010\u0002\u001a\u00020\b*\u00020\u0007H\u0002¢\u0006\u0004\b\u0002\u0010\t\u001a\u0013\u0010\u0002\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\u0002\u0010\f\u001a\u0013\u0010\u0002\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u0002\u0010\u000f\u001a\u0013\u0010\u0002\u001a\u00020\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0002\u0010\u0012\u001a\u0013\u0010\u0002\u001a\u00020\u0014*\u00020\u0013H\u0002¢\u0006\u0004\b\u0002\u0010\u0015\u001a\u0013\u0010\u0002\u001a\u00020\u0017*\u00020\u0016H\u0002¢\u0006\u0004\b\u0002\u0010\u0018\u001a\u0013\u0010\u0002\u001a\u00020\u001a*\u00020\u0019H\u0002¢\u0006\u0004\b\u0002\u0010\u001b\u001a\u0013\u0010\u0002\u001a\u00020\u001d*\u00020\u001cH\u0002¢\u0006\u0004\b\u0002\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Ls30/w;", "Lmd0/uy0;", "map", "(Ls30/w;)Lmd0/uy0;", "Ls30/w$a;", "Lmd0/dw2;", "(Ls30/w$a;)Lmd0/dw2;", "Ls30/w$b;", "Lmd0/ge3;", "(Ls30/w$b;)Lmd0/ge3;", "Ls30/i0$a;", "Lmd0/j51;", "(Ls30/i0$a;)Lmd0/j51;", "Ls30/e0;", "Lmd0/v91;", "(Ls30/e0;)Lmd0/v91;", "Ll10/j2$a;", "Lmd0/fu;", "(Ll10/j2$a;)Lmd0/fu;", "Ll10/j2$b;", "Lmd0/vf2;", "(Ll10/j2$b;)Lmd0/vf2;", "Ll10/j2$c;", "Lmd0/qc0;", "(Ll10/j2$c;)Lmd0/qc0;", "Ll10/j2$d;", "Lmd0/i43;", "(Ll10/j2$d;)Lmd0/i43;", "Ll10/j2$e;", "Lmd0/t93;", "(Ll10/j2$e;)Lmd0/t93;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FlightSearchCriteriaExtKt {
    @NotNull
    public static final FlightSearchCriteriaInput map(@NotNull FlightSearchCriteria flightSearchCriteria) {
        Intrinsics.checkNotNullParameter(flightSearchCriteria, "<this>");
        PrimaryFlightCriteriaInput map = map(flightSearchCriteria.getPrimary());
        FlightSearchCriteria.Secondary secondary = flightSearchCriteria.getSecondary();
        return new FlightSearchCriteriaInput(map, new AbstractC46506w0.Present(secondary != null ? map(secondary) : null));
    }

    private static final PrimaryFlightCriteriaInput map(FlightSearchCriteria.Primary primary) {
        FlightsSearchPreferences flightsSearchPreferences;
        PrimaryFlightCriteria primaryFlightCriteria = primary.getPrimaryFlightCriteria();
        List<PrimaryFlightCriteria.JourneyCriteria> listM211421a = primaryFlightCriteria.m211421a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM211421a, 10));
        Iterator<T> it = listM211421a.iterator();
        while (it.hasNext()) {
            arrayList.add(map((PrimaryFlightCriteria.JourneyCriteria) it.next()));
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        PrimaryFlightCriteria.SearchPreferences searchPreferences = primaryFlightCriteria.getSearchPreferences();
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c((searchPreferences == null || (flightsSearchPreferences = searchPreferences.getFlightsSearchPreferences()) == null) ? null : map(flightsSearchPreferences));
        List<PrimaryFlightCriteria.Traveler> listM211423c = primaryFlightCriteria.m211423c();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM211423c, 10));
        for (PrimaryFlightCriteria.Traveler traveler : listM211423c) {
            arrayList2.add(new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146519c(traveler.getAge()), fp3.INSTANCE.m150109b(traveler.getType().getRawValue())));
        }
        return new PrimaryFlightCriteriaInput(arrayList, abstractC46506w0M146519c, arrayList2, ud1.INSTANCE.m159106c(primaryFlightCriteria.getTripType().getRawValue()));
    }

    private static final ShoppingSearchCriteriaInput map(FlightSearchCriteria.Secondary secondary) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ShoppingSearchCriteriaFragment shoppingSearchCriteriaFragment = secondary.getShoppingSearchCriteriaFragment();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        List<ShoppingSearchCriteriaFragment.Date> listM134456c = shoppingSearchCriteriaFragment.m134456c();
        ArrayList arrayList5 = null;
        if (listM134456c != null) {
            List<ShoppingSearchCriteriaFragment.Date> list = listM134456c;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(map((ShoppingSearchCriteriaFragment.Date) it.next()));
            }
        } else {
            arrayList = null;
        }
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(arrayList);
        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
        List<ShoppingSearchCriteriaFragment.Range> listM134457d = shoppingSearchCriteriaFragment.m134457d();
        if (listM134457d != null) {
            List<ShoppingSearchCriteriaFragment.Range> list2 = listM134457d;
            arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList2.add(map((ShoppingSearchCriteriaFragment.Range) it4.next()));
            }
        } else {
            arrayList2 = null;
        }
        AbstractC46506w0 abstractC46506w0M146519c2 = companion2.m146519c(arrayList2);
        AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
        List<ShoppingSearchCriteriaFragment.Count> listM134455b = shoppingSearchCriteriaFragment.m134455b();
        if (listM134455b != null) {
            List<ShoppingSearchCriteriaFragment.Count> list3 = listM134455b;
            arrayList3 = new ArrayList(C41064g.m123540y(list3, 10));
            Iterator<T> it5 = list3.iterator();
            while (it5.hasNext()) {
                arrayList3.add(map((ShoppingSearchCriteriaFragment.Count) it5.next()));
            }
        } else {
            arrayList3 = null;
        }
        AbstractC46506w0 abstractC46506w0M146519c3 = companion3.m146519c(arrayList3);
        AbstractC46506w0.Companion companion4 = AbstractC46506w0.INSTANCE;
        List<ShoppingSearchCriteriaFragment.Boolean> listM134454a = shoppingSearchCriteriaFragment.m134454a();
        if (listM134454a != null) {
            List<ShoppingSearchCriteriaFragment.Boolean> list4 = listM134454a;
            arrayList4 = new ArrayList(C41064g.m123540y(list4, 10));
            Iterator<T> it6 = list4.iterator();
            while (it6.hasNext()) {
                arrayList4.add(map((ShoppingSearchCriteriaFragment.Boolean) it6.next()));
            }
        } else {
            arrayList4 = null;
        }
        AbstractC46506w0 abstractC46506w0M146519c4 = companion4.m146519c(arrayList4);
        AbstractC46506w0.Companion companion5 = AbstractC46506w0.INSTANCE;
        List<ShoppingSearchCriteriaFragment.Selection> listM134458e = shoppingSearchCriteriaFragment.m134458e();
        if (listM134458e != null) {
            List<ShoppingSearchCriteriaFragment.Selection> list5 = listM134458e;
            arrayList5 = new ArrayList(C41064g.m123540y(list5, 10));
            Iterator<T> it7 = list5.iterator();
            while (it7.hasNext()) {
                arrayList5.add(map((ShoppingSearchCriteriaFragment.Selection) it7.next()));
            }
        }
        return new ShoppingSearchCriteriaInput(abstractC46506w0M146519c4, abstractC46506w0M146519c3, abstractC46506w0M146519c, abstractC46506w0M146519c2, companion5.m146519c(arrayList5));
    }

    private static final FlightsJourneyCriteriaInput map(PrimaryFlightCriteria.JourneyCriteria journeyCriteria) {
        FlightsJourneyCriteria flightsJourneyCriteria = journeyCriteria.getFlightsJourneyCriteria();
        String origin = flightsJourneyCriteria.getOrigin();
        String destination = flightsJourneyCriteria.getDestination();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        FlightsJourneyCriteria.ArrivalDate arrivalDate = flightsJourneyCriteria.getArrivalDate();
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(arrivalDate != null ? new DateInput(arrivalDate.getDay(), arrivalDate.getMonth(), arrivalDate.getYear()) : null);
        DateInput dateInput = new DateInput(flightsJourneyCriteria.getDepartureDate().getDay(), flightsJourneyCriteria.getDepartureDate().getMonth(), flightsJourneyCriteria.getDepartureDate().getYear());
        EnumC48645jk destinationAirportLocationType = flightsJourneyCriteria.getDestinationAirportLocationType();
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(destinationAirportLocationType != null ? EnumC48645jk.INSTANCE.m152201b(destinationAirportLocationType.getRawValue()) : null);
        EnumC48645jk originAirportLocationType = flightsJourneyCriteria.getOriginAirportLocationType();
        return new FlightsJourneyCriteriaInput(abstractC46506w0M146519c, dateInput, destination, abstractC46506w0M146519c2, null, origin, companion.m146519c(originAirportLocationType != null ? EnumC48645jk.INSTANCE.m152201b(originAirportLocationType.getRawValue()) : null), 16, null);
    }

    private static final FlightsSearchPreferencesInput map(FlightsSearchPreferences flightsSearchPreferences) {
        ArrayList arrayList;
        t11 t11VarM158329b = t11.INSTANCE.m158329b(flightsSearchPreferences.getCabinClass().getRawValue());
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        List<uz0> listM210933a = flightsSearchPreferences.m210933a();
        if (listM210933a != null) {
            List<uz0> list = listM210933a;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(uz0.INSTANCE.m159450b(((uz0) it.next()).getRawValue()));
            }
        } else {
            arrayList = null;
        }
        return new FlightsSearchPreferencesInput(companion.m146519c(arrayList), AbstractC46506w0.INSTANCE.m146519c(flightsSearchPreferences.getAirline()), t11VarM158329b);
    }

    private static final BooleanValueInput map(ShoppingSearchCriteriaFragment.Boolean r24) {
        BooleanValueFragment booleanValueFragment = r24.getBooleanValueFragment();
        return new BooleanValueInput(booleanValueFragment.getId(), booleanValueFragment.getValue());
    }

    private static final NumberValueInput map(ShoppingSearchCriteriaFragment.Count count) {
        NumberValueFragment numberValueFragment = count.getNumberValueFragment();
        return new NumberValueInput(numberValueFragment.getId(), numberValueFragment.getValue());
    }

    private static final DateValueInput map(ShoppingSearchCriteriaFragment.Date date) {
        DateValueFragment dateValueFragment = date.getDateValueFragment();
        return new DateValueInput(dateValueFragment.getId(), new DateInput(dateValueFragment.getValue().getDate().getDay(), dateValueFragment.getValue().getDate().getMonth(), dateValueFragment.getValue().getDate().getYear()));
    }

    private static final RangeValueInput map(ShoppingSearchCriteriaFragment.Range range) {
        RangeValueFragment rangeValueFragment = range.getRangeValueFragment();
        return new RangeValueInput(rangeValueFragment.getId(), rangeValueFragment.getMax(), rangeValueFragment.getMin());
    }

    private static final SelectedValueInput map(ShoppingSearchCriteriaFragment.Selection selection) {
        SelectedValueFragment selectedValueFragment = selection.getSelectedValueFragment();
        return new SelectedValueInput(selectedValueFragment.getId(), selectedValueFragment.getValue());
    }
}
