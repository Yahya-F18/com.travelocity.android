package com.expedia.search.suggestion.adapter;

import com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter;
import com.expedia.bookings.data.sdui.search.TypeaheadInfo;
import com.expedia.search.suggestion.SearchSuggestionVMProvider;
import com.expedia.search.suggestion.viewModel.SearchSuggestionAdapterViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchSuggestionAdapter.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/search/suggestion/adapter/SearchSuggestionAdapter;", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", "searchSuggestionAdapterViewModel", "Lcom/expedia/search/suggestion/viewModel/SearchSuggestionAdapterViewModel;", "viewModelProvider", "Lcom/expedia/search/suggestion/SearchSuggestionVMProvider;", "<init>", "(Lcom/expedia/search/suggestion/viewModel/SearchSuggestionAdapterViewModel;Lcom/expedia/search/suggestion/SearchSuggestionVMProvider;)V", "getSuggestionViewModel", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "setParams", "", "info", "Lcom/expedia/bookings/data/sdui/search/TypeaheadInfo;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public class SearchSuggestionAdapter extends BaseSuggestionAdapter {
    public static final int $stable = 8;

    @NotNull
    private final SearchSuggestionAdapterViewModel searchSuggestionAdapterViewModel;

    @NotNull
    private final SearchSuggestionVMProvider viewModelProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchSuggestionAdapter(@NotNull SearchSuggestionAdapterViewModel searchSuggestionAdapterViewModel, @NotNull SearchSuggestionVMProvider viewModelProvider) {
        super(searchSuggestionAdapterViewModel);
        Intrinsics.checkNotNullParameter(searchSuggestionAdapterViewModel, "searchSuggestionAdapterViewModel");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        this.searchSuggestionAdapterViewModel = searchSuggestionAdapterViewModel;
        this.viewModelProvider = viewModelProvider;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter
    @NotNull
    public BaseSuggestionViewModel getSuggestionViewModel() {
        return this.viewModelProvider.provide();
    }

    public final void setParams(@NotNull TypeaheadInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.searchSuggestionAdapterViewModel.setParams(info);
    }
}
