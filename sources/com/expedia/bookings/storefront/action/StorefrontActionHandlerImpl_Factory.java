package com.expedia.bookings.storefront.action;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.aiagent.chatgpt.NavigateToChatGptActionHandler;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.searchentry.GlobalNavActionHandler;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.engagement.home.TravelTriviaActionHandler;
import com.expedia.bookings.launch.recentsearches.RecentSearchesCarouselActionHandler;
import com.expedia.bookings.launch.referral.FriendReferralLauncher;
import com.expedia.bookings.launch.referral.FriendReferralOmnitureTracking;
import com.expedia.bookings.launch.reward.LaunchRewardTracking;
import com.expedia.bookings.launch.warmstartname.WarmStartNameTracking;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.profile.NavigateToProfileActionHandler;
import com.expedia.bookings.storefront.categoricalrecommendations.CategoricalRecommendationsAnalyticsActionHandler;
import com.expedia.bookings.storefront.collections.CollectionsAnalyticsActionHandler;
import com.expedia.bookings.storefront.destinationrecommendation.DestinationRecommendationAnalyticsActionHandler;
import com.expedia.bookings.storefront.insurtech.InsurtechPostPurchaseActionHandler;
import com.expedia.bookings.storefront.loyalty.OneKeyLoyaltyBannerActionHandler;
import com.expedia.bookings.storefront.managedbanner.ManagedBannerActionHandler;
import com.expedia.bookings.storefront.merch.MerchActionHandler;
import com.expedia.bookings.storefront.priceinsight.NavigateToFlightsListingActionHandler;
import com.expedia.bookings.storefront.priceinsight.PriceInsightActionHandler;
import com.expedia.bookings.storefront.recommendations.OffersRecommendationAnalyticsActionHandler;
import com.expedia.bookings.storefront.recommendations.OffersRecommendationInfoActionHandler;
import com.expedia.bookings.storefront.signin.NavigateToSignInActionHandler;
import com.expedia.bookings.storefront.sponsoredcontent.SponsoredContentClickActionHandler;
import com.expedia.bookings.storefront.trips.NavigateToTripsScreenHandler;
import com.expedia.bookings.stories.StoriesActionHandler;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tracking.FlightsCollectionCarouselAnalyticsActionHandler;
import com.expedia.bookings.tracking.PackagesCollectionCarouselAnalyticsActionHandler;
import com.expedia.bookings.utils.navigation.CarNavUtils;
import com.expedia.bookings.utils.navigation.FlightNavUtils;
import com.expedia.bookings.utils.navigation.LXNavUtils;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import com.expedia.bookings.utils.navigation.PackageNavUtils;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormParamsManager;
import ih3.C34624b;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class StorefrontActionHandlerImpl_Factory implements InterfaceC86007c<StorefrontActionHandlerImpl> {
    private final InterfaceC83974a<AnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<CarNavUtils> carNavUtilsProvider;
    private final InterfaceC83974a<C34624b> carsDeepLinkParserProvider;
    private final InterfaceC83974a<CategoricalRecommendationsAnalyticsActionHandler> categoricalRecommendationsAnalyticsActionHandlerProvider;
    private final InterfaceC83974a<CollectionsAnalyticsActionHandler> collectionsAnalyticsActionHandlerProvider;
    private final InterfaceC83974a<StorefrontDeeplinkActionHandler> deepLinkActionHandlerProvider;
    private final InterfaceC83974a<DestinationRecommendationAnalyticsActionHandler> destinationRecommendationAnalyticsActionHandlerProvider;
    private final InterfaceC83974a<FlightNavUtils> flightNavUtilsProvider;
    private final InterfaceC83974a<FlightsCollectionCarouselAnalyticsActionHandler> flightsCollectionCarouselAnalyticsActionHandlerProvider;
    private final InterfaceC83974a<FriendReferralOmnitureTracking> friendReferralOmnitureTrackingProvider;
    private final InterfaceC83974a<GlobalNavActionHandler> globalNavActionHandlerProvider;
    private final InterfaceC83974a<HotelLauncher> hotelLauncherProvider;
    private final InterfaceC83974a<StorefrontImpressionActionHandler> impressionActionProvider;
    private final InterfaceC83974a<InsurtechPostPurchaseActionHandler> insurtechPostPurchaseActionHandlerProvider;
    private final InterfaceC83974a<LaunchRewardTracking> launchRewardTrackingProvider;
    private final InterfaceC83974a<FriendReferralLauncher> launcherProvider;
    private final InterfaceC83974a<FirebaseCrashlyticsLogger> loggerProvider;
    private final InterfaceC83974a<LXNavUtils> lxNavUtilsProvider;
    private final InterfaceC83974a<ManagedBannerActionHandler> managedBannerActionHandlerProvider;
    private final InterfaceC83974a<MerchActionHandler> merchActionHandlerProvider;
    private final InterfaceC83974a<MesoEventCollectorDataSource> mesoEventCollectorDataSourceProvider;
    private final InterfaceC83974a<NavUtilsWrapper> navUtilsProvider;
    private final InterfaceC83974a<NavigateToChatGptActionHandler> navigateToChatGptActionHandlerProvider;
    private final InterfaceC83974a<NavigateToFlightsListingActionHandler> navigateToFlightsListingActionProvider;
    private final InterfaceC83974a<NavigateToProfileActionHandler> navigateToProfileActionHandlerProvider;
    private final InterfaceC83974a<NavigateToSignInActionHandler> navigateToSignInActionHandlerProvider;
    private final InterfaceC83974a<OffersRecommendationInfoActionHandler> offersInfoActionHandlerProvider;
    private final InterfaceC83974a<OffersRecommendationAnalyticsActionHandler> offersRecommendationAnalyticsActionHandlerProvider;
    private final InterfaceC83974a<OneKeyLoyaltyBannerActionHandler> oneKeyLoyaltyBannerActionHandlerProvider;
    private final InterfaceC83974a<PackageNavUtils> packageNavUtilsProvider;
    private final InterfaceC83974a<PackagesCollectionCarouselAnalyticsActionHandler> packagesCollectionCarouselAnalyticsActionHandlerProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<PriceInsightActionHandler> priceInsightActionHandlerProvider;
    private final InterfaceC83974a<RecentSearchesCarouselActionHandler> recentSearchesCarouselActionHandlerProvider;
    private final InterfaceC83974a<SearchFormParamsManager> searchFormParamsManagerProvider;
    private final InterfaceC83974a<SearchFormHelper> searchFromUtilsProvider;
    private final InterfaceC83974a<SponsoredContentClickActionHandler> sponsoredContentClickActionHandlerProvider;
    private final InterfaceC83974a<StoriesActionHandler> storiesActionHandlerProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;
    private final InterfaceC83974a<TravelTriviaActionHandler> travelTriviaActionHandlerProvider;
    private final InterfaceC83974a<NavigateToTripsScreenHandler> tripsActionHandlerProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<WarmStartNameTracking> warmStartNameTrackingProvider;
    private final InterfaceC83974a<EGWebViewLauncher> webViewLauncherProvider;

    public StorefrontActionHandlerImpl_Factory(InterfaceC83974a<NavigateToSignInActionHandler> interfaceC83974a, InterfaceC83974a<GlobalNavActionHandler> interfaceC83974a2, InterfaceC83974a<MerchActionHandler> interfaceC83974a3, InterfaceC83974a<NavigateToTripsScreenHandler> interfaceC83974a4, InterfaceC83974a<StorefrontDeeplinkActionHandler> interfaceC83974a5, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a6, InterfaceC83974a<FriendReferralLauncher> interfaceC83974a7, InterfaceC83974a<FriendReferralOmnitureTracking> interfaceC83974a8, InterfaceC83974a<NavigateToFlightsListingActionHandler> interfaceC83974a9, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a10, InterfaceC83974a<PriceInsightActionHandler> interfaceC83974a11, InterfaceC83974a<OffersRecommendationAnalyticsActionHandler> interfaceC83974a12, InterfaceC83974a<OffersRecommendationInfoActionHandler> interfaceC83974a13, InterfaceC83974a<PackagesCollectionCarouselAnalyticsActionHandler> interfaceC83974a14, InterfaceC83974a<DestinationRecommendationAnalyticsActionHandler> interfaceC83974a15, InterfaceC83974a<CategoricalRecommendationsAnalyticsActionHandler> interfaceC83974a16, InterfaceC83974a<CollectionsAnalyticsActionHandler> interfaceC83974a17, InterfaceC83974a<FlightsCollectionCarouselAnalyticsActionHandler> interfaceC83974a18, InterfaceC83974a<StorefrontImpressionActionHandler> interfaceC83974a19, InterfaceC83974a<OneKeyLoyaltyBannerActionHandler> interfaceC83974a20, InterfaceC83974a<InsurtechPostPurchaseActionHandler> interfaceC83974a21, InterfaceC83974a<ManagedBannerActionHandler> interfaceC83974a22, InterfaceC83974a<LaunchRewardTracking> interfaceC83974a23, InterfaceC83974a<HotelLauncher> interfaceC83974a24, InterfaceC83974a<SearchFormHelper> interfaceC83974a25, InterfaceC83974a<SearchFormParamsManager> interfaceC83974a26, InterfaceC83974a<IUserStateManager> interfaceC83974a27, InterfaceC83974a<NavigateToChatGptActionHandler> interfaceC83974a28, InterfaceC83974a<NavigateToProfileActionHandler> interfaceC83974a29, InterfaceC83974a<WarmStartNameTracking> interfaceC83974a30, InterfaceC83974a<RecentSearchesCarouselActionHandler> interfaceC83974a31, InterfaceC83974a<StoriesActionHandler> interfaceC83974a32, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a33, InterfaceC83974a<TravelTriviaActionHandler> interfaceC83974a34, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a35, InterfaceC83974a<SponsoredContentClickActionHandler> interfaceC83974a36, InterfaceC83974a<AnalyticsLogger> interfaceC83974a37, InterfaceC83974a<PackageNavUtils> interfaceC83974a38, InterfaceC83974a<FlightNavUtils> interfaceC83974a39, InterfaceC83974a<CarNavUtils> interfaceC83974a40, InterfaceC83974a<LXNavUtils> interfaceC83974a41, InterfaceC83974a<PointOfSaleSource> interfaceC83974a42, InterfaceC83974a<C34624b> interfaceC83974a43, InterfaceC83974a<TnLEvaluator> interfaceC83974a44, InterfaceC83974a<StringSource> interfaceC83974a45) {
        this.navigateToSignInActionHandlerProvider = interfaceC83974a;
        this.globalNavActionHandlerProvider = interfaceC83974a2;
        this.merchActionHandlerProvider = interfaceC83974a3;
        this.tripsActionHandlerProvider = interfaceC83974a4;
        this.deepLinkActionHandlerProvider = interfaceC83974a5;
        this.webViewLauncherProvider = interfaceC83974a6;
        this.launcherProvider = interfaceC83974a7;
        this.friendReferralOmnitureTrackingProvider = interfaceC83974a8;
        this.navigateToFlightsListingActionProvider = interfaceC83974a9;
        this.mesoEventCollectorDataSourceProvider = interfaceC83974a10;
        this.priceInsightActionHandlerProvider = interfaceC83974a11;
        this.offersRecommendationAnalyticsActionHandlerProvider = interfaceC83974a12;
        this.offersInfoActionHandlerProvider = interfaceC83974a13;
        this.packagesCollectionCarouselAnalyticsActionHandlerProvider = interfaceC83974a14;
        this.destinationRecommendationAnalyticsActionHandlerProvider = interfaceC83974a15;
        this.categoricalRecommendationsAnalyticsActionHandlerProvider = interfaceC83974a16;
        this.collectionsAnalyticsActionHandlerProvider = interfaceC83974a17;
        this.flightsCollectionCarouselAnalyticsActionHandlerProvider = interfaceC83974a18;
        this.impressionActionProvider = interfaceC83974a19;
        this.oneKeyLoyaltyBannerActionHandlerProvider = interfaceC83974a20;
        this.insurtechPostPurchaseActionHandlerProvider = interfaceC83974a21;
        this.managedBannerActionHandlerProvider = interfaceC83974a22;
        this.launchRewardTrackingProvider = interfaceC83974a23;
        this.hotelLauncherProvider = interfaceC83974a24;
        this.searchFromUtilsProvider = interfaceC83974a25;
        this.searchFormParamsManagerProvider = interfaceC83974a26;
        this.userStateManagerProvider = interfaceC83974a27;
        this.navigateToChatGptActionHandlerProvider = interfaceC83974a28;
        this.navigateToProfileActionHandlerProvider = interfaceC83974a29;
        this.warmStartNameTrackingProvider = interfaceC83974a30;
        this.recentSearchesCarouselActionHandlerProvider = interfaceC83974a31;
        this.storiesActionHandlerProvider = interfaceC83974a32;
        this.loggerProvider = interfaceC83974a33;
        this.travelTriviaActionHandlerProvider = interfaceC83974a34;
        this.navUtilsProvider = interfaceC83974a35;
        this.sponsoredContentClickActionHandlerProvider = interfaceC83974a36;
        this.analyticsLoggerProvider = interfaceC83974a37;
        this.packageNavUtilsProvider = interfaceC83974a38;
        this.flightNavUtilsProvider = interfaceC83974a39;
        this.carNavUtilsProvider = interfaceC83974a40;
        this.lxNavUtilsProvider = interfaceC83974a41;
        this.pointOfSaleSourceProvider = interfaceC83974a42;
        this.carsDeepLinkParserProvider = interfaceC83974a43;
        this.tnlEvaluatorProvider = interfaceC83974a44;
        this.stringSourceProvider = interfaceC83974a45;
    }

    public static StorefrontActionHandlerImpl_Factory create(InterfaceC83974a<NavigateToSignInActionHandler> interfaceC83974a, InterfaceC83974a<GlobalNavActionHandler> interfaceC83974a2, InterfaceC83974a<MerchActionHandler> interfaceC83974a3, InterfaceC83974a<NavigateToTripsScreenHandler> interfaceC83974a4, InterfaceC83974a<StorefrontDeeplinkActionHandler> interfaceC83974a5, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a6, InterfaceC83974a<FriendReferralLauncher> interfaceC83974a7, InterfaceC83974a<FriendReferralOmnitureTracking> interfaceC83974a8, InterfaceC83974a<NavigateToFlightsListingActionHandler> interfaceC83974a9, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a10, InterfaceC83974a<PriceInsightActionHandler> interfaceC83974a11, InterfaceC83974a<OffersRecommendationAnalyticsActionHandler> interfaceC83974a12, InterfaceC83974a<OffersRecommendationInfoActionHandler> interfaceC83974a13, InterfaceC83974a<PackagesCollectionCarouselAnalyticsActionHandler> interfaceC83974a14, InterfaceC83974a<DestinationRecommendationAnalyticsActionHandler> interfaceC83974a15, InterfaceC83974a<CategoricalRecommendationsAnalyticsActionHandler> interfaceC83974a16, InterfaceC83974a<CollectionsAnalyticsActionHandler> interfaceC83974a17, InterfaceC83974a<FlightsCollectionCarouselAnalyticsActionHandler> interfaceC83974a18, InterfaceC83974a<StorefrontImpressionActionHandler> interfaceC83974a19, InterfaceC83974a<OneKeyLoyaltyBannerActionHandler> interfaceC83974a20, InterfaceC83974a<InsurtechPostPurchaseActionHandler> interfaceC83974a21, InterfaceC83974a<ManagedBannerActionHandler> interfaceC83974a22, InterfaceC83974a<LaunchRewardTracking> interfaceC83974a23, InterfaceC83974a<HotelLauncher> interfaceC83974a24, InterfaceC83974a<SearchFormHelper> interfaceC83974a25, InterfaceC83974a<SearchFormParamsManager> interfaceC83974a26, InterfaceC83974a<IUserStateManager> interfaceC83974a27, InterfaceC83974a<NavigateToChatGptActionHandler> interfaceC83974a28, InterfaceC83974a<NavigateToProfileActionHandler> interfaceC83974a29, InterfaceC83974a<WarmStartNameTracking> interfaceC83974a30, InterfaceC83974a<RecentSearchesCarouselActionHandler> interfaceC83974a31, InterfaceC83974a<StoriesActionHandler> interfaceC83974a32, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a33, InterfaceC83974a<TravelTriviaActionHandler> interfaceC83974a34, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a35, InterfaceC83974a<SponsoredContentClickActionHandler> interfaceC83974a36, InterfaceC83974a<AnalyticsLogger> interfaceC83974a37, InterfaceC83974a<PackageNavUtils> interfaceC83974a38, InterfaceC83974a<FlightNavUtils> interfaceC83974a39, InterfaceC83974a<CarNavUtils> interfaceC83974a40, InterfaceC83974a<LXNavUtils> interfaceC83974a41, InterfaceC83974a<PointOfSaleSource> interfaceC83974a42, InterfaceC83974a<C34624b> interfaceC83974a43, InterfaceC83974a<TnLEvaluator> interfaceC83974a44, InterfaceC83974a<StringSource> interfaceC83974a45) {
        return new StorefrontActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25, interfaceC83974a26, interfaceC83974a27, interfaceC83974a28, interfaceC83974a29, interfaceC83974a30, interfaceC83974a31, interfaceC83974a32, interfaceC83974a33, interfaceC83974a34, interfaceC83974a35, interfaceC83974a36, interfaceC83974a37, interfaceC83974a38, interfaceC83974a39, interfaceC83974a40, interfaceC83974a41, interfaceC83974a42, interfaceC83974a43, interfaceC83974a44, interfaceC83974a45);
    }

    public static StorefrontActionHandlerImpl newInstance(NavigateToSignInActionHandler navigateToSignInActionHandler, GlobalNavActionHandler globalNavActionHandler, MerchActionHandler merchActionHandler, NavigateToTripsScreenHandler navigateToTripsScreenHandler, StorefrontDeeplinkActionHandler storefrontDeeplinkActionHandler, EGWebViewLauncher eGWebViewLauncher, FriendReferralLauncher friendReferralLauncher, FriendReferralOmnitureTracking friendReferralOmnitureTracking, NavigateToFlightsListingActionHandler navigateToFlightsListingActionHandler, MesoEventCollectorDataSource mesoEventCollectorDataSource, PriceInsightActionHandler priceInsightActionHandler, OffersRecommendationAnalyticsActionHandler offersRecommendationAnalyticsActionHandler, OffersRecommendationInfoActionHandler offersRecommendationInfoActionHandler, PackagesCollectionCarouselAnalyticsActionHandler packagesCollectionCarouselAnalyticsActionHandler, DestinationRecommendationAnalyticsActionHandler destinationRecommendationAnalyticsActionHandler, CategoricalRecommendationsAnalyticsActionHandler categoricalRecommendationsAnalyticsActionHandler, CollectionsAnalyticsActionHandler collectionsAnalyticsActionHandler, FlightsCollectionCarouselAnalyticsActionHandler flightsCollectionCarouselAnalyticsActionHandler, StorefrontImpressionActionHandler storefrontImpressionActionHandler, OneKeyLoyaltyBannerActionHandler oneKeyLoyaltyBannerActionHandler, InsurtechPostPurchaseActionHandler insurtechPostPurchaseActionHandler, ManagedBannerActionHandler managedBannerActionHandler, LaunchRewardTracking launchRewardTracking, HotelLauncher hotelLauncher, SearchFormHelper searchFormHelper, SearchFormParamsManager searchFormParamsManager, IUserStateManager iUserStateManager, NavigateToChatGptActionHandler navigateToChatGptActionHandler, NavigateToProfileActionHandler navigateToProfileActionHandler, WarmStartNameTracking warmStartNameTracking, RecentSearchesCarouselActionHandler recentSearchesCarouselActionHandler, StoriesActionHandler storiesActionHandler, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger, TravelTriviaActionHandler travelTriviaActionHandler, NavUtilsWrapper navUtilsWrapper, SponsoredContentClickActionHandler sponsoredContentClickActionHandler, AnalyticsLogger analyticsLogger, PackageNavUtils packageNavUtils, FlightNavUtils flightNavUtils, CarNavUtils carNavUtils, LXNavUtils lXNavUtils, PointOfSaleSource pointOfSaleSource, C34624b c34624b, TnLEvaluator tnLEvaluator, StringSource stringSource) {
        return new StorefrontActionHandlerImpl(navigateToSignInActionHandler, globalNavActionHandler, merchActionHandler, navigateToTripsScreenHandler, storefrontDeeplinkActionHandler, eGWebViewLauncher, friendReferralLauncher, friendReferralOmnitureTracking, navigateToFlightsListingActionHandler, mesoEventCollectorDataSource, priceInsightActionHandler, offersRecommendationAnalyticsActionHandler, offersRecommendationInfoActionHandler, packagesCollectionCarouselAnalyticsActionHandler, destinationRecommendationAnalyticsActionHandler, categoricalRecommendationsAnalyticsActionHandler, collectionsAnalyticsActionHandler, flightsCollectionCarouselAnalyticsActionHandler, storefrontImpressionActionHandler, oneKeyLoyaltyBannerActionHandler, insurtechPostPurchaseActionHandler, managedBannerActionHandler, launchRewardTracking, hotelLauncher, searchFormHelper, searchFormParamsManager, iUserStateManager, navigateToChatGptActionHandler, navigateToProfileActionHandler, warmStartNameTracking, recentSearchesCarouselActionHandler, storiesActionHandler, firebaseCrashlyticsLogger, travelTriviaActionHandler, navUtilsWrapper, sponsoredContentClickActionHandler, analyticsLogger, packageNavUtils, flightNavUtils, carNavUtils, lXNavUtils, pointOfSaleSource, c34624b, tnLEvaluator, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public StorefrontActionHandlerImpl get() {
        return newInstance(this.navigateToSignInActionHandlerProvider.get(), this.globalNavActionHandlerProvider.get(), this.merchActionHandlerProvider.get(), this.tripsActionHandlerProvider.get(), this.deepLinkActionHandlerProvider.get(), this.webViewLauncherProvider.get(), this.launcherProvider.get(), this.friendReferralOmnitureTrackingProvider.get(), this.navigateToFlightsListingActionProvider.get(), this.mesoEventCollectorDataSourceProvider.get(), this.priceInsightActionHandlerProvider.get(), this.offersRecommendationAnalyticsActionHandlerProvider.get(), this.offersInfoActionHandlerProvider.get(), this.packagesCollectionCarouselAnalyticsActionHandlerProvider.get(), this.destinationRecommendationAnalyticsActionHandlerProvider.get(), this.categoricalRecommendationsAnalyticsActionHandlerProvider.get(), this.collectionsAnalyticsActionHandlerProvider.get(), this.flightsCollectionCarouselAnalyticsActionHandlerProvider.get(), this.impressionActionProvider.get(), this.oneKeyLoyaltyBannerActionHandlerProvider.get(), this.insurtechPostPurchaseActionHandlerProvider.get(), this.managedBannerActionHandlerProvider.get(), this.launchRewardTrackingProvider.get(), this.hotelLauncherProvider.get(), this.searchFromUtilsProvider.get(), this.searchFormParamsManagerProvider.get(), this.userStateManagerProvider.get(), this.navigateToChatGptActionHandlerProvider.get(), this.navigateToProfileActionHandlerProvider.get(), this.warmStartNameTrackingProvider.get(), this.recentSearchesCarouselActionHandlerProvider.get(), this.storiesActionHandlerProvider.get(), this.loggerProvider.get(), this.travelTriviaActionHandlerProvider.get(), this.navUtilsProvider.get(), this.sponsoredContentClickActionHandlerProvider.get(), this.analyticsLoggerProvider.get(), this.packageNavUtilsProvider.get(), this.flightNavUtilsProvider.get(), this.carNavUtilsProvider.get(), this.lxNavUtilsProvider.get(), this.pointOfSaleSourceProvider.get(), this.carsDeepLinkParserProvider.get(), this.tnlEvaluatorProvider.get(), this.stringSourceProvider.get());
    }
}
