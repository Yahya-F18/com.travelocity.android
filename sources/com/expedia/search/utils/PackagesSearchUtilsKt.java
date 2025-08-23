package com.expedia.search.utils;

import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.deeplink.PackageDeepLink;
import com.expedia.bookings.extensions.HotelGraphQLSearchExtensionsKt;
import com.expedia.bookings.extensions.LocalDateGraphQLExtensionKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.LodgingSRPParams;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ke.Date;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lq2.PackagesSearchParams;
import ma.AbstractC46506w0;
import md0.CarRentalLocationInput;
import md0.DateTimeInput;
import md0.DestinationInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchPreferencesInput;
import md0.PrimaryCarCriteriaInput;
import md0.PrimaryFlightCriteriaInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.RoomInput;
import md0.TravelerDetailsInput;
import md0.ak2;
import md0.fp3;
import md0.t11;
import md0.ud1;
import org.jetbrains.annotations.NotNull;
import ro2.C65770d;
import ro2.FlightSRPParams;

/* compiled from: PackagesSearchUtils.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0000*\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\n¢\u0006\u0004\b\b\u0010\u000b\u001a\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0011\u0010\u0014\u001a\u00020\u0013*\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u00020\fH\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0019\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019*\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0019\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0019*\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001c\u001a5\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00192\u0006\u0010 \u001a\u00020\u001f2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00192\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%\u001a\u0013\u0010(\u001a\u00020'*\u00020&H\u0002¢\u0006\u0004\b(\u0010)\"\u0014\u0010*\u001a\u00020\u001f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010+\"\u0014\u0010,\u001a\u00020\u001f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010+\"\u0014\u0010-\u001a\u00020\u001f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010+\"\u0014\u0010.\u001a\u00020\u001f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010+\"\u0014\u0010/\u001a\u00020\u001f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010+\"\"\u00101\u001a\u0002008\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00067"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "Lmd0/ak2;", "toGraphQlPackageType", "(Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;)Lmd0/ak2;", "toPackageType", "(Lmd0/ak2;)Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;", "Llq2/q;", "toPackagesSearchParams", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;)Llq2/q;", "Lro2/c;", "(Lro2/c;)Llq2/q;", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", "Lmd0/lw2;", "toPrimaryPropertyCriteriaInput", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)Lmd0/lw2;", "Lmd0/dw2;", "toPrimaryFlightCriteriaInput", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)Lmd0/dw2;", "Lcom/expedia/bookings/deeplink/PackageDeepLink;", "toPackageDeepLink", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)Lcom/expedia/bookings/deeplink/PackageDeepLink;", "Lmd0/wv2;", "toPrimaryCarCriteriaInput", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)Lmd0/wv2;", "", "Lmd0/y63;", "getRooms", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)Ljava/util/List;", "Lmd0/dp3;", "getAllTravelers", "", "adults", "children", "", "infantSeatingOnLap", "getTravelers", "(ILjava/util/List;Z)Ljava/util/List;", "Ljava/time/LocalDate;", "Lke/z;", "toDate", "(Ljava/time/LocalDate;)Lke/z;", "DEFAULT_CAR_TIME_HOUR", "I", "DEFAULT_CAR_TIME_MINUTE", "DEFAULT_CAR_TIME_SECOND", "DEFAULT_PLUS_DAYS", "FIRST_ROOM_INDEX", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormHelper;", "getSearchFormHelper", "()Lcom/expedia/search/utils/SearchFormHelper;", "setSearchFormHelper", "(Lcom/expedia/search/utils/SearchFormHelper;)V", "search_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesSearchUtilsKt {
    private static final int DEFAULT_CAR_TIME_HOUR = 10;
    private static final int DEFAULT_CAR_TIME_MINUTE = 30;
    private static final int DEFAULT_CAR_TIME_SECOND = 0;
    private static final int DEFAULT_PLUS_DAYS = 3;
    private static final int FIRST_ROOM_INDEX = 1;
    public static SearchFormHelper searchFormHelper;

    /* compiled from: PackagesSearchUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PackageSearchParams.PackageType.values().length];
            try {
                iArr[PackageSearchParams.PackageType.FLIGHT_HOTEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PackageSearchParams.PackageType.FLIGHT_CAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PackageSearchParams.PackageType.HOTEL_CAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PackageSearchParams.PackageType.FLIGHT_HOTEL_CAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ak2.values().length];
            try {
                iArr2[ak2.f187879h.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ak2.f187878g.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ak2.f187882k.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ak2.f187880i.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private static final List<TravelerDetailsInput> getAllTravelers(PackageSearchParams packageSearchParams) {
        if (!packageSearchParams.isMultiRoomSearch()) {
            return getTravelers(packageSearchParams.getAdults(), packageSearchParams.getChildren(), packageSearchParams.getInfantSeatingInLap());
        }
        Map<Integer, Integer> multiRoomAdults = packageSearchParams.getMultiRoomAdults();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Integer, Integer> entry : multiRoomAdults.entrySet()) {
            C41068k.m123544E(arrayList, getTravelers(entry.getValue().intValue(), packageSearchParams.getMultiRoomChildren().get(entry.getKey()), packageSearchParams.getInfantSeatingInLap()));
        }
        return arrayList;
    }

    private static final List<RoomInput> getRooms(PackageSearchParams packageSearchParams) {
        if (!packageSearchParams.isMultiRoomSearch()) {
            return C41062e.m123518e(SearchFormsUtilsKt.getRoom(packageSearchParams.getAdults(), packageSearchParams.getChildren()));
        }
        Map<Integer, Integer> multiRoomAdults = packageSearchParams.getMultiRoomAdults();
        ArrayList arrayList = new ArrayList(multiRoomAdults.size());
        for (Map.Entry<Integer, Integer> entry : multiRoomAdults.entrySet()) {
            arrayList.add(SearchFormsUtilsKt.getRoom(entry.getValue().intValue(), packageSearchParams.getMultiRoomChildren().get(entry.getKey())));
        }
        return arrayList;
    }

    @NotNull
    public static final SearchFormHelper getSearchFormHelper() {
        SearchFormHelper searchFormHelper2 = searchFormHelper;
        if (searchFormHelper2 != null) {
            return searchFormHelper2;
        }
        Intrinsics.m123828w("searchFormHelper");
        return null;
    }

    private static final List<TravelerDetailsInput> getTravelers(int i14, List<Integer> list, boolean z14) {
        ArrayList arrayList = new ArrayList();
        for (int i15 = 0; i15 < i14; i15++) {
            arrayList.add(new TravelerDetailsInput(null, fp3.f191230g, 1, null));
        }
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                arrayList.add(new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146518b(Integer.valueOf(iIntValue)), iIntValue <= 1 ? z14 ? fp3.f191232i : fp3.f191233j : fp3.f191231h));
            }
        }
        return arrayList;
    }

    public static final void setSearchFormHelper(@NotNull SearchFormHelper searchFormHelper2) {
        Intrinsics.checkNotNullParameter(searchFormHelper2, "<set-?>");
        searchFormHelper = searchFormHelper2;
    }

    private static final Date toDate(LocalDate localDate) {
        return new Date(localDate.getDayOfMonth(), localDate.getMonthValue(), localDate.getYear());
    }

    @NotNull
    public static final ak2 toGraphQlPackageType(@NotNull PackageSearchParams.PackageType packageType) {
        Intrinsics.checkNotNullParameter(packageType, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[packageType.ordinal()];
        if (i14 == 1) {
            return ak2.f187879h;
        }
        if (i14 == 2) {
            return ak2.f187878g;
        }
        if (i14 == 3) {
            return ak2.f187882k;
        }
        if (i14 == 4) {
            return ak2.f187880i;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final PackageDeepLink toPackageDeepLink(@NotNull PackageSearchParams packageSearchParams) {
        SuggestionV4.RegionNames regionNames;
        SuggestionV4.RegionNames regionNames2;
        Intrinsics.checkNotNullParameter(packageSearchParams, "<this>");
        PackageDeepLink packageDeepLink = new PackageDeepLink();
        SuggestionV4 destination = packageSearchParams.getDestination();
        String anyAvailableName = null;
        packageDeepLink.setHotelId(destination != null ? destination.hotelId : null);
        SuggestionV4 destination2 = packageSearchParams.getDestination();
        packageDeepLink.setPinnedHotelId(destination2 != null ? destination2.hotelId : null);
        SuggestionV4 origin = packageSearchParams.getOrigin();
        packageDeepLink.setOrigin((origin == null || (regionNames2 = origin.regionNames) == null) ? null : regionNames2.getAnyAvailableName());
        SuggestionV4 destination3 = packageSearchParams.getDestination();
        if (destination3 != null && (regionNames = destination3.regionNames) != null) {
            anyAvailableName = regionNames.getAnyAvailableName();
        }
        packageDeepLink.setDestination(anyAvailableName);
        packageDeepLink.setPackageType(packageSearchParams.getPackageType().getPackageIdentifier());
        packageDeepLink.setStartDate(packageSearchParams.getStartDate());
        packageDeepLink.setEndDate(packageSearchParams.getEndDate());
        packageDeepLink.setInfantSeatingInLap(Boolean.valueOf(packageSearchParams.getInfantSeatingInLap()));
        packageDeepLink.setMultiRoomAdults(C41077t.m123589B(packageSearchParams.getMultiRoomAdults()));
        Map<Integer, List<Integer>> multiRoomChildren = packageSearchParams.getMultiRoomChildren();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(multiRoomChildren.size()));
        Iterator<T> it = multiRoomChildren.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), CollectionsKt.m123358t1((Collection) entry.getValue()));
        }
        packageDeepLink.setMultiRoomChildren(C41077t.m123589B(linkedHashMap));
        packageDeepLink.setFlightCabinClass(packageSearchParams.getFlightCabinClass());
        packageDeepLink.setMisID(packageSearchParams.getMisID());
        packageDeepLink.setPartialStay(packageSearchParams.getIsHotelPartialDatesEnabled());
        packageDeepLink.setHotelCheckInDate(packageSearchParams.getHotelCheckInDate());
        packageDeepLink.setHotelCheckOutDate(packageSearchParams.getHotelCheckOutDate());
        return packageDeepLink;
    }

    public static final PackageSearchParams.PackageType toPackageType(@NotNull ak2 ak2Var) {
        Intrinsics.checkNotNullParameter(ak2Var, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$1[ak2Var.ordinal()];
        if (i14 == 1) {
            return PackageSearchParams.PackageType.FLIGHT_HOTEL;
        }
        if (i14 == 2) {
            return PackageSearchParams.PackageType.FLIGHT_CAR;
        }
        if (i14 == 3) {
            return PackageSearchParams.PackageType.HOTEL_CAR;
        }
        if (i14 != 4) {
            return null;
        }
        return PackageSearchParams.PackageType.FLIGHT_HOTEL_CAR;
    }

    @NotNull
    public static final PackagesSearchParams toPackagesSearchParams(@NotNull LodgingSRPParams lodgingSRPParams) {
        Intrinsics.checkNotNullParameter(lodgingSRPParams, "<this>");
        ak2 packageType = lodgingSRPParams.getPackageType();
        if (packageType == null) {
            packageType = ak2.f187883l;
        }
        ak2 ak2Var = packageType;
        com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 origin = lodgingSRPParams.getOrigin();
        com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 destination = lodgingSRPParams.getDestination();
        LocalDate checkIn = lodgingSRPParams.getCheckIn();
        Date date = checkIn != null ? toDate(checkIn) : null;
        LocalDate checkOut = lodgingSRPParams.getCheckOut();
        return new PackagesSearchParams(ak2Var, origin, destination, date, checkOut != null ? toDate(checkOut) : null, false, lodgingSRPParams.getMultiRoomAdults(), lodgingSRPParams.getMultiRoomChildren(), C41077t.m123590j(), C41077t.m123590j(), t11.f201226i, null, null);
    }

    public static final PrimaryCarCriteriaInput toPrimaryCarCriteriaInput(@NotNull PackageSearchParams packageSearchParams) {
        Intrinsics.checkNotNullParameter(packageSearchParams, "<this>");
        org.joda.time.LocalDate localDateValidateStartDate = SearchFormsUtilsKt.validateStartDate(packageSearchParams.getStartDate());
        org.joda.time.LocalDate localDateValidateEndDate = SearchFormsUtilsKt.validateEndDate(packageSearchParams.getEndDate(), localDateValidateStartDate, 3);
        CarRentalLocationInput carRentalLocationInputConvertSuggestion2CarRentalLocationInput = CarSearchFormUtilsKt.convertSuggestion2CarRentalLocationInput(packageSearchParams.getDestination());
        if (carRentalLocationInputConvertSuggestion2CarRentalLocationInput == null) {
            return null;
        }
        return new PrimaryCarCriteriaInput(new DateTimeInput(localDateValidateEndDate.getDayOfMonth(), 10, 30, localDateValidateEndDate.getMonthOfYear(), 0, localDateValidateEndDate.getYear()), null, new DateTimeInput(localDateValidateStartDate.getDayOfMonth(), 10, 30, localDateValidateStartDate.getMonthOfYear(), 0, localDateValidateStartDate.getYear()), carRentalLocationInputConvertSuggestion2CarRentalLocationInput, 2, null);
    }

    @NotNull
    public static final PrimaryFlightCriteriaInput toPrimaryFlightCriteriaInput(@NotNull PackageSearchParams packageSearchParams) {
        SuggestionV4.RegionNames regionNames;
        SuggestionV4.RegionNames regionNames2;
        Intrinsics.checkNotNullParameter(packageSearchParams, "<this>");
        org.joda.time.LocalDate localDateValidateStartDate = SearchFormsUtilsKt.validateStartDate(packageSearchParams.getStartDate());
        org.joda.time.LocalDate localDateValidateEndDate = SearchFormsUtilsKt.validateEndDate(packageSearchParams.getEndDate(), localDateValidateStartDate, 3);
        SuggestionV4 origin = packageSearchParams.getOrigin();
        String anyAvailableName = (origin == null || (regionNames2 = origin.regionNames) == null) ? null : regionNames2.getAnyAvailableName();
        String str = anyAvailableName == null ? "" : anyAvailableName;
        SuggestionV4 destination = packageSearchParams.getDestination();
        String anyAvailableName2 = (destination == null || (regionNames = destination.regionNames) == null) ? null : regionNames.getAnyAvailableName();
        String str2 = anyAvailableName2 == null ? "" : anyAvailableName2;
        String flightCabinClass = packageSearchParams.getFlightCabinClass();
        t11 t11VarM158329b = flightCabinClass != null ? t11.INSTANCE.m158329b(flightCabinClass) : null;
        String str3 = str2;
        String str4 = str;
        return new PrimaryFlightCriteriaInput(C41063f.m123530q(new FlightsJourneyCriteriaInput(null, LocalDateGraphQLExtensionKt.toDateInput(localDateValidateStartDate), str3, null, null, str4, null, 89, null), new FlightsJourneyCriteriaInput(null, LocalDateGraphQLExtensionKt.toDateInput(localDateValidateEndDate), str4, null, null, str3, null, 89, null)), AbstractC46506w0.INSTANCE.m146519c(t11VarM158329b != null ? new FlightsSearchPreferencesInput(null, null, t11VarM158329b, 3, null) : null), getAllTravelers(packageSearchParams), ud1.f202151i);
    }

    public static final PrimaryPropertyCriteriaInput toPrimaryPropertyCriteriaInput(@NotNull PackageSearchParams packageSearchParams) {
        DestinationInput destinationInput;
        Intrinsics.checkNotNullParameter(packageSearchParams, "<this>");
        Boolean isHotelPartialDatesEnabled = packageSearchParams.getIsHotelPartialDatesEnabled();
        Boolean bool = Boolean.TRUE;
        org.joda.time.LocalDate localDateValidateStartDate = SearchFormsUtilsKt.validateStartDate(Intrinsics.m123810e(isHotelPartialDatesEnabled, bool) ? packageSearchParams.getHotelCheckInDate() : packageSearchParams.getStartDate());
        AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(SearchFormsUtilsKt.getPropertyDateRange(localDateValidateStartDate, SearchFormsUtilsKt.validateEndDate(Intrinsics.m123810e(packageSearchParams.getIsHotelPartialDatesEnabled(), bool) ? packageSearchParams.getHotelCheckOutDate() : packageSearchParams.getEndDate(), localDateValidateStartDate, 3)));
        SuggestionV4 destination = packageSearchParams.getDestination();
        if (destination == null || (destinationInput = HotelGraphQLSearchExtensionsKt.toDestinationInput(destination, true)) == null) {
            return null;
        }
        return new PrimaryPropertyCriteriaInput(abstractC46506w0M146519c, destinationInput, AbstractC46506w0.a.f186573b, getRooms(packageSearchParams));
    }

    @NotNull
    public static final PackagesSearchParams toPackagesSearchParams(@NotNull FlightSRPParams flightSRPParams) {
        Intrinsics.checkNotNullParameter(flightSRPParams, "<this>");
        ak2 packageType = flightSRPParams.getPackageType();
        if (packageType == null) {
            packageType = ak2.f187883l;
        }
        return new PackagesSearchParams(packageType, flightSRPParams.m206375h().get(0).getOrigin(), flightSRPParams.m206375h().get(0).getDestination(), flightSRPParams.m206375h().get(0).getStartDate(), flightSRPParams.getFlightsTripType() == ud1.f202151i ? flightSRPParams.m206375h().get(0).getEndDate() : null, false, C41076s.m123584f(TuplesKt.m122991a(1, Integer.valueOf(flightSRPParams.getAdults()))), C41076s.m123584f(TuplesKt.m122991a(1, flightSRPParams.m206371d())), C41076s.m123584f(TuplesKt.m122991a(1, flightSRPParams.m206373f())), C41076s.m123584f(TuplesKt.m122991a(1, flightSRPParams.m206374g())), C65770d.m206378a(flightSRPParams.getCabinClass()), null, null, 6144, null);
    }
}
