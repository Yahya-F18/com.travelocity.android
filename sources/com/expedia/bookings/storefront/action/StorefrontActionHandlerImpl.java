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
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: StorefrontActionHandler.kt */
@Metadata(m122959d1 = {"\u0000²\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b1\b\u0007\u0018\u0000 \u0094\u00012\u00020\u0001:\u0002\u0094\u0001Bñ\u0002\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206\u0012\u0006\u00109\u001a\u000208\u0012\u0006\u0010;\u001a\u00020:\u0012\u0006\u0010=\u001a\u00020<\u0012\u0006\u0010?\u001a\u00020>\u0012\u0006\u0010A\u001a\u00020@\u0012\u0006\u0010C\u001a\u00020B\u0012\u0006\u0010E\u001a\u00020D\u0012\u0006\u0010G\u001a\u00020F\u0012\u0006\u0010I\u001a\u00020H\u0012\u0006\u0010K\u001a\u00020J\u0012\u0006\u0010M\u001a\u00020L\u0012\u0006\u0010O\u001a\u00020N\u0012\u0006\u0010Q\u001a\u00020P\u0012\u0006\u0010S\u001a\u00020R\u0012\u0006\u0010U\u001a\u00020T\u0012\u0006\u0010W\u001a\u00020V\u0012\u0006\u0010Y\u001a\u00020X\u0012\u0006\u0010[\u001a\u00020Z¢\u0006\u0004\b\\\u0010]J)\u0010e\u001a\u00020d2\u0006\u0010_\u001a\u00020^2\u0006\u0010a\u001a\u00020`2\b\u0010c\u001a\u0004\u0018\u00010bH\u0016¢\u0006\u0004\be\u0010fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010gR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010hR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010iR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010jR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010kR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010lR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010mR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010nR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010oR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010pR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010qR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010rR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010sR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010tR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010uR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010vR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010wR\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010xR\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010yR\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010zR\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010{R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010|R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010}R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010~R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u007fR\u0015\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b5\u0010\u0080\u0001R\u0015\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b7\u0010\u0081\u0001R\u0015\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b9\u0010\u0082\u0001R\u0015\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b;\u0010\u0083\u0001R\u0015\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b=\u0010\u0084\u0001R\u0015\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b?\u0010\u0085\u0001R\u0015\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bA\u0010\u0086\u0001R\u0015\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bC\u0010\u0087\u0001R\u0015\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bE\u0010\u0088\u0001R\u0015\u0010G\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bG\u0010\u0089\u0001R\u0015\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bI\u0010\u008a\u0001R\u0015\u0010K\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bK\u0010\u008b\u0001R\u0015\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bM\u0010\u008c\u0001R\u0015\u0010O\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bO\u0010\u008d\u0001R\u0015\u0010Q\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bQ\u0010\u008e\u0001R\u0015\u0010S\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bS\u0010\u008f\u0001R\u0015\u0010U\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bU\u0010\u0090\u0001R\u0015\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bW\u0010\u0091\u0001R\u0015\u0010Y\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bY\u0010\u0092\u0001R\u0015\u0010[\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b[\u0010\u0093\u0001¨\u0006\u0095\u0001"}, m122960d2 = {"Lcom/expedia/bookings/storefront/action/StorefrontActionHandlerImpl;", "Lcom/expedia/bookings/storefront/action/StorefrontActionHandler;", "Lcom/expedia/bookings/storefront/signin/NavigateToSignInActionHandler;", "navigateToSignInActionHandler", "Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavActionHandler;", "globalNavActionHandler", "Lcom/expedia/bookings/storefront/merch/MerchActionHandler;", "merchActionHandler", "Lcom/expedia/bookings/storefront/trips/NavigateToTripsScreenHandler;", "tripsActionHandler", "Lcom/expedia/bookings/storefront/action/StorefrontDeeplinkActionHandler;", "deepLinkActionHandler", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "webViewLauncher", "Lcom/expedia/bookings/launch/referral/FriendReferralLauncher;", "launcher", "Lcom/expedia/bookings/launch/referral/FriendReferralOmnitureTracking;", "friendReferralOmnitureTracking", "Lcom/expedia/bookings/storefront/priceinsight/NavigateToFlightsListingActionHandler;", "navigateToFlightsListingAction", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "mesoEventCollectorDataSource", "Lcom/expedia/bookings/storefront/priceinsight/PriceInsightActionHandler;", "priceInsightActionHandler", "Lcom/expedia/bookings/storefront/recommendations/OffersRecommendationAnalyticsActionHandler;", "offersRecommendationAnalyticsActionHandler", "Lcom/expedia/bookings/storefront/recommendations/OffersRecommendationInfoActionHandler;", "offersInfoActionHandler", "Lcom/expedia/bookings/tracking/PackagesCollectionCarouselAnalyticsActionHandler;", "packagesCollectionCarouselAnalyticsActionHandler", "Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationAnalyticsActionHandler;", "destinationRecommendationAnalyticsActionHandler", "Lcom/expedia/bookings/storefront/categoricalrecommendations/CategoricalRecommendationsAnalyticsActionHandler;", "categoricalRecommendationsAnalyticsActionHandler", "Lcom/expedia/bookings/storefront/collections/CollectionsAnalyticsActionHandler;", "collectionsAnalyticsActionHandler", "Lcom/expedia/bookings/tracking/FlightsCollectionCarouselAnalyticsActionHandler;", "flightsCollectionCarouselAnalyticsActionHandler", "Lcom/expedia/bookings/storefront/action/StorefrontImpressionActionHandler;", "impressionAction", "Lcom/expedia/bookings/storefront/loyalty/OneKeyLoyaltyBannerActionHandler;", "oneKeyLoyaltyBannerActionHandler", "Lcom/expedia/bookings/storefront/insurtech/InsurtechPostPurchaseActionHandler;", "insurtechPostPurchaseActionHandler", "Lcom/expedia/bookings/storefront/managedbanner/ManagedBannerActionHandler;", "managedBannerActionHandler", "Lcom/expedia/bookings/launch/reward/LaunchRewardTracking;", "launchRewardTracking", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "hotelLauncher", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFromUtils", "Lcom/expedia/search/utils/SearchFormParamsManager;", "searchFormParamsManager", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/NavigateToChatGptActionHandler;", "navigateToChatGptActionHandler", "Lcom/expedia/bookings/profile/NavigateToProfileActionHandler;", "navigateToProfileActionHandler", "Lcom/expedia/bookings/launch/warmstartname/WarmStartNameTracking;", "warmStartNameTracking", "Lcom/expedia/bookings/launch/recentsearches/RecentSearchesCarouselActionHandler;", "recentSearchesCarouselActionHandler", "Lcom/expedia/bookings/stories/StoriesActionHandler;", "storiesActionHandler", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "logger", "Lcom/expedia/bookings/engagement/home/TravelTriviaActionHandler;", "travelTriviaActionHandler", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "navUtils", "Lcom/expedia/bookings/storefront/sponsoredcontent/SponsoredContentClickActionHandler;", "sponsoredContentClickActionHandler", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "analyticsLogger", "Lcom/expedia/bookings/utils/navigation/PackageNavUtils;", "packageNavUtils", "Lcom/expedia/bookings/utils/navigation/FlightNavUtils;", "flightNavUtils", "Lcom/expedia/bookings/utils/navigation/CarNavUtils;", "carNavUtils", "Lcom/expedia/bookings/utils/navigation/LXNavUtils;", "lxNavUtils", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lih3/b;", "carsDeepLinkParser", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/storefront/signin/NavigateToSignInActionHandler;Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavActionHandler;Lcom/expedia/bookings/storefront/merch/MerchActionHandler;Lcom/expedia/bookings/storefront/trips/NavigateToTripsScreenHandler;Lcom/expedia/bookings/storefront/action/StorefrontDeeplinkActionHandler;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Lcom/expedia/bookings/launch/referral/FriendReferralLauncher;Lcom/expedia/bookings/launch/referral/FriendReferralOmnitureTracking;Lcom/expedia/bookings/storefront/priceinsight/NavigateToFlightsListingActionHandler;Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;Lcom/expedia/bookings/storefront/priceinsight/PriceInsightActionHandler;Lcom/expedia/bookings/storefront/recommendations/OffersRecommendationAnalyticsActionHandler;Lcom/expedia/bookings/storefront/recommendations/OffersRecommendationInfoActionHandler;Lcom/expedia/bookings/tracking/PackagesCollectionCarouselAnalyticsActionHandler;Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationAnalyticsActionHandler;Lcom/expedia/bookings/storefront/categoricalrecommendations/CategoricalRecommendationsAnalyticsActionHandler;Lcom/expedia/bookings/storefront/collections/CollectionsAnalyticsActionHandler;Lcom/expedia/bookings/tracking/FlightsCollectionCarouselAnalyticsActionHandler;Lcom/expedia/bookings/storefront/action/StorefrontImpressionActionHandler;Lcom/expedia/bookings/storefront/loyalty/OneKeyLoyaltyBannerActionHandler;Lcom/expedia/bookings/storefront/insurtech/InsurtechPostPurchaseActionHandler;Lcom/expedia/bookings/storefront/managedbanner/ManagedBannerActionHandler;Lcom/expedia/bookings/launch/reward/LaunchRewardTracking;Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;Lcom/expedia/search/utils/SearchFormHelper;Lcom/expedia/search/utils/SearchFormParamsManager;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/NavigateToChatGptActionHandler;Lcom/expedia/bookings/profile/NavigateToProfileActionHandler;Lcom/expedia/bookings/launch/warmstartname/WarmStartNameTracking;Lcom/expedia/bookings/launch/recentsearches/RecentSearchesCarouselActionHandler;Lcom/expedia/bookings/stories/StoriesActionHandler;Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;Lcom/expedia/bookings/engagement/home/TravelTriviaActionHandler;Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;Lcom/expedia/bookings/storefront/sponsoredcontent/SponsoredContentClickActionHandler;Lcom/expedia/bookings/analytics/AnalyticsLogger;Lcom/expedia/bookings/utils/navigation/PackageNavUtils;Lcom/expedia/bookings/utils/navigation/FlightNavUtils;Lcom/expedia/bookings/utils/navigation/CarNavUtils;Lcom/expedia/bookings/utils/navigation/LXNavUtils;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lih3/b;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "action", "Landroid/content/Context;", "context", "Li7/p;", "navController", "", "handleAction", "(Lcom/expedia/bookings/androidcommon/action/StorefrontAction;Landroid/content/Context;Li7/p;)V", "Lcom/expedia/bookings/storefront/signin/NavigateToSignInActionHandler;", "Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavActionHandler;", "Lcom/expedia/bookings/storefront/merch/MerchActionHandler;", "Lcom/expedia/bookings/storefront/trips/NavigateToTripsScreenHandler;", "Lcom/expedia/bookings/storefront/action/StorefrontDeeplinkActionHandler;", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "Lcom/expedia/bookings/launch/referral/FriendReferralLauncher;", "Lcom/expedia/bookings/launch/referral/FriendReferralOmnitureTracking;", "Lcom/expedia/bookings/storefront/priceinsight/NavigateToFlightsListingActionHandler;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "Lcom/expedia/bookings/storefront/priceinsight/PriceInsightActionHandler;", "Lcom/expedia/bookings/storefront/recommendations/OffersRecommendationAnalyticsActionHandler;", "Lcom/expedia/bookings/storefront/recommendations/OffersRecommendationInfoActionHandler;", "Lcom/expedia/bookings/tracking/PackagesCollectionCarouselAnalyticsActionHandler;", "Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationAnalyticsActionHandler;", "Lcom/expedia/bookings/storefront/categoricalrecommendations/CategoricalRecommendationsAnalyticsActionHandler;", "Lcom/expedia/bookings/storefront/collections/CollectionsAnalyticsActionHandler;", "Lcom/expedia/bookings/tracking/FlightsCollectionCarouselAnalyticsActionHandler;", "Lcom/expedia/bookings/storefront/action/StorefrontImpressionActionHandler;", "Lcom/expedia/bookings/storefront/loyalty/OneKeyLoyaltyBannerActionHandler;", "Lcom/expedia/bookings/storefront/insurtech/InsurtechPostPurchaseActionHandler;", "Lcom/expedia/bookings/storefront/managedbanner/ManagedBannerActionHandler;", "Lcom/expedia/bookings/launch/reward/LaunchRewardTracking;", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "Lcom/expedia/search/utils/SearchFormHelper;", "Lcom/expedia/search/utils/SearchFormParamsManager;", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/NavigateToChatGptActionHandler;", "Lcom/expedia/bookings/profile/NavigateToProfileActionHandler;", "Lcom/expedia/bookings/launch/warmstartname/WarmStartNameTracking;", "Lcom/expedia/bookings/launch/recentsearches/RecentSearchesCarouselActionHandler;", "Lcom/expedia/bookings/stories/StoriesActionHandler;", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "Lcom/expedia/bookings/engagement/home/TravelTriviaActionHandler;", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "Lcom/expedia/bookings/storefront/sponsoredcontent/SponsoredContentClickActionHandler;", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "Lcom/expedia/bookings/utils/navigation/PackageNavUtils;", "Lcom/expedia/bookings/utils/navigation/FlightNavUtils;", "Lcom/expedia/bookings/utils/navigation/CarNavUtils;", "Lcom/expedia/bookings/utils/navigation/LXNavUtils;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lih3/b;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class StorefrontActionHandlerImpl implements StorefrontActionHandler {

    @NotNull
    public static final String RAF_HOME_PAGE_LOCATION = "LS";

    @NotNull
    private final AnalyticsLogger analyticsLogger;

    @NotNull
    private final CarNavUtils carNavUtils;

    @NotNull
    private final C34624b carsDeepLinkParser;

    @NotNull
    private final CategoricalRecommendationsAnalyticsActionHandler categoricalRecommendationsAnalyticsActionHandler;

    @NotNull
    private final CollectionsAnalyticsActionHandler collectionsAnalyticsActionHandler;

    @NotNull
    private final StorefrontDeeplinkActionHandler deepLinkActionHandler;

    @NotNull
    private final DestinationRecommendationAnalyticsActionHandler destinationRecommendationAnalyticsActionHandler;

    @NotNull
    private final FlightNavUtils flightNavUtils;

    @NotNull
    private final FlightsCollectionCarouselAnalyticsActionHandler flightsCollectionCarouselAnalyticsActionHandler;

    @NotNull
    private final FriendReferralOmnitureTracking friendReferralOmnitureTracking;

    @NotNull
    private final GlobalNavActionHandler globalNavActionHandler;

    @NotNull
    private final HotelLauncher hotelLauncher;

    @NotNull
    private final StorefrontImpressionActionHandler impressionAction;

    @NotNull
    private final InsurtechPostPurchaseActionHandler insurtechPostPurchaseActionHandler;

    @NotNull
    private final LaunchRewardTracking launchRewardTracking;

    @NotNull
    private final FriendReferralLauncher launcher;

    @NotNull
    private final FirebaseCrashlyticsLogger logger;

    @NotNull
    private final LXNavUtils lxNavUtils;

    @NotNull
    private final ManagedBannerActionHandler managedBannerActionHandler;

    @NotNull
    private final MerchActionHandler merchActionHandler;

    @NotNull
    private final MesoEventCollectorDataSource mesoEventCollectorDataSource;

    @NotNull
    private final NavUtilsWrapper navUtils;

    @NotNull
    private final NavigateToChatGptActionHandler navigateToChatGptActionHandler;

    @NotNull
    private final NavigateToFlightsListingActionHandler navigateToFlightsListingAction;

    @NotNull
    private final NavigateToProfileActionHandler navigateToProfileActionHandler;

    @NotNull
    private final NavigateToSignInActionHandler navigateToSignInActionHandler;

    @NotNull
    private final OffersRecommendationInfoActionHandler offersInfoActionHandler;

    @NotNull
    private final OffersRecommendationAnalyticsActionHandler offersRecommendationAnalyticsActionHandler;

    @NotNull
    private final OneKeyLoyaltyBannerActionHandler oneKeyLoyaltyBannerActionHandler;

    @NotNull
    private final PackageNavUtils packageNavUtils;

    @NotNull
    private final PackagesCollectionCarouselAnalyticsActionHandler packagesCollectionCarouselAnalyticsActionHandler;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final PriceInsightActionHandler priceInsightActionHandler;

    @NotNull
    private final RecentSearchesCarouselActionHandler recentSearchesCarouselActionHandler;

    @NotNull
    private final SearchFormParamsManager searchFormParamsManager;

    @NotNull
    private final SearchFormHelper searchFromUtils;

    @NotNull
    private final SponsoredContentClickActionHandler sponsoredContentClickActionHandler;

    @NotNull
    private final StoriesActionHandler storiesActionHandler;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TnLEvaluator tnlEvaluator;

    @NotNull
    private final TravelTriviaActionHandler travelTriviaActionHandler;

    @NotNull
    private final NavigateToTripsScreenHandler tripsActionHandler;

    @NotNull
    private final IUserStateManager userStateManager;

    @NotNull
    private final WarmStartNameTracking warmStartNameTracking;

    @NotNull
    private final EGWebViewLauncher webViewLauncher;
    public static final int $stable = 8;

    public StorefrontActionHandlerImpl(@NotNull NavigateToSignInActionHandler navigateToSignInActionHandler, @NotNull GlobalNavActionHandler globalNavActionHandler, @NotNull MerchActionHandler merchActionHandler, @NotNull NavigateToTripsScreenHandler tripsActionHandler, @NotNull StorefrontDeeplinkActionHandler deepLinkActionHandler, @NotNull EGWebViewLauncher webViewLauncher, @NotNull FriendReferralLauncher launcher, @NotNull FriendReferralOmnitureTracking friendReferralOmnitureTracking, @NotNull NavigateToFlightsListingActionHandler navigateToFlightsListingAction, @NotNull MesoEventCollectorDataSource mesoEventCollectorDataSource, @NotNull PriceInsightActionHandler priceInsightActionHandler, @NotNull OffersRecommendationAnalyticsActionHandler offersRecommendationAnalyticsActionHandler, @NotNull OffersRecommendationInfoActionHandler offersInfoActionHandler, @NotNull PackagesCollectionCarouselAnalyticsActionHandler packagesCollectionCarouselAnalyticsActionHandler, @NotNull DestinationRecommendationAnalyticsActionHandler destinationRecommendationAnalyticsActionHandler, @NotNull CategoricalRecommendationsAnalyticsActionHandler categoricalRecommendationsAnalyticsActionHandler, @NotNull CollectionsAnalyticsActionHandler collectionsAnalyticsActionHandler, @NotNull FlightsCollectionCarouselAnalyticsActionHandler flightsCollectionCarouselAnalyticsActionHandler, @NotNull StorefrontImpressionActionHandler impressionAction, @NotNull OneKeyLoyaltyBannerActionHandler oneKeyLoyaltyBannerActionHandler, @NotNull InsurtechPostPurchaseActionHandler insurtechPostPurchaseActionHandler, @NotNull ManagedBannerActionHandler managedBannerActionHandler, @NotNull LaunchRewardTracking launchRewardTracking, @NotNull HotelLauncher hotelLauncher, @NotNull SearchFormHelper searchFromUtils, @NotNull SearchFormParamsManager searchFormParamsManager, @NotNull IUserStateManager userStateManager, @NotNull NavigateToChatGptActionHandler navigateToChatGptActionHandler, @NotNull NavigateToProfileActionHandler navigateToProfileActionHandler, @NotNull WarmStartNameTracking warmStartNameTracking, @NotNull RecentSearchesCarouselActionHandler recentSearchesCarouselActionHandler, @NotNull StoriesActionHandler storiesActionHandler, @NotNull FirebaseCrashlyticsLogger logger, @NotNull TravelTriviaActionHandler travelTriviaActionHandler, @NotNull NavUtilsWrapper navUtils, @NotNull SponsoredContentClickActionHandler sponsoredContentClickActionHandler, @NotNull AnalyticsLogger analyticsLogger, @NotNull PackageNavUtils packageNavUtils, @NotNull FlightNavUtils flightNavUtils, @NotNull CarNavUtils carNavUtils, @NotNull LXNavUtils lxNavUtils, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull C34624b carsDeepLinkParser, @NotNull TnLEvaluator tnlEvaluator, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(navigateToSignInActionHandler, "navigateToSignInActionHandler");
        Intrinsics.checkNotNullParameter(globalNavActionHandler, "globalNavActionHandler");
        Intrinsics.checkNotNullParameter(merchActionHandler, "merchActionHandler");
        Intrinsics.checkNotNullParameter(tripsActionHandler, "tripsActionHandler");
        Intrinsics.checkNotNullParameter(deepLinkActionHandler, "deepLinkActionHandler");
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(friendReferralOmnitureTracking, "friendReferralOmnitureTracking");
        Intrinsics.checkNotNullParameter(navigateToFlightsListingAction, "navigateToFlightsListingAction");
        Intrinsics.checkNotNullParameter(mesoEventCollectorDataSource, "mesoEventCollectorDataSource");
        Intrinsics.checkNotNullParameter(priceInsightActionHandler, "priceInsightActionHandler");
        Intrinsics.checkNotNullParameter(offersRecommendationAnalyticsActionHandler, "offersRecommendationAnalyticsActionHandler");
        Intrinsics.checkNotNullParameter(offersInfoActionHandler, "offersInfoActionHandler");
        Intrinsics.checkNotNullParameter(packagesCollectionCarouselAnalyticsActionHandler, "packagesCollectionCarouselAnalyticsActionHandler");
        Intrinsics.checkNotNullParameter(destinationRecommendationAnalyticsActionHandler, "destinationRecommendationAnalyticsActionHandler");
        Intrinsics.checkNotNullParameter(categoricalRecommendationsAnalyticsActionHandler, "categoricalRecommendationsAnalyticsActionHandler");
        Intrinsics.checkNotNullParameter(collectionsAnalyticsActionHandler, "collectionsAnalyticsActionHandler");
        Intrinsics.checkNotNullParameter(flightsCollectionCarouselAnalyticsActionHandler, "flightsCollectionCarouselAnalyticsActionHandler");
        Intrinsics.checkNotNullParameter(impressionAction, "impressionAction");
        Intrinsics.checkNotNullParameter(oneKeyLoyaltyBannerActionHandler, "oneKeyLoyaltyBannerActionHandler");
        Intrinsics.checkNotNullParameter(insurtechPostPurchaseActionHandler, "insurtechPostPurchaseActionHandler");
        Intrinsics.checkNotNullParameter(managedBannerActionHandler, "managedBannerActionHandler");
        Intrinsics.checkNotNullParameter(launchRewardTracking, "launchRewardTracking");
        Intrinsics.checkNotNullParameter(hotelLauncher, "hotelLauncher");
        Intrinsics.checkNotNullParameter(searchFromUtils, "searchFromUtils");
        Intrinsics.checkNotNullParameter(searchFormParamsManager, "searchFormParamsManager");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(navigateToChatGptActionHandler, "navigateToChatGptActionHandler");
        Intrinsics.checkNotNullParameter(navigateToProfileActionHandler, "navigateToProfileActionHandler");
        Intrinsics.checkNotNullParameter(warmStartNameTracking, "warmStartNameTracking");
        Intrinsics.checkNotNullParameter(recentSearchesCarouselActionHandler, "recentSearchesCarouselActionHandler");
        Intrinsics.checkNotNullParameter(storiesActionHandler, "storiesActionHandler");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(travelTriviaActionHandler, "travelTriviaActionHandler");
        Intrinsics.checkNotNullParameter(navUtils, "navUtils");
        Intrinsics.checkNotNullParameter(sponsoredContentClickActionHandler, "sponsoredContentClickActionHandler");
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        Intrinsics.checkNotNullParameter(packageNavUtils, "packageNavUtils");
        Intrinsics.checkNotNullParameter(flightNavUtils, "flightNavUtils");
        Intrinsics.checkNotNullParameter(carNavUtils, "carNavUtils");
        Intrinsics.checkNotNullParameter(lxNavUtils, "lxNavUtils");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(carsDeepLinkParser, "carsDeepLinkParser");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.navigateToSignInActionHandler = navigateToSignInActionHandler;
        this.globalNavActionHandler = globalNavActionHandler;
        this.merchActionHandler = merchActionHandler;
        this.tripsActionHandler = tripsActionHandler;
        this.deepLinkActionHandler = deepLinkActionHandler;
        this.webViewLauncher = webViewLauncher;
        this.launcher = launcher;
        this.friendReferralOmnitureTracking = friendReferralOmnitureTracking;
        this.navigateToFlightsListingAction = navigateToFlightsListingAction;
        this.mesoEventCollectorDataSource = mesoEventCollectorDataSource;
        this.priceInsightActionHandler = priceInsightActionHandler;
        this.offersRecommendationAnalyticsActionHandler = offersRecommendationAnalyticsActionHandler;
        this.offersInfoActionHandler = offersInfoActionHandler;
        this.packagesCollectionCarouselAnalyticsActionHandler = packagesCollectionCarouselAnalyticsActionHandler;
        this.destinationRecommendationAnalyticsActionHandler = destinationRecommendationAnalyticsActionHandler;
        this.categoricalRecommendationsAnalyticsActionHandler = categoricalRecommendationsAnalyticsActionHandler;
        this.collectionsAnalyticsActionHandler = collectionsAnalyticsActionHandler;
        this.flightsCollectionCarouselAnalyticsActionHandler = flightsCollectionCarouselAnalyticsActionHandler;
        this.impressionAction = impressionAction;
        this.oneKeyLoyaltyBannerActionHandler = oneKeyLoyaltyBannerActionHandler;
        this.insurtechPostPurchaseActionHandler = insurtechPostPurchaseActionHandler;
        this.managedBannerActionHandler = managedBannerActionHandler;
        this.launchRewardTracking = launchRewardTracking;
        this.hotelLauncher = hotelLauncher;
        this.searchFromUtils = searchFromUtils;
        this.searchFormParamsManager = searchFormParamsManager;
        this.userStateManager = userStateManager;
        this.navigateToChatGptActionHandler = navigateToChatGptActionHandler;
        this.navigateToProfileActionHandler = navigateToProfileActionHandler;
        this.warmStartNameTracking = warmStartNameTracking;
        this.recentSearchesCarouselActionHandler = recentSearchesCarouselActionHandler;
        this.storiesActionHandler = storiesActionHandler;
        this.logger = logger;
        this.travelTriviaActionHandler = travelTriviaActionHandler;
        this.navUtils = navUtils;
        this.sponsoredContentClickActionHandler = sponsoredContentClickActionHandler;
        this.analyticsLogger = analyticsLogger;
        this.packageNavUtils = packageNavUtils;
        this.flightNavUtils = flightNavUtils;
        this.carNavUtils = carNavUtils;
        this.lxNavUtils = lxNavUtils;
        this.pointOfSaleSource = pointOfSaleSource;
        this.carsDeepLinkParser = carsDeepLinkParser;
        this.tnlEvaluator = tnlEvaluator;
        this.stringSource = stringSource;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c7  */
    @Override // com.expedia.bookings.storefront.action.StorefrontActionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleAction(@org.jetbrains.annotations.NotNull com.expedia.bookings.androidcommon.action.StorefrontAction r21, @org.jetbrains.annotations.NotNull android.content.Context r22, kotlin.C33747p r23) {
        /*
            Method dump skipped, instructions count: 2757
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.storefront.action.StorefrontActionHandlerImpl.handleAction(com.expedia.bookings.androidcommon.action.StorefrontAction, android.content.Context, i7.p):void");
    }
}
