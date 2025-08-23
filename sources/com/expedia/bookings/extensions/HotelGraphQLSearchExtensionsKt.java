package com.expedia.bookings.extensions;

import com.expedia.bookings.apollographql.type.PropertySort;
import com.expedia.bookings.data.BaseHotelFilterOptions;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.hotels.HotelSearchResponse;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.p125lx.common.MapConstants;
import java.util.List;
import java.util.Locale;
import ke.Date;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import md0.CoordinatesInput;
import md0.DestinationInput;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p325iv.PropertySearchQuery;
import p364jz.PrimaryPropertyCriteria;
import p364jz.PropertyDateRange;
import p813zj.ShoppingContext;

/* compiled from: HotelGraphQLSearchExtensions.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\u000b\u001a\u00020\n*\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000f\u001a\u00020\u000e*\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/SuggestionV4;", "Lmd0/m50;", "toCoordinatesInput", "(Lcom/expedia/bookings/data/SuggestionV4;)Lmd0/m50;", "", "forceAddRegionName", "Lmd0/af0;", "toDestinationInput", "(Lcom/expedia/bookings/data/SuggestionV4;Z)Lmd0/af0;", "Liv/b$e0;", "Lcom/expedia/bookings/data/hotels/HotelSearchResponse;", "toHotelSearchResponse", "(Liv/b$e0;)Lcom/expedia/bookings/data/hotels/HotelSearchResponse;", "Lcom/expedia/bookings/data/BaseHotelFilterOptions$SortType;", "Lcom/expedia/bookings/apollographql/type/PropertySort;", "toPropertySort", "(Lcom/expedia/bookings/data/BaseHotelFilterOptions$SortType;)Lcom/expedia/bookings/apollographql/type/PropertySort;", "", "amenity", "getValidPropertyFilterAmenity", "(Ljava/lang/String;)Ljava/lang/String;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HotelGraphQLSearchExtensionsKt {

    /* compiled from: HotelGraphQLSearchExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BaseHotelFilterOptions.SortType.values().length];
            try {
                iArr[BaseHotelFilterOptions.SortType.EXPERT_PICKS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BaseHotelFilterOptions.SortType.STARS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BaseHotelFilterOptions.SortType.PRICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BaseHotelFilterOptions.SortType.REVIEWS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BaseHotelFilterOptions.SortType.DISTANCE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[BaseHotelFilterOptions.SortType.MOBILE_DEALS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[BaseHotelFilterOptions.SortType.PACKAGE_SAVINGS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final String getValidPropertyFilterAmenity(@NotNull String amenity) {
        Intrinsics.checkNotNullParameter(amenity, "amenity");
        List listM123530q = C41063f.m123530q("POOL", "FREE_PARKING", "PARKING", "FREE_BREAKFAST", "PETS", "WIFI", "AIR_CONDITIONING", "ALL_INCLUSIVE", "FREE_AIRPORT_TRANSPORTATION", "WASHER_DRYER", "KITCHEN_KITCHENETTE", "HOT_TUB", "WATER_PARK", "OCEAN_VIEW", "SPA_ON_SITE", "CASINO", "BALCONY_OR_TERRACE", "HOT_SPRING", "ELECTRIC_CAR", "CRIB", "GYM", "RESTAURANT_IN_HOTEL", "BAR", "TELEVISION");
        String upperCase = amenity.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return listM123530q.contains(upperCase) ? amenity : "";
    }

    public static final CoordinatesInput toCoordinatesInput(@NotNull SuggestionV4 suggestionV4) {
        Intrinsics.checkNotNullParameter(suggestionV4, "<this>");
        SuggestionV4.LatLng latLng = suggestionV4.coordinates;
        Double dValueOf = latLng != null ? Double.valueOf(latLng.lat) : null;
        SuggestionV4.LatLng latLng2 = suggestionV4.coordinates;
        Double dValueOf2 = latLng2 != null ? Double.valueOf(latLng2.lng) : null;
        boolean z14 = (Intrinsics.m123807b(dValueOf, MapConstants.DEFAULT_COORDINATE) && Intrinsics.m123807b(dValueOf2, MapConstants.DEFAULT_COORDINATE)) ? false : true;
        if (dValueOf == null || dValueOf2 == null || !z14) {
            return null;
        }
        return new CoordinatesInput(dValueOf.doubleValue(), dValueOf2.doubleValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final md0.DestinationInput toDestinationInput(@org.jetbrains.annotations.NotNull com.expedia.bookings.data.SuggestionV4 r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.extensions.HotelGraphQLSearchExtensionsKt.toDestinationInput(com.expedia.bookings.data.SuggestionV4, boolean):md0.af0");
    }

    public static /* synthetic */ DestinationInput toDestinationInput$default(SuggestionV4 suggestionV4, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return toDestinationInput(suggestionV4, z14);
    }

    @NotNull
    public static final HotelSearchResponse toHotelSearchResponse(@NotNull PropertySearchQuery.PropertySearch propertySearch) {
        PropertySearchQuery.Search_request search_request;
        ShoppingContext shoppingContext;
        ShoppingContext.MultiItem multiItem;
        Intrinsics.checkNotNullParameter(propertySearch, "<this>");
        HotelSearchResponse hotelSearchResponse = new HotelSearchResponse();
        PropertySearchQuery.Region region = propertySearch.getSummary().getRegion();
        String id4 = region != null ? region.getId() : null;
        if (id4 == null) {
            id4 = "";
        }
        hotelSearchResponse.setSearchRegionId(id4);
        String regionName = propertySearch.getCriteria().getPrimary().getPrimaryPropertyCriteria().getDestination().getRegionName();
        hotelSearchResponse.setRegionName(regionName != null ? regionName : "");
        hotelSearchResponse.setShopWithPointsMessage(propertySearch.getSummary().getLoyaltyInfo().getSaveWithPointsMessage());
        PropertySearchQuery.ShoppingContext shoppingContext2 = propertySearch.getShoppingContext();
        if (shoppingContext2 != null && (shoppingContext = shoppingContext2.getShoppingContext()) != null && (multiItem = shoppingContext.getMultiItem()) != null) {
            hotelSearchResponse.setSessionInfo(new MultiItemSessionInfo(multiItem.getId(), multiItem.getPackageType().getRawValue()));
        }
        PropertySearchQuery.SearchResultsViewed searchResultsViewed = propertySearch.getClickstream().getSearchResultsViewed();
        hotelSearchResponse.setViewedSearchResultId((searchResultsViewed == null || (search_request = searchResultsViewed.getSearch_request()) == null) ? null : search_request.getSearch_id());
        hotelSearchResponse.setTotalPropertiesCount(propertySearch.m106542i().size());
        PrimaryPropertyCriteria.DateRange dateRange = propertySearch.getCriteria().getPrimary().getPrimaryPropertyCriteria().getDateRange();
        PropertyDateRange propertyDateRange = dateRange != null ? dateRange.getPropertyDateRange() : null;
        if (propertyDateRange != null) {
            Date date = propertyDateRange.getCheckInDate().getDate();
            Date date2 = propertyDateRange.getCheckOutDate().getDate();
            hotelSearchResponse.setHotelResolvedCheckInDate(new LocalDate(date.getYear(), date.getMonth(), date.getDay()));
            hotelSearchResponse.setHotelResolvedCheckOutDate(new LocalDate(date2.getYear(), date2.getMonth(), date2.getDay()));
        }
        PrimaryPropertyCriteria.FlexSearchCriteria flexSearchCriteria = propertySearch.getCriteria().getPrimary().getPrimaryPropertyCriteria().getFlexSearchCriteria();
        hotelSearchResponse.setHotelFlexibleSearchData(flexSearchCriteria != null ? FlexibilityExtensionsKt.toHotelFlexibleSearchData(flexSearchCriteria) : null);
        return hotelSearchResponse;
    }

    @NotNull
    public static final PropertySort toPropertySort(@NotNull BaseHotelFilterOptions.SortType sortType) {
        Intrinsics.checkNotNullParameter(sortType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[sortType.ordinal()]) {
            case 1:
                return PropertySort.RECOMMENDED;
            case 2:
                return PropertySort.PROPERTY_CLASS;
            case 3:
                return PropertySort.PRICE_LOW_TO_HIGH;
            case 4:
                return PropertySort.REVIEW;
            case 5:
                return PropertySort.DISTANCE;
            case 6:
                return PropertySort.BEST_DEAL;
            case 7:
                return PropertySort.BEST_DEAL;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
