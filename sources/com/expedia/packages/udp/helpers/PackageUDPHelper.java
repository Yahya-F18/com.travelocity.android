package com.expedia.packages.udp.helpers;

import com.expedia.bookings.androidcommon.socialshare.data.ShareData;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.shared.data.Date;
import com.expedia.packages.shared.data.FlightNaturalKey;
import com.expedia.packages.shared.data.PropertyNaturalKey;
import com.expedia.packages.shared.data.Room;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageUDPHelper.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J*\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00140\u000eH\u0002¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/packages/udp/helpers/PackageUDPHelper;", "", "<init>", "()V", "getSharedData", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;", "brandName", "", "pkgSearchVm", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "shoppingPathPrimers", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "getDepartureDate", "list", "", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers$JourneyCriteria;", "getRooms", "", "map", "", "Lcom/expedia/packages/shared/data/Room;", "Companion", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackageUDPHelper {
    public static final int $stable = 0;

    @NotNull
    private static final String ACTION = "action";

    @NotNull
    private static final String AGES = "ages";

    @NotNull
    private static final String ARRIVAL_CITY = "acty";

    @NotNull
    private static final String CADT = "cadt";

    @NotNull
    private static final String CCHL = "cchl";

    @NotNull
    private static final String CHECKOUT_DATE = "checkOutDate";

    @NotNull
    private static final String CHECK_IN_DATE = "checkInDate";

    @NotNull
    private static final String CROOM = "crom";

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    private static final String DDTE = "ddte";

    @NotNull
    private static final String DEPARTURE_CITY = "dcty";

    @NotNull
    private static final String DESTINATION_ID = "destinationId";

    @NotNull
    private static final String FLIGHT_PI_ID = "flightPIID";

    @NotNull
    private static final String FORWARD_OUT_TO = "forwardOutTo";

    @NotNull
    private static final String HOTEL_ID = "hotelId";

    @NotNull
    private static final String INVENTORY_TYPE = "inventoryType";

    @NotNull
    private static final String MIS_ID = "misId";

    @NotNull
    private static final String MULTI_ITEM_PRICE_TOKEN = "mipt";

    @NotNull
    private static final String PACKAGE_TYPE = "packageType";

    @NotNull
    private static final String PTYP = "ptyp";

    @NotNull
    private static final String RATE_PLAN_CODE = "ratePlanCode";

    @NotNull
    private static final String ROOM_TYPE_CODE = "roomTypeCode";

    /* compiled from: PackageUDPHelper.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/packages/udp/helpers/PackageUDPHelper$Companion;", "", "<init>", "()V", "CHECK_IN_DATE", "", "CHECKOUT_DATE", "RATE_PLAN_CODE", "ROOM_TYPE_CODE", "INVENTORY_TYPE", "MIS_ID", "DESTINATION_ID", "PACKAGE_TYPE", "PTYP", "DEPARTURE_CITY", "ARRIVAL_CITY", "DDTE", "CROOM", "CADT", "CCHL", "AGES", "HOTEL_ID", "FLIGHT_PI_ID", "MULTI_ITEM_PRICE_TOKEN", "FORWARD_OUT_TO", "ACTION", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final String getDepartureDate(List<ShoppingPathPrimers.FlightPrimers.JourneyCriteria> list) {
        ShoppingPathPrimers.FlightPrimers.JourneyCriteria journeyCriteria = (ShoppingPathPrimers.FlightPrimers.JourneyCriteria) CollectionsKt.m123365x0(list, 0);
        Date departureDate = journeyCriteria != null ? journeyCriteria.getDepartureDate() : null;
        ShoppingPathPrimers.FlightPrimers.JourneyCriteria journeyCriteria2 = (ShoppingPathPrimers.FlightPrimers.JourneyCriteria) CollectionsKt.m123365x0(list, list.size() - 1);
        Date departureDate2 = journeyCriteria2 != null ? journeyCriteria2.getDepartureDate() : null;
        if (departureDate == null || departureDate2 == null) {
            return "";
        }
        return "L1:" + departureDate.getYear() + FlightsConstants.MINUS_OPERATOR + departureDate.getMonth() + FlightsConstants.MINUS_OPERATOR + departureDate.getDay() + ",L2:" + departureDate2.getYear() + FlightsConstants.MINUS_OPERATOR + departureDate2.getMonth() + FlightsConstants.MINUS_OPERATOR + departureDate2.getDay();
    }

    private final void getRooms(Map<String, String> map, List<Room> list) {
        map.put(CROOM, String.valueOf(list.size()));
        String string = "";
        String string2 = "";
        String string3 = string2;
        int i14 = 1;
        for (Room room : list) {
            StringBuilder sb4 = new StringBuilder(string);
            sb4.append("R" + i14 + ":" + room.getNumberOfAdults());
            string = sb4.toString();
            if (!room.getChildAges().isEmpty()) {
                StringBuilder sb5 = new StringBuilder(string2);
                sb5.append("R" + i14 + ":" + room.getChildAges().size());
                string2 = sb5.toString();
                if (string3.length() > 0) {
                    string3 = string3 + ",";
                }
                Iterator<Integer> it = room.getChildAges().iterator();
                int i15 = 1;
                while (it.hasNext()) {
                    int iIntValue = it.next().intValue();
                    StringBuilder sb6 = new StringBuilder(string3);
                    sb6.append("R" + i14 + ":" + iIntValue);
                    string3 = sb6.toString();
                    if (i15 != room.getChildAges().size()) {
                        string3 = string3 + ",";
                        i15++;
                    }
                }
            }
            if (i14 != list.size()) {
                string = string + ",";
                if (!room.getChildAges().isEmpty()) {
                    string2 = string2 + ",";
                }
                i14++;
            }
        }
        map.put(CADT, string);
        if (string2.length() > 0) {
            map.put(CCHL, string2);
            map.put(AGES, string3);
        }
    }

    @NotNull
    public final ShareData getSharedData(@NotNull String brandName, @NotNull PackagesSharedViewModel pkgSearchVm, @NotNull ShoppingPathPrimers shoppingPathPrimers) {
        String str;
        String str2;
        String str3;
        SuggestionV4.HierarchyInfo hierarchyInfo;
        SuggestionV4.Airport airport;
        String str4;
        SuggestionV4.HierarchyInfo hierarchyInfo2;
        SuggestionV4.Airport airport2;
        SuggestionV4.HierarchyInfo hierarchyInfo3;
        SuggestionV4.Airport airport3;
        SuggestionV4.HierarchyInfo hierarchyInfo4;
        SuggestionV4.Airport airport4;
        List<ShoppingPathPrimers.FlightPrimers.JourneyCriteria> journeyCriteria;
        List<Room> rooms;
        Intrinsics.checkNotNullParameter(brandName, "brandName");
        Intrinsics.checkNotNullParameter(pkgSearchVm, "pkgSearchVm");
        Intrinsics.checkNotNullParameter(shoppingPathPrimers, "shoppingPathPrimers");
        PackageSearchParams packageSearchParams = pkgSearchVm.getPackageSearchParams();
        Map<String, String> mapM123589B = C41077t.m123589B(C41077t.m123590j());
        mapM123589B.put(CHECK_IN_DATE, String.valueOf(packageSearchParams.getStartDate()));
        mapM123589B.put(CHECKOUT_DATE, String.valueOf(packageSearchParams.getEndDate()));
        ShoppingPathPrimers.PropertyPrimers propertyPrimers = shoppingPathPrimers.getPropertyPrimers();
        String str5 = "";
        if (propertyPrimers != null) {
            PropertyNaturalKey propertyNaturalKey = propertyPrimers.getPropertyNaturalKey();
            String ratePlanId = propertyNaturalKey != null ? propertyNaturalKey.getRatePlanId() : null;
            if (ratePlanId == null) {
                ratePlanId = "";
            }
            mapM123589B.put(RATE_PLAN_CODE, ratePlanId);
            PropertyNaturalKey propertyNaturalKey2 = propertyPrimers.getPropertyNaturalKey();
            String roomTypeId = propertyNaturalKey2 != null ? propertyNaturalKey2.getRoomTypeId() : null;
            if (roomTypeId == null) {
                roomTypeId = "";
            }
            mapM123589B.put(ROOM_TYPE_CODE, roomTypeId);
            PropertyNaturalKey propertyNaturalKey3 = propertyPrimers.getPropertyNaturalKey();
            mapM123589B.put(INVENTORY_TYPE, String.valueOf(propertyNaturalKey3 != null ? propertyNaturalKey3.getInventoryType() : null));
            PropertyNaturalKey propertyNaturalKey4 = propertyPrimers.getPropertyNaturalKey();
            String propertyId = propertyNaturalKey4 != null ? propertyNaturalKey4.getPropertyId() : null;
            if (propertyId == null) {
                propertyId = "";
            }
            mapM123589B.put("hotelId", propertyId);
            PropertyNaturalKey propertyNaturalKey5 = propertyPrimers.getPropertyNaturalKey();
            if (propertyNaturalKey5 != null && (rooms = propertyNaturalKey5.getRooms()) != null) {
                getRooms(mapM123589B, rooms);
            }
        }
        ShoppingPathPrimers.FlightPrimers flightPrimers = shoppingPathPrimers.getFlightPrimers();
        if (flightPrimers != null) {
            ShoppingPathPrimers.FlightPrimers.DetailsCriteria detailsCriteria = flightPrimers.getDetailsCriteria();
            String departureDate = (detailsCriteria == null || (journeyCriteria = detailsCriteria.getJourneyCriteria()) == null) ? null : getDepartureDate(journeyCriteria);
            if (departureDate == null) {
                departureDate = "";
            }
            mapM123589B.put(DDTE, departureDate);
            FlightNaturalKey naturalKey = flightPrimers.getNaturalKey();
            String offerToken = naturalKey != null ? naturalKey.getOfferToken() : null;
            if (offerToken == null) {
                offerToken = "";
            }
            mapM123589B.put(FLIGHT_PI_ID, offerToken);
        }
        String sessionId = shoppingPathPrimers.getSessionId();
        if (sessionId == null) {
            sessionId = "";
        }
        mapM123589B.put(MIS_ID, sessionId);
        String destinationId = packageSearchParams.getDestinationId();
        if (destinationId == null) {
            destinationId = "";
        }
        mapM123589B.put(DESTINATION_ID, destinationId);
        mapM123589B.put(MULTI_ITEM_PRICE_TOKEN, pkgSearchVm.getFlightsRateDetailsFragmentDataHandler().getFlightsPriceToken());
        mapM123589B.put(PACKAGE_TYPE, packageSearchParams.getPackageType().getPackageIdentifier());
        SuggestionV4 origin = packageSearchParams.getOrigin();
        if (origin == null || (hierarchyInfo4 = origin.hierarchyInfo) == null || (airport4 = hierarchyInfo4.airport) == null || (str = airport4.airportCode) == null) {
            str = "";
        }
        SuggestionV4 destination = packageSearchParams.getDestination();
        if (destination == null || (hierarchyInfo3 = destination.hierarchyInfo) == null || (airport3 = hierarchyInfo3.airport) == null || (str2 = airport3.airportCode) == null) {
            str2 = "";
        }
        mapM123589B.put(DEPARTURE_CITY, "L1:" + str + ",L2:" + str2);
        SuggestionV4 destination2 = packageSearchParams.getDestination();
        if (destination2 == null || (hierarchyInfo2 = destination2.hierarchyInfo) == null || (airport2 = hierarchyInfo2.airport) == null || (str3 = airport2.airportCode) == null) {
            str3 = "";
        }
        SuggestionV4 origin2 = packageSearchParams.getOrigin();
        if (origin2 != null && (hierarchyInfo = origin2.hierarchyInfo) != null && (airport = hierarchyInfo.airport) != null && (str4 = airport.airportCode) != null) {
            str5 = str4;
        }
        mapM123589B.put(ARRIVAL_CITY, "L1:" + str3 + ",L2:" + str5);
        mapM123589B.put("action", "UnifiedDetailsWidget%40showDetailsForDeepLink");
        mapM123589B.put(PTYP, "multiitem");
        mapM123589B.put(FORWARD_OUT_TO, "UDP");
        return new ShareData.PackageUDP(brandName, mapM123589B, null, 4, null);
    }
}
