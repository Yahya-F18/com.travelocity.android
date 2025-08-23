package com.expedia.deeplink;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.deeplink.HotelDeepLink;
import com.expedia.bookings.utils.Constants;
import com.expedia.data.BooleanValue;
import com.expedia.data.RangeValue;
import com.expedia.data.SelectedValue;
import com.expedia.data.UniversalFilterParams;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalFilterDeepLinkParser.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0006\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u001a\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005*\b\u0012\u0004\u0012\u00020\u00070\u0005H\u0002\u001a$\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005H\u0002\u001a\f\u0010\r\u001a\u00020\u0007*\u00020\u0007H\u0002\u001a\f\u0010\u000e\u001a\u00020\u0007*\u00020\u0007H\u0002\u001a1\u0010\u000f\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u0001H\u0011¢\u0006\u0002\u0010\u0016\u001a2\u0010\u0017\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u0002H\u0011\u0018\u00010\u0005¨\u0006\u0019"}, m122960d2 = {"parseUniversalFilterParams", "Lcom/expedia/data/UniversalFilterParams;", "hotelDeepLink", "Lcom/expedia/bookings/deeplink/HotelDeepLink;", "toStarSelectedValue", "", "Lcom/expedia/data/SelectedValue;", "", "priceRangeValue", "Lcom/expedia/data/RangeValue;", "pricingGroup", "", "pricingRange", "roundToNext100", "roundToPrevious100", "addSelection", "", "T", "list", "", Element.JSON_PROPERTY_KEY, "value", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Object;)V", "addSelectionList", "values", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class UniversalFilterDeepLinkParserKt {
    public static final <T> void addSelection(@NotNull List<SelectedValue> list, @NotNull String key, T t14) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(key, "key");
        if (t14 != null) {
            list.add(new SelectedValue(key, t14.toString()));
        }
    }

    public static final <T> void addSelectionList(@NotNull List<SelectedValue> list, @NotNull String key, List<? extends T> list2) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(key, "key");
        if (list2 != null) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                list.add(new SelectedValue(key, String.valueOf(it.next())));
            }
        }
    }

    @NotNull
    public static final UniversalFilterParams parseUniversalFilterParams(@NotNull HotelDeepLink hotelDeepLink) {
        List<SelectedValue> starSelectedValue;
        Intrinsics.checkNotNullParameter(hotelDeepLink, "hotelDeepLink");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        addSelection(arrayList, Constants.HERO_IMAGE_ID, hotelDeepLink.getHeroImageId());
        addSelection(arrayList, Constants.HOTEL_FILTER_SORT_KEY, hotelDeepLink.getSort());
        addSelection(arrayList, Constants.HOTEL_FILTER_HOTEL_NAME, hotelDeepLink.getHotelName());
        addSelection(arrayList, Constants.HOTEL_FILTER_CHAIN, hotelDeepLink.getChainId());
        addSelection(arrayList, Constants.HOTEL_FILTER_PRICING_GROUP, hotelDeepLink.getPricingGroup());
        addSelection(arrayList, Constants.HOTEL_FILTER_BEDROOM_COUNT, hotelDeepLink.getBedroomCountGt());
        addSelection(arrayList, Constants.HOTEL_FILTER_US_BATHROOM_COUNT, hotelDeepLink.getUsBathroomCountGt());
        addSelection(arrayList, "guestRating", hotelDeepLink.getGuestRating());
        addSelection(arrayList, Constants.HOTEL_FILTER_STAY_OPTIONS_GROUP, hotelDeepLink.getStayOptionsGroup());
        if (Intrinsics.m123810e(hotelDeepLink.getVipFilter(), Boolean.TRUE)) {
            addSelection(arrayList, "rewards", Constants.HOTEL_FILTER_VIP_VALUE);
        }
        addSelectionList(arrayList, "house_rules_group", hotelDeepLink.getHouseRulesGroup());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_AMENITIES_KEY, hotelDeepLink.getAmenitiesFilter());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_MEAL_PLAN_KEY, hotelDeepLink.getMealPlan());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_PAYMENT_TYPE_KEY, hotelDeepLink.getPaymentType());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_FREE_CANCELLATION_GROUP_KEY, hotelDeepLink.getFreeCancellationGroup());
        addSelectionList(arrayList, "lodging", hotelDeepLink.getLodgingTypes());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_PROPERTY_TYPE_GROUP, hotelDeepLink.getPropertyTypeGroup());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_ROOMS_SPACES_GROUP, hotelDeepLink.getRoomsSpacesGroup());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_AMENITIES_FACILITIES_GROUP, hotelDeepLink.getAmenitiesFacilitiesGroup());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_PROPERTY_REVIEWS_GROUP, hotelDeepLink.getPropertyReviewsGroup());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_PROPERTIES_GOOD_FOR_GROUP, hotelDeepLink.getPropertiesGoodForGroup());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_NEIGHBORHOOD_GROUP, hotelDeepLink.getNeighborhoodGroup());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_LOCATION_GROUP, hotelDeepLink.getLocationGroup());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_NEARBY_ACTIVITIES_GROUP, hotelDeepLink.getNearbyActivitiesGroup());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_PREMIER_HOST_GROUP, hotelDeepLink.getPremierHostGroup());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_SAFETY_GROUP, hotelDeepLink.getSafetyGroup());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_ACCESSIBILITY_FEATURE_GROUP, hotelDeepLink.getAccessibilityFeaturesGroup());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_BOOKING_OPTIONS_GROUP, hotelDeepLink.getBookingOptionsGroup());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_DISCOUNTS_GROUP, hotelDeepLink.getDiscountsGroup());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_VIRTUAL_TOUR_GROUP, hotelDeepLink.getVirtualTourGroup());
        addSelectionList(arrayList, "rewards", hotelDeepLink.getRewards());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_ACCESSIBILITY, hotelDeepLink.getAccessibility());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_TRAVELER_TYPE, hotelDeepLink.getTravelerType());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_HOTEL_BRAND, hotelDeepLink.getHotelBrand());
        addSelectionList(arrayList, Constants.HOTEL_FILTER_BEDROOM, hotelDeepLink.getBedroomFilter());
        List<Integer> starRatingFilter = hotelDeepLink.getStarRatingFilter();
        if (starRatingFilter != null && (starSelectedValue = toStarSelectedValue(starRatingFilter)) != null) {
            arrayList.addAll(starSelectedValue);
        }
        RangeValue rangeValuePriceRangeValue = priceRangeValue(hotelDeepLink.getPricingGroup(), hotelDeepLink.getPriceRange());
        if (rangeValuePriceRangeValue != null) {
            arrayList2.add(rangeValuePriceRangeValue);
        }
        if (hotelDeepLink.getShowFilterNotification()) {
            arrayList3.add(new BooleanValue(Constants.HOTEL_SEARCH_FLAG_SHOW_FILTER_NOTIFICATION, true));
        }
        return new UniversalFilterParams(arrayList3, null, arrayList2, arrayList, 2, null);
    }

    private static final RangeValue priceRangeValue(String str, List<String> list) {
        RangeValue rangeValue = null;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
                if (intOrNull != null) {
                    arrayList.add(intOrNull);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((Number) obj).intValue() >= 0) {
                    arrayList2.add(obj);
                }
            }
            Integer num = (Integer) CollectionsKt.m123312O0(arrayList2);
            Integer num2 = (Integer) CollectionsKt.m123308K0(arrayList2);
            if (num != null && num2 != null) {
                if (str == null) {
                    str = AppsFlyerConstants.PRICE;
                }
                rangeValue = new RangeValue(str, roundToPrevious100(num.intValue()), roundToNext100(num2.intValue()));
            }
        }
        return rangeValue;
    }

    private static final int roundToNext100(int i14) {
        return roundToPrevious100(i14 + 99);
    }

    private static final int roundToPrevious100(int i14) {
        return (i14 / 100) * 100;
    }

    private static final List<SelectedValue> toStarSelectedValue(List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int iIntValue = ((Number) obj).intValue();
            if (10 <= iIntValue && iIntValue < 51 && iIntValue % 10 == 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        Object objO0 = CollectionsKt.m123312O0(arrayList);
        Intrinsics.m123812g(objO0);
        int iIntValue2 = ((Number) objO0).intValue();
        Object objK0 = CollectionsKt.m123308K0(arrayList);
        Intrinsics.m123812g(objK0);
        IntProgression intProgressionM123964B = C41123b.m123964B(new IntRange(iIntValue2, ((Number) objK0).intValue()), 10);
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(intProgressionM123964B, 10));
        Iterator<Integer> it = intProgressionM123964B.iterator();
        while (it.hasNext()) {
            arrayList2.add(new SelectedValue(Constants.HOTEL_FILTER_RATING_KEY, String.valueOf(((IntIterator) it).nextInt())));
        }
        return arrayList2;
    }
}
