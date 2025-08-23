package eb2;

import cb2.TripsRoomData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kb2.AbstractC39099o1;
import kb2.BooleanValue;
import kb2.C39058e;
import kb2.C39124x;
import kb2.CountValue;
import kb2.DateFragment;
import kb2.DateValue;
import kb2.EnumC39042a;
import kb2.EnumC39067g0;
import kb2.EnumC39100p;
import kb2.EnumC39103q;
import kb2.EnumC39112t;
import kb2.EnumC39121w;
import kb2.FlightSearchCriteriaData;
import kb2.FlightsJourneyCriteriaData;
import kb2.FlightsSearchPreferencesData;
import kb2.PrimaryFlightCriteriaData;
import kb2.RangeValue;
import kb2.SelectedValue;
import kb2.ShoppingSearchCriteria;
import kb2.TravelerDetailsData;
import kb2.TripItem;
import kb2.TripsSubscriptionAttributesData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import l10.ShoppingSearchCriteriaFragment;
import md0.EnumC48645jk;
import md0.uz0;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import s30.FlightSearchCriteria;
import s30.FlightsJourneyCriteria;
import s30.FlightsSearchPreferences;
import s30.PrimaryFlightCriteria;
import s30.TripsSaveCarOfferAttributes;
import s30.TripsSaveItemToTripAction;
import s30.TripsSavePackageAttributes;
import za2.DateData;
import za2.DateRangeData;

/* compiled from: SaveItemToTripAction.kt */
@Metadata(m122959d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u00020\u0011*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010!\u001a\u00020 *\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0013\u0010%\u001a\u00020$*\u00020#H\u0000¢\u0006\u0004\b%\u0010&\u001a\u0013\u0010)\u001a\u00020(*\u00020'H\u0000¢\u0006\u0004\b)\u0010*\u001a\u0013\u0010-\u001a\u00020,*\u00020+H\u0002¢\u0006\u0004\b-\u0010.\u001a\u0013\u00101\u001a\u000200*\u00020/H\u0002¢\u0006\u0004\b1\u00102¨\u00063"}, m122960d2 = {"Ls30/pk$k;", "Leb2/l0;", "b", "(Ls30/pk$k;)Leb2/l0;", "Ls30/pk$p;", "Lkb2/h0;", "h", "(Ls30/pk$p;)Lkb2/h0;", "Ls30/pk$b;", "Lkb2/o1;", "i", "(Ls30/pk$b;)Lkb2/o1;", "Ls30/pk$e;", "Lza2/h;", "m", "(Ls30/pk$e;)Lza2/h;", "Ls30/pk$c;", "Lza2/f;", "k", "(Ls30/pk$c;)Lza2/f;", "Ls30/pk$d;", "l", "(Ls30/pk$d;)Lza2/f;", "Ls30/pk$j;", "Lcb2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/pk$j;)Lcb2/a;", "Ls30/pk$n;", "Lkb2/c2;", "j", "(Ls30/pk$n;)Lkb2/c2;", "Ls30/pk$l;", "Lkb2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ls30/pk$l;)Lkb2/n;", "Ll10/j2;", "Lkb2/d0;", "g", "(Ll10/j2;)Lkb2/d0;", "Ls30/i0;", "Lkb2/y;", PhoneLaunchActivity.TAG, "(Ls30/i0;)Lkb2/y;", "Ls30/a0;", "Lkb2/r;", "d", "(Ls30/a0;)Lkb2/r;", "Ls30/e0;", "Lkb2/s;", "e", "(Ls30/e0;)Lkb2/s;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eb2.m */
/* loaded from: classes19.dex */
public final class C24453m {
    /* renamed from: a */
    public static final TripsRoomData m72229a(TripsSaveItemToTripAction.RoomConfiguration roomConfiguration) {
        return new TripsRoomData(roomConfiguration.m212140a(), roomConfiguration.getNumberOfAdults());
    }

    @NotNull
    /* renamed from: b */
    public static final TripsPlan m72230b(@NotNull TripsSaveItemToTripAction.SaveItemInput saveItemInput) {
        Intrinsics.checkNotNullParameter(saveItemInput, "<this>");
        TripsSaveItemToTripAction.Attributes attributes = saveItemInput.getAttributes();
        AbstractC39099o1 abstractC39099o1M72237i = attributes != null ? m72237i(attributes) : null;
        String itemId = saveItemInput.getItemId();
        zl2 pageLocation = saveItemInput.getPageLocation();
        EnumC39121w enumC39121wM116886a = pageLocation != null ? C39124x.m116886a(pageLocation) : null;
        TripsSaveItemToTripAction.SubscriptionAttributes subscriptionAttributes = saveItemInput.getSubscriptionAttributes();
        TripsSubscriptionAttributesData tripsSubscriptionAttributesDataM72238j = subscriptionAttributes != null ? m72238j(subscriptionAttributes) : null;
        TripsSaveItemToTripAction.TripItem tripItem = saveItemInput.getTripItem();
        return new TripsPlan(abstractC39099o1M72237i, itemId, enumC39121wM116886a, tripsSubscriptionAttributesDataM72238j, tripItem != null ? m72236h(tripItem) : null);
    }

    /* renamed from: c */
    public static final FlightSearchCriteriaData m72231c(TripsSaveItemToTripAction.SearchCriteria searchCriteria) {
        ShoppingSearchCriteriaFragment shoppingSearchCriteriaFragment;
        PrimaryFlightCriteriaData primaryFlightCriteriaDataM72234f = m72234f(searchCriteria.getFlightSearchCriteria().getPrimary().getPrimaryFlightCriteria());
        FlightSearchCriteria.Secondary secondary = searchCriteria.getFlightSearchCriteria().getSecondary();
        return new FlightSearchCriteriaData(primaryFlightCriteriaDataM72234f, (secondary == null || (shoppingSearchCriteriaFragment = secondary.getShoppingSearchCriteriaFragment()) == null) ? null : m72235g(shoppingSearchCriteriaFragment));
    }

    /* renamed from: d */
    public static final FlightsJourneyCriteriaData m72232d(FlightsJourneyCriteria flightsJourneyCriteria) {
        FlightsJourneyCriteria.ArrivalDate arrivalDate = flightsJourneyCriteria.getArrivalDate();
        DateData dateData = arrivalDate != null ? new DateData(arrivalDate.getDay(), arrivalDate.getMonth(), arrivalDate.getYear()) : null;
        DateData dateData2 = new DateData(flightsJourneyCriteria.getDepartureDate().getDay(), flightsJourneyCriteria.getDepartureDate().getMonth(), flightsJourneyCriteria.getDepartureDate().getYear());
        String destination = flightsJourneyCriteria.getDestination();
        EnumC39042a.Companion companion = EnumC39042a.INSTANCE;
        EnumC48645jk destinationAirportLocationType = flightsJourneyCriteria.getDestinationAirportLocationType();
        EnumC39042a enumC39042aM116582a = companion.m116582a(destinationAirportLocationType != null ? destinationAirportLocationType.getRawValue() : null);
        String origin = flightsJourneyCriteria.getOrigin();
        EnumC48645jk originAirportLocationType = flightsJourneyCriteria.getOriginAirportLocationType();
        return new FlightsJourneyCriteriaData(dateData, dateData2, destination, enumC39042aM116582a, origin, companion.m116582a(originAirportLocationType != null ? originAirportLocationType.getRawValue() : null));
    }

    /* renamed from: e */
    public static final FlightsSearchPreferencesData m72233e(FlightsSearchPreferences flightsSearchPreferences) {
        ArrayList arrayList;
        List<uz0> listM210933a = flightsSearchPreferences.m210933a();
        if (listM210933a != null) {
            List<uz0> list = listM210933a;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(EnumC39100p.INSTANCE.m116801a(((uz0) it.next()).getRawValue()));
            }
        } else {
            arrayList = null;
        }
        return new FlightsSearchPreferencesData(arrayList, flightsSearchPreferences.getAirline(), EnumC39103q.INSTANCE.m116806a(flightsSearchPreferences.getCabinClass().getRawValue()));
    }

    @NotNull
    /* renamed from: f */
    public static final PrimaryFlightCriteriaData m72234f(@NotNull PrimaryFlightCriteria primaryFlightCriteria) {
        FlightsSearchPreferences flightsSearchPreferences;
        Intrinsics.checkNotNullParameter(primaryFlightCriteria, "<this>");
        List<PrimaryFlightCriteria.JourneyCriteria> listM211421a = primaryFlightCriteria.m211421a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM211421a, 10));
        Iterator<T> it = listM211421a.iterator();
        while (it.hasNext()) {
            arrayList.add(m72232d(((PrimaryFlightCriteria.JourneyCriteria) it.next()).getFlightsJourneyCriteria()));
        }
        PrimaryFlightCriteria.SearchPreferences searchPreferences = primaryFlightCriteria.getSearchPreferences();
        FlightsSearchPreferencesData flightsSearchPreferencesDataM72233e = (searchPreferences == null || (flightsSearchPreferences = searchPreferences.getFlightsSearchPreferences()) == null) ? null : m72233e(flightsSearchPreferences);
        List<PrimaryFlightCriteria.Traveler> listM211423c = primaryFlightCriteria.m211423c();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM211423c, 10));
        for (PrimaryFlightCriteria.Traveler traveler : listM211423c) {
            arrayList2.add(new TravelerDetailsData(traveler.getAge(), EnumC39067g0.INSTANCE.m116657a(traveler.getType().getRawValue())));
        }
        return new PrimaryFlightCriteriaData(arrayList, flightsSearchPreferencesDataM72233e, arrayList2, EnumC39112t.INSTANCE.m116863a(primaryFlightCriteria.getTripType().getRawValue()));
    }

    @NotNull
    /* renamed from: g */
    public static final ShoppingSearchCriteria m72235g(@NotNull ShoppingSearchCriteriaFragment shoppingSearchCriteriaFragment) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Intrinsics.checkNotNullParameter(shoppingSearchCriteriaFragment, "<this>");
        List<ShoppingSearchCriteriaFragment.Boolean> listM134454a = shoppingSearchCriteriaFragment.m134454a();
        ArrayList arrayList5 = null;
        if (listM134454a != null) {
            List<ShoppingSearchCriteriaFragment.Boolean> list = listM134454a;
            ArrayList arrayList6 = new ArrayList(C41064g.m123540y(list, 10));
            for (ShoppingSearchCriteriaFragment.Boolean r44 : list) {
                arrayList6.add(new BooleanValue(r44.getBooleanValueFragment().getId(), r44.getBooleanValueFragment().getValue()));
            }
            arrayList = arrayList6;
        } else {
            arrayList = null;
        }
        List<ShoppingSearchCriteriaFragment.Count> listM134455b = shoppingSearchCriteriaFragment.m134455b();
        if (listM134455b != null) {
            List<ShoppingSearchCriteriaFragment.Count> list2 = listM134455b;
            ArrayList arrayList7 = new ArrayList(C41064g.m123540y(list2, 10));
            for (ShoppingSearchCriteriaFragment.Count count : list2) {
                arrayList7.add(new CountValue(count.getNumberValueFragment().getId(), count.getNumberValueFragment().getValue()));
            }
            arrayList2 = arrayList7;
        } else {
            arrayList2 = null;
        }
        List<ShoppingSearchCriteriaFragment.Date> listM134456c = shoppingSearchCriteriaFragment.m134456c();
        if (listM134456c != null) {
            List<ShoppingSearchCriteriaFragment.Date> list3 = listM134456c;
            ArrayList arrayList8 = new ArrayList(C41064g.m123540y(list3, 10));
            for (ShoppingSearchCriteriaFragment.Date date : list3) {
                arrayList8.add(new DateValue(date.getDateValueFragment().getId(), new DateFragment(date.getDateValueFragment().getValue().getDate().getDay(), date.getDateValueFragment().getValue().getDate().getMonth(), date.getDateValueFragment().getValue().getDate().getYear())));
            }
            arrayList3 = arrayList8;
        } else {
            arrayList3 = null;
        }
        List<ShoppingSearchCriteriaFragment.Range> listM134457d = shoppingSearchCriteriaFragment.m134457d();
        if (listM134457d != null) {
            List<ShoppingSearchCriteriaFragment.Range> list4 = listM134457d;
            ArrayList arrayList9 = new ArrayList(C41064g.m123540y(list4, 10));
            for (ShoppingSearchCriteriaFragment.Range range : list4) {
                arrayList9.add(new RangeValue(range.getRangeValueFragment().getId(), range.getRangeValueFragment().getMin(), range.getRangeValueFragment().getMax()));
            }
            arrayList4 = arrayList9;
        } else {
            arrayList4 = null;
        }
        List<ShoppingSearchCriteriaFragment.Selection> listM134458e = shoppingSearchCriteriaFragment.m134458e();
        if (listM134458e != null) {
            List<ShoppingSearchCriteriaFragment.Selection> list5 = listM134458e;
            arrayList5 = new ArrayList(C41064g.m123540y(list5, 10));
            for (ShoppingSearchCriteriaFragment.Selection selection : list5) {
                arrayList5.add(new SelectedValue(selection.getSelectedValueFragment().getId(), selection.getSelectedValueFragment().getValue()));
            }
        }
        return new ShoppingSearchCriteria(arrayList, arrayList2, arrayList3, arrayList4, arrayList5);
    }

    /* renamed from: h */
    public static final TripItem m72236h(TripsSaveItemToTripAction.TripItem tripItem) {
        return new TripItem(null, tripItem.getTripItemId(), tripItem.getTripViewId());
    }

    /* renamed from: i */
    public static final AbstractC39099o1 m72237i(TripsSaveItemToTripAction.Attributes attributes) {
        TripsSavePackageAttributes tripsSavePackageAttributes;
        ArrayList arrayList = null;
        if (attributes.getOnTripsSaveStayAttributes() != null) {
            TripsSaveItemToTripAction.OnTripsSaveStayAttributes onTripsSaveStayAttributes = attributes.getOnTripsSaveStayAttributes();
            Intrinsics.m123812g(onTripsSaveStayAttributes);
            TripsSaveItemToTripAction.CheckInDate checkInDate = onTripsSaveStayAttributes.getCheckInDate();
            DateData dateDataM72239k = checkInDate != null ? m72239k(checkInDate) : null;
            TripsSaveItemToTripAction.CheckoutDate checkoutDate = onTripsSaveStayAttributes.getCheckoutDate();
            DateData dateDataM72240l = checkoutDate != null ? m72240l(checkoutDate) : null;
            String regionId = onTripsSaveStayAttributes.getRegionId();
            List<TripsSaveItemToTripAction.RoomConfiguration> listM212139d = onTripsSaveStayAttributes.m212139d();
            if (listM212139d != null) {
                List<TripsSaveItemToTripAction.RoomConfiguration> list = listM212139d;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(m72229a((TripsSaveItemToTripAction.RoomConfiguration) it.next()));
                }
            }
            return new AbstractC39099o1.StayAttributes(dateDataM72239k, dateDataM72240l, regionId, arrayList);
        }
        if (attributes.getOnTripsSaveActivityAttributes() != null) {
            TripsSaveItemToTripAction.OnTripsSaveActivityAttributes onTripsSaveActivityAttributes = attributes.getOnTripsSaveActivityAttributes();
            Intrinsics.m123812g(onTripsSaveActivityAttributes);
            TripsSaveItemToTripAction.DateRange dateRange = onTripsSaveActivityAttributes.getDateRange();
            return new AbstractC39099o1.ActivityAttributes(dateRange != null ? m72241m(dateRange) : null, onTripsSaveActivityAttributes.getRegionId());
        }
        if (attributes.getOnTripsSaveFlightSearchAttributes() != null) {
            TripsSaveItemToTripAction.OnTripsSaveFlightSearchAttributes onTripsSaveFlightSearchAttributes = attributes.getOnTripsSaveFlightSearchAttributes();
            Intrinsics.m123812g(onTripsSaveFlightSearchAttributes);
            return new AbstractC39099o1.FlightSearchAttributes(m72231c(onTripsSaveFlightSearchAttributes.getSearchCriteria()));
        }
        if (attributes.getTripsSaveCarOfferAttributes() == null) {
            if (attributes.getTripsSavePackageAttributes() == null || (tripsSavePackageAttributes = attributes.getTripsSavePackageAttributes()) == null) {
                return null;
            }
            return new AbstractC39099o1.SavePackageAttributes(tripsSavePackageAttributes.getPackageOfferId(), tripsSavePackageAttributes.getSessionId());
        }
        TripsSaveCarOfferAttributes tripsSaveCarOfferAttributes = attributes.getTripsSaveCarOfferAttributes();
        if (tripsSaveCarOfferAttributes == null) {
            return null;
        }
        return new AbstractC39099o1.SaveCarOfferAttributes(tripsSaveCarOfferAttributes.getCategoryCode(), tripsSaveCarOfferAttributes.getFuelAcCode(), tripsSaveCarOfferAttributes.getOfferToken(), C39058e.m116628b(tripsSaveCarOfferAttributes.getSearchCriteria()), tripsSaveCarOfferAttributes.getTransmissionDriveCode(), tripsSaveCarOfferAttributes.getTypeCode(), tripsSaveCarOfferAttributes.getVendorCode());
    }

    /* renamed from: j */
    public static final TripsSubscriptionAttributesData m72238j(TripsSaveItemToTripAction.SubscriptionAttributes subscriptionAttributes) {
        LinkedHashMap linkedHashMap;
        String anchorPrice = subscriptionAttributes.getAnchorPrice();
        List<TripsSaveItemToTripAction.SubscriptionInput> listM212153b = subscriptionAttributes.m212153b();
        if (listM212153b != null) {
            List<TripsSaveItemToTripAction.SubscriptionInput> list = listM212153b;
            linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
            for (TripsSaveItemToTripAction.SubscriptionInput subscriptionInput : list) {
                Pair pair = new Pair(subscriptionInput.getKey(), subscriptionInput.getValue());
                linkedHashMap.put(pair.m122970e(), pair.m122971f());
            }
        } else {
            linkedHashMap = null;
        }
        return new TripsSubscriptionAttributesData(anchorPrice, linkedHashMap);
    }

    /* renamed from: k */
    public static final DateData m72239k(TripsSaveItemToTripAction.CheckInDate checkInDate) {
        return new DateData(checkInDate.getDay(), checkInDate.getMonth(), checkInDate.getYear());
    }

    /* renamed from: l */
    public static final DateData m72240l(TripsSaveItemToTripAction.CheckoutDate checkoutDate) {
        return new DateData(checkoutDate.getDay(), checkoutDate.getMonth(), checkoutDate.getYear());
    }

    /* renamed from: m */
    public static final DateRangeData m72241m(TripsSaveItemToTripAction.DateRange dateRange) {
        return new DateRangeData(new DateData(dateRange.getEnd().getDay(), dateRange.getEnd().getMonth(), dateRange.getEnd().getYear()), new DateData(dateRange.getStart().getDay(), dateRange.getStart().getMonth(), dateRange.getStart().getYear()));
    }
}
