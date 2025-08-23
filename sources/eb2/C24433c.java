package eb2;

import cb2.TripsRoomData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kb2.AbstractC39099o1;
import kb2.C39058e;
import kb2.C39124x;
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
import kb2.TravelerDetailsData;
import kb2.TripsSubscriptionAttributesData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import md0.EnumC48645jk;
import md0.uz0;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import s30.TripsCreateTripFromItem;
import s30.TripsSaveCarOfferAttributes;
import s30.TripsSavePackageAttributes;
import za2.DateData;
import za2.DateRangeData;

/* compiled from: CreateTripFromItemAction.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\r*\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010!\u001a\u00020 *\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0013\u0010%\u001a\u00020$*\u00020#H\u0002¢\u0006\u0004\b%\u0010&\u001a\u0013\u0010)\u001a\u00020(*\u00020'H\u0002¢\u0006\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Ls30/g6$h;", "Leb2/l0;", "b", "(Ls30/g6$h;)Leb2/l0;", "Ls30/g6$b;", "Lkb2/o1;", "g", "(Ls30/g6$b;)Lkb2/o1;", "Ls30/g6$e;", "Lza2/h;", "k", "(Ls30/g6$e;)Lza2/h;", "Ls30/g6$c;", "Lza2/f;", "i", "(Ls30/g6$c;)Lza2/f;", "Ls30/g6$d;", "j", "(Ls30/g6$d;)Lza2/f;", "Ls30/g6$q;", "Lcb2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/g6$q;)Lcb2/a;", "Ls30/g6$u;", "Lkb2/c2;", "h", "(Ls30/g6$u;)Lkb2/c2;", "Ls30/g6$r;", "Lkb2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ls30/g6$r;)Lkb2/n;", "Ls30/g6$p;", "Lkb2/y;", PhoneLaunchActivity.TAG, "(Ls30/g6$p;)Lkb2/y;", "Ls30/g6$i;", "Lkb2/r;", "d", "(Ls30/g6$i;)Lkb2/r;", "Ls30/g6$s;", "Lkb2/s;", "e", "(Ls30/g6$s;)Lkb2/s;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eb2.c */
/* loaded from: classes19.dex */
public final class C24433c {
    /* renamed from: a */
    public static final TripsRoomData m72169a(TripsCreateTripFromItem.RoomConfiguration roomConfiguration) {
        return new TripsRoomData(roomConfiguration.m211250a(), roomConfiguration.getNumberOfAdults());
    }

    @NotNull
    /* renamed from: b */
    public static final TripsPlan m72170b(@NotNull TripsCreateTripFromItem.Input input) {
        Intrinsics.checkNotNullParameter(input, "<this>");
        TripsCreateTripFromItem.Attributes attributes = input.getAttributes();
        AbstractC39099o1 abstractC39099o1M72175g = attributes != null ? m72175g(attributes) : null;
        String itemId = input.getItemId();
        zl2 pageLocation = input.getPageLocation();
        EnumC39121w enumC39121wM116886a = pageLocation != null ? C39124x.m116886a(pageLocation) : null;
        TripsCreateTripFromItem.SubscriptionAttributes subscriptionAttributes = input.getSubscriptionAttributes();
        return new TripsPlan(abstractC39099o1M72175g, itemId, enumC39121wM116886a, subscriptionAttributes != null ? m72176h(subscriptionAttributes) : null, null);
    }

    /* renamed from: c */
    public static final FlightSearchCriteriaData m72171c(TripsCreateTripFromItem.SearchCriteria searchCriteria) {
        return new FlightSearchCriteriaData(m72174f(searchCriteria.getOnFlightSearchCriteria().getPrimary()), null, 2, null);
    }

    /* renamed from: d */
    public static final FlightsJourneyCriteriaData m72172d(TripsCreateTripFromItem.JourneyCriteria journeyCriteria) {
        TripsCreateTripFromItem.ArrivalDate arrivalDate = journeyCriteria.getOnFlightsJourneyCriteria().getArrivalDate();
        DateData dateData = arrivalDate != null ? new DateData(arrivalDate.getDay(), arrivalDate.getMonth(), arrivalDate.getYear()) : null;
        DateData dateData2 = new DateData(journeyCriteria.getOnFlightsJourneyCriteria().getDepartureDate().getDay(), journeyCriteria.getOnFlightsJourneyCriteria().getDepartureDate().getMonth(), journeyCriteria.getOnFlightsJourneyCriteria().getDepartureDate().getYear());
        String destination = journeyCriteria.getOnFlightsJourneyCriteria().getDestination();
        EnumC39042a.Companion companion = EnumC39042a.INSTANCE;
        EnumC48645jk destinationAirportLocationType = journeyCriteria.getOnFlightsJourneyCriteria().getDestinationAirportLocationType();
        EnumC39042a enumC39042aM116582a = companion.m116582a(destinationAirportLocationType != null ? destinationAirportLocationType.getRawValue() : null);
        String origin = journeyCriteria.getOnFlightsJourneyCriteria().getOrigin();
        EnumC48645jk originAirportLocationType = journeyCriteria.getOnFlightsJourneyCriteria().getOriginAirportLocationType();
        return new FlightsJourneyCriteriaData(dateData, dateData2, destination, enumC39042aM116582a, origin, companion.m116582a(originAirportLocationType != null ? originAirportLocationType.getRawValue() : null));
    }

    /* renamed from: e */
    public static final FlightsSearchPreferencesData m72173e(TripsCreateTripFromItem.SearchPreferences searchPreferences) {
        ArrayList arrayList;
        List<uz0> listM211254a = searchPreferences.m211254a();
        if (listM211254a != null) {
            List<uz0> list = listM211254a;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(EnumC39100p.INSTANCE.m116801a(((uz0) it.next()).getRawValue()));
            }
        } else {
            arrayList = null;
        }
        return new FlightsSearchPreferencesData(arrayList, searchPreferences.getAirline(), EnumC39103q.INSTANCE.m116806a(searchPreferences.getCabinClass().getRawValue()));
    }

    /* renamed from: f */
    public static final PrimaryFlightCriteriaData m72174f(TripsCreateTripFromItem.Primary primary) {
        List<TripsCreateTripFromItem.JourneyCriteria> listM211237a = primary.getOnPrimaryFlightCriteria().m211237a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM211237a, 10));
        Iterator<T> it = listM211237a.iterator();
        while (it.hasNext()) {
            arrayList.add(m72172d((TripsCreateTripFromItem.JourneyCriteria) it.next()));
        }
        TripsCreateTripFromItem.SearchPreferences searchPreferences = primary.getOnPrimaryFlightCriteria().getSearchPreferences();
        FlightsSearchPreferencesData flightsSearchPreferencesDataM72173e = searchPreferences != null ? m72173e(searchPreferences) : null;
        List<TripsCreateTripFromItem.Traveler> listM211239c = primary.getOnPrimaryFlightCriteria().m211239c();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM211239c, 10));
        for (TripsCreateTripFromItem.Traveler traveler : listM211239c) {
            arrayList2.add(new TravelerDetailsData(traveler.getAge(), EnumC39067g0.INSTANCE.m116657a(traveler.getType().getRawValue())));
        }
        return new PrimaryFlightCriteriaData(arrayList, flightsSearchPreferencesDataM72173e, arrayList2, EnumC39112t.INSTANCE.m116863a(primary.getOnPrimaryFlightCriteria().getTripType().getRawValue()));
    }

    /* renamed from: g */
    public static final AbstractC39099o1 m72175g(TripsCreateTripFromItem.Attributes attributes) {
        TripsSavePackageAttributes tripsSavePackageAttributes;
        ArrayList arrayList = null;
        if (attributes.getOnTripsSaveStayAttributes() != null) {
            TripsCreateTripFromItem.OnTripsSaveStayAttributes onTripsSaveStayAttributes = attributes.getOnTripsSaveStayAttributes();
            Intrinsics.m123812g(onTripsSaveStayAttributes);
            TripsCreateTripFromItem.CheckInDate checkInDate = onTripsSaveStayAttributes.getCheckInDate();
            DateData dateDataM72177i = checkInDate != null ? m72177i(checkInDate) : null;
            TripsCreateTripFromItem.CheckoutDate checkoutDate = onTripsSaveStayAttributes.getCheckoutDate();
            DateData dateDataM72178j = checkoutDate != null ? m72178j(checkoutDate) : null;
            String regionId = onTripsSaveStayAttributes.getRegionId();
            List<TripsCreateTripFromItem.RoomConfiguration> listM211247d = onTripsSaveStayAttributes.m211247d();
            if (listM211247d != null) {
                List<TripsCreateTripFromItem.RoomConfiguration> list = listM211247d;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(m72169a((TripsCreateTripFromItem.RoomConfiguration) it.next()));
                }
            }
            return new AbstractC39099o1.StayAttributes(dateDataM72177i, dateDataM72178j, regionId, arrayList);
        }
        if (attributes.getOnTripsSaveActivityAttributes() != null) {
            TripsCreateTripFromItem.OnTripsSaveActivityAttributes onTripsSaveActivityAttributes = attributes.getOnTripsSaveActivityAttributes();
            Intrinsics.m123812g(onTripsSaveActivityAttributes);
            TripsCreateTripFromItem.DateRange dateRange = onTripsSaveActivityAttributes.getDateRange();
            return new AbstractC39099o1.ActivityAttributes(dateRange != null ? m72179k(dateRange) : null, onTripsSaveActivityAttributes.getRegionId());
        }
        if (attributes.getOnTripsSaveFlightSearchAttributes() != null) {
            TripsCreateTripFromItem.OnTripsSaveFlightSearchAttributes onTripsSaveFlightSearchAttributes = attributes.getOnTripsSaveFlightSearchAttributes();
            Intrinsics.m123812g(onTripsSaveFlightSearchAttributes);
            return new AbstractC39099o1.FlightSearchAttributes(m72171c(onTripsSaveFlightSearchAttributes.getSearchCriteria()));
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

    /* renamed from: h */
    public static final TripsSubscriptionAttributesData m72176h(TripsCreateTripFromItem.SubscriptionAttributes subscriptionAttributes) {
        LinkedHashMap linkedHashMap;
        String anchorPrice = subscriptionAttributes.getAnchorPrice();
        List<TripsCreateTripFromItem.SubscriptionInput> listM211261b = subscriptionAttributes.m211261b();
        if (listM211261b != null) {
            List<TripsCreateTripFromItem.SubscriptionInput> list = listM211261b;
            linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
            for (TripsCreateTripFromItem.SubscriptionInput subscriptionInput : list) {
                Pair pair = new Pair(subscriptionInput.getKey(), subscriptionInput.getValue());
                linkedHashMap.put(pair.m122970e(), pair.m122971f());
            }
        } else {
            linkedHashMap = null;
        }
        return new TripsSubscriptionAttributesData(anchorPrice, linkedHashMap);
    }

    /* renamed from: i */
    public static final DateData m72177i(TripsCreateTripFromItem.CheckInDate checkInDate) {
        return new DateData(checkInDate.getDay(), checkInDate.getMonth(), checkInDate.getYear());
    }

    /* renamed from: j */
    public static final DateData m72178j(TripsCreateTripFromItem.CheckoutDate checkoutDate) {
        return new DateData(checkoutDate.getDay(), checkoutDate.getMonth(), checkoutDate.getYear());
    }

    /* renamed from: k */
    public static final DateRangeData m72179k(TripsCreateTripFromItem.DateRange dateRange) {
        return new DateRangeData(new DateData(dateRange.getEnd().getDay(), dateRange.getEnd().getMonth(), dateRange.getEnd().getYear()), new DateData(dateRange.getStart().getDay(), dateRange.getStart().getMonth(), dateRange.getStart().getYear()));
    }
}
