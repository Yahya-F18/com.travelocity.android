package com.expedia.bookings.dagger;

import com.expedia.bookings.aerofoil.AerofoilApi;
import com.expedia.bookings.aerofoil.AerofoilRemoteDataSource;
import com.expedia.bookings.aerofoil.AerofoilRepo;
import com.expedia.bookings.aerofoil.AerofoilRepoImpl;
import com.expedia.bookings.androidcommon.cookiemanagement.util.ABOVCookieUtil;
import com.expedia.bookings.androidcommon.itin.FetchTripSource;
import com.expedia.bookings.androidcommon.itin.ItinSource;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.repo.GooglePlacesDataSource;
import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionDataSource;
import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionRepository;
import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionRepositoryImpl;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController;
import com.expedia.bookings.cache.RateLimiterImpl;
import com.expedia.bookings.cache.SessionCacheDataSource;
import com.expedia.bookings.collections.FlightsCollectionsDataParser;
import com.expedia.bookings.data.couponcredits.SDUICouponAndCredits;
import com.expedia.bookings.data.couponcredits.factory.SDUICouponAndCreditsFactoryImpl;
import com.expedia.bookings.data.oneidentity.InlineNotificationQueryParams;
import com.expedia.bookings.data.sdui.trips.RecentSearchesCarouselDataParser;
import com.expedia.bookings.data.sdui.trips.RecentSearchesQueryParser;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearches;
import com.expedia.bookings.datasource.PropertySearchRemoteDataSource;
import com.expedia.bookings.engagement.service.SweepstakesBannerRemoteDataSourceImpl;
import com.expedia.bookings.graphql.ContextInputProvider;
import com.expedia.bookings.incentives.IncentivesCollectionDataParser;
import com.expedia.bookings.itin.helpers.FindTripFolderHelper;
import com.expedia.bookings.itin.tripstore.ItinSyncUtil;
import com.expedia.bookings.itin.tripstore.ItinSyncUtilImpl;
import com.expedia.bookings.itin.tripstore.utils.ITripSyncManager;
import com.expedia.bookings.itin.tripstore.utils.TripSyncManager;
import com.expedia.bookings.merchandising.CampaignRecommendationsDataParser;
import com.expedia.bookings.merchandising.MerchandisingCampaignFactoryImpl;
import com.expedia.bookings.merchandising.data.MerchandisingCampaign;
import com.expedia.bookings.nextclick.PropertyTypesOffersRepo;
import com.expedia.bookings.nextclick.PropertyTypesOffersRepoImpl;
import com.expedia.bookings.personalizedoffersrecommendation.PersonalizedOffersRecommendationsDataParser;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.privacy.gdpr.consent.GdprConsentRepo;
import com.expedia.bookings.privacy.gdpr.consent.GdprConsentRepoImpl;
import com.expedia.bookings.repo.CouponActiveStateRepo;
import com.expedia.bookings.repo.CouponActiveStateRepoImpl;
import com.expedia.bookings.repo.LXRepo;
import com.expedia.bookings.repo.LXRepoImpl;
import com.expedia.bookings.repo.PropertySearchRepo;
import com.expedia.bookings.repo.PropertySearchRepoImpl;
import com.expedia.bookings.repo.SearchHistoryRepo;
import com.expedia.bookings.repo.SearchHistoryRepoImpl;
import com.expedia.bookings.repo.TravelGuideRepo;
import com.expedia.bookings.repo.TravelGuideRepoImpl;
import com.expedia.bookings.repo.priceinsight.PriceInsightRepo;
import com.expedia.bookings.repo.priceinsight.PriceInsightRepoImpl;
import com.expedia.bookings.sdui.repo.SDUITripsViewRepo;
import com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl;
import com.expedia.bookings.services.CustomerSpinnerService;
import com.expedia.bookings.services.EGRepo;
import com.expedia.bookings.services.PriceInsightSpinnerService;
import com.expedia.bookings.services.SDUIInlineNotificationRepo;
import com.expedia.bookings.services.SDUIInlineNotificationRepoImpl;
import com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutDataSource;
import com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsDataSource;
import com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepo;
import com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl;
import com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutRepo;
import com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutRepoImpl;
import com.expedia.bookings.services.abandonedCheckout.PrepareCheckoutDataSource;
import com.expedia.bookings.services.abandonedCheckout.PrepareCheckoutRepo;
import com.expedia.bookings.services.abandonedCheckout.PrepareCheckoutRepoImpl;
import com.expedia.bookings.services.categoricalrecommendations.CategoricalRecommendationsQueryParams;
import com.expedia.bookings.services.categoricalrecommendations.CategoricalRecommendationsRemoteDataSource;
import com.expedia.bookings.services.chatbot.ChatBotConfigDataParser;
import com.expedia.bookings.services.chatbot.ChatBotRemoteDataSource;
import com.expedia.bookings.services.chatbot.ChatBotRepo;
import com.expedia.bookings.services.chatbot.ChatBotRepoImpl;
import com.expedia.bookings.services.collections.FlightsCollectionsQueryParams;
import com.expedia.bookings.services.collections.FlightsCollectionsRemoteDataSource;
import com.expedia.bookings.services.couponcredits.CouponAndCreditsRemoteDataSourceImpl;
import com.expedia.bookings.services.couponcredits.CouponAndCreditsRepo;
import com.expedia.bookings.services.destination.DestinationCollectionsDataParser;
import com.expedia.bookings.services.destination.DestinationCollectionsRemoteDataSource;
import com.expedia.bookings.services.destination.DestinationTravelGuideDataParser;
import com.expedia.bookings.services.destination.DestinationTravelGuideQueryParams;
import com.expedia.bookings.services.destination.DestinationTravelGuideRemoteDataSource;
import com.expedia.bookings.services.destination.TripCostEstimatorDataParser;
import com.expedia.bookings.services.destination.TripCostEstimatorQueryParams;
import com.expedia.bookings.services.destination.TripCostEstimatorRemoteDataSource;
import com.expedia.bookings.services.destination.WishlistEntryPointDataParser;
import com.expedia.bookings.services.destination.WishlistEntryPointRemoteDataSource;
import com.expedia.bookings.services.geolocation.GeoLocationDataParser;
import com.expedia.bookings.services.geolocation.GeoLocationQueryParams;
import com.expedia.bookings.services.geolocation.GeoLocationRemoteDataSourceImpl;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.bookings.services.graphql.IContextInputProvider;
import com.expedia.bookings.services.homeScreenHero.RecentSearchCarouselRemoteDataSource;
import com.expedia.bookings.services.incentives.CollectionCarouselQueryParams;
import com.expedia.bookings.services.incentives.IncentiveRemoteDataSource;
import com.expedia.bookings.services.insurtechProductCollection.InsurtechProductCollectionDataSource;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataParser;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRemoteDataSource;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepo;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl;
import com.expedia.bookings.services.lxactivityrecommendations.LxActivityRecommendationsQueryParams;
import com.expedia.bookings.services.lxactivityrecommendations.LxActivityRecommendationsRemoteDataSource;
import com.expedia.bookings.services.merch.CampaignRecommendationsQueryParams;
import com.expedia.bookings.services.merch.MerchRemoteDataSource;
import com.expedia.bookings.services.mojo.MojoParams;
import com.expedia.bookings.services.mojo.MojoRemoteDataSource;
import com.expedia.bookings.services.onekey.InlineNotificationOneIdentityDataParser;
import com.expedia.bookings.services.onekey.InlineNotificationOneIdentityDataSource;
import com.expedia.bookings.services.onekey.OneKeyLoyaltyBannerDataParser;
import com.expedia.bookings.services.onekey.OneKeyLoyaltyBannerQueryParams;
import com.expedia.bookings.services.onekey.OneKeyLoyaltyBannerRemoteDataSource;
import com.expedia.bookings.services.onekey.OneKeyLoyaltyC2CRepo;
import com.expedia.bookings.services.onekey.OneKeyLoyaltyC2CRepoImpl;
import com.expedia.bookings.services.personalizedoffers.PersonalizedOffersRecommendationRecommendationsQueryParams;
import com.expedia.bookings.services.personalizedoffers.PersonalizedOffersRemoteDataSource;
import com.expedia.bookings.services.recentlyViewed.RecentlyViewedV2DataParser;
import com.expedia.bookings.services.recentlyViewed.RecentlyViewedV2Params;
import com.expedia.bookings.services.recentlyViewed.RecentlyViewedV2RemoteDataSource;
import com.expedia.bookings.services.repo.EGCacheDataSource;
import com.expedia.bookings.services.repo.EGResultRepo;
import com.expedia.bookings.services.repo.GraphDataParser;
import com.expedia.bookings.services.repo.GraphSourceRepo;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.bookings.services.reviewcollection.TripReviewCollectionDataParser;
import com.expedia.bookings.services.reviewcollection.TripReviewCollectionParams;
import com.expedia.bookings.services.reviewcollection.TripReviewCollectionRemoteDataSource;
import com.expedia.bookings.services.template.TemplateRemoteDataSource;
import com.expedia.bookings.services.template.TemplateRemoteDataSourceImpl;
import com.expedia.bookings.services.template.TemplateRepo;
import com.expedia.bookings.services.template.TemplateRepoImpl;
import com.expedia.bookings.services.travelgraph.TravelGraphRepo;
import com.expedia.bookings.services.travelgraph.TravelGraphRepoImpl;
import com.expedia.bookings.services.tripplanning.TravelGuideService;
import com.expedia.bookings.services.trips.DeleteRecentSearchDataSource;
import com.expedia.bookings.services.trips.DeleteRecentSearchRepo;
import com.expedia.bookings.services.trips.DeleteRecentSearchRepoImpl;
import com.expedia.bookings.services.trips.RecentSearchNetworkDataSourceImpl;
import com.expedia.bookings.services.trips.RecentSearchRepo;
import com.expedia.bookings.services.trips.RecentSearchRepoImpl;
import com.expedia.bookings.services.trips.SavedUpcomingTripDataParser;
import com.expedia.bookings.services.trips.SavedUpcomingTripRemoteDataSource;
import com.expedia.bookings.storefront.mojo.MojoQueryDataParser;
import com.expedia.bookings.storefront.mojo.SDUIMojoData;
import com.expedia.bookings.storefront.mojo.mojofactory.SDUIMojoDataFactory;
import com.expedia.bookings.template.TemplateOfflineDataSourceImpl;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.bookings.utils.IRAFGraphqlServiceRepo;
import com.expedia.bookings.utils.RAFGraphqlServiceRepo;
import com.expedia.dealdiscovery.domain.DealDiscoveryEntryRemoteDataSourceImpl;
import com.expedia.p125lx.common.LXRemoteDataSource;
import com.expedia.profile.LoyaltyAccountSummaryDataParser;
import com.expedia.profile.WarmStartNameQueryParams;
import com.expedia.profile.WarmStartNameRemoteDataSourceImpl;
import d00.TripsReviewCollectionQuery;
import fo.CategoricalRecommendationsModuleQuery;
import fo.DiscoveryRecentActivityModuleQuery;
import fo.DiscoveryRecommendationsModuleQuery;
import gu.InsurtechProductCollectionQuery;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46502u0;
import md0.ChatbotIntentValueInput;
import md0.l45;
import md0.qo3;
import me.DealsEntryPointQuery;
import o30.SavedUpcomingTripCarouselQuery;
import org.jetbrains.annotations.NotNull;
import p046bu.CollectionCarouselQuery;
import p046bu.DiscoveryFlightCollectionQuery;
import p183dn.DestinationWishListResponse;
import p326iw.OffersRecommendationsModuleQuery;
import p353jl.SweepstakesBannerQuery;
import p412ln.TravelShopCollectionsQuery;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import p699wb.LoyaltyAccountSummaryQuery;
import p708wl.ChatbotConfigQuery;
import p709wm.DestinationTravelGuideRecommendationQuery;
import p709wm.DestinationTripCostEstimatorQuery;
import p709wm.GeoLocationQuery;
import p809zf.InlineNotificationQuery;
import xv3.C84060e1;

/* compiled from: RepoModule.kt */
@Metadata(m122959d1 = {"\u0000ä\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010$\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"0\u001b2\u0006\u0010\u001a\u001a\u00020 H\u0007¢\u0006\u0004\b$\u0010%J#\u0010)\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0\u001b2\u0006\u0010\u001a\u001a\u00020&H\u0007¢\u0006\u0004\b)\u0010*J#\u0010.\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0\u001b2\u0006\u0010\u001a\u001a\u00020+H\u0007¢\u0006\u0004\b.\u0010/J#\u00103\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002020\u001b2\u0006\u0010\u001a\u001a\u000200H\u0007¢\u0006\u0004\b3\u00104J/\u0010>\u001a\u00020=2\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u0002072\u0006\u0010:\u001a\u0002092\u0006\u0010<\u001a\u00020;H\u0007¢\u0006\u0004\b>\u0010?J+\u0010D\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020C0\u001b2\u0006\u0010\u001a\u001a\u00020@2\u0006\u0010B\u001a\u00020AH\u0007¢\u0006\u0004\bD\u0010EJ\u0017\u0010I\u001a\u00020H2\u0006\u0010G\u001a\u00020FH\u0007¢\u0006\u0004\bI\u0010JJ\u0017\u0010N\u001a\u00020M2\u0006\u0010L\u001a\u00020KH\u0007¢\u0006\u0004\bN\u0010OJ\u0017\u0010S\u001a\u00020R2\u0006\u0010Q\u001a\u00020PH\u0007¢\u0006\u0004\bS\u0010TJ\u0017\u0010X\u001a\u00020W2\u0006\u0010V\u001a\u00020UH\u0007¢\u0006\u0004\bX\u0010YJ+\u0010_\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020^0\u001b2\u0006\u0010\u001a\u001a\u00020Z2\u0006\u0010\\\u001a\u00020[H\u0007¢\u0006\u0004\b_\u0010`J7\u0010k\u001a\u00020j2\u0006\u0010\u000e\u001a\u00020a2\u0006\u0010c\u001a\u00020b2\u0006\u0010e\u001a\u00020d2\u0006\u0010g\u001a\u00020f2\u0006\u0010i\u001a\u00020hH\u0007¢\u0006\u0004\bk\u0010lJ#\u0010p\u001a\u000e\u0012\u0004\u0012\u00020n\u0012\u0004\u0012\u00020o0\u001b2\u0006\u0010\u001a\u001a\u00020mH\u0007¢\u0006\u0004\bp\u0010qJ#\u0010u\u001a\u000e\u0012\u0004\u0012\u00020s\u0012\u0004\u0012\u00020t0\u001b2\u0006\u0010\u001a\u001a\u00020rH\u0007¢\u0006\u0004\bu\u0010vJ#\u0010z\u001a\u000e\u0012\u0004\u0012\u00020x\u0012\u0004\u0012\u00020y0\u001b2\u0006\u0010\u001a\u001a\u00020wH\u0007¢\u0006\u0004\bz\u0010{J$\u0010\u007f\u001a\u000e\u0012\u0004\u0012\u00020}\u0012\u0004\u0012\u00020~0\u001b2\u0006\u0010\u001a\u001a\u00020|H\u0007¢\u0006\u0005\b\u007f\u0010\u0080\u0001J)\u0010\u0084\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0082\u0001\u0012\u0005\u0012\u00030\u0083\u00010\u001b2\u0007\u0010\u001a\u001a\u00030\u0081\u0001H\u0007¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J)\u0010\u0089\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0087\u0001\u0012\u0005\u0012\u00030\u0088\u00010\u001b2\u0007\u0010\u001a\u001a\u00030\u0086\u0001H\u0007¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J)\u0010\u008b\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0082\u0001\u0012\u0005\u0012\u00030\u0083\u00010\u001b2\u0007\u0010\u001a\u001a\u00030\u0081\u0001H\u0007¢\u0006\u0006\b\u008b\u0001\u0010\u0085\u0001J)\u0010\u008f\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u008d\u0001\u0012\u0005\u0012\u00030\u008e\u00010\u001b2\u0007\u0010\u001a\u001a\u00030\u008c\u0001H\u0007¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J)\u0010\u0094\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0092\u0001\u0012\u0005\u0012\u00030\u0093\u00010\u001b2\u0007\u0010\u001a\u001a\u00030\u0091\u0001H\u0007¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J1\u0010\u0099\u0001\u001a\u0018\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0097\u00010\"\u0012\u0007\u0012\u0005\u0018\u00010\u0098\u00010\u001b2\u0007\u0010\u001a\u001a\u00030\u0096\u0001H\u0007¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001JF\u0010\u009e\u0001\u001a\u0015\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"0\u009d\u00012\u001f\u0010\u009c\u0001\u001a\u001a\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"0\u001b¢\u0006\u0003\b\u009b\u0001H\u0007¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001d\u0010¢\u0001\u001a\u00030¡\u00012\b\u0010\u009c\u0001\u001a\u00030 \u0001H\u0007¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u001d\u0010¦\u0001\u001a\u00030¥\u00012\b\u0010\u009c\u0001\u001a\u00030¤\u0001H\u0007¢\u0006\u0006\b¦\u0001\u0010§\u0001J&\u0010¬\u0001\u001a\u00030«\u00012\b\u0010©\u0001\u001a\u00030¨\u00012\u0007\u0010\u000e\u001a\u00030ª\u0001H\u0007¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J%\u0010±\u0001\u001a\u00030°\u00012\b\u0010¯\u0001\u001a\u00030®\u00012\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0006\b±\u0001\u0010²\u0001J%\u0010µ\u0001\u001a\u00030´\u00012\u0007\u0010\u001a\u001a\u00030³\u00012\u0007\u0010\u000e\u001a\u00030ª\u0001H\u0007¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u001d\u0010¹\u0001\u001a\u00030¸\u00012\b\u0010\u009c\u0001\u001a\u00030·\u0001H\u0007¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u001d\u0010½\u0001\u001a\u00030¼\u00012\b\u0010\u009c\u0001\u001a\u00030»\u0001H\u0007¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u001d\u0010Á\u0001\u001a\u00030À\u00012\b\u0010\u009c\u0001\u001a\u00030¿\u0001H\u0007¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J&\u0010Ç\u0001\u001a\u00030Æ\u00012\u0007\u0010\u001a\u001a\u00030Ã\u00012\b\u0010Å\u0001\u001a\u00030Ä\u0001H\u0007¢\u0006\u0006\bÇ\u0001\u0010È\u0001J)\u0010Ì\u0001\u001a\u0010\u0012\u0005\u0012\u00030Ê\u0001\u0012\u0005\u0012\u00030Ë\u00010\u001b2\u0007\u0010\u001a\u001a\u00030É\u0001H\u0007¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J)\u0010Ñ\u0001\u001a\u000f\u0012\u0004\u0012\u00020,\u0012\u0005\u0012\u00030Ð\u00010\u001b2\b\u0010Ï\u0001\u001a\u00030Î\u0001H\u0007¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J+\u0010Ø\u0001\u001a\u0011\u0012\u0005\u0012\u00030Ö\u0001\u0012\u0005\u0012\u00030×\u00010Õ\u00012\b\u0010Ô\u0001\u001a\u00030Ó\u0001H\u0007¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J.\u0010Þ\u0001\u001a\u00030Ý\u00012\b\u0010Û\u0001\u001a\u00030Ú\u00012\u0007\u0010\u001a\u001a\u00030Ü\u00012\u0006\u0010<\u001a\u00020;H\u0007¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J<\u0010ã\u0001\u001a\u00030Ý\u00012\b\u0010Û\u0001\u001a\u00030Ú\u00012\t\b\u0001\u0010\u001a\u001a\u00030à\u00012\n\b\u0001\u0010â\u0001\u001a\u00030á\u00012\u0006\u0010<\u001a\u00020;H\u0007¢\u0006\u0006\bã\u0001\u0010ä\u0001J\u001d\u0010ç\u0001\u001a\u00030á\u00012\b\u0010æ\u0001\u001a\u00030å\u0001H\u0007¢\u0006\u0006\bç\u0001\u0010è\u0001J%\u0010ì\u0001\u001a\u00030ë\u00012\b\u0010ê\u0001\u001a\u00030é\u00012\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0006\bì\u0001\u0010í\u0001J)\u0010ó\u0001\u001a\u00030ò\u00012\n\b\u0001\u0010ï\u0001\u001a\u00030î\u00012\b\u0010ñ\u0001\u001a\u00030ð\u0001H\u0007¢\u0006\u0006\bó\u0001\u0010ô\u0001J\u001d\u0010÷\u0001\u001a\u00030ö\u00012\b\u0010\u009c\u0001\u001a\u00030õ\u0001H\u0007¢\u0006\u0006\b÷\u0001\u0010ø\u0001J1\u0010ÿ\u0001\u001a\u00030þ\u00012\b\u0010ú\u0001\u001a\u00030ù\u00012\b\u0010û\u0001\u001a\u00030ö\u00012\b\u0010ý\u0001\u001a\u00030ü\u0001H\u0007¢\u0006\u0006\bÿ\u0001\u0010\u0080\u0002J\u001d\u0010\u0082\u0002\u001a\u00030\u0081\u00022\b\u0010\u009c\u0001\u001a\u00030õ\u0001H\u0007¢\u0006\u0006\b\u0082\u0002\u0010\u0083\u0002J+\u0010\u0087\u0002\u001a\u0012\u0012\u0005\u0012\u00030\u0085\u0002\u0012\u0007\u0012\u0005\u0018\u00010\u0086\u00020\u001b2\u0007\u0010\u001a\u001a\u00030\u0084\u0002H\u0007¢\u0006\u0006\b\u0087\u0002\u0010\u0088\u0002J)\u0010\u008c\u0002\u001a\u0010\u0012\u0005\u0012\u00030\u008a\u0002\u0012\u0005\u0012\u00030\u008b\u00020\u001b2\u0007\u0010\u001a\u001a\u00030\u0089\u0002H\u0007¢\u0006\u0006\b\u008c\u0002\u0010\u008d\u0002J(\u0010\u0090\u0002\u001a\u000f\u0012\u0004\u0012\u00020,\u0012\u0005\u0012\u00030\u008f\u00020\u001b2\u0007\u0010\u001a\u001a\u00030\u008e\u0002H\u0007¢\u0006\u0006\b\u0090\u0002\u0010\u0091\u0002J(\u0010\u0094\u0002\u001a\u000f\u0012\u0004\u0012\u00020,\u0012\u0005\u0012\u00030\u0093\u00020\u001b2\u0007\u0010\u001a\u001a\u00030\u0092\u0002H\u0007¢\u0006\u0006\b\u0094\u0002\u0010\u0095\u0002J\u001d\u0010\u0098\u0002\u001a\u00030\u0097\u00022\b\u0010\u009c\u0001\u001a\u00030\u0096\u0002H\u0007¢\u0006\u0006\b\u0098\u0002\u0010\u0099\u0002J\u001d\u0010\u009c\u0002\u001a\u00030\u009b\u00022\b\u0010\u009c\u0001\u001a\u00030\u009a\u0002H\u0007¢\u0006\u0006\b\u009c\u0002\u0010\u009d\u0002J)\u0010¡\u0002\u001a\u0010\u0012\u0005\u0012\u00030\u009f\u0002\u0012\u0005\u0012\u00030 \u00020\u001b2\u0007\u0010\u001a\u001a\u00030\u009e\u0002H\u0007¢\u0006\u0006\b¡\u0002\u0010¢\u0002¨\u0006£\u0002"}, m122960d2 = {"Lcom/expedia/bookings/dagger/RepoModule;", "", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionDataSource;", "searchSuggestionDataSource", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/repo/GooglePlacesDataSource;", "googlePlacesDataSource", "Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;", "provideSearchSuggestionRepository", "(Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionDataSource;Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/repo/GooglePlacesDataSource;)Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;", "Lcom/expedia/lx/common/LXRemoteDataSource;", "lxRemoteDataSource", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/repo/LXRepo;", "provideLxRepo", "(Lcom/expedia/lx/common/LXRemoteDataSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/bookings/repo/LXRepo;", "Lcom/expedia/bookings/services/PriceInsightSpinnerService;", "priceInsightSpinnerService", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/repo/priceinsight/PriceInsightRepo;", "providePriceInsightRepo", "(Lcom/expedia/bookings/services/PriceInsightSpinnerService;Lcom/expedia/bookings/platformfeatures/user/UserState;)Lcom/expedia/bookings/repo/priceinsight/PriceInsightRepo;", "Lcom/expedia/bookings/services/incentives/IncentiveRemoteDataSource;", "remoteDataSource", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/incentives/CollectionCarouselQueryParams;", "Lbu/a$d;", "providesIncentivesRepo", "(Lcom/expedia/bookings/services/incentives/IncentiveRemoteDataSource;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/merch/MerchRemoteDataSource;", "Lcom/expedia/bookings/services/merch/CampaignRecommendationsQueryParams;", "", "Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;", "providesMerchRepo", "(Lcom/expedia/bookings/services/merch/MerchRemoteDataSource;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyBannerRemoteDataSource;", "Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyBannerQueryParams;", "Lsw/a$b;", "providesOneKeyLoyaltyBannerRepo", "(Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyBannerRemoteDataSource;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/insurtechProductCollection/InsurtechProductCollectionDataSource;", "", "Lgu/d$c;", "providesInsurtechProductCollectionRepo", "(Lcom/expedia/bookings/services/insurtechProductCollection/InsurtechProductCollectionDataSource;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/onekey/InlineNotificationOneIdentityDataSource;", "Lcom/expedia/bookings/data/oneidentity/InlineNotificationQueryParams;", "Lzf/a$b;", "providesOneIdentityBannerRepo", "(Lcom/expedia/bookings/services/onekey/InlineNotificationOneIdentityDataSource;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalRemoteDataSource;", "lastActivitySignalRemoteDataSource", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataParser;", "lastActivitySignalDataParser", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalOfflineDataSourceImpl;", "lastActivitySignalOfflineDataSource", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalRepo;", "providesLastActivitySignalRepo", "(Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalRemoteDataSource;Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataParser;Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalOfflineDataSourceImpl;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalRepo;", "Lcom/expedia/bookings/services/homeScreenHero/RecentSearchCarouselRemoteDataSource;", "Lcom/expedia/bookings/data/sdui/trips/RecentSearchesCarouselDataParser;", "recentSearchesCarouselDataParser", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "providesRecentSearchCarouselRepo", "(Lcom/expedia/bookings/services/homeScreenHero/RecentSearchCarouselRemoteDataSource;Lcom/expedia/bookings/data/sdui/trips/RecentSearchesCarouselDataParser;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/trips/DeleteRecentSearchDataSource;", "deleteRecentSearchDataSource", "Lcom/expedia/bookings/services/trips/DeleteRecentSearchRepo;", "providesDeleteRecentSearchRepo", "(Lcom/expedia/bookings/services/trips/DeleteRecentSearchDataSource;)Lcom/expedia/bookings/services/trips/DeleteRecentSearchRepo;", "Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutDataSource;", "abandonedCheckoutDataSource", "Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutRepo;", "providesAbandonedCheckoutDataParserRepo", "(Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutDataSource;)Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutRepo;", "Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutPriceDetailsDataSource;", "abandonedCheckoutPriceDetailsDataSource", "Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutPriceDetailsRepo;", "providesAbandonedCheckoutPriceDetailRepo", "(Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutPriceDetailsDataSource;)Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutPriceDetailsRepo;", "Lcom/expedia/bookings/services/abandonedCheckout/PrepareCheckoutDataSource;", "prepareCheckoutDataSource", "Lcom/expedia/bookings/services/abandonedCheckout/PrepareCheckoutRepo;", "providesPrepareCheckoutMutationRepo", "(Lcom/expedia/bookings/services/abandonedCheckout/PrepareCheckoutDataSource;)Lcom/expedia/bookings/services/abandonedCheckout/PrepareCheckoutRepo;", "Lcom/expedia/bookings/services/mojo/MojoRemoteDataSource;", "Lcom/expedia/bookings/storefront/mojo/MojoQueryDataParser;", "mojoQueryDataParser", "Lcom/expedia/bookings/services/mojo/MojoParams;", "Lcom/expedia/bookings/storefront/mojo/SDUIMojoData;", "providesMojoDataRepo", "(Lcom/expedia/bookings/services/mojo/MojoRemoteDataSource;Lcom/expedia/bookings/storefront/mojo/MojoQueryDataParser;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/graphql/ContextInputProvider;", "Lcom/expedia/bookings/storefront/mojo/mojofactory/SDUIMojoDataFactory;", "mojoFactory", "Lcom/expedia/bookings/androidcommon/cookiemanagement/util/ABOVCookieUtil;", "abovCookieUtil", "Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;", "serverXDebugTraceController", "Lcom/expedia/bookings/aerofoil/AerofoilApi;", "aerofoilApi", "Lcom/expedia/bookings/aerofoil/AerofoilRepo;", "providesAerofoilDataRepo", "(Lcom/expedia/bookings/graphql/ContextInputProvider;Lcom/expedia/bookings/storefront/mojo/mojofactory/SDUIMojoDataFactory;Lcom/expedia/bookings/androidcommon/cookiemanagement/util/ABOVCookieUtil;Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;Lcom/expedia/bookings/aerofoil/AerofoilApi;)Lcom/expedia/bookings/aerofoil/AerofoilRepo;", "Lcom/expedia/bookings/services/personalizedoffers/PersonalizedOffersRemoteDataSource;", "Lcom/expedia/bookings/services/personalizedoffers/PersonalizedOffersRecommendationRecommendationsQueryParams;", "Liw/a$b;", "providesPersonalizedOffersRecommendationRepo", "(Lcom/expedia/bookings/services/personalizedoffers/PersonalizedOffersRemoteDataSource;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/categoricalrecommendations/CategoricalRecommendationsRemoteDataSource;", "Lcom/expedia/bookings/services/categoricalrecommendations/CategoricalRecommendationsQueryParams;", "Lfo/a$e;", "providesCategoricalRecommendationsRepo", "(Lcom/expedia/bookings/services/categoricalrecommendations/CategoricalRecommendationsRemoteDataSource;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/lxactivityrecommendations/LxActivityRecommendationsRemoteDataSource;", "Lcom/expedia/bookings/services/lxactivityrecommendations/LxActivityRecommendationsQueryParams;", "Lfo/d$b;", "providesLxActivityRecommendationRepo", "(Lcom/expedia/bookings/services/lxactivityrecommendations/LxActivityRecommendationsRemoteDataSource;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/collections/FlightsCollectionsRemoteDataSource;", "Lcom/expedia/bookings/services/collections/FlightsCollectionsQueryParams;", "Lbu/b$e;", "providesFlightsCollectionsRepo", "(Lcom/expedia/bookings/services/collections/FlightsCollectionsRemoteDataSource;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/destination/DestinationTravelGuideRemoteDataSource;", "Lcom/expedia/bookings/services/destination/DestinationTravelGuideQueryParams;", "Lwm/i$j;", "destinationTravelGuideRepo", "(Lcom/expedia/bookings/services/destination/DestinationTravelGuideRemoteDataSource;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/destination/DestinationCollectionsRemoteDataSource;", "Lmd0/qo3;", "Lln/a$h;", "destinationTravelCollectionsRepo", "(Lcom/expedia/bookings/services/destination/DestinationCollectionsRemoteDataSource;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "providesDestinationTravelGuideRepo", "Lcom/expedia/bookings/services/destination/WishlistEntryPointRemoteDataSource;", "Lmd0/l45;", "Ldn/v4;", "providesWishlistEntryPointRepo", "(Lcom/expedia/bookings/services/destination/WishlistEntryPointRemoteDataSource;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/reviewcollection/TripReviewCollectionRemoteDataSource;", "Lcom/expedia/bookings/services/reviewcollection/TripReviewCollectionParams;", "Ld00/e$h;", "provideTripReviewCollectionRepo", "(Lcom/expedia/bookings/services/reviewcollection/TripReviewCollectionRemoteDataSource;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/chatbot/ChatBotRemoteDataSource;", "Lmd0/oz;", "Lwl/a$b;", "provideChatbotRefreshableRepo", "(Lcom/expedia/bookings/services/chatbot/ChatBotRemoteDataSource;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lkotlin/jvm/JvmSuppressWildcards;", "impl", "Lcom/expedia/bookings/services/repo/EGResultRepo;", "providesMerchEGResultRepo", "(Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;)Lcom/expedia/bookings/services/repo/EGResultRepo;", "Lcom/expedia/bookings/services/travelgraph/TravelGraphRepoImpl;", "Lcom/expedia/bookings/services/travelgraph/TravelGraphRepo;", "provideTravelGraphRepo", "(Lcom/expedia/bookings/services/travelgraph/TravelGraphRepoImpl;)Lcom/expedia/bookings/services/travelgraph/TravelGraphRepo;", "Lcom/expedia/bookings/repo/SearchHistoryRepoImpl;", "Lcom/expedia/bookings/repo/SearchHistoryRepo;", "provideSearchHistoryRepo", "(Lcom/expedia/bookings/repo/SearchHistoryRepoImpl;)Lcom/expedia/bookings/repo/SearchHistoryRepo;", "Lcom/expedia/bookings/services/tripplanning/TravelGuideService;", "service", "Lcom/expedia/bookings/services/graphql/IContextInputProvider;", "Lcom/expedia/bookings/repo/TravelGuideRepo;", "provideTravelGuideRepo", "(Lcom/expedia/bookings/services/tripplanning/TravelGuideService;Lcom/expedia/bookings/services/graphql/IContextInputProvider;)Lcom/expedia/bookings/repo/TravelGuideRepo;", "Lcom/expedia/bookings/services/CustomerSpinnerService;", "customerSpinnerService", "Lcom/expedia/bookings/repo/CouponActiveStateRepo;", "provideCouponActiveStateRepo", "(Lcom/expedia/bookings/services/CustomerSpinnerService;Lcom/expedia/bookings/platformfeatures/user/UserState;)Lcom/expedia/bookings/repo/CouponActiveStateRepo;", "Lcom/expedia/bookings/datasource/PropertySearchRemoteDataSource;", "Lcom/expedia/bookings/repo/PropertySearchRepo;", "providePropertySearchRepo", "(Lcom/expedia/bookings/datasource/PropertySearchRemoteDataSource;Lcom/expedia/bookings/services/graphql/IContextInputProvider;)Lcom/expedia/bookings/repo/PropertySearchRepo;", "Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepoImpl;", "Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;", "provideTripsRepo", "(Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepoImpl;)Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;", "Lcom/expedia/bookings/services/SDUIInlineNotificationRepoImpl;", "Lcom/expedia/bookings/services/SDUIInlineNotificationRepo;", "provideInlineNotificationRepo", "(Lcom/expedia/bookings/services/SDUIInlineNotificationRepoImpl;)Lcom/expedia/bookings/services/SDUIInlineNotificationRepo;", "Lcom/expedia/bookings/services/chatbot/ChatBotRepoImpl;", "Lcom/expedia/bookings/services/chatbot/ChatBotRepo;", "provideChatBotRepo", "(Lcom/expedia/bookings/services/chatbot/ChatBotRepoImpl;)Lcom/expedia/bookings/services/chatbot/ChatBotRepo;", "Lcom/expedia/bookings/services/trips/RecentSearchNetworkDataSourceImpl;", "Lcom/expedia/bookings/data/sdui/trips/RecentSearchesQueryParser;", "parser", "Lcom/expedia/bookings/services/trips/RecentSearchRepo;", "provideRecentSearchRepo", "(Lcom/expedia/bookings/services/trips/RecentSearchNetworkDataSourceImpl;Lcom/expedia/bookings/data/sdui/trips/RecentSearchesQueryParser;)Lcom/expedia/bookings/services/trips/RecentSearchRepo;", "Lcom/expedia/bookings/services/recentlyViewed/RecentlyViewedV2RemoteDataSource;", "Lcom/expedia/bookings/services/recentlyViewed/RecentlyViewedV2Params;", "Lfo/c$b;", "providesRecentlyViewedV2Repo", "(Lcom/expedia/bookings/services/recentlyViewed/RecentlyViewedV2RemoteDataSource;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/trips/SavedUpcomingTripRemoteDataSource;", "remoteDaraSource", "Lo30/f$h;", "provideSavedUpcomingRepo", "(Lcom/expedia/bookings/services/trips/SavedUpcomingTripRemoteDataSource;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/couponcredits/CouponAndCreditsRemoteDataSourceImpl;", "remoteDateSource", "Lcom/expedia/bookings/services/EGRepo;", "", "Lcom/expedia/bookings/data/couponcredits/SDUICouponAndCredits;", "providesCouponAndCreditsRepo", "(Lcom/expedia/bookings/services/couponcredits/CouponAndCreditsRemoteDataSourceImpl;)Lcom/expedia/bookings/services/EGRepo;", "Lcom/expedia/bookings/template/TemplateOfflineDataSourceImpl;", "offlineDataSource", "Lcom/expedia/bookings/services/template/TemplateRemoteDataSourceImpl;", "Lcom/expedia/bookings/services/template/TemplateRepo;", "providesTemplateRepo", "(Lcom/expedia/bookings/template/TemplateOfflineDataSourceImpl;Lcom/expedia/bookings/services/template/TemplateRemoteDataSourceImpl;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)Lcom/expedia/bookings/services/template/TemplateRepo;", "Lcom/expedia/bookings/services/template/TemplateRemoteDataSource;", "", "timeout", "provideTripsTemplateRepo", "(Lcom/expedia/bookings/template/TemplateOfflineDataSourceImpl;Lcom/expedia/bookings/services/template/TemplateRemoteDataSource;JLcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)Lcom/expedia/bookings/services/template/TemplateRepo;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "provideTripsTemplateRepoRateLimiterTimeout", "(Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)J", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "apolloClient", "Lcom/expedia/bookings/utils/IRAFGraphqlServiceRepo;", "provideRAFGraphqlServiceRepo", "(Lcom/expedia/bookings/services/graphql/GraphqlClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/bookings/utils/IRAFGraphqlServiceRepo;", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "persistenceProvider", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "Lcom/expedia/bookings/privacy/gdpr/consent/GdprConsentRepo;", "provideGdprConsentRepo", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;Lcom/expedia/bookings/utils/DateTimeSource;)Lcom/expedia/bookings/privacy/gdpr/consent/GdprConsentRepo;", "Lcom/expedia/bookings/itin/tripstore/utils/TripSyncManager;", "Lcom/expedia/bookings/itin/tripstore/utils/ITripSyncManager;", "provideTripSyncManager", "(Lcom/expedia/bookings/itin/tripstore/utils/TripSyncManager;)Lcom/expedia/bookings/itin/tripstore/utils/ITripSyncManager;", "Lcom/expedia/bookings/androidcommon/itin/ItinSource;", "jsonToItinUtil", "tripSyncManager", "Lcom/expedia/bookings/itin/helpers/FindTripFolderHelper;", "findTripFolderHelper", "Lcom/expedia/bookings/itin/tripstore/ItinSyncUtil;", "provideItinSyncUtil", "(Lcom/expedia/bookings/androidcommon/itin/ItinSource;Lcom/expedia/bookings/itin/tripstore/utils/ITripSyncManager;Lcom/expedia/bookings/itin/helpers/FindTripFolderHelper;)Lcom/expedia/bookings/itin/tripstore/ItinSyncUtil;", "Lcom/expedia/bookings/androidcommon/itin/FetchTripSource;", "provideFetchTripSource", "(Lcom/expedia/bookings/itin/tripstore/utils/TripSyncManager;)Lcom/expedia/bookings/androidcommon/itin/FetchTripSource;", "Lcom/expedia/profile/WarmStartNameRemoteDataSourceImpl;", "Lcom/expedia/profile/WarmStartNameQueryParams;", "Lwb/k0$e;", "loyaltyAccountSummaryRepo", "(Lcom/expedia/profile/WarmStartNameRemoteDataSourceImpl;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/geolocation/GeoLocationRemoteDataSourceImpl;", "Lcom/expedia/bookings/services/geolocation/GeoLocationQueryParams;", "Lwm/n$c;", "geoLocationRepo", "(Lcom/expedia/bookings/services/geolocation/GeoLocationRemoteDataSourceImpl;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/engagement/service/SweepstakesBannerRemoteDataSourceImpl;", "Ljl/c$d;", "providesSweepstakesBannerRepo", "(Lcom/expedia/bookings/engagement/service/SweepstakesBannerRemoteDataSourceImpl;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/dealdiscovery/domain/DealDiscoveryEntryRemoteDataSourceImpl;", "Lme/a$b;", "providesDealsEntryPointRepo", "(Lcom/expedia/dealdiscovery/domain/DealDiscoveryEntryRemoteDataSourceImpl;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyC2CRepoImpl;", "Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyC2CRepo;", "provideOneKeyLoyaltyC2CRepo", "(Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyC2CRepoImpl;)Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyC2CRepo;", "Lcom/expedia/bookings/nextclick/PropertyTypesOffersRepoImpl;", "Lcom/expedia/bookings/nextclick/PropertyTypesOffersRepo;", "providePropertyTypesOffersRepo", "(Lcom/expedia/bookings/nextclick/PropertyTypesOffersRepoImpl;)Lcom/expedia/bookings/nextclick/PropertyTypesOffersRepo;", "Lcom/expedia/bookings/services/destination/TripCostEstimatorRemoteDataSource;", "Lcom/expedia/bookings/services/destination/TripCostEstimatorQueryParams;", "Lwm/j$d;", "providesTripCostEstimatorRepo", "(Lcom/expedia/bookings/services/destination/TripCostEstimatorRemoteDataSource;)Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RepoModule {
    public static final int $stable = 0;

    @NotNull
    public static final RepoModule INSTANCE = new RepoModule();

    private RepoModule() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CategoricalRecommendationsModuleQuery.Data providesCategoricalRecommendationsRepo$lambda$1(CategoricalRecommendationsModuleQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return data;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DealsEntryPointQuery.Data providesDealsEntryPointRepo$lambda$4(DealsEntryPointQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return data;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InsurtechProductCollectionQuery.Data providesInsurtechProductCollectionRepo$lambda$0(InsurtechProductCollectionQuery.Data it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DiscoveryRecommendationsModuleQuery.Data providesLxActivityRecommendationRepo$lambda$2(DiscoveryRecommendationsModuleQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return data;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SweepstakesBannerQuery.Data providesSweepstakesBannerRepo$lambda$3(SweepstakesBannerQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return data;
    }

    @NotNull
    public final RefreshableEGResultRepo<qo3, TravelShopCollectionsQuery.Data> destinationTravelCollectionsRepo(@NotNull DestinationCollectionsRemoteDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        EGCacheDataSource eGCacheDataSource = new EGCacheDataSource();
        RateLimiterImpl rateLimiterImpl = new RateLimiterImpl(TimeUnit.MINUTES.toMillis(5L));
        return new GraphSourceRepo(C84060e1.m264495b(), eGCacheDataSource, remoteDataSource, new DestinationCollectionsDataParser(), rateLimiterImpl);
    }

    @NotNull
    public final RefreshableEGResultRepo<DestinationTravelGuideQueryParams, DestinationTravelGuideRecommendationQuery.Data> destinationTravelGuideRepo(@NotNull DestinationTravelGuideRemoteDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        EGCacheDataSource eGCacheDataSource = new EGCacheDataSource();
        RateLimiterImpl rateLimiterImpl = new RateLimiterImpl(TimeUnit.MINUTES.toMillis(5L));
        return new GraphSourceRepo(C84060e1.m264495b(), eGCacheDataSource, remoteDataSource, new DestinationTravelGuideDataParser(), rateLimiterImpl);
    }

    @NotNull
    public final RefreshableEGResultRepo<GeoLocationQueryParams, GeoLocationQuery.Data> geoLocationRepo(@NotNull GeoLocationRemoteDataSourceImpl remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        EGCacheDataSource eGCacheDataSource = new EGCacheDataSource();
        RateLimiterImpl rateLimiterImpl = new RateLimiterImpl(TimeUnit.MINUTES.toMillis(5L));
        return new GraphSourceRepo(C84060e1.m264495b(), eGCacheDataSource, remoteDataSource, new GeoLocationDataParser(), rateLimiterImpl);
    }

    @NotNull
    public final RefreshableEGResultRepo<WarmStartNameQueryParams, LoyaltyAccountSummaryQuery.LoyaltyAccountSummary> loyaltyAccountSummaryRepo(@NotNull WarmStartNameRemoteDataSourceImpl remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        EGCacheDataSource eGCacheDataSource = new EGCacheDataSource();
        RateLimiterImpl rateLimiterImpl = new RateLimiterImpl(TimeUnit.MINUTES.toMillis(5L));
        return new GraphSourceRepo(C84060e1.m264495b(), eGCacheDataSource, remoteDataSource, new LoyaltyAccountSummaryDataParser(), rateLimiterImpl);
    }

    @NotNull
    public final ChatBotRepo provideChatBotRepo(@NotNull ChatBotRepoImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final RefreshableEGResultRepo<List<ChatbotIntentValueInput>, ChatbotConfigQuery.ChatbotConfig> provideChatbotRefreshableRepo(@NotNull ChatBotRemoteDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        return new GraphSourceRepo(C84060e1.m264495b(), new EGCacheDataSource(), remoteDataSource, new ChatBotConfigDataParser(), null);
    }

    @NotNull
    public final CouponActiveStateRepo provideCouponActiveStateRepo(@NotNull CustomerSpinnerService customerSpinnerService, @NotNull UserState userState) {
        Intrinsics.checkNotNullParameter(customerSpinnerService, "customerSpinnerService");
        Intrinsics.checkNotNullParameter(userState, "userState");
        return new CouponActiveStateRepoImpl(customerSpinnerService, userState);
    }

    @NotNull
    public final FetchTripSource provideFetchTripSource(@NotNull TripSyncManager impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final GdprConsentRepo provideGdprConsentRepo(@NotNull PersistenceProvider persistenceProvider, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        return new GdprConsentRepoImpl(persistenceProvider, dateTimeSource);
    }

    @NotNull
    public final SDUIInlineNotificationRepo provideInlineNotificationRepo(@NotNull SDUIInlineNotificationRepoImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ItinSyncUtil provideItinSyncUtil(@NotNull ItinSource jsonToItinUtil, @NotNull ITripSyncManager tripSyncManager, @NotNull FindTripFolderHelper findTripFolderHelper) {
        Intrinsics.checkNotNullParameter(jsonToItinUtil, "jsonToItinUtil");
        Intrinsics.checkNotNullParameter(tripSyncManager, "tripSyncManager");
        Intrinsics.checkNotNullParameter(findTripFolderHelper, "findTripFolderHelper");
        return new ItinSyncUtilImpl(jsonToItinUtil, tripSyncManager, findTripFolderHelper);
    }

    @NotNull
    public final LXRepo provideLxRepo(@NotNull LXRemoteDataSource lxRemoteDataSource, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(lxRemoteDataSource, "lxRemoteDataSource");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        return new LXRepoImpl(new RateLimiterImpl(TimeUnit.MINUTES.toMillis(1L)), lxRemoteDataSource, contextInputProvider);
    }

    @NotNull
    public final OneKeyLoyaltyC2CRepo provideOneKeyLoyaltyC2CRepo(@NotNull OneKeyLoyaltyC2CRepoImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final PriceInsightRepo providePriceInsightRepo(@NotNull PriceInsightSpinnerService priceInsightSpinnerService, @NotNull UserState userState) {
        Intrinsics.checkNotNullParameter(priceInsightSpinnerService, "priceInsightSpinnerService");
        Intrinsics.checkNotNullParameter(userState, "userState");
        return new PriceInsightRepoImpl(priceInsightSpinnerService, userState);
    }

    @NotNull
    public final PropertySearchRepo providePropertySearchRepo(@NotNull PropertySearchRemoteDataSource remoteDataSource, @NotNull IContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        return new PropertySearchRepoImpl(remoteDataSource, contextInputProvider, new RateLimiterImpl(TimeUnit.MINUTES.toMillis(1L)));
    }

    @NotNull
    public final PropertyTypesOffersRepo providePropertyTypesOffersRepo(@NotNull PropertyTypesOffersRepoImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final IRAFGraphqlServiceRepo provideRAFGraphqlServiceRepo(@NotNull GraphqlClient apolloClient, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        return new RAFGraphqlServiceRepo(apolloClient, contextInputProvider);
    }

    @NotNull
    public final RecentSearchRepo provideRecentSearchRepo(@NotNull RecentSearchNetworkDataSourceImpl remoteDataSource, @NotNull RecentSearchesQueryParser parser) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(parser, "parser");
        return new RecentSearchRepoImpl(C84060e1.m264495b(), remoteDataSource, new EGCacheDataSource(), parser);
    }

    @NotNull
    public final RefreshableEGResultRepo<Unit, SavedUpcomingTripCarouselQuery.TripsCollection> provideSavedUpcomingRepo(@NotNull SavedUpcomingTripRemoteDataSource remoteDaraSource) {
        Intrinsics.checkNotNullParameter(remoteDaraSource, "remoteDaraSource");
        return new GraphSourceRepo(C84060e1.m264495b(), new EGCacheDataSource(), remoteDaraSource, new SavedUpcomingTripDataParser(), null, 16, null);
    }

    @NotNull
    public final SearchHistoryRepo provideSearchHistoryRepo(@NotNull SearchHistoryRepoImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final SearchSuggestionRepository provideSearchSuggestionRepository(@NotNull SearchSuggestionDataSource searchSuggestionDataSource, @NotNull GooglePlacesDataSource googlePlacesDataSource) {
        Intrinsics.checkNotNullParameter(searchSuggestionDataSource, "searchSuggestionDataSource");
        Intrinsics.checkNotNullParameter(googlePlacesDataSource, "googlePlacesDataSource");
        return new SearchSuggestionRepositoryImpl(searchSuggestionDataSource, googlePlacesDataSource);
    }

    @NotNull
    public final TravelGraphRepo provideTravelGraphRepo(@NotNull TravelGraphRepoImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final TravelGuideRepo provideTravelGuideRepo(@NotNull TravelGuideService service, @NotNull IContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        return new TravelGuideRepoImpl(service, new RateLimiterImpl(TimeUnit.MINUTES.toMillis(1L)), contextInputProvider);
    }

    @NotNull
    public final RefreshableEGResultRepo<TripReviewCollectionParams, TripsReviewCollectionQuery.TripsReviewCollection> provideTripReviewCollectionRepo(@NotNull TripReviewCollectionRemoteDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        EGCacheDataSource eGCacheDataSource = new EGCacheDataSource();
        RateLimiterImpl rateLimiterImpl = new RateLimiterImpl(TimeUnit.SECONDS.toMillis(5L));
        return new GraphSourceRepo(C84060e1.m264495b(), eGCacheDataSource, remoteDataSource, new TripReviewCollectionDataParser(), rateLimiterImpl);
    }

    @NotNull
    public final ITripSyncManager provideTripSyncManager(@NotNull TripSyncManager impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final SDUITripsViewRepo provideTripsRepo(@NotNull SDUITripsViewRepoImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final TemplateRepo provideTripsTemplateRepo(@NotNull TemplateOfflineDataSourceImpl offlineDataSource, @NotNull TemplateRemoteDataSource remoteDataSource, long timeout, @NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(offlineDataSource, "offlineDataSource");
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        return new TemplateRepoImpl(C84060e1.m264495b(), offlineDataSource, remoteDataSource, new RateLimiterImpl(timeout), systemEventLogger);
    }

    public final long provideTripsTemplateRepoRateLimiterTimeout(@NotNull BuildConfigProvider buildConfigProvider) {
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        return TimeUnit.MINUTES.toMillis(buildConfigProvider.getIsDebug() ? 1L : 15L);
    }

    @NotNull
    public final AbandonedCheckoutRepo providesAbandonedCheckoutDataParserRepo(@NotNull AbandonedCheckoutDataSource abandonedCheckoutDataSource) {
        Intrinsics.checkNotNullParameter(abandonedCheckoutDataSource, "abandonedCheckoutDataSource");
        return new AbandonedCheckoutRepoImpl(C84060e1.m264495b(), new EGCacheDataSource(), abandonedCheckoutDataSource, null);
    }

    @NotNull
    public final AbandonedCheckoutPriceDetailsRepo providesAbandonedCheckoutPriceDetailRepo(@NotNull AbandonedCheckoutPriceDetailsDataSource abandonedCheckoutPriceDetailsDataSource) {
        Intrinsics.checkNotNullParameter(abandonedCheckoutPriceDetailsDataSource, "abandonedCheckoutPriceDetailsDataSource");
        return new AbandonedCheckoutPriceDetailsRepoImpl(C84060e1.m264495b(), new EGCacheDataSource(), abandonedCheckoutPriceDetailsDataSource, new RateLimiterImpl(TimeUnit.MINUTES.toMillis(5L)));
    }

    @NotNull
    public final AerofoilRepo providesAerofoilDataRepo(@NotNull ContextInputProvider contextInputProvider, @NotNull SDUIMojoDataFactory mojoFactory, @NotNull ABOVCookieUtil abovCookieUtil, @NotNull ServerXDebugTraceController serverXDebugTraceController, @NotNull AerofoilApi aerofoilApi) {
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(mojoFactory, "mojoFactory");
        Intrinsics.checkNotNullParameter(abovCookieUtil, "abovCookieUtil");
        Intrinsics.checkNotNullParameter(serverXDebugTraceController, "serverXDebugTraceController");
        Intrinsics.checkNotNullParameter(aerofoilApi, "aerofoilApi");
        return new AerofoilRepoImpl(new EGCacheDataSource(), new AerofoilRemoteDataSource(aerofoilApi, contextInputProvider, abovCookieUtil, serverXDebugTraceController), C84060e1.m264495b(), mojoFactory);
    }

    @NotNull
    public final RefreshableEGResultRepo<CategoricalRecommendationsQueryParams, CategoricalRecommendationsModuleQuery.Data> providesCategoricalRecommendationsRepo(@NotNull CategoricalRecommendationsRemoteDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        EGCacheDataSource eGCacheDataSource = new EGCacheDataSource();
        RateLimiterImpl rateLimiterImpl = new RateLimiterImpl(TimeUnit.MINUTES.toMillis(5L));
        return new GraphSourceRepo(C84060e1.m264495b(), eGCacheDataSource, remoteDataSource, new GraphDataParser() { // from class: com.expedia.bookings.dagger.t
            @Override // com.expedia.bookings.services.repo.GraphDataParser
            public final Object parse(InterfaceC46502u0.a aVar) {
                return RepoModule.providesCategoricalRecommendationsRepo$lambda$1((CategoricalRecommendationsModuleQuery.Data) aVar);
            }
        }, rateLimiterImpl);
    }

    @NotNull
    public final EGRepo<String, SDUICouponAndCredits> providesCouponAndCreditsRepo(@NotNull CouponAndCreditsRemoteDataSourceImpl remoteDateSource) {
        Intrinsics.checkNotNullParameter(remoteDateSource, "remoteDateSource");
        return new CouponAndCreditsRepo(remoteDateSource, new SessionCacheDataSource(), C84060e1.m264495b(), new RateLimiterImpl(TimeUnit.MINUTES.toMillis(15L)), SDUICouponAndCreditsFactoryImpl.INSTANCE);
    }

    @NotNull
    public final RefreshableEGResultRepo<Unit, DealsEntryPointQuery.Data> providesDealsEntryPointRepo(@NotNull DealDiscoveryEntryRemoteDataSourceImpl remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        EGCacheDataSource eGCacheDataSource = new EGCacheDataSource();
        RateLimiterImpl rateLimiterImpl = new RateLimiterImpl(TimeUnit.MINUTES.toMillis(5L));
        return new GraphSourceRepo(C84060e1.m264495b(), eGCacheDataSource, remoteDataSource, new GraphDataParser() { // from class: com.expedia.bookings.dagger.v
            @Override // com.expedia.bookings.services.repo.GraphDataParser
            public final Object parse(InterfaceC46502u0.a aVar) {
                return RepoModule.providesDealsEntryPointRepo$lambda$4((DealsEntryPointQuery.Data) aVar);
            }
        }, rateLimiterImpl);
    }

    @NotNull
    public final DeleteRecentSearchRepo providesDeleteRecentSearchRepo(@NotNull DeleteRecentSearchDataSource deleteRecentSearchDataSource) {
        Intrinsics.checkNotNullParameter(deleteRecentSearchDataSource, "deleteRecentSearchDataSource");
        return new DeleteRecentSearchRepoImpl(C84060e1.m264495b(), new EGCacheDataSource(), deleteRecentSearchDataSource, null);
    }

    @NotNull
    public final RefreshableEGResultRepo<DestinationTravelGuideQueryParams, DestinationTravelGuideRecommendationQuery.Data> providesDestinationTravelGuideRepo(@NotNull DestinationTravelGuideRemoteDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        EGCacheDataSource eGCacheDataSource = new EGCacheDataSource();
        RateLimiterImpl rateLimiterImpl = new RateLimiterImpl(TimeUnit.MINUTES.toMillis(5L));
        return new GraphSourceRepo(C84060e1.m264495b(), eGCacheDataSource, remoteDataSource, new DestinationTravelGuideDataParser(), rateLimiterImpl);
    }

    @NotNull
    public final RefreshableEGResultRepo<FlightsCollectionsQueryParams, DiscoveryFlightCollectionQuery.Data> providesFlightsCollectionsRepo(@NotNull FlightsCollectionsRemoteDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        EGCacheDataSource eGCacheDataSource = new EGCacheDataSource();
        RateLimiterImpl rateLimiterImpl = new RateLimiterImpl(TimeUnit.MINUTES.toMillis(5L));
        return new GraphSourceRepo(C84060e1.m264495b(), eGCacheDataSource, remoteDataSource, new FlightsCollectionsDataParser(), rateLimiterImpl);
    }

    @NotNull
    public final RefreshableEGResultRepo<CollectionCarouselQueryParams, CollectionCarouselQuery.Data> providesIncentivesRepo(@NotNull IncentiveRemoteDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        EGCacheDataSource eGCacheDataSource = new EGCacheDataSource();
        RateLimiterImpl rateLimiterImpl = new RateLimiterImpl(TimeUnit.MINUTES.toMillis(5L));
        return new GraphSourceRepo(C84060e1.m264495b(), eGCacheDataSource, remoteDataSource, new IncentivesCollectionDataParser(), rateLimiterImpl);
    }

    @NotNull
    public final RefreshableEGResultRepo<Unit, InsurtechProductCollectionQuery.Data> providesInsurtechProductCollectionRepo(@NotNull InsurtechProductCollectionDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        EGCacheDataSource eGCacheDataSource = new EGCacheDataSource();
        RateLimiterImpl rateLimiterImpl = new RateLimiterImpl(TimeUnit.MINUTES.toMillis(5L));
        return new GraphSourceRepo(C84060e1.m264495b(), eGCacheDataSource, remoteDataSource, new GraphDataParser() { // from class: com.expedia.bookings.dagger.u
            @Override // com.expedia.bookings.services.repo.GraphDataParser
            public final Object parse(InterfaceC46502u0.a aVar) {
                return RepoModule.providesInsurtechProductCollectionRepo$lambda$0((InsurtechProductCollectionQuery.Data) aVar);
            }
        }, rateLimiterImpl);
    }

    @NotNull
    public final LastActivitySignalRepo providesLastActivitySignalRepo(@NotNull LastActivitySignalRemoteDataSource lastActivitySignalRemoteDataSource, @NotNull LastActivitySignalDataParser lastActivitySignalDataParser, @NotNull LastActivitySignalOfflineDataSourceImpl lastActivitySignalOfflineDataSource, @NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(lastActivitySignalRemoteDataSource, "lastActivitySignalRemoteDataSource");
        Intrinsics.checkNotNullParameter(lastActivitySignalDataParser, "lastActivitySignalDataParser");
        Intrinsics.checkNotNullParameter(lastActivitySignalOfflineDataSource, "lastActivitySignalOfflineDataSource");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        return new LastActivitySignalRepoImpl(C84060e1.m264495b(), lastActivitySignalDataParser, lastActivitySignalOfflineDataSource, lastActivitySignalRemoteDataSource, systemEventLogger);
    }

    @NotNull
    public final RefreshableEGResultRepo<LxActivityRecommendationsQueryParams, DiscoveryRecommendationsModuleQuery.Data> providesLxActivityRecommendationRepo(@NotNull LxActivityRecommendationsRemoteDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        EGCacheDataSource eGCacheDataSource = new EGCacheDataSource();
        RateLimiterImpl rateLimiterImpl = new RateLimiterImpl(TimeUnit.MINUTES.toMillis(5L));
        return new GraphSourceRepo(C84060e1.m264495b(), eGCacheDataSource, remoteDataSource, new GraphDataParser() { // from class: com.expedia.bookings.dagger.w
            @Override // com.expedia.bookings.services.repo.GraphDataParser
            public final Object parse(InterfaceC46502u0.a aVar) {
                return RepoModule.providesLxActivityRecommendationRepo$lambda$2((DiscoveryRecommendationsModuleQuery.Data) aVar);
            }
        }, rateLimiterImpl);
    }

    @NotNull
    public final EGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>> providesMerchEGResultRepo(@NotNull RefreshableEGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>> impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final RefreshableEGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>> providesMerchRepo(@NotNull MerchRemoteDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        EGCacheDataSource eGCacheDataSource = new EGCacheDataSource();
        RateLimiterImpl rateLimiterImpl = new RateLimiterImpl(TimeUnit.MINUTES.toMillis(5L));
        return new GraphSourceRepo(C84060e1.m264495b(), eGCacheDataSource, remoteDataSource, new CampaignRecommendationsDataParser(new MerchandisingCampaignFactoryImpl(null, 1, null)), rateLimiterImpl);
    }

    @NotNull
    public final RefreshableEGResultRepo<MojoParams, SDUIMojoData> providesMojoDataRepo(@NotNull MojoRemoteDataSource remoteDataSource, @NotNull MojoQueryDataParser mojoQueryDataParser) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(mojoQueryDataParser, "mojoQueryDataParser");
        return new GraphSourceRepo(C84060e1.m264495b(), new EGCacheDataSource(), remoteDataSource, mojoQueryDataParser, null);
    }

    @NotNull
    public final RefreshableEGResultRepo<InlineNotificationQueryParams, InlineNotificationQuery.Data> providesOneIdentityBannerRepo(@NotNull InlineNotificationOneIdentityDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        EGCacheDataSource eGCacheDataSource = new EGCacheDataSource();
        RateLimiterImpl rateLimiterImpl = new RateLimiterImpl(TimeUnit.MINUTES.toMillis(5L));
        return new GraphSourceRepo(C84060e1.m264495b(), eGCacheDataSource, remoteDataSource, new InlineNotificationOneIdentityDataParser(), rateLimiterImpl);
    }

    @NotNull
    public final RefreshableEGResultRepo<OneKeyLoyaltyBannerQueryParams, AndroidOneKeyLoyaltyBannerQuery.Data> providesOneKeyLoyaltyBannerRepo(@NotNull OneKeyLoyaltyBannerRemoteDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        EGCacheDataSource eGCacheDataSource = new EGCacheDataSource();
        RateLimiterImpl rateLimiterImpl = new RateLimiterImpl(TimeUnit.MINUTES.toMillis(5L));
        return new GraphSourceRepo(C84060e1.m264495b(), eGCacheDataSource, remoteDataSource, new OneKeyLoyaltyBannerDataParser(), rateLimiterImpl);
    }

    @NotNull
    public final RefreshableEGResultRepo<PersonalizedOffersRecommendationRecommendationsQueryParams, OffersRecommendationsModuleQuery.Data> providesPersonalizedOffersRecommendationRepo(@NotNull PersonalizedOffersRemoteDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        EGCacheDataSource eGCacheDataSource = new EGCacheDataSource();
        RateLimiterImpl rateLimiterImpl = new RateLimiterImpl(TimeUnit.MINUTES.toMillis(5L));
        return new GraphSourceRepo(C84060e1.m264495b(), eGCacheDataSource, remoteDataSource, new PersonalizedOffersRecommendationsDataParser(), rateLimiterImpl);
    }

    @NotNull
    public final PrepareCheckoutRepo providesPrepareCheckoutMutationRepo(@NotNull PrepareCheckoutDataSource prepareCheckoutDataSource) {
        Intrinsics.checkNotNullParameter(prepareCheckoutDataSource, "prepareCheckoutDataSource");
        return new PrepareCheckoutRepoImpl(C84060e1.m264495b(), new EGCacheDataSource(), prepareCheckoutDataSource, null);
    }

    @NotNull
    public final RefreshableEGResultRepo<Unit, SDUITripsRecentSearches> providesRecentSearchCarouselRepo(@NotNull RecentSearchCarouselRemoteDataSource remoteDataSource, @NotNull RecentSearchesCarouselDataParser recentSearchesCarouselDataParser) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(recentSearchesCarouselDataParser, "recentSearchesCarouselDataParser");
        return new GraphSourceRepo(C84060e1.m264495b(), new EGCacheDataSource(), remoteDataSource, recentSearchesCarouselDataParser, null);
    }

    @NotNull
    public final RefreshableEGResultRepo<RecentlyViewedV2Params, DiscoveryRecentActivityModuleQuery.Data> providesRecentlyViewedV2Repo(@NotNull RecentlyViewedV2RemoteDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        return new GraphSourceRepo(C84060e1.m264495b(), new EGCacheDataSource(), remoteDataSource, new RecentlyViewedV2DataParser(), null, 16, null);
    }

    @NotNull
    public final RefreshableEGResultRepo<Unit, SweepstakesBannerQuery.Data> providesSweepstakesBannerRepo(@NotNull SweepstakesBannerRemoteDataSourceImpl remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        EGCacheDataSource eGCacheDataSource = new EGCacheDataSource();
        RateLimiterImpl rateLimiterImpl = new RateLimiterImpl(TimeUnit.MINUTES.toMillis(5L));
        return new GraphSourceRepo(C84060e1.m264495b(), eGCacheDataSource, remoteDataSource, new GraphDataParser() { // from class: com.expedia.bookings.dagger.s
            @Override // com.expedia.bookings.services.repo.GraphDataParser
            public final Object parse(InterfaceC46502u0.a aVar) {
                return RepoModule.providesSweepstakesBannerRepo$lambda$3((SweepstakesBannerQuery.Data) aVar);
            }
        }, rateLimiterImpl);
    }

    @NotNull
    public final TemplateRepo providesTemplateRepo(@NotNull TemplateOfflineDataSourceImpl offlineDataSource, @NotNull TemplateRemoteDataSourceImpl remoteDataSource, @NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(offlineDataSource, "offlineDataSource");
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        return new TemplateRepoImpl(C84060e1.m264495b(), offlineDataSource, remoteDataSource, new RateLimiterImpl(TimeUnit.MINUTES.toMillis(15L)), systemEventLogger);
    }

    @NotNull
    public final RefreshableEGResultRepo<TripCostEstimatorQueryParams, DestinationTripCostEstimatorQuery.Data> providesTripCostEstimatorRepo(@NotNull TripCostEstimatorRemoteDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        EGCacheDataSource eGCacheDataSource = new EGCacheDataSource();
        RateLimiterImpl rateLimiterImpl = new RateLimiterImpl(TimeUnit.MINUTES.toMillis(5L));
        return new GraphSourceRepo(C84060e1.m264495b(), eGCacheDataSource, remoteDataSource, new TripCostEstimatorDataParser(), rateLimiterImpl);
    }

    @NotNull
    public final RefreshableEGResultRepo<l45, DestinationWishListResponse> providesWishlistEntryPointRepo(@NotNull WishlistEntryPointRemoteDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        EGCacheDataSource eGCacheDataSource = new EGCacheDataSource();
        RateLimiterImpl rateLimiterImpl = new RateLimiterImpl(TimeUnit.MINUTES.toMillis(5L));
        return new GraphSourceRepo(C84060e1.m264495b(), eGCacheDataSource, remoteDataSource, new WishlistEntryPointDataParser(), rateLimiterImpl);
    }
}
