package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.repo.GooglePlacesDataSource;
import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionDataSource;
import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideSearchSuggestionRepositoryFactory implements InterfaceC86007c<SearchSuggestionRepository> {
    private final InterfaceC83974a<GooglePlacesDataSource> googlePlacesDataSourceProvider;
    private final InterfaceC83974a<SearchSuggestionDataSource> searchSuggestionDataSourceProvider;

    public RepoModule_ProvideSearchSuggestionRepositoryFactory(InterfaceC83974a<SearchSuggestionDataSource> interfaceC83974a, InterfaceC83974a<GooglePlacesDataSource> interfaceC83974a2) {
        this.searchSuggestionDataSourceProvider = interfaceC83974a;
        this.googlePlacesDataSourceProvider = interfaceC83974a2;
    }

    public static RepoModule_ProvideSearchSuggestionRepositoryFactory create(InterfaceC83974a<SearchSuggestionDataSource> interfaceC83974a, InterfaceC83974a<GooglePlacesDataSource> interfaceC83974a2) {
        return new RepoModule_ProvideSearchSuggestionRepositoryFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static SearchSuggestionRepository provideSearchSuggestionRepository(SearchSuggestionDataSource searchSuggestionDataSource, GooglePlacesDataSource googlePlacesDataSource) {
        return (SearchSuggestionRepository) C86010f.m270122e(RepoModule.INSTANCE.provideSearchSuggestionRepository(searchSuggestionDataSource, googlePlacesDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public SearchSuggestionRepository get() {
        return provideSearchSuggestionRepository(this.searchSuggestionDataSourceProvider.get(), this.googlePlacesDataSourceProvider.get());
    }
}
