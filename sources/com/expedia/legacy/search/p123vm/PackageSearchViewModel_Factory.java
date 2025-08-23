package com.expedia.legacy.search.p123vm;

import android.content.SharedPreferences;
import android.location.Location;
import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactory;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.error.CoroutineNetworkErrorHandler;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.travelerselector.utils.PackageConfig;
import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionRepository;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.legacy.search.data.PackageRecentSearchDAO;
import com.expedia.legacy.tracking.PackageSearchClickStreamTracking;
import com.expedia.legacy.tracking.PackagesSearchTracking;
import com.expedia.legacy.utils.PackagesSearchParamsHistoryUtil;
import com.expedia.legacy.utils.PackagesWebViewNavUtils;
import ws3.AbstractC80849q;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PackageSearchViewModel_Factory implements InterfaceC86007c<PackageSearchViewModel> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<AppTestingStateSource> appTestingStateSourceProvider;
    private final InterfaceC83974a<CalendarTracking> calendarTrackingProvider;
    private final InterfaceC83974a<CoroutineNetworkErrorHandler> coroutineErrorHandlerProvider;
    private final InterfaceC83974a<PackageRecentSearchDAO> daoProvider;
    private final InterfaceC83974a<EndpointProviderInterface> e3EndpointProviderInterfaceProvider;
    private final InterfaceC83974a<FeatureSource> featureProvider;
    private final InterfaceC83974a<AbstractC80849q<Location>> locationObservableProvider;
    private final InterfaceC83974a<PackageConfig> packageConfigProvider;
    private final InterfaceC83974a<PackageSearchClickStreamTracking> packageSearchClickStreamTrackingProvider;
    private final InterfaceC83974a<PackagesSearchTracking> packageTrackingProvider;
    private final InterfaceC83974a<PackagesSearchParamsHistoryUtil> packagesSearchParamsHistoryUtilProvider;
    private final InterfaceC83974a<PackagesWebViewNavUtils> packagesWebViewNavUtilsProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<IFetchResources> resourceSourceProvider;
    private final InterfaceC83974a<SearchSuggestionRepository> searchSuggestionRepositoryProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<ISuggestionV4Services> suggestionServicesProvider;
    private final InterfaceC83974a<ISuggestionV4Utils> suggestionUtilsProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;
    private final InterfaceC83974a<UDSDatePickerFactory> udsDatePickerFactoryProvider;

    public PackageSearchViewModel_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<IFetchResources> interfaceC83974a2, InterfaceC83974a<SharedPreferences> interfaceC83974a3, InterfaceC83974a<PackageRecentSearchDAO> interfaceC83974a4, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a5, InterfaceC83974a<PackagesSearchTracking> interfaceC83974a6, InterfaceC83974a<ABTestEvaluator> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<AbstractC80849q<Location>> interfaceC83974a9, InterfaceC83974a<ISuggestionV4Services> interfaceC83974a10, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a11, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a12, InterfaceC83974a<FeatureSource> interfaceC83974a13, InterfaceC83974a<SearchSuggestionRepository> interfaceC83974a14, InterfaceC83974a<AppTestingStateSource> interfaceC83974a15, InterfaceC83974a<PointOfSaleSource> interfaceC83974a16, InterfaceC83974a<PackagesWebViewNavUtils> interfaceC83974a17, InterfaceC83974a<PackagesSearchParamsHistoryUtil> interfaceC83974a18, InterfaceC83974a<UDSDatePickerFactory> interfaceC83974a19, InterfaceC83974a<CalendarTracking> interfaceC83974a20, InterfaceC83974a<PackageSearchClickStreamTracking> interfaceC83974a21, InterfaceC83974a<PackageConfig> interfaceC83974a22, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a23, InterfaceC83974a<CoroutineNetworkErrorHandler> interfaceC83974a24) {
        this.stringSourceProvider = interfaceC83974a;
        this.resourceSourceProvider = interfaceC83974a2;
        this.sharedPreferencesProvider = interfaceC83974a3;
        this.daoProvider = interfaceC83974a4;
        this.posInfoProvider = interfaceC83974a5;
        this.packageTrackingProvider = interfaceC83974a6;
        this.abTestEvaluatorProvider = interfaceC83974a7;
        this.tnlEvaluatorProvider = interfaceC83974a8;
        this.locationObservableProvider = interfaceC83974a9;
        this.suggestionServicesProvider = interfaceC83974a10;
        this.suggestionUtilsProvider = interfaceC83974a11;
        this.e3EndpointProviderInterfaceProvider = interfaceC83974a12;
        this.featureProvider = interfaceC83974a13;
        this.searchSuggestionRepositoryProvider = interfaceC83974a14;
        this.appTestingStateSourceProvider = interfaceC83974a15;
        this.pointOfSaleSourceProvider = interfaceC83974a16;
        this.packagesWebViewNavUtilsProvider = interfaceC83974a17;
        this.packagesSearchParamsHistoryUtilProvider = interfaceC83974a18;
        this.udsDatePickerFactoryProvider = interfaceC83974a19;
        this.calendarTrackingProvider = interfaceC83974a20;
        this.packageSearchClickStreamTrackingProvider = interfaceC83974a21;
        this.packageConfigProvider = interfaceC83974a22;
        this.productFlavourFeatureConfigProvider = interfaceC83974a23;
        this.coroutineErrorHandlerProvider = interfaceC83974a24;
    }

    public static PackageSearchViewModel_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<IFetchResources> interfaceC83974a2, InterfaceC83974a<SharedPreferences> interfaceC83974a3, InterfaceC83974a<PackageRecentSearchDAO> interfaceC83974a4, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a5, InterfaceC83974a<PackagesSearchTracking> interfaceC83974a6, InterfaceC83974a<ABTestEvaluator> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<AbstractC80849q<Location>> interfaceC83974a9, InterfaceC83974a<ISuggestionV4Services> interfaceC83974a10, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a11, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a12, InterfaceC83974a<FeatureSource> interfaceC83974a13, InterfaceC83974a<SearchSuggestionRepository> interfaceC83974a14, InterfaceC83974a<AppTestingStateSource> interfaceC83974a15, InterfaceC83974a<PointOfSaleSource> interfaceC83974a16, InterfaceC83974a<PackagesWebViewNavUtils> interfaceC83974a17, InterfaceC83974a<PackagesSearchParamsHistoryUtil> interfaceC83974a18, InterfaceC83974a<UDSDatePickerFactory> interfaceC83974a19, InterfaceC83974a<CalendarTracking> interfaceC83974a20, InterfaceC83974a<PackageSearchClickStreamTracking> interfaceC83974a21, InterfaceC83974a<PackageConfig> interfaceC83974a22, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a23, InterfaceC83974a<CoroutineNetworkErrorHandler> interfaceC83974a24) {
        return new PackageSearchViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24);
    }

    public static PackageSearchViewModel newInstance(StringSource stringSource, IFetchResources iFetchResources, SharedPreferences sharedPreferences, PackageRecentSearchDAO packageRecentSearchDAO, IPOSInfoProvider iPOSInfoProvider, PackagesSearchTracking packagesSearchTracking, ABTestEvaluator aBTestEvaluator, TnLEvaluator tnLEvaluator, AbstractC80849q<Location> abstractC80849q, ISuggestionV4Services iSuggestionV4Services, ISuggestionV4Utils iSuggestionV4Utils, EndpointProviderInterface endpointProviderInterface, FeatureSource featureSource, SearchSuggestionRepository searchSuggestionRepository, AppTestingStateSource appTestingStateSource, PointOfSaleSource pointOfSaleSource, PackagesWebViewNavUtils packagesWebViewNavUtils, PackagesSearchParamsHistoryUtil packagesSearchParamsHistoryUtil, UDSDatePickerFactory uDSDatePickerFactory, CalendarTracking calendarTracking, PackageSearchClickStreamTracking packageSearchClickStreamTracking, PackageConfig packageConfig, ProductFlavourFeatureConfig productFlavourFeatureConfig, CoroutineNetworkErrorHandler coroutineNetworkErrorHandler) {
        return new PackageSearchViewModel(stringSource, iFetchResources, sharedPreferences, packageRecentSearchDAO, iPOSInfoProvider, packagesSearchTracking, aBTestEvaluator, tnLEvaluator, abstractC80849q, iSuggestionV4Services, iSuggestionV4Utils, endpointProviderInterface, featureSource, searchSuggestionRepository, appTestingStateSource, pointOfSaleSource, packagesWebViewNavUtils, packagesSearchParamsHistoryUtil, uDSDatePickerFactory, calendarTracking, packageSearchClickStreamTracking, packageConfig, productFlavourFeatureConfig, coroutineNetworkErrorHandler);
    }

    @Override // xt3.InterfaceC83974a
    public PackageSearchViewModel get() {
        return newInstance(this.stringSourceProvider.get(), this.resourceSourceProvider.get(), this.sharedPreferencesProvider.get(), this.daoProvider.get(), this.posInfoProvider.get(), this.packageTrackingProvider.get(), this.abTestEvaluatorProvider.get(), this.tnlEvaluatorProvider.get(), this.locationObservableProvider.get(), this.suggestionServicesProvider.get(), this.suggestionUtilsProvider.get(), this.e3EndpointProviderInterfaceProvider.get(), this.featureProvider.get(), this.searchSuggestionRepositoryProvider.get(), this.appTestingStateSourceProvider.get(), this.pointOfSaleSourceProvider.get(), this.packagesWebViewNavUtilsProvider.get(), this.packagesSearchParamsHistoryUtilProvider.get(), this.udsDatePickerFactoryProvider.get(), this.calendarTrackingProvider.get(), this.packageSearchClickStreamTrackingProvider.get(), this.packageConfigProvider.get(), this.productFlavourFeatureConfigProvider.get(), this.coroutineErrorHandlerProvider.get());
    }
}
