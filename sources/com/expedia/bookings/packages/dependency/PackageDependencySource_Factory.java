package com.expedia.bookings.packages.dependency;

import android.content.SharedPreferences;
import android.location.Location;
import bg.InlineNotification;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.legacy.AdImpressionTracking;
import com.expedia.analytics.legacy.LoggingProvider;
import com.expedia.analytics.legacy.carnival.CarnivalTracking;
import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel;
import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactory;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.travelerselector.analytics.TravelerSelectorTracker;
import com.expedia.bookings.androidcommon.travelerselector.utils.PackageConfig;
import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorFactory;
import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionRepository;
import com.expedia.bookings.androidcommon.utils.AnimationAnimatorSource;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.FontProvider;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController;
import com.expedia.bookings.androidcommon.utils.VectorToBitmapDescriptorSource;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.features.Features;
import com.expedia.bookings.packages.dagger.PackageViewInjector;
import com.expedia.bookings.packages.tracking.PackagesTracking;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.services.urgency.BaggageInfoServiceSource;
import com.expedia.bookings.utils.DateFormatSource;
import com.expedia.bookings.utils.currency.CurrencyCodeProvider;
import com.expedia.bookings.utils.navigation.PackageNavUtils;
import com.expedia.hotels.map.HomeAwayMapCircleOptions;
import com.expedia.hotels.utils.CameraUpdateSource;
import com.expedia.legacy.search.data.PackageRecentSearchDAO;
import com.expedia.p148vm.WebViewConfirmationUtils;
import com.google.gson.C19427e;
import kotlin.jvm.functions.Function1;
import ws3.AbstractC80849q;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackageDependencySource_Factory implements InterfaceC86007c<PackageDependencySource> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<AdImpressionTracking> adImpressionTrackingProvider;
    private final InterfaceC83974a<AnimationAnimatorSource> animationAnimatorSourceProvider;
    private final InterfaceC83974a<AppTestingStateSource> appTestingStateSourceProvider;
    private final InterfaceC83974a<BaggageInfoServiceSource> baggageInfoServiceSourceProvider;
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<CalendarTracking> calendarTrackingProvider;
    private final InterfaceC83974a<CameraUpdateSource> cameraUpdateSourceProvider;
    private final InterfaceC83974a<CarnivalTracking> carnivalTrackingProvider;
    private final InterfaceC83974a<CurrencyCodeProvider> currencyCodeProvider;
    private final InterfaceC83974a<PackageViewInjector> customViewInjectorProvider;
    private final InterfaceC83974a<PackageRecentSearchDAO> daoProvider;
    private final InterfaceC83974a<DateFormatSource> dateFormatSourceProvider;
    private final InterfaceC83974a<EndpointProviderInterface> e3EndpointProviderInterfaceProvider;
    private final InterfaceC83974a<FeatureSource> featureProvider;
    private final InterfaceC83974a<Features> featuresProvider;
    private final InterfaceC83974a<FontProvider> fontProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<HomeAwayMapCircleOptions> homeAwayMapCircleOptionsProvider;
    private final InterfaceC83974a<AbstractC80849q<Location>> locationObservableProvider;
    private final InterfaceC83974a<LoggingProvider> loggingProvider;
    private final InterfaceC83974a<INoOpAccountRefresher> noOpAccountRefresherProvider;
    private final InterfaceC83974a<PackageConfig> packageConfigProvider;
    private final InterfaceC83974a<PackageNavUtils> packageNavUtilsProvider;
    private final InterfaceC83974a<PackagesTracking> packageTrackingProvider;
    private final InterfaceC83974a<PermissionsCheckSource> permissionsCheckSourceProvider;
    private final InterfaceC83974a<PersistenceProvider> persistanceProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoSourceProvider;
    private final InterfaceC83974a<IFetchResources> resourceSourceProvider;
    private final InterfaceC83974a<SearchSuggestionRepository> searchSuggestionRepositoryProvider;
    private final InterfaceC83974a<ServerXDebugTraceController> serverXDebugTraceControllerProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<ISuggestionV4Services> suggestionServicesProvider;
    private final InterfaceC83974a<ISuggestionV4Utils> suggestionUtilsProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TravelerSelectorFactory> travelerSelectorFactoryProvider;
    private final InterfaceC83974a<TravelerSelectorTracker> travelerSelectorTrackerProvider;
    private final InterfaceC83974a<Function1<InlineNotification, UDSBannerWidgetViewModel>> udsBannerWidgetViewModelFactoryProvider;
    private final InterfaceC83974a<UDSDatePickerFactory> udsDatePickerFactoryProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<VectorToBitmapDescriptorSource> vectorToBitmapDescriptorSourceProvider;
    private final InterfaceC83974a<WebViewConfirmationUtils> webViewConfirmationUtilsProvider;

    public PackageDependencySource_Factory(InterfaceC83974a<PackageRecentSearchDAO> interfaceC83974a, InterfaceC83974a<ABTestEvaluator> interfaceC83974a2, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a3, InterfaceC83974a<ISuggestionV4Services> interfaceC83974a4, InterfaceC83974a<AbstractC80849q<Location>> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6, InterfaceC83974a<IFetchResources> interfaceC83974a7, InterfaceC83974a<SharedPreferences> interfaceC83974a8, InterfaceC83974a<PointOfSaleSource> interfaceC83974a9, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a10, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a11, InterfaceC83974a<CarnivalTracking> interfaceC83974a12, InterfaceC83974a<FeatureSource> interfaceC83974a13, InterfaceC83974a<FontProvider> interfaceC83974a14, InterfaceC83974a<IUserStateManager> interfaceC83974a15, InterfaceC83974a<INoOpAccountRefresher> interfaceC83974a16, InterfaceC83974a<LoggingProvider> interfaceC83974a17, InterfaceC83974a<BaggageInfoServiceSource> interfaceC83974a18, InterfaceC83974a<AdImpressionTracking> interfaceC83974a19, InterfaceC83974a<PermissionsCheckSource> interfaceC83974a20, InterfaceC83974a<CameraUpdateSource> interfaceC83974a21, InterfaceC83974a<HomeAwayMapCircleOptions> interfaceC83974a22, InterfaceC83974a<VectorToBitmapDescriptorSource> interfaceC83974a23, InterfaceC83974a<DateFormatSource> interfaceC83974a24, InterfaceC83974a<SystemEventLogger> interfaceC83974a25, InterfaceC83974a<PackagesTracking> interfaceC83974a26, InterfaceC83974a<SearchSuggestionRepository> interfaceC83974a27, InterfaceC83974a<Features> interfaceC83974a28, InterfaceC83974a<PersistenceProvider> interfaceC83974a29, InterfaceC83974a<C19427e> interfaceC83974a30, InterfaceC83974a<BrandNameSource> interfaceC83974a31, InterfaceC83974a<WebViewConfirmationUtils> interfaceC83974a32, InterfaceC83974a<CurrencyCodeProvider> interfaceC83974a33, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a34, InterfaceC83974a<AnimationAnimatorSource> interfaceC83974a35, InterfaceC83974a<AppTestingStateSource> interfaceC83974a36, InterfaceC83974a<ServerXDebugTraceController> interfaceC83974a37, InterfaceC83974a<PackageNavUtils> interfaceC83974a38, InterfaceC83974a<PackageViewInjector> interfaceC83974a39, InterfaceC83974a<Function1<InlineNotification, UDSBannerWidgetViewModel>> interfaceC83974a40, InterfaceC83974a<UDSDatePickerFactory> interfaceC83974a41, InterfaceC83974a<CalendarTracking> interfaceC83974a42, InterfaceC83974a<TravelerSelectorFactory> interfaceC83974a43, InterfaceC83974a<PackageConfig> interfaceC83974a44, InterfaceC83974a<TravelerSelectorTracker> interfaceC83974a45) {
        this.daoProvider = interfaceC83974a;
        this.abTestEvaluatorProvider = interfaceC83974a2;
        this.suggestionUtilsProvider = interfaceC83974a3;
        this.suggestionServicesProvider = interfaceC83974a4;
        this.locationObservableProvider = interfaceC83974a5;
        this.stringSourceProvider = interfaceC83974a6;
        this.resourceSourceProvider = interfaceC83974a7;
        this.sharedPreferencesProvider = interfaceC83974a8;
        this.pointOfSaleSourceProvider = interfaceC83974a9;
        this.posInfoSourceProvider = interfaceC83974a10;
        this.e3EndpointProviderInterfaceProvider = interfaceC83974a11;
        this.carnivalTrackingProvider = interfaceC83974a12;
        this.featureProvider = interfaceC83974a13;
        this.fontProvider = interfaceC83974a14;
        this.userStateManagerProvider = interfaceC83974a15;
        this.noOpAccountRefresherProvider = interfaceC83974a16;
        this.loggingProvider = interfaceC83974a17;
        this.baggageInfoServiceSourceProvider = interfaceC83974a18;
        this.adImpressionTrackingProvider = interfaceC83974a19;
        this.permissionsCheckSourceProvider = interfaceC83974a20;
        this.cameraUpdateSourceProvider = interfaceC83974a21;
        this.homeAwayMapCircleOptionsProvider = interfaceC83974a22;
        this.vectorToBitmapDescriptorSourceProvider = interfaceC83974a23;
        this.dateFormatSourceProvider = interfaceC83974a24;
        this.systemEventLoggerProvider = interfaceC83974a25;
        this.packageTrackingProvider = interfaceC83974a26;
        this.searchSuggestionRepositoryProvider = interfaceC83974a27;
        this.featuresProvider = interfaceC83974a28;
        this.persistanceProvider = interfaceC83974a29;
        this.gsonProvider = interfaceC83974a30;
        this.brandNameSourceProvider = interfaceC83974a31;
        this.webViewConfirmationUtilsProvider = interfaceC83974a32;
        this.currencyCodeProvider = interfaceC83974a33;
        this.userLoginStateChangeListenerProvider = interfaceC83974a34;
        this.animationAnimatorSourceProvider = interfaceC83974a35;
        this.appTestingStateSourceProvider = interfaceC83974a36;
        this.serverXDebugTraceControllerProvider = interfaceC83974a37;
        this.packageNavUtilsProvider = interfaceC83974a38;
        this.customViewInjectorProvider = interfaceC83974a39;
        this.udsBannerWidgetViewModelFactoryProvider = interfaceC83974a40;
        this.udsDatePickerFactoryProvider = interfaceC83974a41;
        this.calendarTrackingProvider = interfaceC83974a42;
        this.travelerSelectorFactoryProvider = interfaceC83974a43;
        this.packageConfigProvider = interfaceC83974a44;
        this.travelerSelectorTrackerProvider = interfaceC83974a45;
    }

    public static PackageDependencySource_Factory create(InterfaceC83974a<PackageRecentSearchDAO> interfaceC83974a, InterfaceC83974a<ABTestEvaluator> interfaceC83974a2, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a3, InterfaceC83974a<ISuggestionV4Services> interfaceC83974a4, InterfaceC83974a<AbstractC80849q<Location>> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6, InterfaceC83974a<IFetchResources> interfaceC83974a7, InterfaceC83974a<SharedPreferences> interfaceC83974a8, InterfaceC83974a<PointOfSaleSource> interfaceC83974a9, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a10, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a11, InterfaceC83974a<CarnivalTracking> interfaceC83974a12, InterfaceC83974a<FeatureSource> interfaceC83974a13, InterfaceC83974a<FontProvider> interfaceC83974a14, InterfaceC83974a<IUserStateManager> interfaceC83974a15, InterfaceC83974a<INoOpAccountRefresher> interfaceC83974a16, InterfaceC83974a<LoggingProvider> interfaceC83974a17, InterfaceC83974a<BaggageInfoServiceSource> interfaceC83974a18, InterfaceC83974a<AdImpressionTracking> interfaceC83974a19, InterfaceC83974a<PermissionsCheckSource> interfaceC83974a20, InterfaceC83974a<CameraUpdateSource> interfaceC83974a21, InterfaceC83974a<HomeAwayMapCircleOptions> interfaceC83974a22, InterfaceC83974a<VectorToBitmapDescriptorSource> interfaceC83974a23, InterfaceC83974a<DateFormatSource> interfaceC83974a24, InterfaceC83974a<SystemEventLogger> interfaceC83974a25, InterfaceC83974a<PackagesTracking> interfaceC83974a26, InterfaceC83974a<SearchSuggestionRepository> interfaceC83974a27, InterfaceC83974a<Features> interfaceC83974a28, InterfaceC83974a<PersistenceProvider> interfaceC83974a29, InterfaceC83974a<C19427e> interfaceC83974a30, InterfaceC83974a<BrandNameSource> interfaceC83974a31, InterfaceC83974a<WebViewConfirmationUtils> interfaceC83974a32, InterfaceC83974a<CurrencyCodeProvider> interfaceC83974a33, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a34, InterfaceC83974a<AnimationAnimatorSource> interfaceC83974a35, InterfaceC83974a<AppTestingStateSource> interfaceC83974a36, InterfaceC83974a<ServerXDebugTraceController> interfaceC83974a37, InterfaceC83974a<PackageNavUtils> interfaceC83974a38, InterfaceC83974a<PackageViewInjector> interfaceC83974a39, InterfaceC83974a<Function1<InlineNotification, UDSBannerWidgetViewModel>> interfaceC83974a40, InterfaceC83974a<UDSDatePickerFactory> interfaceC83974a41, InterfaceC83974a<CalendarTracking> interfaceC83974a42, InterfaceC83974a<TravelerSelectorFactory> interfaceC83974a43, InterfaceC83974a<PackageConfig> interfaceC83974a44, InterfaceC83974a<TravelerSelectorTracker> interfaceC83974a45) {
        return new PackageDependencySource_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25, interfaceC83974a26, interfaceC83974a27, interfaceC83974a28, interfaceC83974a29, interfaceC83974a30, interfaceC83974a31, interfaceC83974a32, interfaceC83974a33, interfaceC83974a34, interfaceC83974a35, interfaceC83974a36, interfaceC83974a37, interfaceC83974a38, interfaceC83974a39, interfaceC83974a40, interfaceC83974a41, interfaceC83974a42, interfaceC83974a43, interfaceC83974a44, interfaceC83974a45);
    }

    public static PackageDependencySource newInstance(PackageRecentSearchDAO packageRecentSearchDAO, ABTestEvaluator aBTestEvaluator, ISuggestionV4Utils iSuggestionV4Utils, ISuggestionV4Services iSuggestionV4Services, AbstractC80849q<Location> abstractC80849q, StringSource stringSource, IFetchResources iFetchResources, SharedPreferences sharedPreferences, PointOfSaleSource pointOfSaleSource, IPOSInfoProvider iPOSInfoProvider, EndpointProviderInterface endpointProviderInterface, CarnivalTracking carnivalTracking, FeatureSource featureSource, FontProvider fontProvider, IUserStateManager iUserStateManager, INoOpAccountRefresher iNoOpAccountRefresher, LoggingProvider loggingProvider, BaggageInfoServiceSource baggageInfoServiceSource, AdImpressionTracking adImpressionTracking, PermissionsCheckSource permissionsCheckSource, CameraUpdateSource cameraUpdateSource, HomeAwayMapCircleOptions homeAwayMapCircleOptions, VectorToBitmapDescriptorSource vectorToBitmapDescriptorSource, DateFormatSource dateFormatSource, SystemEventLogger systemEventLogger, PackagesTracking packagesTracking, SearchSuggestionRepository searchSuggestionRepository, Features features, PersistenceProvider persistenceProvider, C19427e c19427e, BrandNameSource brandNameSource, WebViewConfirmationUtils webViewConfirmationUtils, CurrencyCodeProvider currencyCodeProvider, UserLoginStateChangeListener userLoginStateChangeListener, AnimationAnimatorSource animationAnimatorSource, AppTestingStateSource appTestingStateSource, ServerXDebugTraceController serverXDebugTraceController, PackageNavUtils packageNavUtils, PackageViewInjector packageViewInjector, Function1<InlineNotification, UDSBannerWidgetViewModel> function1, UDSDatePickerFactory uDSDatePickerFactory, CalendarTracking calendarTracking, TravelerSelectorFactory travelerSelectorFactory, PackageConfig packageConfig, TravelerSelectorTracker travelerSelectorTracker) {
        return new PackageDependencySource(packageRecentSearchDAO, aBTestEvaluator, iSuggestionV4Utils, iSuggestionV4Services, abstractC80849q, stringSource, iFetchResources, sharedPreferences, pointOfSaleSource, iPOSInfoProvider, endpointProviderInterface, carnivalTracking, featureSource, fontProvider, iUserStateManager, iNoOpAccountRefresher, loggingProvider, baggageInfoServiceSource, adImpressionTracking, permissionsCheckSource, cameraUpdateSource, homeAwayMapCircleOptions, vectorToBitmapDescriptorSource, dateFormatSource, systemEventLogger, packagesTracking, searchSuggestionRepository, features, persistenceProvider, c19427e, brandNameSource, webViewConfirmationUtils, currencyCodeProvider, userLoginStateChangeListener, animationAnimatorSource, appTestingStateSource, serverXDebugTraceController, packageNavUtils, packageViewInjector, function1, uDSDatePickerFactory, calendarTracking, travelerSelectorFactory, packageConfig, travelerSelectorTracker);
    }

    @Override // xt3.InterfaceC83974a
    public PackageDependencySource get() {
        return newInstance(this.daoProvider.get(), this.abTestEvaluatorProvider.get(), this.suggestionUtilsProvider.get(), this.suggestionServicesProvider.get(), this.locationObservableProvider.get(), this.stringSourceProvider.get(), this.resourceSourceProvider.get(), this.sharedPreferencesProvider.get(), this.pointOfSaleSourceProvider.get(), this.posInfoSourceProvider.get(), this.e3EndpointProviderInterfaceProvider.get(), this.carnivalTrackingProvider.get(), this.featureProvider.get(), this.fontProvider.get(), this.userStateManagerProvider.get(), this.noOpAccountRefresherProvider.get(), this.loggingProvider.get(), this.baggageInfoServiceSourceProvider.get(), this.adImpressionTrackingProvider.get(), this.permissionsCheckSourceProvider.get(), this.cameraUpdateSourceProvider.get(), this.homeAwayMapCircleOptionsProvider.get(), this.vectorToBitmapDescriptorSourceProvider.get(), this.dateFormatSourceProvider.get(), this.systemEventLoggerProvider.get(), this.packageTrackingProvider.get(), this.searchSuggestionRepositoryProvider.get(), this.featuresProvider.get(), this.persistanceProvider.get(), this.gsonProvider.get(), this.brandNameSourceProvider.get(), this.webViewConfirmationUtilsProvider.get(), this.currencyCodeProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.animationAnimatorSourceProvider.get(), this.appTestingStateSourceProvider.get(), this.serverXDebugTraceControllerProvider.get(), this.packageNavUtilsProvider.get(), this.customViewInjectorProvider.get(), this.udsBannerWidgetViewModelFactoryProvider.get(), this.udsDatePickerFactoryProvider.get(), this.calendarTrackingProvider.get(), this.travelerSelectorFactoryProvider.get(), this.packageConfigProvider.get(), this.travelerSelectorTrackerProvider.get());
    }
}
