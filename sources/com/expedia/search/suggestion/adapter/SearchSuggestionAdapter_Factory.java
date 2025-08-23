package com.expedia.search.suggestion.adapter;

import com.expedia.search.suggestion.SearchSuggestionVMProvider;
import com.expedia.search.suggestion.viewModel.SearchSuggestionAdapterViewModel;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchSuggestionAdapter_Factory implements InterfaceC86007c<SearchSuggestionAdapter> {
    private final InterfaceC83974a<SearchSuggestionAdapterViewModel> searchSuggestionAdapterViewModelProvider;
    private final InterfaceC83974a<SearchSuggestionVMProvider> viewModelProvider;

    public SearchSuggestionAdapter_Factory(InterfaceC83974a<SearchSuggestionAdapterViewModel> interfaceC83974a, InterfaceC83974a<SearchSuggestionVMProvider> interfaceC83974a2) {
        this.searchSuggestionAdapterViewModelProvider = interfaceC83974a;
        this.viewModelProvider = interfaceC83974a2;
    }

    public static SearchSuggestionAdapter_Factory create(InterfaceC83974a<SearchSuggestionAdapterViewModel> interfaceC83974a, InterfaceC83974a<SearchSuggestionVMProvider> interfaceC83974a2) {
        return new SearchSuggestionAdapter_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SearchSuggestionAdapter newInstance(SearchSuggestionAdapterViewModel searchSuggestionAdapterViewModel, SearchSuggestionVMProvider searchSuggestionVMProvider) {
        return new SearchSuggestionAdapter(searchSuggestionAdapterViewModel, searchSuggestionVMProvider);
    }

    @Override // xt3.InterfaceC83974a
    public SearchSuggestionAdapter get() {
        return newInstance(this.searchSuggestionAdapterViewModelProvider.get(), this.viewModelProvider.get());
    }
}
