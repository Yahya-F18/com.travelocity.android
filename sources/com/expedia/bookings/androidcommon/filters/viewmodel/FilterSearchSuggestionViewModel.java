package com.expedia.bookings.androidcommon.filters.viewmodel;

import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel;
import com.expedia.bookings.data.SuggestionV4;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterSearchSuggestionViewModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\b\u001a\u00020\tH&J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\tH&¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "", "getSearchSuggestionAdapter", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", "filterOption", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterOptions;", "getSuggestionAdapterViewModel", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;", "setRegionId", "", "setDestination", "fieldId", "", "suggestionV4", "Lcom/expedia/bookings/data/SuggestionV4;", "applyDestination", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface FilterSearchSuggestionViewModel {

    /* compiled from: FilterSearchSuggestionViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static BaseSuggestionAdapter getSearchSuggestionAdapter(@NotNull FilterSearchSuggestionViewModel filterSearchSuggestionViewModel, @NotNull FilterOptions filterOption) {
            Intrinsics.checkNotNullParameter(filterOption, "filterOption");
            return null;
        }

        public static BaseSuggestionAdapterViewModel getSuggestionAdapterViewModel(@NotNull FilterSearchSuggestionViewModel filterSearchSuggestionViewModel) {
            return null;
        }
    }

    void applyDestination();

    BaseSuggestionAdapter getSearchSuggestionAdapter(@NotNull FilterOptions filterOption);

    BaseSuggestionAdapterViewModel getSuggestionAdapterViewModel();

    void setDestination(@NotNull String fieldId, @NotNull SuggestionV4 suggestionV4);

    void setRegionId();
}
