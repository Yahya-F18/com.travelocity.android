package com.expedia.hotels.utils;

import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.util.Optional;
import kotlin.Metadata;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;

/* compiled from: HotelSortAndFilterManager.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR \u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/hotels/utils/HotelSortAndFilterManager;", "", "Lcom/expedia/hotels/utils/SortAndFilterData;", "sortAndFilterData", "()Lcom/expedia/hotels/utils/SortAndFilterData;", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "getHotelSearchParams", "()Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "Lvt3/b;", "Lmd0/ge3;", "getUniversalFiltersAppliedSubject", "()Lvt3/b;", "universalFiltersAppliedSubject", "Lvt3/a;", "Lcom/expedia/util/Optional;", "Lcom/expedia/hotels/utils/SearchByHotelNameData;", "getSearchByHotelNameFilterDestinationHolder", "()Lvt3/a;", "searchByHotelNameFilterDestinationHolder", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface HotelSortAndFilterManager {
    HotelSearchParams getHotelSearchParams();

    @NotNull
    C78331a<Optional<SearchByHotelNameData>> getSearchByHotelNameFilterDestinationHolder();

    @NotNull
    C78332b<ShoppingSearchCriteriaInput> getUniversalFiltersAppliedSubject();

    @NotNull
    SortAndFilterData sortAndFilterData();
}
