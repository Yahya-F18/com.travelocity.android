package com.expedia.productsearchresults.presentation;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingAllowedProvider;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.deeplink.handler.ShoppingDeepLinkHandler;
import com.expedia.keyComponents.KeyComponentsProvider;
import com.expedia.productsearchresults.template.SearchResultsComponent;
import com.expedia.survey.ShoppingSurveyHandler;
import com.expedia.template.ShoppingComponentManager;
import com.expedia.template.ShoppingScreenTemplateState;
import com.expedia.template.ShoppingTemplateProvider;
import tj0.InterfaceC72640c0;
import tz2.InterfaceC74590v;
import vj0.InterfaceC77835d;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductSearchResultsViewModel_Factory implements InterfaceC86007c<ProductSearchResultsViewModel> {
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<ShoppingComponentManager<SearchResultsComponent>> componentManagerProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> featureConfigProvider;
    private final InterfaceC83974a<FirebaseCrashlyticsLogger> firebaseCrashlyticsLoggerProvider;
    private final InterfaceC83974a<MesoEventCollectorDataSource> mesoEventCollectorDataSourceProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<PrivacyTrackingAllowedProvider> privacyTrackingAllowedProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<KeyComponentsProvider> searchResultsKeyComponentsProvider;
    private final InterfaceC83974a<ShoppingDeepLinkHandler> shoppingDeepLinkHandlerProvider;
    private final InterfaceC83974a<ShoppingSurveyHandler> shoppingSurveyHandlerProvider;
    private final InterfaceC83974a<InterfaceC77835d> signalProvider;
    private final InterfaceC83974a<StringProvider> stringProvider;
    private final InterfaceC83974a<ShoppingTemplateProvider<ShoppingScreenTemplateState.SearchResultsTemplateState>> templateProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;
    private final InterfaceC83974a<InterfaceC74590v> trackerProvider;
    private final InterfaceC83974a<TripsViewDataHandler> tripsViewDataHandlerProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public ProductSearchResultsViewModel_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a2, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4, InterfaceC83974a<KeyComponentsProvider> interfaceC83974a5, InterfaceC83974a<ShoppingDeepLinkHandler> interfaceC83974a6, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a7, InterfaceC83974a<ShoppingTemplateProvider<ShoppingScreenTemplateState.SearchResultsTemplateState>> interfaceC83974a8, InterfaceC83974a<ShoppingComponentManager<SearchResultsComponent>> interfaceC83974a9, InterfaceC83974a<ShoppingSurveyHandler> interfaceC83974a10, InterfaceC83974a<BrandNameSource> interfaceC83974a11, InterfaceC83974a<UserState> interfaceC83974a12, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a13, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a14, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a15, InterfaceC83974a<PointOfSaleSource> interfaceC83974a16, InterfaceC83974a<PrivacyTrackingAllowedProvider> interfaceC83974a17, InterfaceC83974a<StringProvider> interfaceC83974a18, InterfaceC83974a<InterfaceC74590v> interfaceC83974a19, InterfaceC83974a<InterfaceC77835d> interfaceC83974a20, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a21) {
        this.tnlEvaluatorProvider = interfaceC83974a;
        this.userStateManagerProvider = interfaceC83974a2;
        this.userLoginStateChangeListenerProvider = interfaceC83974a3;
        this.rumTrackerProvider = interfaceC83974a4;
        this.searchResultsKeyComponentsProvider = interfaceC83974a5;
        this.shoppingDeepLinkHandlerProvider = interfaceC83974a6;
        this.mesoEventCollectorDataSourceProvider = interfaceC83974a7;
        this.templateProvider = interfaceC83974a8;
        this.componentManagerProvider = interfaceC83974a9;
        this.shoppingSurveyHandlerProvider = interfaceC83974a10;
        this.brandNameSourceProvider = interfaceC83974a11;
        this.userStateProvider = interfaceC83974a12;
        this.duaidProvider = interfaceC83974a13;
        this.tripsViewDataHandlerProvider = interfaceC83974a14;
        this.firebaseCrashlyticsLoggerProvider = interfaceC83974a15;
        this.pointOfSaleSourceProvider = interfaceC83974a16;
        this.privacyTrackingAllowedProvider = interfaceC83974a17;
        this.stringProvider = interfaceC83974a18;
        this.trackerProvider = interfaceC83974a19;
        this.signalProvider = interfaceC83974a20;
        this.featureConfigProvider = interfaceC83974a21;
    }

    public static ProductSearchResultsViewModel_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a2, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4, InterfaceC83974a<KeyComponentsProvider> interfaceC83974a5, InterfaceC83974a<ShoppingDeepLinkHandler> interfaceC83974a6, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a7, InterfaceC83974a<ShoppingTemplateProvider<ShoppingScreenTemplateState.SearchResultsTemplateState>> interfaceC83974a8, InterfaceC83974a<ShoppingComponentManager<SearchResultsComponent>> interfaceC83974a9, InterfaceC83974a<ShoppingSurveyHandler> interfaceC83974a10, InterfaceC83974a<BrandNameSource> interfaceC83974a11, InterfaceC83974a<UserState> interfaceC83974a12, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a13, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a14, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a15, InterfaceC83974a<PointOfSaleSource> interfaceC83974a16, InterfaceC83974a<PrivacyTrackingAllowedProvider> interfaceC83974a17, InterfaceC83974a<StringProvider> interfaceC83974a18, InterfaceC83974a<InterfaceC74590v> interfaceC83974a19, InterfaceC83974a<InterfaceC77835d> interfaceC83974a20, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a21) {
        return new ProductSearchResultsViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21);
    }

    public static ProductSearchResultsViewModel newInstance(TnLEvaluator tnLEvaluator, IBaseUserStateManager iBaseUserStateManager, UserLoginStateChangeListener userLoginStateChangeListener, InterfaceC72640c0 interfaceC72640c0, KeyComponentsProvider keyComponentsProvider, ShoppingDeepLinkHandler shoppingDeepLinkHandler, MesoEventCollectorDataSource mesoEventCollectorDataSource, ShoppingTemplateProvider<ShoppingScreenTemplateState.SearchResultsTemplateState> shoppingTemplateProvider, ShoppingComponentManager<SearchResultsComponent> shoppingComponentManager, ShoppingSurveyHandler shoppingSurveyHandler, BrandNameSource brandNameSource, UserState userState, DeviceUserAgentIdProvider deviceUserAgentIdProvider, TripsViewDataHandler tripsViewDataHandler, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger, PointOfSaleSource pointOfSaleSource, PrivacyTrackingAllowedProvider privacyTrackingAllowedProvider, StringProvider stringProvider, InterfaceC74590v interfaceC74590v, InterfaceC77835d interfaceC77835d, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return new ProductSearchResultsViewModel(tnLEvaluator, iBaseUserStateManager, userLoginStateChangeListener, interfaceC72640c0, keyComponentsProvider, shoppingDeepLinkHandler, mesoEventCollectorDataSource, shoppingTemplateProvider, shoppingComponentManager, shoppingSurveyHandler, brandNameSource, userState, deviceUserAgentIdProvider, tripsViewDataHandler, firebaseCrashlyticsLogger, pointOfSaleSource, privacyTrackingAllowedProvider, stringProvider, interfaceC74590v, interfaceC77835d, productFlavourFeatureConfig);
    }

    @Override // xt3.InterfaceC83974a
    public ProductSearchResultsViewModel get() {
        return newInstance(this.tnlEvaluatorProvider.get(), this.userStateManagerProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.rumTrackerProvider.get(), this.searchResultsKeyComponentsProvider.get(), this.shoppingDeepLinkHandlerProvider.get(), this.mesoEventCollectorDataSourceProvider.get(), this.templateProvider.get(), this.componentManagerProvider.get(), this.shoppingSurveyHandlerProvider.get(), this.brandNameSourceProvider.get(), this.userStateProvider.get(), this.duaidProvider.get(), this.tripsViewDataHandlerProvider.get(), this.firebaseCrashlyticsLoggerProvider.get(), this.pointOfSaleSourceProvider.get(), this.privacyTrackingAllowedProvider.get(), this.stringProvider.get(), this.trackerProvider.get(), this.signalProvider.get(), this.featureConfigProvider.get());
    }
}
