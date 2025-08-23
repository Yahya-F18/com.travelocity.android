package com.expedia.cars.search.suggestion;

import android.location.Location;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.analytics.CarsOmnitureTracking;
import com.expedia.cars.search.recentSearch.RecentCarSearchRepository;
import com.expedia.cars.search.tracking.FareFinderTracking;
import ws3.AbstractC80849q;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarSuggestionAdapterViewModel_Factory implements InterfaceC86007c<CarSuggestionAdapterViewModel> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<AppTestingStateSource> appTestingStateSourceProvider;
    private final InterfaceC83974a<CarsOmnitureTracking> carsOmnitureTrackingProvider;
    private final InterfaceC83974a<FareFinderTracking> fareFinderTrackingProvider;
    private final InterfaceC83974a<AbstractC80849q<Location>> locationObservableProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posProvider;
    private final InterfaceC83974a<RecentCarSearchRepository> recentCarSearchRepositoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<ISuggestionV4Utils> suggestionV4UtilsProvider;
    private final InterfaceC83974a<ISuggestionV4Services> suggestionsServiceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public CarSuggestionAdapterViewModel_Factory(InterfaceC83974a<ISuggestionV4Services> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a3, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a4, InterfaceC83974a<AppTestingStateSource> interfaceC83974a5, InterfaceC83974a<ABTestEvaluator> interfaceC83974a6, InterfaceC83974a<AbstractC80849q<Location>> interfaceC83974a7, InterfaceC83974a<RecentCarSearchRepository> interfaceC83974a8, InterfaceC83974a<FareFinderTracking> interfaceC83974a9, InterfaceC83974a<CarsOmnitureTracking> interfaceC83974a10, InterfaceC83974a<TnLEvaluator> interfaceC83974a11) {
        this.suggestionsServiceProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.suggestionV4UtilsProvider = interfaceC83974a3;
        this.posProvider = interfaceC83974a4;
        this.appTestingStateSourceProvider = interfaceC83974a5;
        this.abTestEvaluatorProvider = interfaceC83974a6;
        this.locationObservableProvider = interfaceC83974a7;
        this.recentCarSearchRepositoryProvider = interfaceC83974a8;
        this.fareFinderTrackingProvider = interfaceC83974a9;
        this.carsOmnitureTrackingProvider = interfaceC83974a10;
        this.tnLEvaluatorProvider = interfaceC83974a11;
    }

    public static CarSuggestionAdapterViewModel_Factory create(InterfaceC83974a<ISuggestionV4Services> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a3, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a4, InterfaceC83974a<AppTestingStateSource> interfaceC83974a5, InterfaceC83974a<ABTestEvaluator> interfaceC83974a6, InterfaceC83974a<AbstractC80849q<Location>> interfaceC83974a7, InterfaceC83974a<RecentCarSearchRepository> interfaceC83974a8, InterfaceC83974a<FareFinderTracking> interfaceC83974a9, InterfaceC83974a<CarsOmnitureTracking> interfaceC83974a10, InterfaceC83974a<TnLEvaluator> interfaceC83974a11) {
        return new CarSuggestionAdapterViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11);
    }

    public static CarSuggestionAdapterViewModel newInstance(ISuggestionV4Services iSuggestionV4Services, StringSource stringSource, ISuggestionV4Utils iSuggestionV4Utils, IPOSInfoProvider iPOSInfoProvider, AppTestingStateSource appTestingStateSource, ABTestEvaluator aBTestEvaluator, AbstractC80849q<Location> abstractC80849q, RecentCarSearchRepository recentCarSearchRepository, FareFinderTracking fareFinderTracking, CarsOmnitureTracking carsOmnitureTracking, TnLEvaluator tnLEvaluator) {
        return new CarSuggestionAdapterViewModel(iSuggestionV4Services, stringSource, iSuggestionV4Utils, iPOSInfoProvider, appTestingStateSource, aBTestEvaluator, abstractC80849q, recentCarSearchRepository, fareFinderTracking, carsOmnitureTracking, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public CarSuggestionAdapterViewModel get() {
        return newInstance(this.suggestionsServiceProvider.get(), this.stringSourceProvider.get(), this.suggestionV4UtilsProvider.get(), this.posProvider.get(), this.appTestingStateSourceProvider.get(), this.abTestEvaluatorProvider.get(), this.locationObservableProvider.get(), this.recentCarSearchRepositoryProvider.get(), this.fareFinderTrackingProvider.get(), this.carsOmnitureTrackingProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
