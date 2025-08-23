package eb2;

import cb2.TripsRoomData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kb2.AbstractC39099o1;
import kb2.C39057d2;
import kb2.C39058e;
import kb2.C39102p1;
import kb2.C39124x;
import kb2.EnumC39121w;
import kb2.FlightSearchCriteriaData;
import kb2.PrimaryFlightCriteriaData;
import kb2.TripsSubscriptionAttributesData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import l10.ShoppingSearchCriteriaFragment;
import ma.AbstractC46506w0;
import md0.GraphQLPairInput;
import md0.TripsPlanInput;
import md0.TripsSubscriptionAttributesInput;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import s30.FlightSearchCriteria;
import s30.TripsOpenSaveToTripDrawerAction;
import s30.TripsSaveCarOfferAttributes;
import s30.TripsSavePackageAttributes;
import za2.DateData;
import za2.DateRangeData;

/* compiled from: OpenSaveToTripDrawerAction.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\r*\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0011\u0010 \u001a\u00020\u001f*\u00020\u0001¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Ls30/uh$f;", "Leb2/l0;", "b", "(Ls30/uh$f;)Leb2/l0;", "Ls30/uh$a;", "Lkb2/o1;", "d", "(Ls30/uh$a;)Lkb2/o1;", "Ls30/uh$d;", "Lza2/h;", "h", "(Ls30/uh$d;)Lza2/h;", "Ls30/uh$b;", "Lza2/f;", PhoneLaunchActivity.TAG, "(Ls30/uh$b;)Lza2/f;", "Ls30/uh$c;", "g", "(Ls30/uh$c;)Lza2/f;", "Ls30/uh$j;", "Lcb2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/uh$j;)Lcb2/a;", "Ls30/uh$k;", "Lkb2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ls30/uh$k;)Lkb2/n;", "Ls30/uh$m;", "Lkb2/c2;", "e", "(Ls30/uh$m;)Lkb2/c2;", "Lmd0/gz3;", "i", "(Leb2/l0;)Lmd0/gz3;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eb2.j */
/* loaded from: classes19.dex */
public final class C24447j {
    /* renamed from: a */
    public static final TripsRoomData m72210a(TripsOpenSaveToTripDrawerAction.RoomConfiguration roomConfiguration) {
        return new TripsRoomData(roomConfiguration.m212590a(), roomConfiguration.getNumberOfAdults());
    }

    @NotNull
    /* renamed from: b */
    public static final TripsPlan m72211b(@NotNull TripsOpenSaveToTripDrawerAction.Input input) {
        Intrinsics.checkNotNullParameter(input, "<this>");
        TripsOpenSaveToTripDrawerAction.Attributes attributes = input.getAttributes();
        AbstractC39099o1 abstractC39099o1M72213d = attributes != null ? m72213d(attributes) : null;
        String itemId = input.getItemId();
        zl2 pageLocation = input.getPageLocation();
        EnumC39121w enumC39121wM116886a = pageLocation != null ? C39124x.m116886a(pageLocation) : null;
        TripsOpenSaveToTripDrawerAction.SubscriptionAttributes subscriptionAttributes = input.getSubscriptionAttributes();
        return new TripsPlan(abstractC39099o1M72213d, itemId, enumC39121wM116886a, subscriptionAttributes != null ? m72214e(subscriptionAttributes) : null, null);
    }

    /* renamed from: c */
    public static final FlightSearchCriteriaData m72212c(TripsOpenSaveToTripDrawerAction.SearchCriteria searchCriteria) {
        ShoppingSearchCriteriaFragment shoppingSearchCriteriaFragment;
        PrimaryFlightCriteriaData primaryFlightCriteriaDataM72234f = C24453m.m72234f(searchCriteria.getFlightSearchCriteria().getPrimary().getPrimaryFlightCriteria());
        FlightSearchCriteria.Secondary secondary = searchCriteria.getFlightSearchCriteria().getSecondary();
        return new FlightSearchCriteriaData(primaryFlightCriteriaDataM72234f, (secondary == null || (shoppingSearchCriteriaFragment = secondary.getShoppingSearchCriteriaFragment()) == null) ? null : C24453m.m72235g(shoppingSearchCriteriaFragment));
    }

    /* renamed from: d */
    public static final AbstractC39099o1 m72213d(@NotNull TripsOpenSaveToTripDrawerAction.Attributes attributes) {
        Intrinsics.checkNotNullParameter(attributes, "<this>");
        TripsOpenSaveToTripDrawerAction.OnTripsSaveStayAttributes onTripsSaveStayAttributes = attributes.getOnTripsSaveStayAttributes();
        TripsOpenSaveToTripDrawerAction.OnTripsSaveActivityAttributes onTripsSaveActivityAttributes = attributes.getOnTripsSaveActivityAttributes();
        TripsOpenSaveToTripDrawerAction.OnTripsSaveFlightSearchAttributes onTripsSaveFlightSearchAttributes = attributes.getOnTripsSaveFlightSearchAttributes();
        TripsSaveCarOfferAttributes tripsSaveCarOfferAttributes = attributes.getTripsSaveCarOfferAttributes();
        TripsSavePackageAttributes tripsSavePackageAttributes = attributes.getTripsSavePackageAttributes();
        ArrayList arrayList = null;
        if (onTripsSaveStayAttributes == null) {
            if (onTripsSaveActivityAttributes != null) {
                TripsOpenSaveToTripDrawerAction.DateRange dateRange = onTripsSaveActivityAttributes.getDateRange();
                return new AbstractC39099o1.ActivityAttributes(dateRange != null ? m72217h(dateRange) : null, onTripsSaveActivityAttributes.getRegionId());
            }
            if (onTripsSaveFlightSearchAttributes != null) {
                return new AbstractC39099o1.FlightSearchAttributes(m72212c(onTripsSaveFlightSearchAttributes.getSearchCriteria()));
            }
            if (tripsSaveCarOfferAttributes != null) {
                String typeCode = tripsSaveCarOfferAttributes.getTypeCode();
                return new AbstractC39099o1.SaveCarOfferAttributes(tripsSaveCarOfferAttributes.getCategoryCode(), tripsSaveCarOfferAttributes.getFuelAcCode(), tripsSaveCarOfferAttributes.getOfferToken(), C39058e.m116628b(tripsSaveCarOfferAttributes.getSearchCriteria()), tripsSaveCarOfferAttributes.getTransmissionDriveCode(), typeCode, tripsSaveCarOfferAttributes.getVendorCode());
            }
            if (tripsSavePackageAttributes != null) {
                return new AbstractC39099o1.SavePackageAttributes(tripsSavePackageAttributes.getPackageOfferId(), tripsSavePackageAttributes.getSessionId());
            }
            return null;
        }
        TripsOpenSaveToTripDrawerAction.CheckInDate checkInDate = onTripsSaveStayAttributes.getCheckInDate();
        DateData dateDataM72215f = checkInDate != null ? m72215f(checkInDate) : null;
        TripsOpenSaveToTripDrawerAction.CheckoutDate checkoutDate = onTripsSaveStayAttributes.getCheckoutDate();
        DateData dateDataM72216g = checkoutDate != null ? m72216g(checkoutDate) : null;
        String regionId = onTripsSaveStayAttributes.getRegionId();
        List<TripsOpenSaveToTripDrawerAction.RoomConfiguration> listM212589d = onTripsSaveStayAttributes.m212589d();
        if (listM212589d != null) {
            List<TripsOpenSaveToTripDrawerAction.RoomConfiguration> list = listM212589d;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m72210a((TripsOpenSaveToTripDrawerAction.RoomConfiguration) it.next()));
            }
        }
        return new AbstractC39099o1.StayAttributes(dateDataM72215f, dateDataM72216g, regionId, arrayList);
    }

    /* renamed from: e */
    public static final TripsSubscriptionAttributesData m72214e(TripsOpenSaveToTripDrawerAction.SubscriptionAttributes subscriptionAttributes) {
        LinkedHashMap linkedHashMap;
        String anchorPrice = subscriptionAttributes.getAnchorPrice();
        List<TripsOpenSaveToTripDrawerAction.SubscriptionInput> listM212598b = subscriptionAttributes.m212598b();
        if (listM212598b != null) {
            List<TripsOpenSaveToTripDrawerAction.SubscriptionInput> list = listM212598b;
            linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
            for (TripsOpenSaveToTripDrawerAction.SubscriptionInput subscriptionInput : list) {
                Pair pair = new Pair(subscriptionInput.getKey(), subscriptionInput.getValue());
                linkedHashMap.put(pair.m122970e(), pair.m122971f());
            }
        } else {
            linkedHashMap = null;
        }
        return new TripsSubscriptionAttributesData(anchorPrice, linkedHashMap);
    }

    /* renamed from: f */
    public static final DateData m72215f(TripsOpenSaveToTripDrawerAction.CheckInDate checkInDate) {
        return new DateData(checkInDate.getDay(), checkInDate.getMonth(), checkInDate.getYear());
    }

    /* renamed from: g */
    public static final DateData m72216g(TripsOpenSaveToTripDrawerAction.CheckoutDate checkoutDate) {
        return new DateData(checkoutDate.getDay(), checkoutDate.getMonth(), checkoutDate.getYear());
    }

    /* renamed from: h */
    public static final DateRangeData m72217h(TripsOpenSaveToTripDrawerAction.DateRange dateRange) {
        return new DateRangeData(new DateData(dateRange.getEnd().getDay(), dateRange.getEnd().getMonth(), dateRange.getEnd().getYear()), new DateData(dateRange.getStart().getDay(), dateRange.getStart().getMonth(), dateRange.getStart().getYear()));
    }

    @NotNull
    /* renamed from: i */
    public static final TripsPlanInput m72218i(@NotNull TripsPlan tripsPlan) {
        AbstractC46506w0 abstractC46506w0M146517a;
        Intrinsics.checkNotNullParameter(tripsPlan, "<this>");
        AbstractC39099o1 attributes = tripsPlan.getAttributes();
        if (attributes == null || (abstractC46506w0M146517a = C39102p1.m116803a(attributes)) == null) {
            abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146517a();
        }
        AbstractC46506w0 abstractC46506w0 = abstractC46506w0M146517a;
        String itemId = tripsPlan.getItemId();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        EnumC39121w pageLocation = tripsPlan.getPageLocation();
        TripsSubscriptionAttributesInput tripsSubscriptionAttributesInputM116626a = null;
        ArrayList arrayList = null;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(pageLocation != null ? C39124x.m116887b(pageLocation) : null);
        TripsSubscriptionAttributesData subscriptionAttributes = tripsPlan.getSubscriptionAttributes();
        if (subscriptionAttributes != null) {
            Map<String, String> mapM116620b = tripsPlan.getSubscriptionAttributes().m116620b();
            if (mapM116620b != null) {
                arrayList = new ArrayList(mapM116620b.size());
                for (Map.Entry<String, String> entry : mapM116620b.entrySet()) {
                    arrayList.add(new GraphQLPairInput(entry.getKey(), entry.getValue()));
                }
            }
            tripsSubscriptionAttributesInputM116626a = C39057d2.m116626a(subscriptionAttributes, arrayList);
        }
        return new TripsPlanInput(abstractC46506w0, itemId, abstractC46506w0M146519c, null, null, companion.m146519c(tripsSubscriptionAttributesInputM116626a), null, 88, null);
    }
}
