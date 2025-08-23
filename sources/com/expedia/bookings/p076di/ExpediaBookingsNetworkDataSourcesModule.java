package com.expedia.bookings.p076di;

import com.expedia.bookings.services.AbacusServices;
import com.expedia.bookings.services.BaggageInfoServiceProvider;
import com.expedia.bookings.services.ClientLogServices;
import com.expedia.bookings.services.CustomerSpinnerService;
import com.expedia.bookings.services.CustomerSpinnerServiceImpl;
import com.expedia.bookings.services.GraphQLLXServices;
import com.expedia.bookings.services.GrowthDecryptIdService;
import com.expedia.bookings.services.GrowthShareInterface;
import com.expedia.bookings.services.GrowthSharingService;
import com.expedia.bookings.services.IAbacusServices;
import com.expedia.bookings.services.IGraphQLLXServices;
import com.expedia.bookings.services.IGrowthDecryptIdService;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.services.InlineNotificationRemoteDataSource;
import com.expedia.bookings.services.InlineNotificationRemoteDataSourceImpl;
import com.expedia.bookings.services.NewGrowthShareService;
import com.expedia.bookings.services.NewGrowthSharingService;
import com.expedia.bookings.services.NotificationSpinnerService;
import com.expedia.bookings.services.NotificationSpinnerServiceImpl;
import com.expedia.bookings.services.PriceInsightSpinnerService;
import com.expedia.bookings.services.PriceInsightSpinnerServiceImpl;
import com.expedia.bookings.services.SuggestionV4Services;
import com.expedia.bookings.services.TripShareUrlShortenService;
import com.expedia.bookings.services.TripShareUrlShortenServiceImpl;
import com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutDataSource;
import com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutDataSourceImpl;
import com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsDataSource;
import com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsDataSourceImpl;
import com.expedia.bookings.services.abandonedCheckout.PrepareCheckoutDataSource;
import com.expedia.bookings.services.abandonedCheckout.PrepareCheckoutDataSourceImpl;
import com.expedia.bookings.services.appUpgrade.AppUpgradeRemoteDataSource;
import com.expedia.bookings.services.appUpgrade.AppUpgradeRemoteDataSourceImpl;
import com.expedia.bookings.services.categoricalrecommendations.CategoricalRecommendationsRemoteDataSource;
import com.expedia.bookings.services.categoricalrecommendations.CategoricalRecommendationsRemoteDataSourceImpl;
import com.expedia.bookings.services.chatbot.ChatBotRemoteDataSource;
import com.expedia.bookings.services.chatbot.ChatBotRemoteDataSourceImpl;
import com.expedia.bookings.services.collections.FlightsCollectionsRemoteDataSource;
import com.expedia.bookings.services.collections.FlightsCollectionsRemoteDataSourceImpl;
import com.expedia.bookings.services.crash.CrashReportingService;
import com.expedia.bookings.services.crash.CrashReportingServiceImpl;
import com.expedia.bookings.services.destination.DestinationCollectionsDataSource;
import com.expedia.bookings.services.destination.DestinationCollectionsRemoteDataSource;
import com.expedia.bookings.services.destination.DestinationTravelGuideRemoteDataSource;
import com.expedia.bookings.services.destination.DestinationTravelGuideRemoteDataSourceImpl;
import com.expedia.bookings.services.destination.TripCostEstimatorRemoteDataSource;
import com.expedia.bookings.services.destination.TripCostEstimatorRemoteDataSourceImpl;
import com.expedia.bookings.services.destination.WishlistEntryPointRemoteDataSource;
import com.expedia.bookings.services.destination.WishlistEntryPointRemoteDataSourceImpl;
import com.expedia.bookings.services.geolocation.GeoLocationRemoteDataSource;
import com.expedia.bookings.services.geolocation.GeoLocationRemoteDataSourceImpl;
import com.expedia.bookings.services.homeScreenHero.RecentSearchCarouselRemoteDataSource;
import com.expedia.bookings.services.homeScreenHero.RecentSearchCarouselRemoteDataSourceImpl;
import com.expedia.bookings.services.homeawaysessionrefresh.HomeAwaySessionRefreshService;
import com.expedia.bookings.services.homeawaysessionrefresh.HomeAwaySessionRefreshServiceImpl;
import com.expedia.bookings.services.incentives.IncentiveRemoteDataSource;
import com.expedia.bookings.services.incentives.IncentiveRemoteDataSourceImpl;
import com.expedia.bookings.services.insurtechProductCollection.InsurtechProductCollectionDataSource;
import com.expedia.bookings.services.insurtechProductCollection.InsurtechProductCollectionDataSourceImpl;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRemoteDataSource;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRemoteDataSourceImpl;
import com.expedia.bookings.services.loyalty.LoyaltyService;
import com.expedia.bookings.services.loyalty.LoyaltyServiceImpl;
import com.expedia.bookings.services.lxactivityrecommendations.LxActivityRecommendationsRemoteDataSource;
import com.expedia.bookings.services.lxactivityrecommendations.LxActivityRecommendationsRemoteDataSourceImpl;
import com.expedia.bookings.services.merch.MerchRemoteDataSource;
import com.expedia.bookings.services.merch.MerchRemoteDataSourceImpl;
import com.expedia.bookings.services.mojo.MojoRemoteDataSource;
import com.expedia.bookings.services.mojo.MojoRemoteDataSourceImpl;
import com.expedia.bookings.services.onekey.InlineNotificationOneIdentityDataSource;
import com.expedia.bookings.services.onekey.InlineNotificationOneIdentityDataSourceImpl;
import com.expedia.bookings.services.onekey.OneKeyLoyaltyBannerRemoteDataSource;
import com.expedia.bookings.services.onekey.OneKeyLoyaltyBannerRemoteDataSourceImpl;
import com.expedia.bookings.services.onekey.OneKeyUserRepo;
import com.expedia.bookings.services.onekey.OneKeyUserRepoImpl;
import com.expedia.bookings.services.personalizedoffers.PersonalizedOffersRemoteDataSource;
import com.expedia.bookings.services.personalizedoffers.PersonalizedOffersRemoteDataSourceImpl;
import com.expedia.bookings.services.recentlyViewed.RecentlyViewedV2RemoteDataSource;
import com.expedia.bookings.services.recentlyViewed.RecentlyViewedV2RemoteDataSourceImpl;
import com.expedia.bookings.services.referral.ReferralCodeServiceProvider;
import com.expedia.bookings.services.referral.ReferralCodeServiceSource;
import com.expedia.bookings.services.reviewcollection.TripReviewCollectionRemoteDataSource;
import com.expedia.bookings.services.reviewcollection.TripReviewCollectionRemoteDataSourceImpl;
import com.expedia.bookings.services.tripplanning.TravelGuideService;
import com.expedia.bookings.services.tripplanning.TravelGuideServiceImpl;
import com.expedia.bookings.services.trips.DeleteRecentSearchDataSource;
import com.expedia.bookings.services.trips.DeleteRecentSearchDataSourceImpl;
import com.expedia.bookings.services.trips.SavedUpcomingTripRemoteDataSource;
import com.expedia.bookings.services.trips.SavedUpcomingTripRemoteDataSourceImpl;
import com.expedia.bookings.services.trips.TripsRemoteDataSource;
import com.expedia.bookings.services.trips.TripsRemoteDataSourceImpl;
import com.expedia.bookings.services.urgency.BaggageInfoServiceSource;
import com.expedia.bookings.tracking.SimpleEventLogger;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExpediaBookingsNetworkDataSourcesModule.kt */
@Metadata(m122959d1 = {"\u0000Ú\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH'J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\fH'J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u000fH'J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0012H'J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0015H'J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u0018H'J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u001bH'J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u001eH'J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\b\u001a\u00020!H'J\u0010\u0010\"\u001a\u00020#2\u0006\u0010\b\u001a\u00020$H'J\u0010\u0010%\u001a\u00020&2\u0006\u0010\b\u001a\u00020'H'J\u0010\u0010(\u001a\u00020)2\u0006\u0010\b\u001a\u00020*H'J\u0010\u0010+\u001a\u00020,2\u0006\u0010\b\u001a\u00020-H'J\u0010\u0010.\u001a\u00020/2\u0006\u0010\b\u001a\u000200H'J\u0010\u00101\u001a\u0002022\u0006\u0010\b\u001a\u000203H'J\u0010\u00104\u001a\u0002052\u0006\u0010\b\u001a\u000206H'J\u0010\u00107\u001a\u0002082\u0006\u0010\b\u001a\u000209H'J\u0010\u0010:\u001a\u00020;2\u0006\u0010\b\u001a\u00020<H'J\u0010\u0010=\u001a\u00020>2\u0006\u0010\b\u001a\u00020?H'J\u0010\u0010@\u001a\u00020A2\u0006\u0010\b\u001a\u00020BH'J\u0010\u0010C\u001a\u00020D2\u0006\u0010\b\u001a\u00020EH'J\u0010\u0010F\u001a\u00020G2\u0006\u0010\b\u001a\u00020HH'J\u0010\u0010I\u001a\u00020J2\u0006\u0010\b\u001a\u00020KH'J\u0010\u0010L\u001a\u00020M2\u0006\u0010\b\u001a\u00020NH'J\u0010\u0010O\u001a\u00020P2\u0006\u0010\b\u001a\u00020QH'J\u0010\u0010R\u001a\u00020S2\u0006\u0010\b\u001a\u00020TH'J\u0010\u0010U\u001a\u00020V2\u0006\u0010\b\u001a\u00020WH'J\u0010\u0010X\u001a\u00020Y2\u0006\u0010\b\u001a\u00020ZH'J\u0010\u0010[\u001a\u00020\\2\u0006\u0010\b\u001a\u00020]H'J\u0010\u0010^\u001a\u00020_2\u0006\u0010\b\u001a\u00020`H'J\u0010\u0010a\u001a\u00020b2\u0006\u0010\b\u001a\u00020cH'J\u0010\u0010d\u001a\u00020e2\u0006\u0010\b\u001a\u00020fH'J\u0010\u0010g\u001a\u00020h2\u0006\u0010\b\u001a\u00020iH'J\u0010\u0010j\u001a\u00020k2\u0006\u0010\b\u001a\u00020lH'J\u0010\u0010m\u001a\u00020n2\u0006\u0010\b\u001a\u00020oH'J\u0010\u0010p\u001a\u00020q2\u0006\u0010\b\u001a\u00020rH'J\u0010\u0010s\u001a\u00020t2\u0006\u0010\b\u001a\u00020uH'J\u0010\u0010v\u001a\u00020w2\u0006\u0010\b\u001a\u00020xH'J\u0010\u0010y\u001a\u00020z2\u0006\u0010\b\u001a\u00020{H'J\u0010\u0010|\u001a\u00020}2\u0006\u0010\b\u001a\u00020~H'J\u0012\u0010\u007f\u001a\u00030\u0080\u00012\u0007\u0010\b\u001a\u00030\u0081\u0001H'J\u0013\u0010\u0082\u0001\u001a\u00030\u0083\u00012\u0007\u0010\b\u001a\u00030\u0084\u0001H'J\u0013\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u0007\u0010\b\u001a\u00030\u0087\u0001H'J\u0013\u0010\u0088\u0001\u001a\u00030\u0089\u00012\u0007\u0010\b\u001a\u00030\u008a\u0001H'J\u0013\u0010\u008b\u0001\u001a\u00030\u008c\u00012\u0007\u0010\b\u001a\u00030\u008d\u0001H'¨\u0006\u008e\u0001"}, m122960d2 = {"Lcom/expedia/bookings/di/ExpediaBookingsNetworkDataSourcesModule;", "", "bindsSimpleEventLogger", "Lcom/expedia/bookings/tracking/SimpleEventLogger;", "clientLogServices", "Lcom/expedia/bookings/services/ClientLogServices;", "bindsAbacus", "Lcom/expedia/bookings/services/IAbacusServices;", "impl", "Lcom/expedia/bookings/services/AbacusServices;", "bindsBaggageInfoService", "Lcom/expedia/bookings/services/urgency/BaggageInfoServiceSource;", "Lcom/expedia/bookings/services/BaggageInfoServiceProvider;", "bindsSuggestionV4Services", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "Lcom/expedia/bookings/services/SuggestionV4Services;", "bindsGrowthSharingServices", "Lcom/expedia/bookings/services/GrowthShareInterface;", "Lcom/expedia/bookings/services/GrowthSharingService;", "bindsMerchRemoteDataSource", "Lcom/expedia/bookings/services/merch/MerchRemoteDataSource;", "Lcom/expedia/bookings/services/merch/MerchRemoteDataSourceImpl;", "bindsIncentivesRemoteDataSource", "Lcom/expedia/bookings/services/incentives/IncentiveRemoteDataSource;", "Lcom/expedia/bookings/services/incentives/IncentiveRemoteDataSourceImpl;", "bindsPersonalizedOffersRemoteDataSource", "Lcom/expedia/bookings/services/personalizedoffers/PersonalizedOffersRemoteDataSource;", "Lcom/expedia/bookings/services/personalizedoffers/PersonalizedOffersRemoteDataSourceImpl;", "destinationTravelGuideRemoteDataSource", "Lcom/expedia/bookings/services/destination/DestinationTravelGuideRemoteDataSource;", "Lcom/expedia/bookings/services/destination/DestinationTravelGuideRemoteDataSourceImpl;", "destinationCollectionsRemoteDataSource", "Lcom/expedia/bookings/services/destination/DestinationCollectionsDataSource;", "Lcom/expedia/bookings/services/destination/DestinationCollectionsRemoteDataSource;", "wishlistEntryPointRemoteDataSource", "Lcom/expedia/bookings/services/destination/WishlistEntryPointRemoteDataSource;", "Lcom/expedia/bookings/services/destination/WishlistEntryPointRemoteDataSourceImpl;", "bindAppUpgradeRemoteSource", "Lcom/expedia/bookings/services/appUpgrade/AppUpgradeRemoteDataSource;", "Lcom/expedia/bookings/services/appUpgrade/AppUpgradeRemoteDataSourceImpl;", "tripReviewCollectionRemoteDataSource", "Lcom/expedia/bookings/services/reviewcollection/TripReviewCollectionRemoteDataSource;", "Lcom/expedia/bookings/services/reviewcollection/TripReviewCollectionRemoteDataSourceImpl;", "newGrowthService", "Lcom/expedia/bookings/services/NewGrowthShareService;", "Lcom/expedia/bookings/services/NewGrowthSharingService;", "growthDecryptIdService", "Lcom/expedia/bookings/services/IGrowthDecryptIdService;", "Lcom/expedia/bookings/services/GrowthDecryptIdService;", "bindsOneKeyBannerRemoteDataSource", "Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyBannerRemoteDataSource;", "Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyBannerRemoteDataSourceImpl;", "bindsOneIdentityBannerRemoteDataSource", "Lcom/expedia/bookings/services/onekey/InlineNotificationOneIdentityDataSource;", "Lcom/expedia/bookings/services/onekey/InlineNotificationOneIdentityDataSourceImpl;", "bindsRecentSearchCarouselRemoteDataSource", "Lcom/expedia/bookings/services/homeScreenHero/RecentSearchCarouselRemoteDataSource;", "Lcom/expedia/bookings/services/homeScreenHero/RecentSearchCarouselRemoteDataSourceImpl;", "bindsLastActivitySignalRemoteDataSource", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalRemoteDataSource;", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalRemoteDataSourceImpl;", "bindsMojoRemoteDataSource", "Lcom/expedia/bookings/services/mojo/MojoRemoteDataSource;", "Lcom/expedia/bookings/services/mojo/MojoRemoteDataSourceImpl;", "bindsDeleteRecentSearchDataSource", "Lcom/expedia/bookings/services/trips/DeleteRecentSearchDataSource;", "Lcom/expedia/bookings/services/trips/DeleteRecentSearchDataSourceImpl;", "bindsAbandonedCheckoutPriceDetailsDataSource", "Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutPriceDetailsDataSource;", "Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutPriceDetailsDataSourceImpl;", "bindsAbandonedCheckoutDataSource", "Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutDataSource;", "Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutDataSourceImpl;", "bindsPrepareCheckoutDataSource", "Lcom/expedia/bookings/services/abandonedCheckout/PrepareCheckoutDataSource;", "Lcom/expedia/bookings/services/abandonedCheckout/PrepareCheckoutDataSourceImpl;", "bindsInsurtechProductCollectionDataSource", "Lcom/expedia/bookings/services/insurtechProductCollection/InsurtechProductCollectionDataSource;", "Lcom/expedia/bookings/services/insurtechProductCollection/InsurtechProductCollectionDataSourceImpl;", "bindsRecentlyViewedV2RemoteDataSource", "Lcom/expedia/bookings/services/recentlyViewed/RecentlyViewedV2RemoteDataSource;", "Lcom/expedia/bookings/services/recentlyViewed/RecentlyViewedV2RemoteDataSourceImpl;", "bindsReferralCodeService", "Lcom/expedia/bookings/services/referral/ReferralCodeServiceSource;", "Lcom/expedia/bookings/services/referral/ReferralCodeServiceProvider;", "bindsDestinationInsightsService", "Lcom/expedia/bookings/services/tripplanning/TravelGuideService;", "Lcom/expedia/bookings/services/tripplanning/TravelGuideServiceImpl;", "bindsLxActivityRecommendationsRemoteDataSource", "Lcom/expedia/bookings/services/lxactivityrecommendations/LxActivityRecommendationsRemoteDataSource;", "Lcom/expedia/bookings/services/lxactivityrecommendations/LxActivityRecommendationsRemoteDataSourceImpl;", "bindsCategoricalRecommendationsRemoteDataSource", "Lcom/expedia/bookings/services/categoricalrecommendations/CategoricalRecommendationsRemoteDataSource;", "Lcom/expedia/bookings/services/categoricalrecommendations/CategoricalRecommendationsRemoteDataSourceImpl;", "bindsFlightsCollectionsRemoteDataSource", "Lcom/expedia/bookings/services/collections/FlightsCollectionsRemoteDataSource;", "Lcom/expedia/bookings/services/collections/FlightsCollectionsRemoteDataSourceImpl;", "bindsTripsRemoteDataSource", "Lcom/expedia/bookings/services/trips/TripsRemoteDataSource;", "Lcom/expedia/bookings/services/trips/TripsRemoteDataSourceImpl;", "bindsInlineNotificationRemoteDataSource", "Lcom/expedia/bookings/services/InlineNotificationRemoteDataSource;", "Lcom/expedia/bookings/services/InlineNotificationRemoteDataSourceImpl;", "bindsChatBotDataSource", "Lcom/expedia/bookings/services/chatbot/ChatBotRemoteDataSource;", "Lcom/expedia/bookings/services/chatbot/ChatBotRemoteDataSourceImpl;", "bindsLoyaltyService", "Lcom/expedia/bookings/services/loyalty/LoyaltyService;", "Lcom/expedia/bookings/services/loyalty/LoyaltyServiceImpl;", "bindsTripShareUrlShortenService", "Lcom/expedia/bookings/services/TripShareUrlShortenService;", "Lcom/expedia/bookings/services/TripShareUrlShortenServiceImpl;", "bindsNotificationSpinnerService", "Lcom/expedia/bookings/services/NotificationSpinnerService;", "Lcom/expedia/bookings/services/NotificationSpinnerServiceImpl;", "bindsCustomerSpinnerService", "Lcom/expedia/bookings/services/CustomerSpinnerService;", "Lcom/expedia/bookings/services/CustomerSpinnerServiceImpl;", "bindsPriceInsightSpinnerService", "Lcom/expedia/bookings/services/PriceInsightSpinnerService;", "Lcom/expedia/bookings/services/PriceInsightSpinnerServiceImpl;", "provideGraphQlLxServices", "Lcom/expedia/bookings/services/IGraphQLLXServices;", "Lcom/expedia/bookings/services/GraphQLLXServices;", "provideOneKeyUserServices", "Lcom/expedia/bookings/services/onekey/OneKeyUserRepo;", "Lcom/expedia/bookings/services/onekey/OneKeyUserRepoImpl;", "provideHomeAwaySessionRefreshService", "Lcom/expedia/bookings/services/homeawaysessionrefresh/HomeAwaySessionRefreshService;", "Lcom/expedia/bookings/services/homeawaysessionrefresh/HomeAwaySessionRefreshServiceImpl;", "provideCrashReportingService", "Lcom/expedia/bookings/services/crash/CrashReportingService;", "Lcom/expedia/bookings/services/crash/CrashReportingServiceImpl;", "bindSavedUpcomingTripDataSource", "Lcom/expedia/bookings/services/trips/SavedUpcomingTripRemoteDataSource;", "Lcom/expedia/bookings/services/trips/SavedUpcomingTripRemoteDataSourceImpl;", "geoLocationDataSource", "Lcom/expedia/bookings/services/geolocation/GeoLocationRemoteDataSource;", "Lcom/expedia/bookings/services/geolocation/GeoLocationRemoteDataSourceImpl;", "tripCostEstimatorRemoteDataSource", "Lcom/expedia/bookings/services/destination/TripCostEstimatorRemoteDataSource;", "Lcom/expedia/bookings/services/destination/TripCostEstimatorRemoteDataSourceImpl;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ExpediaBookingsNetworkDataSourcesModule {
    @NotNull
    AppUpgradeRemoteDataSource bindAppUpgradeRemoteSource(@NotNull AppUpgradeRemoteDataSourceImpl impl);

    @NotNull
    SavedUpcomingTripRemoteDataSource bindSavedUpcomingTripDataSource(@NotNull SavedUpcomingTripRemoteDataSourceImpl impl);

    @NotNull
    IAbacusServices bindsAbacus(@NotNull AbacusServices impl);

    @NotNull
    AbandonedCheckoutDataSource bindsAbandonedCheckoutDataSource(@NotNull AbandonedCheckoutDataSourceImpl impl);

    @NotNull
    AbandonedCheckoutPriceDetailsDataSource bindsAbandonedCheckoutPriceDetailsDataSource(@NotNull AbandonedCheckoutPriceDetailsDataSourceImpl impl);

    @NotNull
    BaggageInfoServiceSource bindsBaggageInfoService(@NotNull BaggageInfoServiceProvider impl);

    @NotNull
    CategoricalRecommendationsRemoteDataSource bindsCategoricalRecommendationsRemoteDataSource(@NotNull CategoricalRecommendationsRemoteDataSourceImpl impl);

    @NotNull
    ChatBotRemoteDataSource bindsChatBotDataSource(@NotNull ChatBotRemoteDataSourceImpl impl);

    @NotNull
    CustomerSpinnerService bindsCustomerSpinnerService(@NotNull CustomerSpinnerServiceImpl impl);

    @NotNull
    DeleteRecentSearchDataSource bindsDeleteRecentSearchDataSource(@NotNull DeleteRecentSearchDataSourceImpl impl);

    @NotNull
    TravelGuideService bindsDestinationInsightsService(@NotNull TravelGuideServiceImpl impl);

    @NotNull
    FlightsCollectionsRemoteDataSource bindsFlightsCollectionsRemoteDataSource(@NotNull FlightsCollectionsRemoteDataSourceImpl impl);

    @NotNull
    GrowthShareInterface bindsGrowthSharingServices(@NotNull GrowthSharingService impl);

    @NotNull
    IncentiveRemoteDataSource bindsIncentivesRemoteDataSource(@NotNull IncentiveRemoteDataSourceImpl impl);

    @NotNull
    InlineNotificationRemoteDataSource bindsInlineNotificationRemoteDataSource(@NotNull InlineNotificationRemoteDataSourceImpl impl);

    @NotNull
    InsurtechProductCollectionDataSource bindsInsurtechProductCollectionDataSource(@NotNull InsurtechProductCollectionDataSourceImpl impl);

    @NotNull
    LastActivitySignalRemoteDataSource bindsLastActivitySignalRemoteDataSource(@NotNull LastActivitySignalRemoteDataSourceImpl impl);

    @NotNull
    LoyaltyService bindsLoyaltyService(@NotNull LoyaltyServiceImpl impl);

    @NotNull
    LxActivityRecommendationsRemoteDataSource bindsLxActivityRecommendationsRemoteDataSource(@NotNull LxActivityRecommendationsRemoteDataSourceImpl impl);

    @NotNull
    MerchRemoteDataSource bindsMerchRemoteDataSource(@NotNull MerchRemoteDataSourceImpl impl);

    @NotNull
    MojoRemoteDataSource bindsMojoRemoteDataSource(@NotNull MojoRemoteDataSourceImpl impl);

    @NotNull
    NotificationSpinnerService bindsNotificationSpinnerService(@NotNull NotificationSpinnerServiceImpl impl);

    @NotNull
    InlineNotificationOneIdentityDataSource bindsOneIdentityBannerRemoteDataSource(@NotNull InlineNotificationOneIdentityDataSourceImpl impl);

    @NotNull
    OneKeyLoyaltyBannerRemoteDataSource bindsOneKeyBannerRemoteDataSource(@NotNull OneKeyLoyaltyBannerRemoteDataSourceImpl impl);

    @NotNull
    PersonalizedOffersRemoteDataSource bindsPersonalizedOffersRemoteDataSource(@NotNull PersonalizedOffersRemoteDataSourceImpl impl);

    @NotNull
    PrepareCheckoutDataSource bindsPrepareCheckoutDataSource(@NotNull PrepareCheckoutDataSourceImpl impl);

    @NotNull
    PriceInsightSpinnerService bindsPriceInsightSpinnerService(@NotNull PriceInsightSpinnerServiceImpl impl);

    @NotNull
    RecentSearchCarouselRemoteDataSource bindsRecentSearchCarouselRemoteDataSource(@NotNull RecentSearchCarouselRemoteDataSourceImpl impl);

    @NotNull
    RecentlyViewedV2RemoteDataSource bindsRecentlyViewedV2RemoteDataSource(@NotNull RecentlyViewedV2RemoteDataSourceImpl impl);

    @NotNull
    ReferralCodeServiceSource bindsReferralCodeService(@NotNull ReferralCodeServiceProvider impl);

    @NotNull
    SimpleEventLogger bindsSimpleEventLogger(@NotNull ClientLogServices clientLogServices);

    @NotNull
    ISuggestionV4Services bindsSuggestionV4Services(@NotNull SuggestionV4Services impl);

    @NotNull
    TripShareUrlShortenService bindsTripShareUrlShortenService(@NotNull TripShareUrlShortenServiceImpl impl);

    @NotNull
    TripsRemoteDataSource bindsTripsRemoteDataSource(@NotNull TripsRemoteDataSourceImpl impl);

    @NotNull
    DestinationCollectionsDataSource destinationCollectionsRemoteDataSource(@NotNull DestinationCollectionsRemoteDataSource impl);

    @NotNull
    DestinationTravelGuideRemoteDataSource destinationTravelGuideRemoteDataSource(@NotNull DestinationTravelGuideRemoteDataSourceImpl impl);

    @NotNull
    GeoLocationRemoteDataSource geoLocationDataSource(@NotNull GeoLocationRemoteDataSourceImpl impl);

    @NotNull
    IGrowthDecryptIdService growthDecryptIdService(@NotNull GrowthDecryptIdService impl);

    @NotNull
    NewGrowthShareService newGrowthService(@NotNull NewGrowthSharingService impl);

    @NotNull
    CrashReportingService provideCrashReportingService(@NotNull CrashReportingServiceImpl impl);

    @NotNull
    IGraphQLLXServices provideGraphQlLxServices(@NotNull GraphQLLXServices impl);

    @NotNull
    HomeAwaySessionRefreshService provideHomeAwaySessionRefreshService(@NotNull HomeAwaySessionRefreshServiceImpl impl);

    @NotNull
    OneKeyUserRepo provideOneKeyUserServices(@NotNull OneKeyUserRepoImpl impl);

    @NotNull
    TripCostEstimatorRemoteDataSource tripCostEstimatorRemoteDataSource(@NotNull TripCostEstimatorRemoteDataSourceImpl impl);

    @NotNull
    TripReviewCollectionRemoteDataSource tripReviewCollectionRemoteDataSource(@NotNull TripReviewCollectionRemoteDataSourceImpl impl);

    @NotNull
    WishlistEntryPointRemoteDataSource wishlistEntryPointRemoteDataSource(@NotNull WishlistEntryPointRemoteDataSourceImpl impl);
}
