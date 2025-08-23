package com.expedia.bookings.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.analytics.UISPrimeUserTraceIdFetcher;
import com.expedia.bookings.analytics.UISPrimeUserTraceIdFetcherImpl;
import com.expedia.bookings.androidcommon.dagger.ActivityScope;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.bookings.androidcommon.navigation.ProfileNavigationEventProducer;
import com.expedia.bookings.androidcommon.stories.StoriesCarouselTracking;
import com.expedia.bookings.androidcommon.viewmodel.BlockingBannerDialogViewModel;
import com.expedia.bookings.androidcommon.viewmodel.BlockingBannerDialogViewModelImpl;
import com.expedia.bookings.androidcommon.viewmodel.UserReviewDialogViewModel;
import com.expedia.bookings.androidcommon.viewmodel.UserReviewDialogViewModelImpl;
import com.expedia.bookings.customer.TravelAdvisorBannerItemFactory;
import com.expedia.bookings.customer.TravelAdvisorBannerItemFactoryImpl;
import com.expedia.bookings.engagement.EgMagazineItemFactory;
import com.expedia.bookings.engagement.EgMagazineItemFactoryImpl;
import com.expedia.bookings.engagement.TravelShopFactory;
import com.expedia.bookings.engagement.TravelShopFactoryImpl;
import com.expedia.bookings.engagement.home.SweepstakesItemFactory;
import com.expedia.bookings.engagement.home.SweepstakesItemFactoryImpl;
import com.expedia.bookings.engagement.util.EngagementBucketingUtil;
import com.expedia.bookings.engagement.util.EngagementBucketingUtilImpl;
import com.expedia.bookings.home.HomeScreenViewModel;
import com.expedia.bookings.home.HomeScreenViewModelImpl;
import com.expedia.bookings.itin.tripstore.utils.BookedTripFilter;
import com.expedia.bookings.itin.tripstore.utils.TripFolderFilterUtil;
import com.expedia.bookings.itin.tripstore.utils.TripFolderStateHelper;
import com.expedia.bookings.itin.tripstore.utils.TripFolderStateHelperImpl;
import com.expedia.bookings.launch.CollectionsCarouselItemFactory;
import com.expedia.bookings.launch.CollectionsCarouselItemFactoryImpl;
import com.expedia.bookings.launch.LaunchTracking;
import com.expedia.bookings.launch.LaunchTrackingImpl;
import com.expedia.bookings.launch.LaunchTrackingPageEventProvider;
import com.expedia.bookings.launch.LaunchTrackingPageEventProviderImpl;
import com.expedia.bookings.launch.chatbot.ChatBotUrlDialogFragmentFactory;
import com.expedia.bookings.launch.chatbot.ChatBotUrlDialogFragmentFactoryImpl;
import com.expedia.bookings.launch.chatbot.ChatBotUrlDialogFragmentViewModel;
import com.expedia.bookings.launch.chatbot.ChatBotUrlDialogFragmentViewModelImpl;
import com.expedia.bookings.launch.displaylogic.HomeScreenTrackNameProvider;
import com.expedia.bookings.launch.displaylogic.HomeScreenTrackNameProviderImpl;
import com.expedia.bookings.launch.megaHero.MerchandisingCardViewModelFactory;
import com.expedia.bookings.launch.megaHero.MerchandisingCardViewModelFactoryImpl;
import com.expedia.bookings.launch.mojo.MojoActionHandler;
import com.expedia.bookings.launch.mojo.MojoActionHandlerImpl;
import com.expedia.bookings.launch.p080vm.LaunchTabViewModelFactory;
import com.expedia.bookings.launch.p080vm.LaunchTabViewModelFactoryImpl;
import com.expedia.bookings.launch.propertytypes.PropertyTypesCarouselItemFactory;
import com.expedia.bookings.launch.propertytypes.PropertyTypesCarouselItemFactoryImpl;
import com.expedia.bookings.launch.recentsearches.RecentSearchesCarouselActionHandler;
import com.expedia.bookings.launch.recentsearches.RecentSearchesCarouselActionHandlerImpl;
import com.expedia.bookings.launch.reviewcollection.RecentTripsReviewCollectionItemFactory;
import com.expedia.bookings.launch.reviewcollection.RecentTripsReviewCollectionItemFactoryImpl;
import com.expedia.bookings.launch.sectionheader.LaunchSectionHeaderDataItemFactory;
import com.expedia.bookings.launch.sectionheader.LaunchSectionHeaderDataItemFactoryImpl;
import com.expedia.bookings.launch.sectionheader.LobInfoProvider;
import com.expedia.bookings.launch.sectionheader.LobInfoProviderImpl;
import com.expedia.bookings.launch.trip.SavedUpComingTripsItemFactory;
import com.expedia.bookings.launch.trip.SavedUpComingTripsItemFactoryImpl;
import com.expedia.bookings.launch.tripplanning.TripPlanningCardViewModelFactory;
import com.expedia.bookings.launch.tripplanning.TripPlanningCardViewModelFactoryImpl;
import com.expedia.bookings.launch.valueprop.ValuePropCarouselItemFactory;
import com.expedia.bookings.launch.valueprop.ValuePropCarouselItemFactoryImpl;
import com.expedia.bookings.mia.MerchandisingDataItemFactory;
import com.expedia.bookings.mia.MerchandisingDataItemFactoryImpl;
import com.expedia.bookings.mia.MerchandisingScreenTracking;
import com.expedia.bookings.mia.MerchandisingScreenTrackingImpl;
import com.expedia.bookings.mia.arch.MerchandisingArchViewModel;
import com.expedia.bookings.oneidentity.OneIdentityItemFactory;
import com.expedia.bookings.oneidentity.OneIdentityItemFactoryImpl;
import com.expedia.bookings.profile.NavigateToProfileActionHandler;
import com.expedia.bookings.profile.NavigateToProfileActionHandlerImpl;
import com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandler;
import com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl;
import com.expedia.bookings.storefront.StorefrontDebounceProvider;
import com.expedia.bookings.storefront.StorefrontDebounceProviderImpl;
import com.expedia.bookings.storefront.StorefrontItemFactory;
import com.expedia.bookings.storefront.StorefrontItemFactoryImpl;
import com.expedia.bookings.storefront.action.StorefrontActionHandler;
import com.expedia.bookings.storefront.action.StorefrontActionHandlerImpl;
import com.expedia.bookings.storefront.action.StorefrontDeeplinkActionHandler;
import com.expedia.bookings.storefront.action.StorefrontDeeplinkActionHandlerImpl;
import com.expedia.bookings.storefront.action.StorefrontImpressionActionHandler;
import com.expedia.bookings.storefront.action.StorefrontImpressionActionHandlerImpl;
import com.expedia.bookings.storefront.airattach.AirAttachCardFactory;
import com.expedia.bookings.storefront.airattach.AirAttachCardFactoryImpl;
import com.expedia.bookings.storefront.categoricalrecommendations.CategoricalRecommendationsAnalyticsActionHandler;
import com.expedia.bookings.storefront.categoricalrecommendations.CategoricalRecommendationsAnalyticsActionHandlerImpl;
import com.expedia.bookings.storefront.collections.CollectionsAnalyticsActionHandler;
import com.expedia.bookings.storefront.collections.CollectionsAnalyticsActionHandlerImpl;
import com.expedia.bookings.storefront.collections.FlightsCollectionCarouselItemFactory;
import com.expedia.bookings.storefront.collections.FlightsCollectionCarouselItemFactoryImpl;
import com.expedia.bookings.storefront.collections.PackagesCollectionCarouselItemFactory;
import com.expedia.bookings.storefront.collections.PackagesCollectionCarouselItemFactoryImpl;
import com.expedia.bookings.storefront.coupon.CouponCardItemFactory;
import com.expedia.bookings.storefront.coupon.CouponCardItemFactoryImpl;
import com.expedia.bookings.storefront.destinationrecommendation.DestinationRecommendationAnalyticsActionHandler;
import com.expedia.bookings.storefront.destinationrecommendation.DestinationRecommendationAnalyticsActionHandlerImpl;
import com.expedia.bookings.storefront.destinationrecommendation.DestinationRecommendationItemFactory;
import com.expedia.bookings.storefront.destinationrecommendation.DestinationRecommendationItemFactoryImpl;
import com.expedia.bookings.storefront.fastnfurious.FnFStoreFrontItemFactory;
import com.expedia.bookings.storefront.fastnfurious.FnFStorefrontItemFactoryImpl;
import com.expedia.bookings.storefront.globalnav.AbandonedCheckoutItemFactory;
import com.expedia.bookings.storefront.globalnav.AbandonedCheckoutItemFactoryImpl;
import com.expedia.bookings.storefront.insurtech.InsurtechPostPurchaseActionHandler;
import com.expedia.bookings.storefront.insurtech.InsurtechPostPurchaseActionHandlerImpl;
import com.expedia.bookings.storefront.loyalty.OneKeyLoyaltyBannerActionHandler;
import com.expedia.bookings.storefront.loyalty.OneKeyLoyaltyBannerActionHandlerImpl;
import com.expedia.bookings.storefront.managedbanner.ManagedBannerActionHandler;
import com.expedia.bookings.storefront.managedbanner.ManagedBannerActionHandlerImpl;
import com.expedia.bookings.storefront.merch.MerchActionHandler;
import com.expedia.bookings.storefront.merch.MerchActionHandlerImpl;
import com.expedia.bookings.storefront.merch.MerchSectionFactory;
import com.expedia.bookings.storefront.merch.MerchSectionFactoryImpl;
import com.expedia.bookings.storefront.messagingcard.CouponCardItemProvider;
import com.expedia.bookings.storefront.messagingcard.CouponCardItemProviderImpl;
import com.expedia.bookings.storefront.priceinsight.NavigateToFlightsListingActionHandler;
import com.expedia.bookings.storefront.priceinsight.NavigateToFlightsListingActionHandlerImpl;
import com.expedia.bookings.storefront.priceinsight.PriceInsightActionHandler;
import com.expedia.bookings.storefront.priceinsight.PriceInsightActionHandlerImpl;
import com.expedia.bookings.storefront.priceinsight.PriceInsightItemFactory;
import com.expedia.bookings.storefront.priceinsight.PriceInsightItemFactoryImpl;
import com.expedia.bookings.storefront.recommendations.OffersRecommendationAnalyticsActionHandler;
import com.expedia.bookings.storefront.recommendations.OffersRecommendationAnalyticsActionHandlerImpl;
import com.expedia.bookings.storefront.recommendations.OffersRecommendationInfoActionHandler;
import com.expedia.bookings.storefront.recommendations.OffersRecommendationInfoActionHandlerImpl;
import com.expedia.bookings.storefront.referFriend.ReferFriendItemFactory;
import com.expedia.bookings.storefront.referFriend.ReferFriendItemFactoryImpl;
import com.expedia.bookings.storefront.referFriend.ReferFriendSectionFactory;
import com.expedia.bookings.storefront.referFriend.ReferFriendSectionFactoryImpl;
import com.expedia.bookings.storefront.searchentry.GlobalNavHeaderWithFocusedSearchEntryFactory;
import com.expedia.bookings.storefront.searchentry.GlobalNavHeaderWithFocusedSearchEntryFactoryImpl;
import com.expedia.bookings.storefront.searchentry.ProductSelectorItemFactory;
import com.expedia.bookings.storefront.searchentry.ProductSelectorItemFactoryImpl;
import com.expedia.bookings.storefront.sponsoredcontent.SponsoredContentClickActionHandler;
import com.expedia.bookings.storefront.sponsoredcontent.SponsoredContentClickActionHandlerImpl;
import com.expedia.bookings.storefront.sponsoredcontent.marquee.MarqueeItemFactory;
import com.expedia.bookings.storefront.sponsoredcontent.marquee.MarqueeItemFactoryImpl;
import com.expedia.bookings.storefront.trips.NavigateToTripsScreenHandler;
import com.expedia.bookings.storefront.trips.NavigateToTripsScreenHandlerImpl;
import com.expedia.bookings.storefront.trips.StorefrontTripPlanningSectionFactory;
import com.expedia.bookings.storefront.trips.StorefrontTripPlanningSectionFactoryImpl;
import com.expedia.bookings.storefront.trips.TripPlanningFullBleedImageItemFactory;
import com.expedia.bookings.storefront.trips.TripPlanningFullBleedImageItemFactoryImpl;
import com.expedia.bookings.storefront.uniquestays.UniqueStaysCarouselItemFactory;
import com.expedia.bookings.storefront.uniquestays.UniqueStaysCarouselItemFactoryImpl;
import com.expedia.bookings.stories.StoriesCarouselTrackingImpl;
import com.expedia.flights.results.priceInsights.tracking.PriceInsightHSTracking;
import com.expedia.flights.results.priceInsights.tracking.PriceInsightHSTrackingImpl;
import com.expedia.profile.account.VrbexProfileViewModel;
import com.expedia.profile.navigation.ProfileNavigationEventProducerImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreFrontModule.kt */
@Metadata(m122959d1 = {"\u0000ð\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H'¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\nH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u0015H'¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u0019H'¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\u001dH'¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020!H'¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020&2\u0006\u0010\u000e\u001a\u00020%H'¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020*2\u0006\u0010\u000e\u001a\u00020)H'¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020.2\u0006\u0010\u000e\u001a\u00020-H'¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u0002022\u0006\u0010\u000e\u001a\u000201H'¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u0002062\u0006\u0010\u000e\u001a\u000205H'¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020:2\u0006\u0010\u000e\u001a\u000209H'¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020=H'¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020A2\u0006\u0010\u000e\u001a\u00020@H'¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u00020E2\u0006\u0010\u000e\u001a\u00020DH'¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020I2\u0006\u0010\u000e\u001a\u00020HH'¢\u0006\u0004\bJ\u0010KJ\u0017\u0010N\u001a\u00020M2\u0006\u0010\u000e\u001a\u00020LH'¢\u0006\u0004\bN\u0010OJ\u0017\u0010R\u001a\u00020Q2\u0006\u0010\u000e\u001a\u00020PH'¢\u0006\u0004\bR\u0010SJ\u0017\u0010V\u001a\u00020U2\u0006\u0010\u000e\u001a\u00020TH'¢\u0006\u0004\bV\u0010WJ\u0017\u0010Z\u001a\u00020Y2\u0006\u0010\u000e\u001a\u00020XH'¢\u0006\u0004\bZ\u0010[J\u0017\u0010^\u001a\u00020]2\u0006\u0010\u000e\u001a\u00020\\H'¢\u0006\u0004\b^\u0010_J\u0017\u0010b\u001a\u00020a2\u0006\u0010\u000e\u001a\u00020`H'¢\u0006\u0004\bb\u0010cJ\u0017\u0010g\u001a\u00020f2\u0006\u0010e\u001a\u00020dH'¢\u0006\u0004\bg\u0010hJ\u0017\u0010k\u001a\u00020j2\u0006\u0010\u000e\u001a\u00020iH'¢\u0006\u0004\bk\u0010lJ\u0017\u0010o\u001a\u00020n2\u0006\u0010\u000e\u001a\u00020mH'¢\u0006\u0004\bo\u0010pJ\u0017\u0010s\u001a\u00020r2\u0006\u0010\u000e\u001a\u00020qH'¢\u0006\u0004\bs\u0010tJ\u0017\u0010w\u001a\u00020v2\u0006\u0010\u000e\u001a\u00020uH'¢\u0006\u0004\bw\u0010xJ\u0017\u0010{\u001a\u00020z2\u0006\u0010\u000e\u001a\u00020yH'¢\u0006\u0004\b{\u0010|J\u0018\u0010\u007f\u001a\u00020~2\u0006\u0010\u000e\u001a\u00020}H'¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001c\u0010\u0083\u0001\u001a\u00030\u0082\u00012\u0007\u0010\u000e\u001a\u00030\u0081\u0001H'¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001c\u0010\u0087\u0001\u001a\u00030\u0086\u00012\u0007\u0010\u000e\u001a\u00030\u0085\u0001H'¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001c\u0010\u008b\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u000e\u001a\u00030\u0089\u0001H'¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001c\u0010\u008f\u0001\u001a\u00030\u008e\u00012\u0007\u0010\u000e\u001a\u00030\u008d\u0001H'¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001c\u0010\u0093\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u000e\u001a\u00030\u0091\u0001H'¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u001c\u0010\u0097\u0001\u001a\u00030\u0096\u00012\u0007\u0010\u000e\u001a\u00030\u0095\u0001H'¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001c\u0010\u009b\u0001\u001a\u00030\u009a\u00012\u0007\u0010\u000e\u001a\u00030\u0099\u0001H'¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001c\u0010\u009f\u0001\u001a\u00030\u009e\u00012\u0007\u0010\u000e\u001a\u00030\u009d\u0001H'¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u001c\u0010£\u0001\u001a\u00030¢\u00012\u0007\u0010\u000e\u001a\u00030¡\u0001H'¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001c\u0010§\u0001\u001a\u00030¦\u00012\u0007\u0010\u000e\u001a\u00030¥\u0001H'¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u001c\u0010«\u0001\u001a\u00030ª\u00012\u0007\u0010\u000e\u001a\u00030©\u0001H'¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001c\u0010¯\u0001\u001a\u00030®\u00012\u0007\u0010\u000e\u001a\u00030\u00ad\u0001H'¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u001c\u0010³\u0001\u001a\u00030²\u00012\u0007\u0010\u000e\u001a\u00030±\u0001H'¢\u0006\u0006\b³\u0001\u0010´\u0001J\u001c\u0010·\u0001\u001a\u00030¶\u00012\u0007\u0010\u000e\u001a\u00030µ\u0001H'¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u001c\u0010»\u0001\u001a\u00030º\u00012\u0007\u0010\u000e\u001a\u00030¹\u0001H'¢\u0006\u0006\b»\u0001\u0010¼\u0001J\u001c\u0010¿\u0001\u001a\u00030¾\u00012\u0007\u0010\u000e\u001a\u00030½\u0001H'¢\u0006\u0006\b¿\u0001\u0010À\u0001J\u001c\u0010Ã\u0001\u001a\u00030Â\u00012\u0007\u0010\u000e\u001a\u00030Á\u0001H'¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u001c\u0010Ç\u0001\u001a\u00030Æ\u00012\u0007\u0010\u000e\u001a\u00030Å\u0001H'¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u001c\u0010Ë\u0001\u001a\u00030Ê\u00012\u0007\u0010\u000e\u001a\u00030É\u0001H'¢\u0006\u0006\bË\u0001\u0010Ì\u0001J\u001c\u0010Ï\u0001\u001a\u00030Î\u00012\u0007\u0010\u000e\u001a\u00030Í\u0001H'¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u001c\u0010Ó\u0001\u001a\u00030Ò\u00012\u0007\u0010\u000e\u001a\u00030Ñ\u0001H'¢\u0006\u0006\bÓ\u0001\u0010Ô\u0001J\u001c\u0010×\u0001\u001a\u00030Ö\u00012\u0007\u0010\u000e\u001a\u00030Õ\u0001H'¢\u0006\u0006\b×\u0001\u0010Ø\u0001J\u001c\u0010Û\u0001\u001a\u00030Ú\u00012\u0007\u0010\u000e\u001a\u00030Ù\u0001H'¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001J\u001c\u0010ß\u0001\u001a\u00030Þ\u00012\u0007\u0010\u000e\u001a\u00030Ý\u0001H'¢\u0006\u0006\bß\u0001\u0010à\u0001J\u001c\u0010ã\u0001\u001a\u00030â\u00012\u0007\u0010\u000e\u001a\u00030á\u0001H'¢\u0006\u0006\bã\u0001\u0010ä\u0001J\u001c\u0010ç\u0001\u001a\u00030æ\u00012\u0007\u0010\u000e\u001a\u00030å\u0001H'¢\u0006\u0006\bç\u0001\u0010è\u0001J\u001c\u0010ë\u0001\u001a\u00030ê\u00012\u0007\u0010\u000e\u001a\u00030é\u0001H'¢\u0006\u0006\bë\u0001\u0010ì\u0001J\u001c\u0010ï\u0001\u001a\u00030î\u00012\u0007\u0010\u000e\u001a\u00030í\u0001H'¢\u0006\u0006\bï\u0001\u0010ð\u0001J\u001c\u0010ó\u0001\u001a\u00030ò\u00012\u0007\u0010\u000e\u001a\u00030ñ\u0001H'¢\u0006\u0006\bó\u0001\u0010ô\u0001J\u001c\u0010÷\u0001\u001a\u00030ö\u00012\u0007\u0010\u000e\u001a\u00030õ\u0001H'¢\u0006\u0006\b÷\u0001\u0010ø\u0001J\u001c\u0010û\u0001\u001a\u00030ú\u00012\u0007\u0010\u000e\u001a\u00030ù\u0001H'¢\u0006\u0006\bû\u0001\u0010ü\u0001J\u001c\u0010ÿ\u0001\u001a\u00030þ\u00012\u0007\u0010\u000e\u001a\u00030ý\u0001H'¢\u0006\u0006\bÿ\u0001\u0010\u0080\u0002J\u001c\u0010\u0083\u0002\u001a\u00030\u0082\u00022\u0007\u0010\u000e\u001a\u00030\u0081\u0002H'¢\u0006\u0006\b\u0083\u0002\u0010\u0084\u0002J\u001c\u0010\u0087\u0002\u001a\u00030\u0086\u00022\u0007\u0010\u000e\u001a\u00030\u0085\u0002H'¢\u0006\u0006\b\u0087\u0002\u0010\u0088\u0002J\u001c\u0010\u008b\u0002\u001a\u00030\u008a\u00022\u0007\u0010\u000e\u001a\u00030\u0089\u0002H'¢\u0006\u0006\b\u008b\u0002\u0010\u008c\u0002J\u001c\u0010\u008f\u0002\u001a\u00030\u008e\u00022\u0007\u0010\u000e\u001a\u00030\u008d\u0002H'¢\u0006\u0006\b\u008f\u0002\u0010\u0090\u0002J\u001c\u0010\u0093\u0002\u001a\u00030\u0092\u00022\u0007\u0010\u000e\u001a\u00030\u0091\u0002H'¢\u0006\u0006\b\u0093\u0002\u0010\u0094\u0002J\u001c\u0010\u0097\u0002\u001a\u00030\u0096\u00022\u0007\u0010\u000e\u001a\u00030\u0095\u0002H'¢\u0006\u0006\b\u0097\u0002\u0010\u0098\u0002J\u001c\u0010\u009b\u0002\u001a\u00030\u009a\u00022\u0007\u0010\u000e\u001a\u00030\u0099\u0002H'¢\u0006\u0006\b\u009b\u0002\u0010\u009c\u0002J\u001c\u0010\u009f\u0002\u001a\u00030\u009e\u00022\u0007\u0010\u000e\u001a\u00030\u009d\u0002H'¢\u0006\u0006\b\u009f\u0002\u0010 \u0002J\u001b\u0010¢\u0002\u001a\u00020\u00042\u0007\u0010\u000e\u001a\u00030¡\u0002H'¢\u0006\u0006\b¢\u0002\u0010£\u0002J\u001c\u0010¦\u0002\u001a\u00030¥\u00022\u0007\u0010\u000e\u001a\u00030¤\u0002H'¢\u0006\u0006\b¦\u0002\u0010§\u0002¨\u0006¨\u0002"}, m122960d2 = {"Lcom/expedia/bookings/dagger/StoreFrontModule;", "", "Lcom/expedia/bookings/launch/chatbot/ChatBotUrlDialogFragmentViewModelImpl;", "viewModel", "Landroidx/lifecycle/d1;", "bindsLoadChatBotFragmentViewModel", "(Lcom/expedia/bookings/launch/chatbot/ChatBotUrlDialogFragmentViewModelImpl;)Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/androidcommon/viewmodel/UserReviewDialogViewModelImpl;", "bindsUserReviewDialogViewModel", "(Lcom/expedia/bookings/androidcommon/viewmodel/UserReviewDialogViewModelImpl;)Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/androidcommon/viewmodel/BlockingBannerDialogViewModelImpl;", "bindsBlockingBannerDialogViewModel", "(Lcom/expedia/bookings/androidcommon/viewmodel/BlockingBannerDialogViewModelImpl;)Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/home/HomeScreenViewModelImpl;", "impl", "bindsHomeScreenViewModel", "(Lcom/expedia/bookings/home/HomeScreenViewModelImpl;)Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/launch/sectionheader/LaunchSectionHeaderDataItemFactoryImpl;", "Lcom/expedia/bookings/launch/sectionheader/LaunchSectionHeaderDataItemFactory;", "bindsLaunchSectionHeaderDataItemFactory", "(Lcom/expedia/bookings/launch/sectionheader/LaunchSectionHeaderDataItemFactoryImpl;)Lcom/expedia/bookings/launch/sectionheader/LaunchSectionHeaderDataItemFactory;", "Lcom/expedia/bookings/analytics/UISPrimeUserTraceIdFetcherImpl;", "Lcom/expedia/bookings/analytics/UISPrimeUserTraceIdFetcher;", "bindsUISPrimeUserTraceIdFetcher", "(Lcom/expedia/bookings/analytics/UISPrimeUserTraceIdFetcherImpl;)Lcom/expedia/bookings/analytics/UISPrimeUserTraceIdFetcher;", "Lcom/expedia/bookings/stories/StoriesCarouselTrackingImpl;", "Lcom/expedia/bookings/androidcommon/stories/StoriesCarouselTracking;", "bindStoriesCarouselTracking", "(Lcom/expedia/bookings/stories/StoriesCarouselTrackingImpl;)Lcom/expedia/bookings/androidcommon/stories/StoriesCarouselTracking;", "Lcom/expedia/bookings/launch/megaHero/MerchandisingCardViewModelFactoryImpl;", "Lcom/expedia/bookings/launch/megaHero/MerchandisingCardViewModelFactory;", "bindsMerchandisingCardViewModelFactory", "(Lcom/expedia/bookings/launch/megaHero/MerchandisingCardViewModelFactoryImpl;)Lcom/expedia/bookings/launch/megaHero/MerchandisingCardViewModelFactory;", "Lcom/expedia/bookings/launch/tripplanning/TripPlanningCardViewModelFactoryImpl;", "Lcom/expedia/bookings/launch/tripplanning/TripPlanningCardViewModelFactory;", "bindsTripPlanningCardViewModelFactory", "(Lcom/expedia/bookings/launch/tripplanning/TripPlanningCardViewModelFactoryImpl;)Lcom/expedia/bookings/launch/tripplanning/TripPlanningCardViewModelFactory;", "Lcom/expedia/bookings/launch/displaylogic/HomeScreenTrackNameProviderImpl;", "Lcom/expedia/bookings/launch/displaylogic/HomeScreenTrackNameProvider;", "bindsHomeScreenTemplate", "(Lcom/expedia/bookings/launch/displaylogic/HomeScreenTrackNameProviderImpl;)Lcom/expedia/bookings/launch/displaylogic/HomeScreenTrackNameProvider;", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderFilterUtil;", "Lcom/expedia/bookings/itin/tripstore/utils/BookedTripFilter;", "bindsBookedTripFilter", "(Lcom/expedia/bookings/itin/tripstore/utils/TripFolderFilterUtil;)Lcom/expedia/bookings/itin/tripstore/utils/BookedTripFilter;", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderStateHelperImpl;", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderStateHelper;", "bindsTripFolderStateHelper", "(Lcom/expedia/bookings/itin/tripstore/utils/TripFolderStateHelperImpl;)Lcom/expedia/bookings/itin/tripstore/utils/TripFolderStateHelper;", "Lcom/expedia/bookings/launch/chatbot/ChatBotUrlDialogFragmentFactoryImpl;", "Lcom/expedia/bookings/launch/chatbot/ChatBotUrlDialogFragmentFactory;", "bindsChatBotUrlDialogFragmentFactory", "(Lcom/expedia/bookings/launch/chatbot/ChatBotUrlDialogFragmentFactoryImpl;)Lcom/expedia/bookings/launch/chatbot/ChatBotUrlDialogFragmentFactory;", "Lcom/expedia/bookings/launch/LaunchTrackingImpl;", "Lcom/expedia/bookings/launch/LaunchTracking;", "bindsLaunchTracking", "(Lcom/expedia/bookings/launch/LaunchTrackingImpl;)Lcom/expedia/bookings/launch/LaunchTracking;", "Lcom/expedia/bookings/launch/vm/LaunchTabViewModelFactoryImpl;", "Lcom/expedia/bookings/launch/vm/LaunchTabViewModelFactory;", "bindsLaunchTabViewModelFactory", "(Lcom/expedia/bookings/launch/vm/LaunchTabViewModelFactoryImpl;)Lcom/expedia/bookings/launch/vm/LaunchTabViewModelFactory;", "Lcom/expedia/bookings/mia/arch/MerchandisingArchViewModel;", "bindsMerchandisingArchViewModel", "(Lcom/expedia/bookings/mia/arch/MerchandisingArchViewModel;)Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/mia/MerchandisingDataItemFactoryImpl;", "Lcom/expedia/bookings/mia/MerchandisingDataItemFactory;", "bindsMerchandisingDataItemFactory", "(Lcom/expedia/bookings/mia/MerchandisingDataItemFactoryImpl;)Lcom/expedia/bookings/mia/MerchandisingDataItemFactory;", "Lcom/expedia/bookings/mia/MerchandisingScreenTrackingImpl;", "Lcom/expedia/bookings/mia/MerchandisingScreenTracking;", "bindsMerchandisingScreenTracking", "(Lcom/expedia/bookings/mia/MerchandisingScreenTrackingImpl;)Lcom/expedia/bookings/mia/MerchandisingScreenTracking;", "Lcom/expedia/bookings/storefront/StorefrontItemFactoryImpl;", "Lcom/expedia/bookings/storefront/StorefrontItemFactory;", "bindsStorefrontItemsFactory", "(Lcom/expedia/bookings/storefront/StorefrontItemFactoryImpl;)Lcom/expedia/bookings/storefront/StorefrontItemFactory;", "Lcom/expedia/bookings/storefront/fastnfurious/FnFStorefrontItemFactoryImpl;", "Lcom/expedia/bookings/storefront/fastnfurious/FnFStoreFrontItemFactory;", "bindsFnFStorefrontItemsFactory", "(Lcom/expedia/bookings/storefront/fastnfurious/FnFStorefrontItemFactoryImpl;)Lcom/expedia/bookings/storefront/fastnfurious/FnFStoreFrontItemFactory;", "Lcom/expedia/bookings/storefront/searchentry/GlobalNavHeaderWithFocusedSearchEntryFactoryImpl;", "Lcom/expedia/bookings/storefront/searchentry/GlobalNavHeaderWithFocusedSearchEntryFactory;", "bindGlobalNavHeaderWithFocusedSearchEntryFactory", "(Lcom/expedia/bookings/storefront/searchentry/GlobalNavHeaderWithFocusedSearchEntryFactoryImpl;)Lcom/expedia/bookings/storefront/searchentry/GlobalNavHeaderWithFocusedSearchEntryFactory;", "Lcom/expedia/bookings/storefront/searchentry/ProductSelectorItemFactoryImpl;", "Lcom/expedia/bookings/storefront/searchentry/ProductSelectorItemFactory;", "bindProductSelectorItemFactory", "(Lcom/expedia/bookings/storefront/searchentry/ProductSelectorItemFactoryImpl;)Lcom/expedia/bookings/storefront/searchentry/ProductSelectorItemFactory;", "Lcom/expedia/bookings/storefront/globalnav/AbandonedCheckoutItemFactoryImpl;", "Lcom/expedia/bookings/storefront/globalnav/AbandonedCheckoutItemFactory;", "bindAbandonedCheckoutItemFactory", "(Lcom/expedia/bookings/storefront/globalnav/AbandonedCheckoutItemFactoryImpl;)Lcom/expedia/bookings/storefront/globalnav/AbandonedCheckoutItemFactory;", "Lcom/expedia/bookings/storefront/priceinsight/NavigateToFlightsListingActionHandlerImpl;", "Lcom/expedia/bookings/storefront/priceinsight/NavigateToFlightsListingActionHandler;", "bindsNavigateToFlightsListingActionHandler", "(Lcom/expedia/bookings/storefront/priceinsight/NavigateToFlightsListingActionHandlerImpl;)Lcom/expedia/bookings/storefront/priceinsight/NavigateToFlightsListingActionHandler;", "Lcom/expedia/bookings/storefront/priceinsight/PriceInsightActionHandlerImpl;", "Lcom/expedia/bookings/storefront/priceinsight/PriceInsightActionHandler;", "bindsPriceInsightActionHandlerActionHandler", "(Lcom/expedia/bookings/storefront/priceinsight/PriceInsightActionHandlerImpl;)Lcom/expedia/bookings/storefront/priceinsight/PriceInsightActionHandler;", "Lcom/expedia/bookings/repo/priceinsight/PriceInsightRepoHandlerImpl;", "handler", "Lcom/expedia/bookings/repo/priceinsight/PriceInsightRepoHandler;", "bindsPriceInsightRepoHandler", "(Lcom/expedia/bookings/repo/priceinsight/PriceInsightRepoHandlerImpl;)Lcom/expedia/bookings/repo/priceinsight/PriceInsightRepoHandler;", "Lcom/expedia/bookings/storefront/action/StorefrontActionHandlerImpl;", "Lcom/expedia/bookings/storefront/action/StorefrontActionHandler;", "bindsStorefrontActionHandler", "(Lcom/expedia/bookings/storefront/action/StorefrontActionHandlerImpl;)Lcom/expedia/bookings/storefront/action/StorefrontActionHandler;", "Lcom/expedia/bookings/launch/sectionheader/LobInfoProviderImpl;", "Lcom/expedia/bookings/launch/sectionheader/LobInfoProvider;", "bindsLobInfoProvider", "(Lcom/expedia/bookings/launch/sectionheader/LobInfoProviderImpl;)Lcom/expedia/bookings/launch/sectionheader/LobInfoProvider;", "Lcom/expedia/bookings/storefront/merch/MerchActionHandlerImpl;", "Lcom/expedia/bookings/storefront/merch/MerchActionHandler;", "bindsMerchActionHandler", "(Lcom/expedia/bookings/storefront/merch/MerchActionHandlerImpl;)Lcom/expedia/bookings/storefront/merch/MerchActionHandler;", "Lcom/expedia/bookings/storefront/sponsoredcontent/SponsoredContentClickActionHandlerImpl;", "Lcom/expedia/bookings/storefront/sponsoredcontent/SponsoredContentClickActionHandler;", "bindsSponsoredContentClickActionHandler", "(Lcom/expedia/bookings/storefront/sponsoredcontent/SponsoredContentClickActionHandlerImpl;)Lcom/expedia/bookings/storefront/sponsoredcontent/SponsoredContentClickActionHandler;", "Lcom/expedia/bookings/storefront/sponsoredcontent/marquee/MarqueeItemFactoryImpl;", "Lcom/expedia/bookings/storefront/sponsoredcontent/marquee/MarqueeItemFactory;", "bindsMarqueeItemFactory", "(Lcom/expedia/bookings/storefront/sponsoredcontent/marquee/MarqueeItemFactoryImpl;)Lcom/expedia/bookings/storefront/sponsoredcontent/marquee/MarqueeItemFactory;", "Lcom/expedia/bookings/engagement/home/SweepstakesItemFactoryImpl;", "Lcom/expedia/bookings/engagement/home/SweepstakesItemFactory;", "bindsSweepstakesItemFactory", "(Lcom/expedia/bookings/engagement/home/SweepstakesItemFactoryImpl;)Lcom/expedia/bookings/engagement/home/SweepstakesItemFactory;", "Lcom/expedia/bookings/customer/TravelAdvisorBannerItemFactoryImpl;", "Lcom/expedia/bookings/customer/TravelAdvisorBannerItemFactory;", "TravelAdvisorBannerItemFactory", "(Lcom/expedia/bookings/customer/TravelAdvisorBannerItemFactoryImpl;)Lcom/expedia/bookings/customer/TravelAdvisorBannerItemFactory;", "Lcom/expedia/bookings/engagement/TravelShopFactoryImpl;", "Lcom/expedia/bookings/engagement/TravelShopFactory;", "TravelShopFactory", "(Lcom/expedia/bookings/engagement/TravelShopFactoryImpl;)Lcom/expedia/bookings/engagement/TravelShopFactory;", "Lcom/expedia/bookings/engagement/EgMagazineItemFactoryImpl;", "Lcom/expedia/bookings/engagement/EgMagazineItemFactory;", "EgMagazineFactory", "(Lcom/expedia/bookings/engagement/EgMagazineItemFactoryImpl;)Lcom/expedia/bookings/engagement/EgMagazineItemFactory;", "Lcom/expedia/bookings/launch/valueprop/ValuePropCarouselItemFactoryImpl;", "Lcom/expedia/bookings/launch/valueprop/ValuePropCarouselItemFactory;", "bindsValuePropCarouselItemFactory", "(Lcom/expedia/bookings/launch/valueprop/ValuePropCarouselItemFactoryImpl;)Lcom/expedia/bookings/launch/valueprop/ValuePropCarouselItemFactory;", "Lcom/expedia/bookings/launch/propertytypes/PropertyTypesCarouselItemFactoryImpl;", "Lcom/expedia/bookings/launch/propertytypes/PropertyTypesCarouselItemFactory;", "bindsPropertyTypesCarouselItemFactory", "(Lcom/expedia/bookings/launch/propertytypes/PropertyTypesCarouselItemFactoryImpl;)Lcom/expedia/bookings/launch/propertytypes/PropertyTypesCarouselItemFactory;", "Lcom/expedia/bookings/launch/CollectionsCarouselItemFactoryImpl;", "Lcom/expedia/bookings/launch/CollectionsCarouselItemFactory;", "bindsCollectionsCarouselItemFactory", "(Lcom/expedia/bookings/launch/CollectionsCarouselItemFactoryImpl;)Lcom/expedia/bookings/launch/CollectionsCarouselItemFactory;", "Lcom/expedia/bookings/storefront/uniquestays/UniqueStaysCarouselItemFactoryImpl;", "Lcom/expedia/bookings/storefront/uniquestays/UniqueStaysCarouselItemFactory;", "bindsUniqueStaysCarousel", "(Lcom/expedia/bookings/storefront/uniquestays/UniqueStaysCarouselItemFactoryImpl;)Lcom/expedia/bookings/storefront/uniquestays/UniqueStaysCarouselItemFactory;", "Lcom/expedia/bookings/storefront/recommendations/OffersRecommendationAnalyticsActionHandlerImpl;", "Lcom/expedia/bookings/storefront/recommendations/OffersRecommendationAnalyticsActionHandler;", "bindsOffersRecommendationAnalyticsActionHandler", "(Lcom/expedia/bookings/storefront/recommendations/OffersRecommendationAnalyticsActionHandlerImpl;)Lcom/expedia/bookings/storefront/recommendations/OffersRecommendationAnalyticsActionHandler;", "Lcom/expedia/bookings/storefront/categoricalrecommendations/CategoricalRecommendationsAnalyticsActionHandlerImpl;", "Lcom/expedia/bookings/storefront/categoricalrecommendations/CategoricalRecommendationsAnalyticsActionHandler;", "bindsCategoricalRecommendationsAnalyticsActionHandler", "(Lcom/expedia/bookings/storefront/categoricalrecommendations/CategoricalRecommendationsAnalyticsActionHandlerImpl;)Lcom/expedia/bookings/storefront/categoricalrecommendations/CategoricalRecommendationsAnalyticsActionHandler;", "Lcom/expedia/bookings/storefront/recommendations/OffersRecommendationInfoActionHandlerImpl;", "Lcom/expedia/bookings/storefront/recommendations/OffersRecommendationInfoActionHandler;", "bindsOffersRecommendationInfoActionHandler", "(Lcom/expedia/bookings/storefront/recommendations/OffersRecommendationInfoActionHandlerImpl;)Lcom/expedia/bookings/storefront/recommendations/OffersRecommendationInfoActionHandler;", "Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationAnalyticsActionHandlerImpl;", "Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationAnalyticsActionHandler;", "bindsDestinationRecommendationAnalyticsActionHandler", "(Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationAnalyticsActionHandlerImpl;)Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationAnalyticsActionHandler;", "Lcom/expedia/bookings/storefront/collections/CollectionsAnalyticsActionHandlerImpl;", "Lcom/expedia/bookings/storefront/collections/CollectionsAnalyticsActionHandler;", "bindsCollectionsAnalyticsActionHandler", "(Lcom/expedia/bookings/storefront/collections/CollectionsAnalyticsActionHandlerImpl;)Lcom/expedia/bookings/storefront/collections/CollectionsAnalyticsActionHandler;", "Lcom/expedia/bookings/storefront/collections/PackagesCollectionCarouselItemFactoryImpl;", "Lcom/expedia/bookings/storefront/collections/PackagesCollectionCarouselItemFactory;", "bindsPackageCollectionCarousel", "(Lcom/expedia/bookings/storefront/collections/PackagesCollectionCarouselItemFactoryImpl;)Lcom/expedia/bookings/storefront/collections/PackagesCollectionCarouselItemFactory;", "Lcom/expedia/bookings/storefront/collections/FlightsCollectionCarouselItemFactoryImpl;", "Lcom/expedia/bookings/storefront/collections/FlightsCollectionCarouselItemFactory;", "bindsFlightsCollectionCarousel", "(Lcom/expedia/bookings/storefront/collections/FlightsCollectionCarouselItemFactoryImpl;)Lcom/expedia/bookings/storefront/collections/FlightsCollectionCarouselItemFactory;", "Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationItemFactoryImpl;", "Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationItemFactory;", "bindsDestinationRecommendationItemFactory", "(Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationItemFactoryImpl;)Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationItemFactory;", "Lcom/expedia/bookings/storefront/trips/NavigateToTripsScreenHandlerImpl;", "Lcom/expedia/bookings/storefront/trips/NavigateToTripsScreenHandler;", "bindsTripsActionHandler", "(Lcom/expedia/bookings/storefront/trips/NavigateToTripsScreenHandlerImpl;)Lcom/expedia/bookings/storefront/trips/NavigateToTripsScreenHandler;", "Lcom/expedia/bookings/storefront/trips/StorefrontTripPlanningSectionFactoryImpl;", "Lcom/expedia/bookings/storefront/trips/StorefrontTripPlanningSectionFactory;", "bindsStorefrontTripPlanningSectionFactory", "(Lcom/expedia/bookings/storefront/trips/StorefrontTripPlanningSectionFactoryImpl;)Lcom/expedia/bookings/storefront/trips/StorefrontTripPlanningSectionFactory;", "Lcom/expedia/bookings/storefront/trips/TripPlanningFullBleedImageItemFactoryImpl;", "Lcom/expedia/bookings/storefront/trips/TripPlanningFullBleedImageItemFactory;", "bindsTripPlanningFullBleedImageItemFactory", "(Lcom/expedia/bookings/storefront/trips/TripPlanningFullBleedImageItemFactoryImpl;)Lcom/expedia/bookings/storefront/trips/TripPlanningFullBleedImageItemFactory;", "Lcom/expedia/bookings/storefront/airattach/AirAttachCardFactoryImpl;", "Lcom/expedia/bookings/storefront/airattach/AirAttachCardFactory;", "bindsAirAttachCardFactory", "(Lcom/expedia/bookings/storefront/airattach/AirAttachCardFactoryImpl;)Lcom/expedia/bookings/storefront/airattach/AirAttachCardFactory;", "Lcom/expedia/bookings/storefront/coupon/CouponCardItemFactoryImpl;", "Lcom/expedia/bookings/storefront/coupon/CouponCardItemFactory;", "bindsCouponCardItemFactory", "(Lcom/expedia/bookings/storefront/coupon/CouponCardItemFactoryImpl;)Lcom/expedia/bookings/storefront/coupon/CouponCardItemFactory;", "Lcom/expedia/bookings/storefront/action/StorefrontDeeplinkActionHandlerImpl;", "Lcom/expedia/bookings/storefront/action/StorefrontDeeplinkActionHandler;", "bindsDeeplinkActionHandler", "(Lcom/expedia/bookings/storefront/action/StorefrontDeeplinkActionHandlerImpl;)Lcom/expedia/bookings/storefront/action/StorefrontDeeplinkActionHandler;", "Lcom/expedia/bookings/storefront/action/StorefrontImpressionActionHandlerImpl;", "Lcom/expedia/bookings/storefront/action/StorefrontImpressionActionHandler;", "bindsImpressionActionHandler", "(Lcom/expedia/bookings/storefront/action/StorefrontImpressionActionHandlerImpl;)Lcom/expedia/bookings/storefront/action/StorefrontImpressionActionHandler;", "Lcom/expedia/bookings/storefront/merch/MerchSectionFactoryImpl;", "Lcom/expedia/bookings/storefront/merch/MerchSectionFactory;", "binsMerchSectionFactory", "(Lcom/expedia/bookings/storefront/merch/MerchSectionFactoryImpl;)Lcom/expedia/bookings/storefront/merch/MerchSectionFactory;", "Lcom/expedia/bookings/launch/LaunchTrackingPageEventProviderImpl;", "Lcom/expedia/bookings/launch/LaunchTrackingPageEventProvider;", "bindsLaunchPageEventProvider", "(Lcom/expedia/bookings/launch/LaunchTrackingPageEventProviderImpl;)Lcom/expedia/bookings/launch/LaunchTrackingPageEventProvider;", "Lcom/expedia/bookings/storefront/messagingcard/CouponCardItemProviderImpl;", "Lcom/expedia/bookings/storefront/messagingcard/CouponCardItemProvider;", "bindsStorefrontMessagingCardProvider", "(Lcom/expedia/bookings/storefront/messagingcard/CouponCardItemProviderImpl;)Lcom/expedia/bookings/storefront/messagingcard/CouponCardItemProvider;", "Lcom/expedia/bookings/storefront/StorefrontDebounceProviderImpl;", "Lcom/expedia/bookings/storefront/StorefrontDebounceProvider;", "bindsStorefrontDebounceProvider", "(Lcom/expedia/bookings/storefront/StorefrontDebounceProviderImpl;)Lcom/expedia/bookings/storefront/StorefrontDebounceProvider;", "Lcom/expedia/bookings/storefront/referFriend/ReferFriendItemFactoryImpl;", "Lcom/expedia/bookings/storefront/referFriend/ReferFriendItemFactory;", "bindsReferFriendItemFactory", "(Lcom/expedia/bookings/storefront/referFriend/ReferFriendItemFactoryImpl;)Lcom/expedia/bookings/storefront/referFriend/ReferFriendItemFactory;", "Lcom/expedia/bookings/storefront/referFriend/ReferFriendSectionFactoryImpl;", "Lcom/expedia/bookings/storefront/referFriend/ReferFriendSectionFactory;", "bindsReferFriendSectionFactory", "(Lcom/expedia/bookings/storefront/referFriend/ReferFriendSectionFactoryImpl;)Lcom/expedia/bookings/storefront/referFriend/ReferFriendSectionFactory;", "Lcom/expedia/bookings/storefront/priceinsight/PriceInsightItemFactoryImpl;", "Lcom/expedia/bookings/storefront/priceinsight/PriceInsightItemFactory;", "bindsPriceInsightItemFactory", "(Lcom/expedia/bookings/storefront/priceinsight/PriceInsightItemFactoryImpl;)Lcom/expedia/bookings/storefront/priceinsight/PriceInsightItemFactory;", "Lcom/expedia/flights/results/priceInsights/tracking/PriceInsightHSTrackingImpl;", "Lcom/expedia/flights/results/priceInsights/tracking/PriceInsightHSTracking;", "bindsPriceInsightHSTracking", "(Lcom/expedia/flights/results/priceInsights/tracking/PriceInsightHSTrackingImpl;)Lcom/expedia/flights/results/priceInsights/tracking/PriceInsightHSTracking;", "Lcom/expedia/bookings/storefront/loyalty/OneKeyLoyaltyBannerActionHandlerImpl;", "Lcom/expedia/bookings/storefront/loyalty/OneKeyLoyaltyBannerActionHandler;", "bindsOneKeyLoyaltyBannerActionHandler", "(Lcom/expedia/bookings/storefront/loyalty/OneKeyLoyaltyBannerActionHandlerImpl;)Lcom/expedia/bookings/storefront/loyalty/OneKeyLoyaltyBannerActionHandler;", "Lcom/expedia/bookings/storefront/insurtech/InsurtechPostPurchaseActionHandlerImpl;", "Lcom/expedia/bookings/storefront/insurtech/InsurtechPostPurchaseActionHandler;", "bindsInsurtechPostPurchaseActionHandler", "(Lcom/expedia/bookings/storefront/insurtech/InsurtechPostPurchaseActionHandlerImpl;)Lcom/expedia/bookings/storefront/insurtech/InsurtechPostPurchaseActionHandler;", "Lcom/expedia/bookings/storefront/managedbanner/ManagedBannerActionHandlerImpl;", "Lcom/expedia/bookings/storefront/managedbanner/ManagedBannerActionHandler;", "bindsManagedBannerActionHandler", "(Lcom/expedia/bookings/storefront/managedbanner/ManagedBannerActionHandlerImpl;)Lcom/expedia/bookings/storefront/managedbanner/ManagedBannerActionHandler;", "Lcom/expedia/bookings/oneidentity/OneIdentityItemFactoryImpl;", "Lcom/expedia/bookings/oneidentity/OneIdentityItemFactory;", "bindsOneIdentityBannerItemFactory", "(Lcom/expedia/bookings/oneidentity/OneIdentityItemFactoryImpl;)Lcom/expedia/bookings/oneidentity/OneIdentityItemFactory;", "Lcom/expedia/bookings/launch/trip/SavedUpComingTripsItemFactoryImpl;", "Lcom/expedia/bookings/launch/trip/SavedUpComingTripsItemFactory;", "bindSavedUpComingTripItemFactory", "(Lcom/expedia/bookings/launch/trip/SavedUpComingTripsItemFactoryImpl;)Lcom/expedia/bookings/launch/trip/SavedUpComingTripsItemFactory;", "Lcom/expedia/bookings/launch/reviewcollection/RecentTripsReviewCollectionItemFactoryImpl;", "Lcom/expedia/bookings/launch/reviewcollection/RecentTripsReviewCollectionItemFactory;", "bindsRecentTripsReviewCollectionCarouselFactory", "(Lcom/expedia/bookings/launch/reviewcollection/RecentTripsReviewCollectionItemFactoryImpl;)Lcom/expedia/bookings/launch/reviewcollection/RecentTripsReviewCollectionItemFactory;", "Lcom/expedia/bookings/profile/NavigateToProfileActionHandlerImpl;", "Lcom/expedia/bookings/profile/NavigateToProfileActionHandler;", "bindsNavigateToProfileActionHandler", "(Lcom/expedia/bookings/profile/NavigateToProfileActionHandlerImpl;)Lcom/expedia/bookings/profile/NavigateToProfileActionHandler;", "Lcom/expedia/profile/navigation/ProfileNavigationEventProducerImpl;", "Lcom/expedia/bookings/androidcommon/navigation/ProfileNavigationEventProducer;", "provideProfileNavigationEventProducer", "(Lcom/expedia/profile/navigation/ProfileNavigationEventProducerImpl;)Lcom/expedia/bookings/androidcommon/navigation/ProfileNavigationEventProducer;", "Lcom/expedia/bookings/launch/recentsearches/RecentSearchesCarouselActionHandlerImpl;", "Lcom/expedia/bookings/launch/recentsearches/RecentSearchesCarouselActionHandler;", "bindsRecentSearchesCarouselActionHandler", "(Lcom/expedia/bookings/launch/recentsearches/RecentSearchesCarouselActionHandlerImpl;)Lcom/expedia/bookings/launch/recentsearches/RecentSearchesCarouselActionHandler;", "Lcom/expedia/bookings/launch/mojo/MojoActionHandlerImpl;", "Lcom/expedia/bookings/launch/mojo/MojoActionHandler;", "bindsMojoActionHandler", "(Lcom/expedia/bookings/launch/mojo/MojoActionHandlerImpl;)Lcom/expedia/bookings/launch/mojo/MojoActionHandler;", "Lcom/expedia/profile/account/VrbexProfileViewModel;", "bindsVrbexProfileViewModel", "(Lcom/expedia/profile/account/VrbexProfileViewModel;)Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/engagement/util/EngagementBucketingUtilImpl;", "Lcom/expedia/bookings/engagement/util/EngagementBucketingUtil;", "bindsEngagementBucketingUtil", "(Lcom/expedia/bookings/engagement/util/EngagementBucketingUtilImpl;)Lcom/expedia/bookings/engagement/util/EngagementBucketingUtil;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface StoreFrontModule {
    @NotNull
    EgMagazineItemFactory EgMagazineFactory(@NotNull EgMagazineItemFactoryImpl impl);

    @NotNull
    TravelAdvisorBannerItemFactory TravelAdvisorBannerItemFactory(@NotNull TravelAdvisorBannerItemFactoryImpl impl);

    @NotNull
    TravelShopFactory TravelShopFactory(@NotNull TravelShopFactoryImpl impl);

    @ActivityScope
    @NotNull
    AbandonedCheckoutItemFactory bindAbandonedCheckoutItemFactory(@NotNull AbandonedCheckoutItemFactoryImpl impl);

    @ActivityScope
    @NotNull
    GlobalNavHeaderWithFocusedSearchEntryFactory bindGlobalNavHeaderWithFocusedSearchEntryFactory(@NotNull GlobalNavHeaderWithFocusedSearchEntryFactoryImpl impl);

    @ActivityScope
    @NotNull
    ProductSelectorItemFactory bindProductSelectorItemFactory(@NotNull ProductSelectorItemFactoryImpl impl);

    @ActivityScope
    @NotNull
    SavedUpComingTripsItemFactory bindSavedUpComingTripItemFactory(@NotNull SavedUpComingTripsItemFactoryImpl impl);

    @NotNull
    StoriesCarouselTracking bindStoriesCarouselTracking(@NotNull StoriesCarouselTrackingImpl impl);

    @ActivityScope
    @NotNull
    AirAttachCardFactory bindsAirAttachCardFactory(@NotNull AirAttachCardFactoryImpl impl);

    @ViewModelKey(BlockingBannerDialogViewModel.class)
    @NotNull
    AbstractC4086d1 bindsBlockingBannerDialogViewModel(@NotNull BlockingBannerDialogViewModelImpl viewModel);

    @ActivityScope
    @NotNull
    BookedTripFilter bindsBookedTripFilter(@NotNull TripFolderFilterUtil impl);

    @ActivityScope
    @NotNull
    CategoricalRecommendationsAnalyticsActionHandler bindsCategoricalRecommendationsAnalyticsActionHandler(@NotNull CategoricalRecommendationsAnalyticsActionHandlerImpl impl);

    @ActivityScope
    @NotNull
    ChatBotUrlDialogFragmentFactory bindsChatBotUrlDialogFragmentFactory(@NotNull ChatBotUrlDialogFragmentFactoryImpl impl);

    @ActivityScope
    @NotNull
    CollectionsAnalyticsActionHandler bindsCollectionsAnalyticsActionHandler(@NotNull CollectionsAnalyticsActionHandlerImpl impl);

    @NotNull
    CollectionsCarouselItemFactory bindsCollectionsCarouselItemFactory(@NotNull CollectionsCarouselItemFactoryImpl impl);

    @ActivityScope
    @NotNull
    CouponCardItemFactory bindsCouponCardItemFactory(@NotNull CouponCardItemFactoryImpl impl);

    @ActivityScope
    @NotNull
    StorefrontDeeplinkActionHandler bindsDeeplinkActionHandler(@NotNull StorefrontDeeplinkActionHandlerImpl impl);

    @ActivityScope
    @NotNull
    DestinationRecommendationAnalyticsActionHandler bindsDestinationRecommendationAnalyticsActionHandler(@NotNull DestinationRecommendationAnalyticsActionHandlerImpl impl);

    @NotNull
    DestinationRecommendationItemFactory bindsDestinationRecommendationItemFactory(@NotNull DestinationRecommendationItemFactoryImpl impl);

    @ActivityScope
    @NotNull
    EngagementBucketingUtil bindsEngagementBucketingUtil(@NotNull EngagementBucketingUtilImpl impl);

    @NotNull
    FlightsCollectionCarouselItemFactory bindsFlightsCollectionCarousel(@NotNull FlightsCollectionCarouselItemFactoryImpl impl);

    @ActivityScope
    @NotNull
    FnFStoreFrontItemFactory bindsFnFStorefrontItemsFactory(@NotNull FnFStorefrontItemFactoryImpl impl);

    @ActivityScope
    @NotNull
    HomeScreenTrackNameProvider bindsHomeScreenTemplate(@NotNull HomeScreenTrackNameProviderImpl impl);

    @ViewModelKey(HomeScreenViewModel.class)
    @NotNull
    AbstractC4086d1 bindsHomeScreenViewModel(@NotNull HomeScreenViewModelImpl impl);

    @ActivityScope
    @NotNull
    StorefrontImpressionActionHandler bindsImpressionActionHandler(@NotNull StorefrontImpressionActionHandlerImpl impl);

    @ActivityScope
    @NotNull
    InsurtechPostPurchaseActionHandler bindsInsurtechPostPurchaseActionHandler(@NotNull InsurtechPostPurchaseActionHandlerImpl impl);

    @ActivityScope
    @NotNull
    LaunchTrackingPageEventProvider bindsLaunchPageEventProvider(@NotNull LaunchTrackingPageEventProviderImpl impl);

    @ActivityScope
    @NotNull
    LaunchSectionHeaderDataItemFactory bindsLaunchSectionHeaderDataItemFactory(@NotNull LaunchSectionHeaderDataItemFactoryImpl impl);

    @ActivityScope
    @NotNull
    LaunchTabViewModelFactory bindsLaunchTabViewModelFactory(@NotNull LaunchTabViewModelFactoryImpl impl);

    @ActivityScope
    @NotNull
    LaunchTracking bindsLaunchTracking(@NotNull LaunchTrackingImpl impl);

    @ViewModelKey(ChatBotUrlDialogFragmentViewModel.class)
    @NotNull
    AbstractC4086d1 bindsLoadChatBotFragmentViewModel(@NotNull ChatBotUrlDialogFragmentViewModelImpl viewModel);

    @ActivityScope
    @NotNull
    LobInfoProvider bindsLobInfoProvider(@NotNull LobInfoProviderImpl impl);

    @ActivityScope
    @NotNull
    ManagedBannerActionHandler bindsManagedBannerActionHandler(@NotNull ManagedBannerActionHandlerImpl impl);

    @ActivityScope
    @NotNull
    MarqueeItemFactory bindsMarqueeItemFactory(@NotNull MarqueeItemFactoryImpl impl);

    @ActivityScope
    @NotNull
    MerchActionHandler bindsMerchActionHandler(@NotNull MerchActionHandlerImpl impl);

    @ViewModelKey(MerchandisingArchViewModel.class)
    @NotNull
    AbstractC4086d1 bindsMerchandisingArchViewModel(@NotNull MerchandisingArchViewModel viewModel);

    @ActivityScope
    @NotNull
    MerchandisingCardViewModelFactory bindsMerchandisingCardViewModelFactory(@NotNull MerchandisingCardViewModelFactoryImpl impl);

    @ActivityScope
    @NotNull
    MerchandisingDataItemFactory bindsMerchandisingDataItemFactory(@NotNull MerchandisingDataItemFactoryImpl impl);

    @ActivityScope
    @NotNull
    MerchandisingScreenTracking bindsMerchandisingScreenTracking(@NotNull MerchandisingScreenTrackingImpl impl);

    @ActivityScope
    @NotNull
    MojoActionHandler bindsMojoActionHandler(@NotNull MojoActionHandlerImpl impl);

    @ActivityScope
    @NotNull
    NavigateToFlightsListingActionHandler bindsNavigateToFlightsListingActionHandler(@NotNull NavigateToFlightsListingActionHandlerImpl impl);

    @ActivityScope
    @NotNull
    NavigateToProfileActionHandler bindsNavigateToProfileActionHandler(@NotNull NavigateToProfileActionHandlerImpl impl);

    @ActivityScope
    @NotNull
    OffersRecommendationAnalyticsActionHandler bindsOffersRecommendationAnalyticsActionHandler(@NotNull OffersRecommendationAnalyticsActionHandlerImpl impl);

    @ActivityScope
    @NotNull
    OffersRecommendationInfoActionHandler bindsOffersRecommendationInfoActionHandler(@NotNull OffersRecommendationInfoActionHandlerImpl impl);

    @ActivityScope
    @NotNull
    OneIdentityItemFactory bindsOneIdentityBannerItemFactory(@NotNull OneIdentityItemFactoryImpl impl);

    @ActivityScope
    @NotNull
    OneKeyLoyaltyBannerActionHandler bindsOneKeyLoyaltyBannerActionHandler(@NotNull OneKeyLoyaltyBannerActionHandlerImpl impl);

    @NotNull
    PackagesCollectionCarouselItemFactory bindsPackageCollectionCarousel(@NotNull PackagesCollectionCarouselItemFactoryImpl impl);

    @ActivityScope
    @NotNull
    PriceInsightActionHandler bindsPriceInsightActionHandlerActionHandler(@NotNull PriceInsightActionHandlerImpl impl);

    @ActivityScope
    @NotNull
    PriceInsightHSTracking bindsPriceInsightHSTracking(@NotNull PriceInsightHSTrackingImpl impl);

    @ActivityScope
    @NotNull
    PriceInsightItemFactory bindsPriceInsightItemFactory(@NotNull PriceInsightItemFactoryImpl impl);

    @ActivityScope
    @NotNull
    PriceInsightRepoHandler bindsPriceInsightRepoHandler(@NotNull PriceInsightRepoHandlerImpl handler);

    @NotNull
    PropertyTypesCarouselItemFactory bindsPropertyTypesCarouselItemFactory(@NotNull PropertyTypesCarouselItemFactoryImpl impl);

    @ActivityScope
    @NotNull
    RecentSearchesCarouselActionHandler bindsRecentSearchesCarouselActionHandler(@NotNull RecentSearchesCarouselActionHandlerImpl impl);

    @ActivityScope
    @NotNull
    RecentTripsReviewCollectionItemFactory bindsRecentTripsReviewCollectionCarouselFactory(@NotNull RecentTripsReviewCollectionItemFactoryImpl impl);

    @ActivityScope
    @NotNull
    ReferFriendItemFactory bindsReferFriendItemFactory(@NotNull ReferFriendItemFactoryImpl impl);

    @ActivityScope
    @NotNull
    ReferFriendSectionFactory bindsReferFriendSectionFactory(@NotNull ReferFriendSectionFactoryImpl impl);

    @ActivityScope
    @NotNull
    SponsoredContentClickActionHandler bindsSponsoredContentClickActionHandler(@NotNull SponsoredContentClickActionHandlerImpl impl);

    @ActivityScope
    @NotNull
    StorefrontActionHandler bindsStorefrontActionHandler(@NotNull StorefrontActionHandlerImpl impl);

    @ActivityScope
    @NotNull
    StorefrontDebounceProvider bindsStorefrontDebounceProvider(@NotNull StorefrontDebounceProviderImpl impl);

    @ActivityScope
    @NotNull
    StorefrontItemFactory bindsStorefrontItemsFactory(@NotNull StorefrontItemFactoryImpl impl);

    @ActivityScope
    @NotNull
    CouponCardItemProvider bindsStorefrontMessagingCardProvider(@NotNull CouponCardItemProviderImpl impl);

    @ActivityScope
    @NotNull
    StorefrontTripPlanningSectionFactory bindsStorefrontTripPlanningSectionFactory(@NotNull StorefrontTripPlanningSectionFactoryImpl impl);

    @NotNull
    SweepstakesItemFactory bindsSweepstakesItemFactory(@NotNull SweepstakesItemFactoryImpl impl);

    @ActivityScope
    @NotNull
    TripFolderStateHelper bindsTripFolderStateHelper(@NotNull TripFolderStateHelperImpl impl);

    @ActivityScope
    @NotNull
    TripPlanningCardViewModelFactory bindsTripPlanningCardViewModelFactory(@NotNull TripPlanningCardViewModelFactoryImpl impl);

    @ActivityScope
    @NotNull
    TripPlanningFullBleedImageItemFactory bindsTripPlanningFullBleedImageItemFactory(@NotNull TripPlanningFullBleedImageItemFactoryImpl impl);

    @ActivityScope
    @NotNull
    NavigateToTripsScreenHandler bindsTripsActionHandler(@NotNull NavigateToTripsScreenHandlerImpl impl);

    @ActivityScope
    @NotNull
    UISPrimeUserTraceIdFetcher bindsUISPrimeUserTraceIdFetcher(@NotNull UISPrimeUserTraceIdFetcherImpl impl);

    @NotNull
    UniqueStaysCarouselItemFactory bindsUniqueStaysCarousel(@NotNull UniqueStaysCarouselItemFactoryImpl impl);

    @ViewModelKey(UserReviewDialogViewModel.class)
    @NotNull
    AbstractC4086d1 bindsUserReviewDialogViewModel(@NotNull UserReviewDialogViewModelImpl viewModel);

    @NotNull
    ValuePropCarouselItemFactory bindsValuePropCarouselItemFactory(@NotNull ValuePropCarouselItemFactoryImpl impl);

    @ViewModelKey(VrbexProfileViewModel.class)
    @NotNull
    AbstractC4086d1 bindsVrbexProfileViewModel(@NotNull VrbexProfileViewModel impl);

    @ActivityScope
    @NotNull
    MerchSectionFactory binsMerchSectionFactory(@NotNull MerchSectionFactoryImpl impl);

    @ActivityScope
    @NotNull
    ProfileNavigationEventProducer provideProfileNavigationEventProducer(@NotNull ProfileNavigationEventProducerImpl impl);
}
