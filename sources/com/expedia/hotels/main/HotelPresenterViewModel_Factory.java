package com.expedia.hotels.main;

import android.content.res.AssetManager;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.legacy.AdImpressionTracking;
import com.expedia.analytics.legacy.carnival.CarnivalTracking;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionRepository;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.VectorToBitmapDescriptorSource;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.services.IHotelServices;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.LocalDateTimeSource;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel;
import com.expedia.hotels.map.HomeAwayMapCircleOptions;
import com.expedia.hotels.tracking.HotelErrorTracking;
import com.expedia.hotels.tracking.HotelTracking;
import com.expedia.hotels.utils.CameraUpdateSource;
import com.expedia.hotels.utils.HotelCalendarDirections;
import com.expedia.hotels.utils.HotelInfoManager;
import com.expedia.hotels.utils.HotelSearchManager;
import com.google.gson.C19427e;
import tz2.InterfaceC74591w;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelPresenterViewModel_Factory implements InterfaceC86007c<HotelPresenterViewModel> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<AdImpressionTracking> adImpressionTrackingProvider;
    private final InterfaceC83974a<AssetManager> assetManagerProvider;
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<CameraUpdateSource> cameraUpdateSourceProvider;
    private final InterfaceC83974a<CarnivalTracking> carnivalTrackingProvider;
    private final InterfaceC83974a<HotelErrorTracking> errorTrackingProvider;
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<HomeAwayMapCircleOptions> homeAwayMapCircleOptionsProvider;
    private final InterfaceC83974a<HotelCalendarDirections> hotelCalendarDirectionsProvider;
    private final InterfaceC83974a<HotelInfoManager> hotelInfoManagerProvider;
    private final InterfaceC83974a<HotelInfoToolbarViewModel> hotelInfoToolbarViewModelProvider;
    private final InterfaceC83974a<HotelLauncher> hotelLauncherProvider;
    private final InterfaceC83974a<HotelSearchManager> hotelSearchManagerProvider;
    private final InterfaceC83974a<IHotelServices> hotelServicesProvider;
    private final InterfaceC83974a<HotelTracking> hotelTrackingProvider;
    private final InterfaceC83974a<LocalDateTimeSource> localDateTimeSourceProvider;
    private final InterfaceC83974a<NamedDrawableFinder> namedDrawableFinderProvider;
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsProvider;
    private final InterfaceC83974a<INoOpAccountRefresher> noOpAccountRefresherProvider;
    private final InterfaceC83974a<PermissionsCheckSource> permissionsCheckSourceProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<SearchSuggestionRepository> searchSuggestionRepositoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<ISuggestionV4Services> suggestionServicesProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<AppTestingStateSource> testingStateProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<InterfaceC74591w> trackingProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<VectorToBitmapDescriptorSource> vectorToBitmapDescriptorSourceProvider;

    public HotelPresenterViewModel_Factory(InterfaceC83974a<HotelSearchManager> interfaceC83974a, InterfaceC83974a<ABTestEvaluator> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<CarnivalTracking> interfaceC83974a4, InterfaceC83974a<SearchSuggestionRepository> interfaceC83974a5, InterfaceC83974a<ISuggestionV4Services> interfaceC83974a6, InterfaceC83974a<BrandNameSource> interfaceC83974a7, InterfaceC83974a<StringSource> interfaceC83974a8, InterfaceC83974a<IFetchResources> interfaceC83974a9, InterfaceC83974a<PointOfSaleSource> interfaceC83974a10, InterfaceC83974a<SystemEventLogger> interfaceC83974a11, InterfaceC83974a<C19427e> interfaceC83974a12, InterfaceC83974a<AdImpressionTracking> interfaceC83974a13, InterfaceC83974a<IUserStateManager> interfaceC83974a14, InterfaceC83974a<HotelInfoManager> interfaceC83974a15, InterfaceC83974a<LocalDateTimeSource> interfaceC83974a16, InterfaceC83974a<HotelCalendarDirections> interfaceC83974a17, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a18, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a19, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a20, InterfaceC83974a<PermissionsCheckSource> interfaceC83974a21, InterfaceC83974a<CameraUpdateSource> interfaceC83974a22, InterfaceC83974a<HomeAwayMapCircleOptions> interfaceC83974a23, InterfaceC83974a<VectorToBitmapDescriptorSource> interfaceC83974a24, InterfaceC83974a<AssetManager> interfaceC83974a25, InterfaceC83974a<IHotelServices> interfaceC83974a26, InterfaceC83974a<INoOpAccountRefresher> interfaceC83974a27, InterfaceC83974a<HotelTracking> interfaceC83974a28, InterfaceC83974a<HotelInfoToolbarViewModel> interfaceC83974a29, InterfaceC83974a<HotelLauncher> interfaceC83974a30, InterfaceC83974a<HotelErrorTracking> interfaceC83974a31, InterfaceC83974a<AppTestingStateSource> interfaceC83974a32, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a33, InterfaceC83974a<InterfaceC74591w> interfaceC83974a34) {
        this.hotelSearchManagerProvider = interfaceC83974a;
        this.abTestEvaluatorProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
        this.carnivalTrackingProvider = interfaceC83974a4;
        this.searchSuggestionRepositoryProvider = interfaceC83974a5;
        this.suggestionServicesProvider = interfaceC83974a6;
        this.brandNameSourceProvider = interfaceC83974a7;
        this.stringSourceProvider = interfaceC83974a8;
        this.fetchResourcesProvider = interfaceC83974a9;
        this.pointOfSaleSourceProvider = interfaceC83974a10;
        this.systemEventLoggerProvider = interfaceC83974a11;
        this.gsonProvider = interfaceC83974a12;
        this.adImpressionTrackingProvider = interfaceC83974a13;
        this.userStateManagerProvider = interfaceC83974a14;
        this.hotelInfoManagerProvider = interfaceC83974a15;
        this.localDateTimeSourceProvider = interfaceC83974a16;
        this.hotelCalendarDirectionsProvider = interfaceC83974a17;
        this.userLoginStateChangeListenerProvider = interfaceC83974a18;
        this.posInfoProvider = interfaceC83974a19;
        this.namedDrawableFinderProvider = interfaceC83974a20;
        this.permissionsCheckSourceProvider = interfaceC83974a21;
        this.cameraUpdateSourceProvider = interfaceC83974a22;
        this.homeAwayMapCircleOptionsProvider = interfaceC83974a23;
        this.vectorToBitmapDescriptorSourceProvider = interfaceC83974a24;
        this.assetManagerProvider = interfaceC83974a25;
        this.hotelServicesProvider = interfaceC83974a26;
        this.noOpAccountRefresherProvider = interfaceC83974a27;
        this.hotelTrackingProvider = interfaceC83974a28;
        this.hotelInfoToolbarViewModelProvider = interfaceC83974a29;
        this.hotelLauncherProvider = interfaceC83974a30;
        this.errorTrackingProvider = interfaceC83974a31;
        this.testingStateProvider = interfaceC83974a32;
        this.navUtilsProvider = interfaceC83974a33;
        this.trackingProvider = interfaceC83974a34;
    }

    public static HotelPresenterViewModel_Factory create(InterfaceC83974a<HotelSearchManager> interfaceC83974a, InterfaceC83974a<ABTestEvaluator> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<CarnivalTracking> interfaceC83974a4, InterfaceC83974a<SearchSuggestionRepository> interfaceC83974a5, InterfaceC83974a<ISuggestionV4Services> interfaceC83974a6, InterfaceC83974a<BrandNameSource> interfaceC83974a7, InterfaceC83974a<StringSource> interfaceC83974a8, InterfaceC83974a<IFetchResources> interfaceC83974a9, InterfaceC83974a<PointOfSaleSource> interfaceC83974a10, InterfaceC83974a<SystemEventLogger> interfaceC83974a11, InterfaceC83974a<C19427e> interfaceC83974a12, InterfaceC83974a<AdImpressionTracking> interfaceC83974a13, InterfaceC83974a<IUserStateManager> interfaceC83974a14, InterfaceC83974a<HotelInfoManager> interfaceC83974a15, InterfaceC83974a<LocalDateTimeSource> interfaceC83974a16, InterfaceC83974a<HotelCalendarDirections> interfaceC83974a17, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a18, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a19, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a20, InterfaceC83974a<PermissionsCheckSource> interfaceC83974a21, InterfaceC83974a<CameraUpdateSource> interfaceC83974a22, InterfaceC83974a<HomeAwayMapCircleOptions> interfaceC83974a23, InterfaceC83974a<VectorToBitmapDescriptorSource> interfaceC83974a24, InterfaceC83974a<AssetManager> interfaceC83974a25, InterfaceC83974a<IHotelServices> interfaceC83974a26, InterfaceC83974a<INoOpAccountRefresher> interfaceC83974a27, InterfaceC83974a<HotelTracking> interfaceC83974a28, InterfaceC83974a<HotelInfoToolbarViewModel> interfaceC83974a29, InterfaceC83974a<HotelLauncher> interfaceC83974a30, InterfaceC83974a<HotelErrorTracking> interfaceC83974a31, InterfaceC83974a<AppTestingStateSource> interfaceC83974a32, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a33, InterfaceC83974a<InterfaceC74591w> interfaceC83974a34) {
        return new HotelPresenterViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25, interfaceC83974a26, interfaceC83974a27, interfaceC83974a28, interfaceC83974a29, interfaceC83974a30, interfaceC83974a31, interfaceC83974a32, interfaceC83974a33, interfaceC83974a34);
    }

    public static HotelPresenterViewModel newInstance(HotelSearchManager hotelSearchManager, ABTestEvaluator aBTestEvaluator, TnLEvaluator tnLEvaluator, CarnivalTracking carnivalTracking, SearchSuggestionRepository searchSuggestionRepository, ISuggestionV4Services iSuggestionV4Services, BrandNameSource brandNameSource, StringSource stringSource, IFetchResources iFetchResources, PointOfSaleSource pointOfSaleSource, SystemEventLogger systemEventLogger, C19427e c19427e, AdImpressionTracking adImpressionTracking, IUserStateManager iUserStateManager, HotelInfoManager hotelInfoManager, LocalDateTimeSource localDateTimeSource, HotelCalendarDirections hotelCalendarDirections, UserLoginStateChangeListener userLoginStateChangeListener, IPOSInfoProvider iPOSInfoProvider, NamedDrawableFinder namedDrawableFinder, PermissionsCheckSource permissionsCheckSource, CameraUpdateSource cameraUpdateSource, HomeAwayMapCircleOptions homeAwayMapCircleOptions, VectorToBitmapDescriptorSource vectorToBitmapDescriptorSource, AssetManager assetManager, IHotelServices iHotelServices, INoOpAccountRefresher iNoOpAccountRefresher, HotelTracking hotelTracking, HotelInfoToolbarViewModel hotelInfoToolbarViewModel, HotelLauncher hotelLauncher, HotelErrorTracking hotelErrorTracking, AppTestingStateSource appTestingStateSource, INavUtilsWrapper iNavUtilsWrapper, InterfaceC74591w interfaceC74591w) {
        return new HotelPresenterViewModel(hotelSearchManager, aBTestEvaluator, tnLEvaluator, carnivalTracking, searchSuggestionRepository, iSuggestionV4Services, brandNameSource, stringSource, iFetchResources, pointOfSaleSource, systemEventLogger, c19427e, adImpressionTracking, iUserStateManager, hotelInfoManager, localDateTimeSource, hotelCalendarDirections, userLoginStateChangeListener, iPOSInfoProvider, namedDrawableFinder, permissionsCheckSource, cameraUpdateSource, homeAwayMapCircleOptions, vectorToBitmapDescriptorSource, assetManager, iHotelServices, iNoOpAccountRefresher, hotelTracking, hotelInfoToolbarViewModel, hotelLauncher, hotelErrorTracking, appTestingStateSource, iNavUtilsWrapper, interfaceC74591w);
    }

    @Override // xt3.InterfaceC83974a
    public HotelPresenterViewModel get() {
        return newInstance(this.hotelSearchManagerProvider.get(), this.abTestEvaluatorProvider.get(), this.tnLEvaluatorProvider.get(), this.carnivalTrackingProvider.get(), this.searchSuggestionRepositoryProvider.get(), this.suggestionServicesProvider.get(), this.brandNameSourceProvider.get(), this.stringSourceProvider.get(), this.fetchResourcesProvider.get(), this.pointOfSaleSourceProvider.get(), this.systemEventLoggerProvider.get(), this.gsonProvider.get(), this.adImpressionTrackingProvider.get(), this.userStateManagerProvider.get(), this.hotelInfoManagerProvider.get(), this.localDateTimeSourceProvider.get(), this.hotelCalendarDirectionsProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.posInfoProvider.get(), this.namedDrawableFinderProvider.get(), this.permissionsCheckSourceProvider.get(), this.cameraUpdateSourceProvider.get(), this.homeAwayMapCircleOptionsProvider.get(), this.vectorToBitmapDescriptorSourceProvider.get(), this.assetManagerProvider.get(), this.hotelServicesProvider.get(), this.noOpAccountRefresherProvider.get(), this.hotelTrackingProvider.get(), this.hotelInfoToolbarViewModelProvider.get(), this.hotelLauncherProvider.get(), this.errorTrackingProvider.get(), this.testingStateProvider.get(), this.navUtilsProvider.get(), this.trackingProvider.get());
    }
}
