package com.expedia.search.suggestion.viewModel;

import android.location.Location;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.GooglePlacesApiQueryParams;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.IGoogleSuggestionTracking;
import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionRepository;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.services.ISuggestionV4Services;
import ws3.AbstractC80849q;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchSuggestionAdapterViewModel_Factory implements InterfaceC86007c<SearchSuggestionAdapterViewModel> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<AppTestingStateSource> appTestingStateSourceProvider;
    private final InterfaceC83974a<GooglePlacesApiQueryParams> googlePlacesApiQueryParamsProvider;
    private final InterfaceC83974a<IGoogleSuggestionTracking> googleSuggestionTrackingProvider;
    private final InterfaceC83974a<AbstractC80849q<Location>> locationProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posProvider;
    private final InterfaceC83974a<SearchSuggestionRepository> searchSuggestionRepositoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<ISuggestionV4Utils> suggestionV4UtilsProvider;
    private final InterfaceC83974a<ISuggestionV4Services> suggestionsServiceProvider;

    public SearchSuggestionAdapterViewModel_Factory(InterfaceC83974a<ISuggestionV4Services> interfaceC83974a, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<SearchSuggestionRepository> interfaceC83974a4, InterfaceC83974a<GooglePlacesApiQueryParams> interfaceC83974a5, InterfaceC83974a<IGoogleSuggestionTracking> interfaceC83974a6, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a7, InterfaceC83974a<AppTestingStateSource> interfaceC83974a8, InterfaceC83974a<ABTestEvaluator> interfaceC83974a9, InterfaceC83974a<AbstractC80849q<Location>> interfaceC83974a10) {
        this.suggestionsServiceProvider = interfaceC83974a;
        this.suggestionV4UtilsProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
        this.searchSuggestionRepositoryProvider = interfaceC83974a4;
        this.googlePlacesApiQueryParamsProvider = interfaceC83974a5;
        this.googleSuggestionTrackingProvider = interfaceC83974a6;
        this.posProvider = interfaceC83974a7;
        this.appTestingStateSourceProvider = interfaceC83974a8;
        this.abTestEvaluatorProvider = interfaceC83974a9;
        this.locationProvider = interfaceC83974a10;
    }

    public static SearchSuggestionAdapterViewModel_Factory create(InterfaceC83974a<ISuggestionV4Services> interfaceC83974a, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<SearchSuggestionRepository> interfaceC83974a4, InterfaceC83974a<GooglePlacesApiQueryParams> interfaceC83974a5, InterfaceC83974a<IGoogleSuggestionTracking> interfaceC83974a6, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a7, InterfaceC83974a<AppTestingStateSource> interfaceC83974a8, InterfaceC83974a<ABTestEvaluator> interfaceC83974a9, InterfaceC83974a<AbstractC80849q<Location>> interfaceC83974a10) {
        return new SearchSuggestionAdapterViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10);
    }

    public static SearchSuggestionAdapterViewModel newInstance(ISuggestionV4Services iSuggestionV4Services, ISuggestionV4Utils iSuggestionV4Utils, StringSource stringSource, SearchSuggestionRepository searchSuggestionRepository, GooglePlacesApiQueryParams googlePlacesApiQueryParams, IGoogleSuggestionTracking iGoogleSuggestionTracking, IPOSInfoProvider iPOSInfoProvider, AppTestingStateSource appTestingStateSource, ABTestEvaluator aBTestEvaluator, AbstractC80849q<Location> abstractC80849q) {
        return new SearchSuggestionAdapterViewModel(iSuggestionV4Services, iSuggestionV4Utils, stringSource, searchSuggestionRepository, googlePlacesApiQueryParams, iGoogleSuggestionTracking, iPOSInfoProvider, appTestingStateSource, aBTestEvaluator, abstractC80849q);
    }

    @Override // xt3.InterfaceC83974a
    public SearchSuggestionAdapterViewModel get() {
        return newInstance(this.suggestionsServiceProvider.get(), this.suggestionV4UtilsProvider.get(), this.stringSourceProvider.get(), this.searchSuggestionRepositoryProvider.get(), this.googlePlacesApiQueryParamsProvider.get(), this.googleSuggestionTrackingProvider.get(), this.posProvider.get(), this.appTestingStateSourceProvider.get(), this.abTestEvaluatorProvider.get(), this.locationProvider.get());
    }
}
