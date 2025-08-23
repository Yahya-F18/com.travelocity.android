package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionDataSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.shopping.repository.suggestions.datasource.network.SuggestionService;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkDataSourceModule_ProvideSearchSuggestionDataSourceFactory implements InterfaceC86007c<SearchSuggestionDataSource> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<SuggestionService> suggestionServiceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public NetworkDataSourceModule_ProvideSearchSuggestionDataSourceFactory(InterfaceC83974a<SuggestionService> interfaceC83974a, InterfaceC83974a<ABTestEvaluator> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        this.suggestionServiceProvider = interfaceC83974a;
        this.abTestEvaluatorProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
    }

    public static NetworkDataSourceModule_ProvideSearchSuggestionDataSourceFactory create(InterfaceC83974a<SuggestionService> interfaceC83974a, InterfaceC83974a<ABTestEvaluator> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        return new NetworkDataSourceModule_ProvideSearchSuggestionDataSourceFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static SearchSuggestionDataSource provideSearchSuggestionDataSource(SuggestionService suggestionService, ABTestEvaluator aBTestEvaluator, TnLEvaluator tnLEvaluator) {
        return (SearchSuggestionDataSource) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.provideSearchSuggestionDataSource(suggestionService, aBTestEvaluator, tnLEvaluator));
    }

    @Override // xt3.InterfaceC83974a
    public SearchSuggestionDataSource get() {
        return provideSearchSuggestionDataSource(this.suggestionServiceProvider.get(), this.abTestEvaluatorProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
