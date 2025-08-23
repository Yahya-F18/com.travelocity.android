package kb2;

import cb2.C7834b;
import cb2.TripsRoomData;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kb2.AbstractC39099o1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.CarRentalLocationInput;
import md0.CoordinatesInput;
import md0.DateInput;
import md0.DateTimeInput;
import md0.EnumC48645jk;
import md0.FlightSearchCriteriaInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchPreferencesInput;
import md0.PrimaryCarCriteriaInput;
import md0.PrimaryFlightCriteriaInput;
import md0.TravelerDetailsInput;
import md0.TripsSaveActivityAttributesInput;
import md0.TripsSaveCarOfferAttributesInput;
import md0.TripsSaveItemAttributesInput;
import md0.TripsSavePackageAttributesInput;
import md0.TripsSaveStayAttributesInput;
import md0.fp3;
import md0.t11;
import md0.ud1;
import md0.uz0;
import org.jetbrains.annotations.NotNull;
import za2.C86987g;
import za2.C86989i;
import za2.DateData;
import za2.DateRangeData;

/* compiled from: TripsSaveItemAttributesData.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lkb2/o1;", "Lma/w0;", "Lmd0/m04;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkb2/o1;)Lma/w0;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kb2.p1 */
/* loaded from: classes19.dex */
public final class C39102p1 {
    @NotNull
    /* renamed from: a */
    public static final AbstractC46506w0<TripsSaveItemAttributesInput> m116803a(AbstractC39099o1 abstractC39099o1) {
        AbstractC46506w0 abstractC46506w0;
        AbstractC46506w0 abstractC46506w02;
        AbstractC46506w0 abstractC46506w03;
        AbstractC46506w0 abstractC46506w04;
        AbstractC46506w0 abstractC46506w05;
        AbstractC46506w0 abstractC46506w06;
        AbstractC46506w0 abstractC46506w07;
        CoordinatesInput coordinatesInput;
        String str;
        CoordinatesInput coordinatesInput2;
        LocationCoordinates coordinates;
        LocationCoordinates coordinates2;
        FlightsSearchPreferencesInput flightsSearchPreferencesInput;
        ArrayList arrayList;
        String rawValue;
        String rawValue2;
        ArrayList arrayList2;
        if (abstractC39099o1 == null) {
            return AbstractC46506w0.a.f186573b;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146517a = companion.m146517a();
        AbstractC46506w0 abstractC46506w0M146517a2 = companion.m146517a();
        AbstractC46506w0 abstractC46506w0M146517a3 = companion.m146517a();
        AbstractC46506w0 abstractC46506w0M146517a4 = companion.m146517a();
        AbstractC46506w0 abstractC46506w0M146517a5 = companion.m146517a();
        if (abstractC39099o1 instanceof AbstractC39099o1.StayAttributes) {
            AbstractC39099o1.StayAttributes stayAttributes = (AbstractC39099o1.StayAttributes) abstractC39099o1;
            DateData checkInDate = stayAttributes.getCheckInDate();
            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(checkInDate != null ? C86987g.m272992b(checkInDate) : null);
            DateData checkoutDate = stayAttributes.getCheckoutDate();
            AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(checkoutDate != null ? C86987g.m272992b(checkoutDate) : null);
            AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(stayAttributes.getRegionId());
            List<TripsRoomData> listM116798d = stayAttributes.m116798d();
            if (listM116798d != null) {
                List<TripsRoomData> list = listM116798d;
                arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(C7834b.m32273a((TripsRoomData) it.next()));
                }
            } else {
                arrayList2 = null;
            }
            abstractC46506w0M146517a2 = companion.m146519c(new TripsSaveStayAttributesInput(abstractC46506w0M146519c, abstractC46506w0M146519c2, abstractC46506w0M146519c3, companion.m146519c(arrayList2)));
            Unit unit = Unit.f159932a;
        } else if (abstractC39099o1 instanceof AbstractC39099o1.ActivityAttributes) {
            AbstractC39099o1.ActivityAttributes activityAttributes = (AbstractC39099o1.ActivityAttributes) abstractC39099o1;
            DateRangeData dateRange = activityAttributes.getDateRange();
            abstractC46506w0M146517a = companion.m146519c(new TripsSaveActivityAttributesInput(companion.m146519c(dateRange != null ? C86989i.m272996b(dateRange) : null), companion.m146519c(activityAttributes.getRegionId())));
            Unit unit2 = Unit.f159932a;
        } else {
            if (!(abstractC39099o1 instanceof AbstractC39099o1.FlightSearchAttributes)) {
                if (abstractC39099o1 instanceof AbstractC39099o1.SaveCarOfferAttributes) {
                    AbstractC39099o1.SaveCarOfferAttributes saveCarOfferAttributes = (AbstractC39099o1.SaveCarOfferAttributes) abstractC39099o1;
                    String categoryCode = saveCarOfferAttributes.getCategoryCode();
                    String fuelAcCode = saveCarOfferAttributes.getFuelAcCode();
                    String offerToken = saveCarOfferAttributes.getOfferToken();
                    String vendorCode = saveCarOfferAttributes.getVendorCode();
                    String typeCode = saveCarOfferAttributes.getTypeCode();
                    String transmissionDriveCode = saveCarOfferAttributes.getTransmissionDriveCode();
                    CarsSearchCriteria searchCriteria = saveCarOfferAttributes.getSearchCriteria();
                    Location dropOffLocation = searchCriteria.getDropOffLocation();
                    AbstractC46506w0 abstractC46506w0M146519c4 = companion.m146519c(dropOffLocation != null ? dropOffLocation.getAirportCode() : null);
                    Location dropOffLocation2 = searchCriteria.getDropOffLocation();
                    AbstractC46506w0 abstractC46506w0M146519c5 = companion.m146519c(dropOffLocation2 != null ? dropOffLocation2.getIsExactLocationSearch() : null);
                    Location dropOffLocation3 = searchCriteria.getDropOffLocation();
                    AbstractC46506w0 abstractC46506w0M146519c6 = companion.m146519c(dropOffLocation3 != null ? dropOffLocation3.getRegionId() : null);
                    Location dropOffLocation4 = searchCriteria.getDropOffLocation();
                    AbstractC46506w0 abstractC46506w0M146519c7 = companion.m146519c(dropOffLocation4 != null ? dropOffLocation4.getSearchTerm() : null);
                    Location dropOffLocation5 = searchCriteria.getDropOffLocation();
                    if (dropOffLocation5 == null || (coordinates2 = dropOffLocation5.getCoordinates()) == null) {
                        abstractC46506w0 = abstractC46506w0M146517a;
                        abstractC46506w02 = abstractC46506w0M146517a2;
                        coordinatesInput = null;
                    } else {
                        abstractC46506w0 = abstractC46506w0M146517a;
                        abstractC46506w02 = abstractC46506w0M146517a2;
                        coordinatesInput = new CoordinatesInput(coordinates2.getLatitude(), coordinates2.getLongitude());
                    }
                    AbstractC46506w0 abstractC46506w0M146519c8 = companion.m146519c(new CarRentalLocationInput(abstractC46506w0M146519c4, companion.m146519c(coordinatesInput), abstractC46506w0M146519c5, null, abstractC46506w0M146519c6, abstractC46506w0M146519c7, 8, null));
                    DateTimeInput dateTimeInput = new DateTimeInput(searchCriteria.getDropOffDateTime().getDay(), searchCriteria.getDropOffDateTime().getHour(), searchCriteria.getDropOffDateTime().getMinute(), searchCriteria.getDropOffDateTime().getMonth(), searchCriteria.getDropOffDateTime().getSecond(), searchCriteria.getDropOffDateTime().getYear());
                    DateTimeInput dateTimeInput2 = new DateTimeInput(searchCriteria.getPickUpDateTime().getDay(), searchCriteria.getPickUpDateTime().getHour(), searchCriteria.getPickUpDateTime().getMinute(), searchCriteria.getPickUpDateTime().getMonth(), searchCriteria.getPickUpDateTime().getSecond(), searchCriteria.getPickUpDateTime().getYear());
                    Location dropOffLocation6 = searchCriteria.getDropOffLocation();
                    AbstractC46506w0 abstractC46506w0M146519c9 = companion.m146519c(dropOffLocation6 != null ? dropOffLocation6.getAirportCode() : null);
                    Location dropOffLocation7 = searchCriteria.getDropOffLocation();
                    AbstractC46506w0 abstractC46506w0M146519c10 = companion.m146519c(dropOffLocation7 != null ? dropOffLocation7.getIsExactLocationSearch() : null);
                    Location dropOffLocation8 = searchCriteria.getDropOffLocation();
                    AbstractC46506w0 abstractC46506w0M146519c11 = companion.m146519c(dropOffLocation8 != null ? dropOffLocation8.getRegionId() : null);
                    Location dropOffLocation9 = searchCriteria.getDropOffLocation();
                    AbstractC46506w0 abstractC46506w0M146519c12 = companion.m146519c(dropOffLocation9 != null ? dropOffLocation9.getSearchTerm() : null);
                    Location dropOffLocation10 = searchCriteria.getDropOffLocation();
                    if (dropOffLocation10 == null || (coordinates = dropOffLocation10.getCoordinates()) == null) {
                        str = categoryCode;
                        coordinatesInput2 = null;
                    } else {
                        str = categoryCode;
                        coordinatesInput2 = new CoordinatesInput(coordinates.getLatitude(), coordinates.getLongitude());
                    }
                    abstractC46506w0M146517a4 = companion.m146519c(new TripsSaveCarOfferAttributesInput(str, fuelAcCode, offerToken, new PrimaryCarCriteriaInput(dateTimeInput, abstractC46506w0M146519c8, dateTimeInput2, new CarRentalLocationInput(abstractC46506w0M146519c9, companion.m146519c(coordinatesInput2), abstractC46506w0M146519c10, null, abstractC46506w0M146519c11, abstractC46506w0M146519c12, 8, null)), transmissionDriveCode, typeCode, vendorCode));
                    Unit unit3 = Unit.f159932a;
                } else {
                    abstractC46506w0 = abstractC46506w0M146517a;
                    abstractC46506w02 = abstractC46506w0M146517a2;
                    if (!(abstractC39099o1 instanceof AbstractC39099o1.SavePackageAttributes)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    AbstractC39099o1.SavePackageAttributes savePackageAttributes = (AbstractC39099o1.SavePackageAttributes) abstractC39099o1;
                    abstractC46506w0M146517a5 = companion.m146519c(new TripsSavePackageAttributesInput(companion.m146519c(savePackageAttributes.getPackageOfferId()), savePackageAttributes.getSessionId()));
                    Unit unit4 = Unit.f159932a;
                }
                abstractC46506w03 = abstractC46506w0M146517a3;
                abstractC46506w04 = abstractC46506w0M146517a4;
                abstractC46506w05 = abstractC46506w0M146517a5;
                abstractC46506w06 = abstractC46506w02;
                abstractC46506w07 = abstractC46506w0;
                return AbstractC46506w0.INSTANCE.m146519c(new TripsSaveItemAttributesInput(abstractC46506w07, abstractC46506w04, abstractC46506w03, abstractC46506w05, abstractC46506w06));
            }
            AbstractC39099o1.FlightSearchAttributes flightSearchAttributes = (AbstractC39099o1.FlightSearchAttributes) abstractC39099o1;
            PrimaryFlightCriteriaData primary = flightSearchAttributes.getSearchCriteria().getPrimary();
            List<FlightsJourneyCriteriaData> listM116889a = primary.m116889a();
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM116889a, 10));
            for (FlightsJourneyCriteriaData flightsJourneyCriteriaData : listM116889a) {
                AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
                DateData arrivalDate = flightsJourneyCriteriaData.getArrivalDate();
                AbstractC46506w0 abstractC46506w0M146519c13 = companion2.m146519c(arrivalDate != null ? C86987g.m272992b(arrivalDate) : null);
                DateInput dateInputM272992b = C86987g.m272992b(flightsJourneyCriteriaData.getDepartureDate());
                String destination = flightsJourneyCriteriaData.getDestination();
                EnumC39042a destinationAirportLocationType = flightsJourneyCriteriaData.getDestinationAirportLocationType();
                AbstractC46506w0 abstractC46506w0M146519c14 = companion2.m146519c((destinationAirportLocationType == null || (rawValue2 = destinationAirportLocationType.getRawValue()) == null) ? null : EnumC48645jk.valueOf(rawValue2));
                String origin = flightsJourneyCriteriaData.getOrigin();
                EnumC39042a originAirportLocationType = flightsJourneyCriteriaData.getOriginAirportLocationType();
                arrayList3.add(new FlightsJourneyCriteriaInput(abstractC46506w0M146519c13, dateInputM272992b, destination, abstractC46506w0M146519c14, null, origin, companion2.m146519c((originAirportLocationType == null || (rawValue = originAirportLocationType.getRawValue()) == null) ? null : EnumC48645jk.valueOf(rawValue)), 16, null));
            }
            AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
            FlightsSearchPreferencesData searchPreferences = primary.getSearchPreferences();
            if (searchPreferences != null) {
                List<EnumC39100p> listM116820a = searchPreferences.m116820a();
                if (listM116820a != null) {
                    List<EnumC39100p> list2 = listM116820a;
                    arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                    Iterator<T> it4 = list2.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(uz0.valueOf(((EnumC39100p) it4.next()).getRawValue()));
                    }
                } else {
                    arrayList = null;
                }
                flightsSearchPreferencesInput = new FlightsSearchPreferencesInput(companion3.m146519c(arrayList), AbstractC46506w0.INSTANCE.m146519c(searchPreferences.getAirline()), t11.valueOf(searchPreferences.getCabinClass().getRawValue()));
            } else {
                flightsSearchPreferencesInput = null;
            }
            AbstractC46506w0 abstractC46506w0M146519c15 = companion3.m146519c(flightsSearchPreferencesInput);
            List<TravelerDetailsData> listM116891c = primary.m116891c();
            ArrayList arrayList4 = new ArrayList(C41064g.m123540y(listM116891c, 10));
            for (TravelerDetailsData travelerDetailsData : listM116891c) {
                arrayList4.add(new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146519c(travelerDetailsData.getAge()), fp3.valueOf(travelerDetailsData.getType().getRawValue())));
            }
            PrimaryFlightCriteriaInput primaryFlightCriteriaInput = new PrimaryFlightCriteriaInput(arrayList3, abstractC46506w0M146519c15, arrayList4, ud1.valueOf(primary.getTripType().getRawValue()));
            AbstractC46506w0.Companion companion4 = AbstractC46506w0.INSTANCE;
            ShoppingSearchCriteria secondary = flightSearchAttributes.getSearchCriteria().getSecondary();
            abstractC46506w0M146517a3 = companion.m146519c(new FlightSearchCriteriaInput(primaryFlightCriteriaInput, companion4.m146519c(secondary != null ? secondary.m116624a() : null)));
        }
        abstractC46506w07 = abstractC46506w0M146517a;
        abstractC46506w06 = abstractC46506w0M146517a2;
        abstractC46506w03 = abstractC46506w0M146517a3;
        abstractC46506w04 = abstractC46506w0M146517a4;
        abstractC46506w05 = abstractC46506w0M146517a5;
        return AbstractC46506w0.INSTANCE.m146519c(new TripsSaveItemAttributesInput(abstractC46506w07, abstractC46506w04, abstractC46506w03, abstractC46506w05, abstractC46506w06));
    }
}
