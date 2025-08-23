package com.expedia.bookings.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.hotels.HotelFilterOptions;
import com.expedia.bookings.data.hotels.HotelFlexibleSearchData;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.cars.utils.Navigation;
import com.expedia.shoppingnavigation.ShoppingNavigationActivity;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ke.Image;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingContainerCreator.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a,\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t\u001a\"\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t\u001a\u001e\u0010\f\u001a\u00020\u0005*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u001a\u0014\u0010\u0011\u001a\u00020\u0001*\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002\u001a\u0014\u0010\u0014\u001a\u00020\u0001*\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002\u001a\u0014\u0010\u0015\u001a\u00020\u0001*\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002\u001a\u0014\u0010\u0016\u001a\u00020\u0001*\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002\u001a0\u0010\u0017\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u001a\u0010\u0018\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001a0\u0019H\u0002\u001a&\u0010\u001b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e¨\u0006\u001f"}, m122960d2 = {"openUniversalShoppingContainer", "", "context", "Landroid/content/Context;", "url", "", "requestCode", "", "isInternalDeepLink", "", "createUniversalShoppingContainerIntent", "Landroid/content/Intent;", "createShoppingDeeplink", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "endPointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "hotelId", "addDestinationParams", "builder", "Lokhttp3/HttpUrl$Builder;", "addDateParams", "addTravelerParams", "addFilterParams", "appendQueryParamsToUrl", Navigation.CAR_SEARCH_PARAMS, "", "Lkotlin/Pair;", "appendExtraParameters", "searchParams", Constants.PRODUCT_HOTEL, "Lcom/expedia/bookings/data/hotels/Hotel;", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ShoppingContainerCreatorKt {
    private static final void addDateParams(HotelSearchParams hotelSearchParams, HttpUrl.Builder builder) {
        builder.addQueryParameter("startDate", String.valueOf(hotelSearchParams.getStartDate()));
        builder.addQueryParameter("endDate", String.valueOf(hotelSearchParams.getEndDate()));
        HotelFlexibleSearchData hotelFlexibleSearchData = hotelSearchParams.getHotelFlexibleSearchData();
        if (hotelFlexibleSearchData != null) {
            builder.addQueryParameter(ShoppingDeeplinkValues.PARAMS_FLEXIBILITY, hotelFlexibleSearchData.getSelectedFlexibleValue());
            if (!hotelFlexibleSearchData.getSearchRanges().isEmpty()) {
                Iterator<T> it = hotelFlexibleSearchData.getSearchRanges().iterator();
                while (it.hasNext()) {
                    builder.addQueryParameter(ShoppingDeeplinkValues.PARAMS_FLEXIBLE_SEARCH_RANGES, (String) it.next());
                }
            }
            if (Intrinsics.m123810e(hotelFlexibleSearchData.getMustIncludeWeekend(), Boolean.TRUE)) {
                builder.addQueryParameter(ShoppingDeeplinkValues.PARAMS_FLEXIBLE_SEARCH_REQUIREMENT, "INCLUDE_WEEKEND");
            }
        }
    }

    private static final void addDestinationParams(HotelSearchParams hotelSearchParams, HttpUrl.Builder builder) {
        String anyAvailableName;
        SuggestionV4 destination = hotelSearchParams.getDestination();
        if (destination == null) {
            destination = hotelSearchParams.getSuggestion();
        }
        SuggestionV4.RegionNames regionNames = destination.regionNames;
        if (regionNames != null && (anyAvailableName = regionNames.getAnyAvailableName()) != null) {
            builder.addQueryParameter("destination", anyAvailableName);
        }
        builder.addQueryParameter(ShoppingDeeplinkValues.PARAMS_CURRENT_SEARCH, String.valueOf(destination.isCurrentLocationSearch()));
        String str = destination.gaiaId;
        if (str != null) {
            builder.addQueryParameter("regionId", str);
        }
        String str2 = destination.hotelId;
        if (str2 != null) {
            builder.addQueryParameter("selected", str2);
        }
        SuggestionV4.LatLng latLng = destination.coordinates;
        if (latLng != null) {
            builder.addQueryParameter(ShoppingDeeplinkValues.PARAMS_COORDINATES, latLng.lat + "," + latLng.lng);
        }
    }

    private static final void addFilterParams(HotelSearchParams hotelSearchParams, HttpUrl.Builder builder) {
        HashSet<String> amenities;
        HotelFilterOptions filterOptions = hotelSearchParams.getFilterOptions();
        if (filterOptions == null || (amenities = filterOptions.getAmenities()) == null || !amenities.contains("PETS")) {
            return;
        }
        builder.addQueryParameter("house_rules_group", "pets_allowed");
        builder.addQueryParameter(Constants.HOTEL_FILTER_AMENITIES_KEY, "PETS");
    }

    private static final void addTravelerParams(HotelSearchParams hotelSearchParams, HttpUrl.Builder builder) {
        builder.addQueryParameter("adults", CollectionsKt.m123302E0(hotelSearchParams.getMultiRoomAdults().values(), ",", null, null, 0, null, null, 62, null));
        Map<Integer, List<Integer>> multiRoomChildren = hotelSearchParams.getMultiRoomChildren();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Integer, List<Integer>> entry : multiRoomChildren.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            List<Integer> value = entry.getValue();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(value, 10));
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                arrayList2.add(iIntValue + "_" + ((Number) it.next()).intValue());
            }
            C41068k.m123544E(arrayList, arrayList2);
        }
        builder.addQueryParameter("children", CollectionsKt.m123302E0(arrayList, ",", null, null, 0, null, null, 62, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String appendExtraParameters(java.lang.String r12, com.expedia.bookings.data.hotels.HotelSearchParams r13, com.expedia.bookings.data.hotels.Hotel r14) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r1 = "privacyTrackingState"
            r2 = 0
            if (r13 == 0) goto L46
            md0.ge3 r3 = r13.getFilterCriteria()
            if (r3 == 0) goto L46
            ma.w0 r3 = r3.m150482g()
            if (r3 == 0) goto L46
            java.lang.Object r3 = r3.m146515a()
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L46
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L24:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L3c
            java.lang.Object r4 = r3.next()
            r5 = r4
            md0.t93 r5 = (md0.SelectedValueInput) r5
            java.lang.String r5 = r5.getId()
            boolean r5 = kotlin.jvm.internal.Intrinsics.m123810e(r5, r1)
            if (r5 == 0) goto L24
            goto L3d
        L3c:
            r4 = r2
        L3d:
            md0.t93 r4 = (md0.SelectedValueInput) r4
            if (r4 == 0) goto L46
            java.lang.String r3 = r4.getValue()
            goto L47
        L46:
            r3 = r2
        L47:
            if (r13 == 0) goto L56
            boolean r4 = r13.getShopWithPoints()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.String r4 = r4.toString()
            goto L57
        L56:
            r4 = r2
        L57:
            java.lang.String r5 = "shopWithPoints"
            kotlin.Pair r4 = kotlin.TuplesKt.m122991a(r5, r4)
            r0.add(r4)
            kotlin.Pair r1 = kotlin.TuplesKt.m122991a(r1, r3)
            r0.add(r1)
            if (r13 == 0) goto L75
            java.lang.Integer r13 = r13.getMarketingChannelTypeCode()
            if (r13 == 0) goto L75
            java.lang.String r13 = r13.toString()
            goto L76
        L75:
            r13 = r2
        L76:
            java.lang.String r1 = "mctc"
            kotlin.Pair r13 = kotlin.TuplesKt.m122991a(r1, r13)
            r0.add(r13)
            if (r14 == 0) goto Lab
            boolean r13 = r14.getIsMESOAd()
            if (r13 != 0) goto Lab
            java.util.List r13 = r14.getHotelImageList()
            if (r13 == 0) goto La2
            r3 = r13
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            com.expedia.bookings.utils.j0 r9 = new com.expedia.bookings.utils.j0
            r9.<init>()
            r10 = 30
            r11 = 0
            java.lang.String r4 = ","
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            java.lang.String r2 = kotlin.collections.CollectionsKt.m123302E0(r3, r4, r5, r6, r7, r8, r9, r10, r11)
        La2:
            java.lang.String r13 = "pdpImageUrls"
            kotlin.Pair r13 = kotlin.TuplesKt.m122991a(r13, r2)
            r0.add(r13)
        Lab:
            java.lang.String r12 = appendQueryParamsToUrl(r12, r0)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.utils.ShoppingContainerCreatorKt.appendExtraParameters(java.lang.String, com.expedia.bookings.data.hotels.HotelSearchParams, com.expedia.bookings.data.hotels.Hotel):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence appendExtraParameters$lambda$16$lambda$15(Image it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.m120543g();
    }

    private static final String appendQueryParamsToUrl(String str, List<Pair<String, String>> list) {
        HttpUrl httpUrl;
        HttpUrl.Builder builderNewBuilder;
        if (str == null || (httpUrl = HttpUrl.INSTANCE.get(str)) == null || (builderNewBuilder = httpUrl.newBuilder()) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str2 = (String) pair.m122967a();
            String str3 = (String) pair.m122968b();
            if (str3 != null) {
                builderNewBuilder.removeAllQueryParameters(str2);
                builderNewBuilder.addQueryParameter(str2, str3);
            }
        }
        HttpUrl httpUrlBuild = builderNewBuilder.build();
        if (httpUrlBuild != null) {
            return httpUrlBuild.getUrl();
        }
        return null;
    }

    @NotNull
    public static final String createShoppingDeeplink(@NotNull HotelSearchParams hotelSearchParams, @NotNull EndpointProviderInterface endPointProvider, String str) {
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        Intrinsics.checkNotNullParameter(endPointProvider, "endPointProvider");
        HttpUrl.Builder builder = new HttpUrl.Builder();
        builder.scheme(endPointProvider.getE3EndpointAsHttpUrl().scheme());
        builder.host(endPointProvider.getE3EndpointAsHttpUrl().host());
        builder.addEncodedPathSegment(ShoppingDeeplinkValues.HOTEL_SEARCH_PATH);
        if (str != null) {
            builder.addQueryParameter("hotelId", str);
        }
        addDestinationParams(hotelSearchParams, builder);
        addDateParams(hotelSearchParams, builder);
        addTravelerParams(hotelSearchParams, builder);
        addFilterParams(hotelSearchParams, builder);
        return builder.build().getUrl();
    }

    public static /* synthetic */ String createShoppingDeeplink$default(HotelSearchParams hotelSearchParams, EndpointProviderInterface endpointProviderInterface, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        return createShoppingDeeplink(hotelSearchParams, endpointProviderInterface, str);
    }

    @NotNull
    public static final Intent createUniversalShoppingContainerIntent(@NotNull Context context, String str, boolean z14) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent();
        List listSplit$default = (str == null || (queryParameter = Uri.parse(str).getQueryParameter(ShoppingDeeplinkValues.PDP_IMAGE_URLS)) == null) ? null : StringsKt.split$default(queryParameter, new String[]{","}, false, 0, 6, null);
        intent.addFlags(536870912);
        intent.setClass(context, ShoppingNavigationActivity.class);
        intent.putExtra(ShoppingNavigationActivity.PRODUCT_GRAPH_SHOPPING_KEY_LOB, LineOfBusiness.HOTELS);
        intent.putExtra(ShoppingNavigationActivity.PRODUCT_GRAPH_SHOPPING_KEY_DEEPLINK, str);
        intent.putExtra(ShoppingNavigationActivity.PRODUCT_GRAPH_SHOPPING_KEY_IMAGE_URL, listSplit$default != null ? (String) CollectionsKt.m123365x0(listSplit$default, 0) : null);
        intent.putExtra("isInternalDeepLink", z14);
        return intent;
    }

    public static /* synthetic */ Intent createUniversalShoppingContainerIntent$default(Context context, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        return createUniversalShoppingContainerIntent(context, str, z14);
    }

    public static final void openUniversalShoppingContainer(@NotNull Context context, String str, int i14, boolean z14) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intentCreateUniversalShoppingContainerIntent = createUniversalShoppingContainerIntent(context, str, z14);
        if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intentCreateUniversalShoppingContainerIntent, i14);
        } else {
            context.startActivity(intentCreateUniversalShoppingContainerIntent);
        }
    }

    public static /* synthetic */ void openUniversalShoppingContainer$default(Context context, String str, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 4) != 0) {
            i14 = -1;
        }
        if ((i15 & 8) != 0) {
            z14 = false;
        }
        openUniversalShoppingContainer(context, str, i14, z14);
    }
}
