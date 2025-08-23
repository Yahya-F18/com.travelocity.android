package com.expedia.bookings.androidcommon.filters.viewmodel;

import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel;
import com.expedia.bookings.data.SuggestionV4;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterSearchSuggestionViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000bH\u0016¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/NoOpFilterSearchSuggestionViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "<init>", "()V", "getSearchSuggestionAdapter", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", "filterOption", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterOptions;", "getSuggestionAdapterViewModel", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;", "setRegionId", "", "setDestination", "fieldId", "", "suggestionV4", "Lcom/expedia/bookings/data/SuggestionV4;", "applyDestination", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class NoOpFilterSearchSuggestionViewModel implements FilterSearchSuggestionViewModel {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel
    public BaseSuggestionAdapter getSearchSuggestionAdapter(@NotNull FilterOptions filterOption) {
        Intrinsics.checkNotNullParameter(filterOption, "filterOption");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel
    public BaseSuggestionAdapterViewModel getSuggestionAdapterViewModel() {
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel
    public void setDestination(@NotNull String fieldId, @NotNull SuggestionV4 suggestionV4) {
        Intrinsics.checkNotNullParameter(fieldId, "fieldId");
        Intrinsics.checkNotNullParameter(suggestionV4, "suggestionV4");
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel
    public void applyDestination() {
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel
    public void setRegionId() {
    }
}
