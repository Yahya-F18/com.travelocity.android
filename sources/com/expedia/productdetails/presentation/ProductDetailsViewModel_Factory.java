package com.expedia.productdetails.presentation;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.lodging.LodgingPriceAlertsDataPersistence;
import com.expedia.bookings.platformfeatures.data.utils.LocaleProvider;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.deeplink.handler.ShoppingDeepLinkHandler;
import com.expedia.keyComponents.KeyComponentsProvider;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.survey.ShoppingSurveyHandler;
import com.expedia.template.ShoppingComponentManager;
import com.expedia.template.ShoppingScreenTemplateState;
import com.expedia.template.ShoppingTemplateProvider;
import tj0.InterfaceC72640c0;
import vj0.InterfaceC77835d;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductDetailsViewModel_Factory implements InterfaceC86007c<ProductDetailsViewModel> {
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<ShoppingComponentManager<ProductDetailsComponent>> componentProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> flavourFeatureConfigProvider;
    private final InterfaceC83974a<LocaleProvider> localeProvider;
    private final InterfaceC83974a<LodgingPriceAlertsDataPersistence> lodgingPriceAlertsDataPersistenceProvider;
    private final InterfaceC83974a<MesoEventCollectorDataSource> mesoEventCollectorDataSourceProvider;
    private final InterfaceC83974a<KeyComponentsProvider> productDetailKeyComponentProvider;
    private final InterfaceC83974a<PersistenceProvider> propertyComparePersistenceProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<ShoppingDeepLinkHandler> shoppingDeepLinkHandlerProvider;
    private final InterfaceC83974a<ShoppingSurveyHandler> shoppingSurveyHandlerProvider;
    private final InterfaceC83974a<ShoppingTemplateProvider<ShoppingScreenTemplateState.ProductDetailsTemplateState>> shoppingTemplateProvider;
    private final InterfaceC83974a<InterfaceC77835d> signalProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userStateManagerProvider;

    public ProductDetailsViewModel_Factory(InterfaceC83974a<IBaseUserStateManager> interfaceC83974a, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a4, InterfaceC83974a<ShoppingDeepLinkHandler> interfaceC83974a5, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a6, InterfaceC83974a<ShoppingTemplateProvider<ShoppingScreenTemplateState.ProductDetailsTemplateState>> interfaceC83974a7, InterfaceC83974a<ShoppingComponentManager<ProductDetailsComponent>> interfaceC83974a8, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a9, InterfaceC83974a<KeyComponentsProvider> interfaceC83974a10, InterfaceC83974a<ShoppingSurveyHandler> interfaceC83974a11, InterfaceC83974a<LocaleProvider> interfaceC83974a12, InterfaceC83974a<BrandNameSource> interfaceC83974a13, InterfaceC83974a<LodgingPriceAlertsDataPersistence> interfaceC83974a14, InterfaceC83974a<InterfaceC77835d> interfaceC83974a15, InterfaceC83974a<PersistenceProvider> interfaceC83974a16) {
        this.userStateManagerProvider = interfaceC83974a;
        this.userLoginStateChangeListenerProvider = interfaceC83974a2;
        this.tnlEvaluatorProvider = interfaceC83974a3;
        this.flavourFeatureConfigProvider = interfaceC83974a4;
        this.shoppingDeepLinkHandlerProvider = interfaceC83974a5;
        this.mesoEventCollectorDataSourceProvider = interfaceC83974a6;
        this.shoppingTemplateProvider = interfaceC83974a7;
        this.componentProvider = interfaceC83974a8;
        this.rumTrackerProvider = interfaceC83974a9;
        this.productDetailKeyComponentProvider = interfaceC83974a10;
        this.shoppingSurveyHandlerProvider = interfaceC83974a11;
        this.localeProvider = interfaceC83974a12;
        this.brandNameSourceProvider = interfaceC83974a13;
        this.lodgingPriceAlertsDataPersistenceProvider = interfaceC83974a14;
        this.signalProvider = interfaceC83974a15;
        this.propertyComparePersistenceProvider = interfaceC83974a16;
    }

    public static ProductDetailsViewModel_Factory create(InterfaceC83974a<IBaseUserStateManager> interfaceC83974a, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a4, InterfaceC83974a<ShoppingDeepLinkHandler> interfaceC83974a5, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a6, InterfaceC83974a<ShoppingTemplateProvider<ShoppingScreenTemplateState.ProductDetailsTemplateState>> interfaceC83974a7, InterfaceC83974a<ShoppingComponentManager<ProductDetailsComponent>> interfaceC83974a8, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a9, InterfaceC83974a<KeyComponentsProvider> interfaceC83974a10, InterfaceC83974a<ShoppingSurveyHandler> interfaceC83974a11, InterfaceC83974a<LocaleProvider> interfaceC83974a12, InterfaceC83974a<BrandNameSource> interfaceC83974a13, InterfaceC83974a<LodgingPriceAlertsDataPersistence> interfaceC83974a14, InterfaceC83974a<InterfaceC77835d> interfaceC83974a15, InterfaceC83974a<PersistenceProvider> interfaceC83974a16) {
        return new ProductDetailsViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16);
    }

    public static ProductDetailsViewModel newInstance(IBaseUserStateManager iBaseUserStateManager, UserLoginStateChangeListener userLoginStateChangeListener, TnLEvaluator tnLEvaluator, ProductFlavourFeatureConfig productFlavourFeatureConfig, ShoppingDeepLinkHandler shoppingDeepLinkHandler, MesoEventCollectorDataSource mesoEventCollectorDataSource, ShoppingTemplateProvider<ShoppingScreenTemplateState.ProductDetailsTemplateState> shoppingTemplateProvider, ShoppingComponentManager<ProductDetailsComponent> shoppingComponentManager, InterfaceC72640c0 interfaceC72640c0, KeyComponentsProvider keyComponentsProvider, ShoppingSurveyHandler shoppingSurveyHandler, LocaleProvider localeProvider, BrandNameSource brandNameSource, LodgingPriceAlertsDataPersistence lodgingPriceAlertsDataPersistence, InterfaceC77835d interfaceC77835d, PersistenceProvider persistenceProvider) {
        return new ProductDetailsViewModel(iBaseUserStateManager, userLoginStateChangeListener, tnLEvaluator, productFlavourFeatureConfig, shoppingDeepLinkHandler, mesoEventCollectorDataSource, shoppingTemplateProvider, shoppingComponentManager, interfaceC72640c0, keyComponentsProvider, shoppingSurveyHandler, localeProvider, brandNameSource, lodgingPriceAlertsDataPersistence, interfaceC77835d, persistenceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ProductDetailsViewModel get() {
        return newInstance(this.userStateManagerProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.tnlEvaluatorProvider.get(), this.flavourFeatureConfigProvider.get(), this.shoppingDeepLinkHandlerProvider.get(), this.mesoEventCollectorDataSourceProvider.get(), this.shoppingTemplateProvider.get(), this.componentProvider.get(), this.rumTrackerProvider.get(), this.productDetailKeyComponentProvider.get(), this.shoppingSurveyHandlerProvider.get(), this.localeProvider.get(), this.brandNameSourceProvider.get(), this.lodgingPriceAlertsDataPersistenceProvider.get(), this.signalProvider.get(), this.propertyComparePersistenceProvider.get());
    }
}
