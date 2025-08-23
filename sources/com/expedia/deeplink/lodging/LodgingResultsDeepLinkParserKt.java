package com.expedia.deeplink.lodging;

import com.expedia.bookings.data.SimpleChildTraveler;
import com.expedia.bookings.deeplink.DeepLink;
import com.expedia.bookings.deeplink.HotelDeepLink;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.data.lodging.LodgingSearchParams;
import com.expedia.deeplink.UniversalFilterDeepLinkParserKt;
import com.expedia.deeplink.handler.ShoppingDeepLinkHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41404j;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;

/* compiled from: LodgingResultsDeepLinkParser.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\u0014\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0002\u001a\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"LODGING_CONTAINER_LOGGER", "", "parseLodgingSearchParams", "Lcom/expedia/data/lodging/LodgingSearchParams;", "hotelDeepLink", "Lcom/expedia/bookings/deeplink/HotelDeepLink;", "shoppingDeepLinkHandler", "Lcom/expedia/deeplink/handler/ShoppingDeepLinkHandler;", "getCoordinates", "Lcom/expedia/data/lodging/LodgingSearchParams$LatLng;", ShoppingDeeplinkValues.PARAMS_COORDINATES, "deeplink", "Lokhttp3/HttpUrl;", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LodgingResultsDeepLinkParserKt {

    @NotNull
    public static final String LODGING_CONTAINER_LOGGER = "LodgingContainerLogger";

    private static final LodgingSearchParams.LatLng getCoordinates(String str) {
        List listSplit$default;
        if (str == null || (listSplit$default = StringsKt.split$default(str, new String[]{","}, false, 0, 6, null)) == null || listSplit$default.size() != 2) {
            return null;
        }
        String str2 = (String) CollectionsKt.firstOrNull(listSplit$default);
        Double dM130396m = str2 != null ? C41404j.m130396m(str2) : null;
        String str3 = (String) CollectionsKt.m123306I0(listSplit$default);
        Double dM130396m2 = str3 != null ? C41404j.m130396m(str3) : null;
        if (dM130396m == null || dM130396m2 == null) {
            return null;
        }
        return new LodgingSearchParams.LatLng(dM130396m.doubleValue(), dM130396m2.doubleValue());
    }

    @NotNull
    public static final LodgingSearchParams parseLodgingSearchParams(@NotNull HotelDeepLink hotelDeepLink, @NotNull ShoppingDeepLinkHandler shoppingDeepLinkHandler) {
        List<Integer> listM123527n;
        Intrinsics.checkNotNullParameter(hotelDeepLink, "hotelDeepLink");
        Intrinsics.checkNotNullParameter(shoppingDeepLinkHandler, "shoppingDeepLinkHandler");
        LodgingSearchParams.Builder builder = new LodgingSearchParams.Builder(null, null, 3, null);
        DeepLink deepLinkSanitizeDeeplink = shoppingDeepLinkHandler.sanitizeDeeplink(hotelDeepLink, LineOfBusiness.HOTELS);
        HotelDeepLink hotelDeepLink2 = deepLinkSanitizeDeeplink instanceof HotelDeepLink ? (HotelDeepLink) deepLinkSanitizeDeeplink : null;
        if (hotelDeepLink2 == null) {
            hotelDeepLink2 = hotelDeepLink;
        }
        String location = hotelDeepLink2.getLocation();
        if (location != null) {
            builder.destination(C41062e.m123518e(location)).destinationDisplayNames(C41062e.m123518e(location));
        }
        Boolean shopWithPoints = hotelDeepLink2.getShopWithPoints();
        LodgingSearchParams.Builder builderEnd = builder.shopWithPoints(shopWithPoints != null ? shopWithPoints.booleanValue() : false).start(hotelDeepLink2.getCheckInDate()).end(hotelDeepLink2.getCheckOutDate());
        String selectedHotelId = hotelDeepLink2.getSelectedHotelId();
        if (selectedHotelId == null) {
            selectedHotelId = "";
        }
        LodgingSearchParams.Builder builderAdultCount = builderEnd.selectedHotelId(selectedHotelId).regionId(hotelDeepLink2.getRegionId()).adultCount(hotelDeepLink2.getNumAdults());
        List<SimpleChildTraveler> children = hotelDeepLink2.getChildren();
        if (children != null) {
            List<SimpleChildTraveler> list = children;
            listM123527n = new ArrayList<>(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(Integer.valueOf(((SimpleChildTraveler) it.next()).getAge()));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        builderAdultCount.childCount(listM123527n).adultsRoomMap(hotelDeepLink2.getMultiRoomAdults()).childrenRoomsMap(hotelDeepLink2.getMultiRoomChildren()).searchId(hotelDeepLink2.getSearchId()).privacyTrackingState(hotelDeepLink2.getPrivacyTrackingState()).searchOfferData(hotelDeepLink2.getSearchOfferData()).heroImageId(hotelDeepLink2.getHeroImageId()).metaDistributionPartnersDetails(hotelDeepLink2.getMetaDistributionPartnersDetails()).tripAdvisorMarketingDetails(hotelDeepLink2.getTripAdvisorMarketingDetails()).searchEngineMarketingCodeId(hotelDeepLink2.getSearchEngineMarketingCodeId()).searchEngineMarketingDetail(hotelDeepLink2.getSearchEngineMarketingDetail());
        if (hotelDeepLink2.getFlexibleDates() != null || hotelDeepLink2.getFlexibleSearchRanges() != null) {
            String flexibleDates = hotelDeepLink2.getFlexibleDates();
            Boolean boolValueOf = Boolean.valueOf(Intrinsics.m123810e(hotelDeepLink2.getFlexibleSearchRequirement(), "INCLUDE_WEEKEND"));
            List<String> flexibleSearchRanges = hotelDeepLink2.getFlexibleSearchRanges();
            if (flexibleSearchRanges == null) {
                flexibleSearchRanges = C41063f.m123527n();
            }
            builder.lodgingFlexibleSearchData(new LodgingSearchParams.LodgingFlexibleSearchData(flexibleDates, boolValueOf, flexibleSearchRanges));
        }
        builder.universalFilterParams(UniversalFilterDeepLinkParserKt.parseUniversalFilterParams(hotelDeepLink));
        LodgingSearchParams.LatLng coordinates = getCoordinates(hotelDeepLink2.getLatLong());
        if (coordinates != null) {
            builder.coordinates(coordinates);
        }
        return builder.build();
    }

    @NotNull
    public static final LodgingSearchParams parseLodgingSearchParams(@NotNull HttpUrl deeplink, @NotNull ShoppingDeepLinkHandler shoppingDeepLinkHandler) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(shoppingDeepLinkHandler, "shoppingDeepLinkHandler");
        LodgingSearchParams.Builder builder = new LodgingSearchParams.Builder(null, null, 3, null);
        DeepLink deepLink = shoppingDeepLinkHandler.parseDeepLink(deeplink, false);
        if (deepLink instanceof HotelDeepLink) {
            LodgingSearchParams lodgingSearchParams = parseLodgingSearchParams((HotelDeepLink) deepLink, shoppingDeepLinkHandler);
            C78546a.INSTANCE.m246645k(LODGING_CONTAINER_LOGGER).mo246636a("SearchParams created --> %s", lodgingSearchParams);
            return lodgingSearchParams;
        }
        C78546a.INSTANCE.m246645k(LODGING_CONTAINER_LOGGER).mo246636a("SearchParams empty", new Object[0]);
        return builder.build();
    }
}
