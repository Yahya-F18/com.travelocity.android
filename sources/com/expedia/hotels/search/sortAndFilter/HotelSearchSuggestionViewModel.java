package com.expedia.hotels.search.sortAndFilter;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.hotels.search.suggestion.HotelNameSuggestionAdapter;
import com.expedia.hotels.search.suggestion.HotelNameSuggestionAdapterViewModel;
import com.expedia.hotels.utils.HotelSortAndFilterManager;
import com.expedia.hotels.utils.SearchByHotelNameData;
import com.expedia.util.Optional;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelSearchSuggestionViewModel.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/hotels/search/sortAndFilter/HotelSearchSuggestionViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "hotelNameSuggestionAdapterViewModel", "Lcom/expedia/hotels/search/suggestion/HotelNameSuggestionAdapterViewModel;", "sortAndFilterManager", "Lcom/expedia/hotels/utils/HotelSortAndFilterManager;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/hotels/search/suggestion/HotelNameSuggestionAdapterViewModel;Lcom/expedia/hotels/utils/HotelSortAndFilterManager;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "searchByHotelNameData", "Lcom/expedia/hotels/utils/SearchByHotelNameData;", "getSearchSuggestionAdapter", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", "filterOption", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterOptions;", "getSuggestionAdapterViewModel", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;", "setRegionId", "", "setDestination", "fieldId", "", "suggestionV4", "Lcom/expedia/bookings/data/SuggestionV4;", "applyDestination", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelSearchSuggestionViewModel implements FilterSearchSuggestionViewModel {
    public static final int $stable = 8;

    @NotNull
    private final HotelNameSuggestionAdapterViewModel hotelNameSuggestionAdapterViewModel;
    private SearchByHotelNameData searchByHotelNameData;

    @NotNull
    private final HotelSortAndFilterManager sortAndFilterManager;

    @NotNull
    private final StringSource stringSource;

    public HotelSearchSuggestionViewModel(@NotNull HotelNameSuggestionAdapterViewModel hotelNameSuggestionAdapterViewModel, @NotNull HotelSortAndFilterManager sortAndFilterManager, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(hotelNameSuggestionAdapterViewModel, "hotelNameSuggestionAdapterViewModel");
        Intrinsics.checkNotNullParameter(sortAndFilterManager, "sortAndFilterManager");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.hotelNameSuggestionAdapterViewModel = hotelNameSuggestionAdapterViewModel;
        this.sortAndFilterManager = sortAndFilterManager;
        this.stringSource = stringSource;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel
    public void applyDestination() {
        SearchByHotelNameData searchByHotelNameData = this.searchByHotelNameData;
        if (searchByHotelNameData != null) {
            this.sortAndFilterManager.getSearchByHotelNameFilterDestinationHolder().onNext(new Optional<>(searchByHotelNameData));
        }
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel
    @NotNull
    public BaseSuggestionAdapter getSearchSuggestionAdapter(@NotNull FilterOptions filterOption) {
        Intrinsics.checkNotNullParameter(filterOption, "filterOption");
        this.hotelNameSuggestionAdapterViewModel.setClickedFilterOption(filterOption);
        return new HotelNameSuggestionAdapter(this.hotelNameSuggestionAdapterViewModel, this.stringSource);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel
    @NotNull
    public BaseSuggestionAdapterViewModel getSuggestionAdapterViewModel() {
        return this.hotelNameSuggestionAdapterViewModel;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel
    public void setDestination(@NotNull String fieldId, @NotNull SuggestionV4 suggestionV4) {
        Intrinsics.checkNotNullParameter(fieldId, "fieldId");
        Intrinsics.checkNotNullParameter(suggestionV4, "suggestionV4");
        this.searchByHotelNameData = new SearchByHotelNameData(fieldId, suggestionV4);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel
    public void setRegionId() {
        this.hotelNameSuggestionAdapterViewModel.setRegionId(this.sortAndFilterManager.sortAndFilterData().getRegionId());
    }
}
