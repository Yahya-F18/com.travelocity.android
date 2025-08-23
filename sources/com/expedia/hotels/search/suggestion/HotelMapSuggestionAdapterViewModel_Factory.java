package com.expedia.hotels.search.suggestion;

import android.location.Location;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.GooglePlacesApiQueryParams;
import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionRepository;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.hotels.tracking.GoogleSuggestionTracking;
import com.expedia.hotels.tracking.HotelTracking;
import ws3.AbstractC80849q;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelMapSuggestionAdapterViewModel_Factory implements InterfaceC86007c<HotelMapSuggestionAdapterViewModel> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<AppTestingStateSource> appTestingStateSourceProvider;
    private final InterfaceC83974a<GooglePlacesApiQueryParams> googlePlacesApiQueryParamsProvider;
    private final InterfaceC83974a<GoogleSuggestionTracking> googleSuggestionTrackingProvider;
    private final InterfaceC83974a<HotelTracking> hotelTrackingProvider;
    private final InterfaceC83974a<AbstractC80849q<Location>> locationObservableProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posProvider;
    private final InterfaceC83974a<SearchSuggestionRepository> searchSuggestionRepositoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<ISuggestionV4Utils> suggestionV4UtilsProvider;
    private final InterfaceC83974a<ISuggestionV4Services> suggestionsServiceProvider;

    public HotelMapSuggestionAdapterViewModel_Factory(InterfaceC83974a<ISuggestionV4Services> interfaceC83974a, InterfaceC83974a<AbstractC80849q<Location>> interfaceC83974a2, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<SearchSuggestionRepository> interfaceC83974a5, InterfaceC83974a<GooglePlacesApiQueryParams> interfaceC83974a6, InterfaceC83974a<GoogleSuggestionTracking> interfaceC83974a7, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a8, InterfaceC83974a<HotelTracking> interfaceC83974a9, InterfaceC83974a<AppTestingStateSource> interfaceC83974a10, InterfaceC83974a<ABTestEvaluator> interfaceC83974a11) {
        this.suggestionsServiceProvider = interfaceC83974a;
        this.locationObservableProvider = interfaceC83974a2;
        this.suggestionV4UtilsProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
        this.searchSuggestionRepositoryProvider = interfaceC83974a5;
        this.googlePlacesApiQueryParamsProvider = interfaceC83974a6;
        this.googleSuggestionTrackingProvider = interfaceC83974a7;
        this.posProvider = interfaceC83974a8;
        this.hotelTrackingProvider = interfaceC83974a9;
        this.appTestingStateSourceProvider = interfaceC83974a10;
        this.abTestEvaluatorProvider = interfaceC83974a11;
    }

    public static HotelMapSuggestionAdapterViewModel_Factory create(InterfaceC83974a<ISuggestionV4Services> interfaceC83974a, InterfaceC83974a<AbstractC80849q<Location>> interfaceC83974a2, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<SearchSuggestionRepository> interfaceC83974a5, InterfaceC83974a<GooglePlacesApiQueryParams> interfaceC83974a6, InterfaceC83974a<GoogleSuggestionTracking> interfaceC83974a7, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a8, InterfaceC83974a<HotelTracking> interfaceC83974a9, InterfaceC83974a<AppTestingStateSource> interfaceC83974a10, InterfaceC83974a<ABTestEvaluator> interfaceC83974a11) {
        return new HotelMapSuggestionAdapterViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11);
    }

    public static HotelMapSuggestionAdapterViewModel newInstance(ISuggestionV4Services iSuggestionV4Services, AbstractC80849q<Location> abstractC80849q, ISuggestionV4Utils iSuggestionV4Utils, StringSource stringSource, SearchSuggestionRepository searchSuggestionRepository, GooglePlacesApiQueryParams googlePlacesApiQueryParams, GoogleSuggestionTracking googleSuggestionTracking, IPOSInfoProvider iPOSInfoProvider, HotelTracking hotelTracking, AppTestingStateSource appTestingStateSource, ABTestEvaluator aBTestEvaluator) {
        return new HotelMapSuggestionAdapterViewModel(iSuggestionV4Services, abstractC80849q, iSuggestionV4Utils, stringSource, searchSuggestionRepository, googlePlacesApiQueryParams, googleSuggestionTracking, iPOSInfoProvider, hotelTracking, appTestingStateSource, aBTestEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public HotelMapSuggestionAdapterViewModel get() {
        return newInstance(this.suggestionsServiceProvider.get(), this.locationObservableProvider.get(), this.suggestionV4UtilsProvider.get(), this.stringSourceProvider.get(), this.searchSuggestionRepositoryProvider.get(), this.googlePlacesApiQueryParamsProvider.get(), this.googleSuggestionTrackingProvider.get(), this.posProvider.get(), this.hotelTrackingProvider.get(), this.appTestingStateSourceProvider.get(), this.abTestEvaluatorProvider.get());
    }
}
