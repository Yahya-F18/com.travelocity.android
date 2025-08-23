package com.expedia.packages.hotels.helpers;

import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.bookings.androidcommon.socialshare.data.ShareData;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.packages.shared.PackagesSharedViewModel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ud1;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageHotelDetailsHelper.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\tJ$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0013H\u0002¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/packages/hotels/helpers/PackageHotelDetailsHelper;", "", "<init>", "()V", "getSharedData", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;", "offerResponse", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse;", "brandName", "", "pkgSearchVm", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "evaluatedBucketId", "regionId", "addRoomData", "", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/bookings/data/packages/PackageSearchParams;", "map", "", "Companion", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackageHotelDetailsHelper {
    public static final int $stable = 0;

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    private static final String DESTINATION = "destination";

    @NotNull
    private static final String END_DATE = "endDate";

    @NotNull
    private static final String FLIGHT_CABIN_CLASS = "flightCabinClass";

    @NotNull
    private static final String INFANT_SEAT = "infantSeatingInLap";

    @NotNull
    private static final String MIS_ID = "misId";

    @NotNull
    private static final String ORIGIN = "origin";

    @NotNull
    private static final String PACKAGE_TYPE = "packageType";

    @NotNull
    private static final String PARTIAL_STAY = "partialStay";

    @NotNull
    private static final String START_DATE = "startDate";

    @NotNull
    private static final String TRIP_TYPE = "tripType";

    @NotNull
    private static final String WEBVIEW_PARAMETER_KEY = "webview";

    /* compiled from: PackageHotelDetailsHelper.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/packages/hotels/helpers/PackageHotelDetailsHelper$Companion;", "", "<init>", "()V", "START_DATE", "", "END_DATE", "DESTINATION", "ORIGIN", "FLIGHT_CABIN_CLASS", "PARTIAL_STAY", "INFANT_SEAT", "TRIP_TYPE", "MIS_ID", "PACKAGE_TYPE", "WEBVIEW_PARAMETER_KEY", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final void addRoomData(PackageSearchParams params, Map<String, String> map) {
        for (Map.Entry<Integer, Integer> entry : params.getMultiRoomAdults().entrySet()) {
            String str = PackageUnrealDealsConstantsKt.CARD_LINK_ROOM_PREFIX + entry.getKey();
            String string = PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX + entry.getValue();
            List<Integer> list = params.getMultiRoomChildren().get(entry.getKey());
            if (list != null) {
                Iterator<Integer> it = list.iterator();
                while (it.hasNext()) {
                    int iIntValue = it.next().intValue();
                    StringBuilder sb4 = new StringBuilder(string);
                    sb4.append(":c" + iIntValue);
                    string = sb4.toString();
                }
            }
            map.put(str, string);
        }
    }

    public static /* synthetic */ ShareData getSharedData$default(PackageHotelDetailsHelper packageHotelDetailsHelper, HotelOffersResponse hotelOffersResponse, String str, PackagesSharedViewModel packagesSharedViewModel, String str2, String str3, int i14, Object obj) {
        if ((i14 & 16) != 0) {
            str3 = null;
        }
        return packageHotelDetailsHelper.getSharedData(hotelOffersResponse, str, packagesSharedViewModel, str2, str3);
    }

    @NotNull
    public final ShareData getSharedData(@NotNull HotelOffersResponse offerResponse, @NotNull String brandName, @NotNull PackagesSharedViewModel pkgSearchVm, @NotNull String evaluatedBucketId, String regionId) {
        String originId;
        String destinationId;
        ud1 tripType;
        FlightSearchParams.TripType tripType2;
        SuggestionV4.RegionNames regionNames;
        SuggestionV4.RegionNames regionNames2;
        Intrinsics.checkNotNullParameter(offerResponse, "offerResponse");
        Intrinsics.checkNotNullParameter(brandName, "brandName");
        Intrinsics.checkNotNullParameter(pkgSearchVm, "pkgSearchVm");
        Intrinsics.checkNotNullParameter(evaluatedBucketId, "evaluatedBucketId");
        PackageSearchParams packageSearchParams = pkgSearchVm.getPackageSearchParams();
        Map<String, String> mapM123589B = C41077t.m123589B(C41077t.m123590j());
        FlightSearchParams flightSearchParamsConvertToFlightSearchParams = packageSearchParams.convertToFlightSearchParams();
        String str = offerResponse.hotelName;
        if (str == null) {
            str = "";
        }
        String str2 = offerResponse.hotelId;
        String str3 = offerResponse.checkInDate;
        if (str3 == null) {
            str3 = "";
        }
        mapM123589B.put("startDate", str3);
        String str4 = offerResponse.checkOutDate;
        if (str4 == null) {
            str4 = "";
        }
        mapM123589B.put("endDate", str4);
        SuggestionV4 origin = packageSearchParams.getOrigin();
        if ((origin == null || (regionNames2 = origin.regionNames) == null || (originId = regionNames2.fullName) == null) && (originId = packageSearchParams.getOriginId()) == null) {
            originId = "";
        }
        mapM123589B.put("origin", originId);
        SuggestionV4 destination = packageSearchParams.getDestination();
        if ((destination == null || (regionNames = destination.regionNames) == null || (destinationId = regionNames.fullName) == null) && (destinationId = packageSearchParams.getDestinationId()) == null) {
            destinationId = "";
        }
        mapM123589B.put("destination", destinationId);
        String flightCabinClass = packageSearchParams.getFlightCabinClass();
        if (flightCabinClass == null) {
            flightCabinClass = "";
        }
        mapM123589B.put(FLIGHT_CABIN_CLASS, flightCabinClass);
        mapM123589B.put(PARTIAL_STAY, String.valueOf(BoolExtensionsKt.orFalse(packageSearchParams.getIsHotelPartialDatesEnabled())));
        mapM123589B.put(INFANT_SEAT, String.valueOf(packageSearchParams.getInfantSeatingInLap()));
        if (flightSearchParamsConvertToFlightSearchParams == null || (tripType2 = flightSearchParamsConvertToFlightSearchParams.getTripType()) == null || (tripType = tripType2.getTripType()) == null) {
            tripType = ud1.f202152j;
        }
        mapM123589B.put("tripType", tripType.toString());
        MultiItemSessionInfo multiItemSessionInfo = offerResponse.sessionInfo;
        String sessionId = multiItemSessionInfo != null ? multiItemSessionInfo.getSessionId() : null;
        mapM123589B.put(MIS_ID, sessionId != null ? sessionId : "");
        mapM123589B.put(PACKAGE_TYPE, packageSearchParams.getPackageType().getPackageIdentifier());
        mapM123589B.put(WEBVIEW_PARAMETER_KEY, "false");
        addRoomData(packageSearchParams, mapM123589B);
        Intrinsics.m123812g(str2);
        String hotelId = offerResponse.hotelId;
        Intrinsics.checkNotNullExpressionValue(hotelId, "hotelId");
        return new ShareData.HotelInfoPackage(str, brandName, str2, evaluatedBucketId, mapM123589B, regionId, hotelId);
    }
}
