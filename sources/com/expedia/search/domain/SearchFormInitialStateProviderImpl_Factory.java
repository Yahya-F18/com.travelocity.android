package com.expedia.search.domain;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.services.searchform.SearchFormRepo;
import com.expedia.search.fallback.SearchHubFallbackItemsFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchFormInitialStateProviderImpl_Factory implements InterfaceC86007c<SearchFormInitialStateProviderImpl> {
    private final InterfaceC83974a<AnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<SearchHubFallbackItemsFactory> fallbackItemsFactoryProvider;
    private final InterfaceC83974a<SearchFormRepo> formRepoProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public SearchFormInitialStateProviderImpl_Factory(InterfaceC83974a<SearchFormRepo> interfaceC83974a, InterfaceC83974a<SearchHubFallbackItemsFactory> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<AnalyticsLogger> interfaceC83974a4) {
        this.formRepoProvider = interfaceC83974a;
        this.fallbackItemsFactoryProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
        this.analyticsLoggerProvider = interfaceC83974a4;
    }

    public static SearchFormInitialStateProviderImpl_Factory create(InterfaceC83974a<SearchFormRepo> interfaceC83974a, InterfaceC83974a<SearchHubFallbackItemsFactory> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<AnalyticsLogger> interfaceC83974a4) {
        return new SearchFormInitialStateProviderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static SearchFormInitialStateProviderImpl newInstance(SearchFormRepo searchFormRepo, SearchHubFallbackItemsFactory searchHubFallbackItemsFactory, StringSource stringSource, AnalyticsLogger analyticsLogger) {
        return new SearchFormInitialStateProviderImpl(searchFormRepo, searchHubFallbackItemsFactory, stringSource, analyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public SearchFormInitialStateProviderImpl get() {
        return newInstance(this.formRepoProvider.get(), this.fallbackItemsFactoryProvider.get(), this.stringSourceProvider.get(), this.analyticsLoggerProvider.get());
    }
}
