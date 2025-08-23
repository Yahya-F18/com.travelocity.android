package com.expedia.bookings.dagger;

import com.expedia.search.suggestion.SearchSuggestionVMProvider;
import com.expedia.search.suggestion.SearchSuggestionVMProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideSearchSuggestionVMProviderFactory implements InterfaceC86007c<SearchSuggestionVMProvider> {
    private final InterfaceC83974a<SearchSuggestionVMProviderImpl> implProvider;

    public AppModule_ProvideSearchSuggestionVMProviderFactory(InterfaceC83974a<SearchSuggestionVMProviderImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideSearchSuggestionVMProviderFactory create(InterfaceC83974a<SearchSuggestionVMProviderImpl> interfaceC83974a) {
        return new AppModule_ProvideSearchSuggestionVMProviderFactory(interfaceC83974a);
    }

    public static SearchSuggestionVMProvider provideSearchSuggestionVMProvider(SearchSuggestionVMProviderImpl searchSuggestionVMProviderImpl) {
        return (SearchSuggestionVMProvider) C86010f.m270122e(AppModule.INSTANCE.provideSearchSuggestionVMProvider(searchSuggestionVMProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public SearchSuggestionVMProvider get() {
        return provideSearchSuggestionVMProvider(this.implProvider.get());
    }
}
