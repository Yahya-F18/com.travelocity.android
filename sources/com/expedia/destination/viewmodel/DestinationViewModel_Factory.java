package com.expedia.destination.viewmodel;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginClosedListener;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.services.destination.DestinationTravelGuideQueryParams;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.bookings.storefront.signin.NavigateToSignInActionHandler;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.destination.tripcostestimator.TripCostEstimatorDataProvider;
import com.expedia.destination.utils.DestinationTrackingProviderFactory;
import com.expedia.destination.utils.PropertyRecommendationsHelper;
import com.expedia.destination.utils.TripCostEstimatorHelper;
import com.expedia.destination.wishlist.WishlistDataProvider;
import md0.l45;
import p183dn.DestinationWishListResponse;
import p709wm.DestinationTravelGuideRecommendationQuery;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DestinationViewModel_Factory implements InterfaceC86007c<DestinationViewModel> {
    private final InterfaceC83974a<DeepLinkActionHandler> deepLinkActionHandlerProvider;
    private final InterfaceC83974a<DestinationTrackingProviderFactory> destinationTrackingProviderFactoryProvider;
    private final InterfaceC83974a<RefreshableEGResultRepo<DestinationTravelGuideQueryParams, DestinationTravelGuideRecommendationQuery.Data>> destinationTravelGuideRepoProvider;
    private final InterfaceC83974a<NewGrowthViewModel> growthViewModelProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioDispatcherProvider;
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsProvider;
    private final InterfaceC83974a<NavigateToSignInActionHandler> navigateToSignInActionHandlerProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<PropertyRecommendationsHelper> propertyRecsHelperProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TripCostEstimatorDataProvider> tceDataProvider;
    private final InterfaceC83974a<TripCostEstimatorHelper> tceHelperProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TripsNavUtils> tripsNavUtilsProvider;
    private final InterfaceC83974a<UserLoginClosedListener> userLoginClosedListenerProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<RefreshableEGResultRepo<l45, DestinationWishListResponse>> wishlistEntryPointRepoProvider;
    private final InterfaceC83974a<WishlistDataProvider> wishlistMutationProvider;

    public DestinationViewModel_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<NewGrowthViewModel> interfaceC83974a2, InterfaceC83974a<WishlistDataProvider> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<RefreshableEGResultRepo<l45, DestinationWishListResponse>> interfaceC83974a5, InterfaceC83974a<DestinationTrackingProviderFactory> interfaceC83974a6, InterfaceC83974a<PropertyRecommendationsHelper> interfaceC83974a7, InterfaceC83974a<TripsNavUtils> interfaceC83974a8, InterfaceC83974a<AbstractC84087k0> interfaceC83974a9, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a10, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a11, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a12, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a13, InterfaceC83974a<UserLoginClosedListener> interfaceC83974a14, InterfaceC83974a<NavigateToSignInActionHandler> interfaceC83974a15, InterfaceC83974a<RefreshableEGResultRepo<DestinationTravelGuideQueryParams, DestinationTravelGuideRecommendationQuery.Data>> interfaceC83974a16, InterfaceC83974a<TripCostEstimatorDataProvider> interfaceC83974a17, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a18, InterfaceC83974a<TripCostEstimatorHelper> interfaceC83974a19) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.growthViewModelProvider = interfaceC83974a2;
        this.wishlistMutationProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
        this.wishlistEntryPointRepoProvider = interfaceC83974a5;
        this.destinationTrackingProviderFactoryProvider = interfaceC83974a6;
        this.propertyRecsHelperProvider = interfaceC83974a7;
        this.tripsNavUtilsProvider = interfaceC83974a8;
        this.ioDispatcherProvider = interfaceC83974a9;
        this.navUtilsProvider = interfaceC83974a10;
        this.deepLinkActionHandlerProvider = interfaceC83974a11;
        this.userLoginStateChangeListenerProvider = interfaceC83974a12;
        this.userStateManagerProvider = interfaceC83974a13;
        this.userLoginClosedListenerProvider = interfaceC83974a14;
        this.navigateToSignInActionHandlerProvider = interfaceC83974a15;
        this.destinationTravelGuideRepoProvider = interfaceC83974a16;
        this.tceDataProvider = interfaceC83974a17;
        this.productFlavourFeatureConfigProvider = interfaceC83974a18;
        this.tceHelperProvider = interfaceC83974a19;
    }

    public static DestinationViewModel_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<NewGrowthViewModel> interfaceC83974a2, InterfaceC83974a<WishlistDataProvider> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<RefreshableEGResultRepo<l45, DestinationWishListResponse>> interfaceC83974a5, InterfaceC83974a<DestinationTrackingProviderFactory> interfaceC83974a6, InterfaceC83974a<PropertyRecommendationsHelper> interfaceC83974a7, InterfaceC83974a<TripsNavUtils> interfaceC83974a8, InterfaceC83974a<AbstractC84087k0> interfaceC83974a9, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a10, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a11, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a12, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a13, InterfaceC83974a<UserLoginClosedListener> interfaceC83974a14, InterfaceC83974a<NavigateToSignInActionHandler> interfaceC83974a15, InterfaceC83974a<RefreshableEGResultRepo<DestinationTravelGuideQueryParams, DestinationTravelGuideRecommendationQuery.Data>> interfaceC83974a16, InterfaceC83974a<TripCostEstimatorDataProvider> interfaceC83974a17, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a18, InterfaceC83974a<TripCostEstimatorHelper> interfaceC83974a19) {
        return new DestinationViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19);
    }

    public static DestinationViewModel newInstance(TnLEvaluator tnLEvaluator, NewGrowthViewModel newGrowthViewModel, WishlistDataProvider wishlistDataProvider, StringSource stringSource, RefreshableEGResultRepo<l45, DestinationWishListResponse> refreshableEGResultRepo, DestinationTrackingProviderFactory destinationTrackingProviderFactory, PropertyRecommendationsHelper propertyRecommendationsHelper, TripsNavUtils tripsNavUtils, AbstractC84087k0 abstractC84087k0, INavUtilsWrapper iNavUtilsWrapper, DeepLinkActionHandler deepLinkActionHandler, UserLoginStateChangeListener userLoginStateChangeListener, IBaseUserStateManager iBaseUserStateManager, UserLoginClosedListener userLoginClosedListener, NavigateToSignInActionHandler navigateToSignInActionHandler, RefreshableEGResultRepo<DestinationTravelGuideQueryParams, DestinationTravelGuideRecommendationQuery.Data> refreshableEGResultRepo2, TripCostEstimatorDataProvider tripCostEstimatorDataProvider, ProductFlavourFeatureConfig productFlavourFeatureConfig, TripCostEstimatorHelper tripCostEstimatorHelper) {
        return new DestinationViewModel(tnLEvaluator, newGrowthViewModel, wishlistDataProvider, stringSource, refreshableEGResultRepo, destinationTrackingProviderFactory, propertyRecommendationsHelper, tripsNavUtils, abstractC84087k0, iNavUtilsWrapper, deepLinkActionHandler, userLoginStateChangeListener, iBaseUserStateManager, userLoginClosedListener, navigateToSignInActionHandler, refreshableEGResultRepo2, tripCostEstimatorDataProvider, productFlavourFeatureConfig, tripCostEstimatorHelper);
    }

    @Override // xt3.InterfaceC83974a
    public DestinationViewModel get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.growthViewModelProvider.get(), this.wishlistMutationProvider.get(), this.stringSourceProvider.get(), this.wishlistEntryPointRepoProvider.get(), this.destinationTrackingProviderFactoryProvider.get(), this.propertyRecsHelperProvider.get(), this.tripsNavUtilsProvider.get(), this.ioDispatcherProvider.get(), this.navUtilsProvider.get(), this.deepLinkActionHandlerProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.userStateManagerProvider.get(), this.userLoginClosedListenerProvider.get(), this.navigateToSignInActionHandlerProvider.get(), this.destinationTravelGuideRepoProvider.get(), this.tceDataProvider.get(), this.productFlavourFeatureConfigProvider.get(), this.tceHelperProvider.get());
    }
}
