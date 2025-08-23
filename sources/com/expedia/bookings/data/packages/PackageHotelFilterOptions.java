package com.expedia.bookings.data.packages;

import com.expedia.bookings.data.BaseHotelFilterOptions;
import com.expedia.bookings.utils.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageHotelFilterOptions.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/PackageHotelFilterOptions;", "Lcom/expedia/bookings/data/BaseHotelFilterOptions;", "<init>", "()V", "getFiltersQueryMap", "", "", "isEmpty", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PackageHotelFilterOptions extends BaseHotelFilterOptions {
    @Override // com.expedia.bookings.data.BaseHotelFilterOptions
    @NotNull
    public Map<String, String> getFiltersQueryMap() {
        HashMap map = new HashMap();
        if (!getFilterStarRatings().isEmpty()) {
            map.put("stars", CollectionsKt.m123302E0(getFilterStarRatings(), ",", null, null, 0, null, null, 62, null));
        }
        if (getUserSort() != null) {
            BaseHotelFilterOptions.SortType userSort = getUserSort();
            Intrinsics.m123812g(userSort);
            map.put("hotelSortOrder", userSort.getPackageSortName());
        }
        map.put("vipOnly", String.valueOf(getFilterVipOnly()));
        if (!getAmenities().isEmpty()) {
            map.put(Constants.HOTEL_FILTER_AMENITIES_KEY, CollectionsKt.m123302E0(getAmenities(), ",", null, null, 0, null, null, 62, null));
        }
        return map;
    }

    @Override // com.expedia.bookings.data.BaseHotelFilterOptions
    public boolean isEmpty() {
        return getFilterStarRatings().isEmpty() && !getFilterVipOnly() && getUserSort() == null && getAmenities().isEmpty();
    }
}
