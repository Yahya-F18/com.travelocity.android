package com.expedia.bookings.storefront;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.globalnav.GlobalNavHeaderFactory;
import com.expedia.bookings.androidcommon.merch.MerchItemFactory;
import com.expedia.bookings.androidcommon.signin.SignInPromptItemFactory;
import com.expedia.bookings.androidcommon.template.block.BlockInfoFactory;
import com.expedia.bookings.androidcommon.utils.SettingUtilsWrapper;
import com.expedia.bookings.customer.TravelAdvisorBannerItemFactory;
import com.expedia.bookings.engagement.EgMagazineItemFactory;
import com.expedia.bookings.engagement.TravelShopFactory;
import com.expedia.bookings.engagement.home.SweepstakesItemFactory;
import com.expedia.bookings.engagement.util.EngagementBucketingUtil;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.itin.tripstore.utils.BookedTripFilter;
import com.expedia.bookings.launch.CollectionsCarouselItemFactory;
import com.expedia.bookings.launch.OneKeyEnabledSource;
import com.expedia.bookings.launch.homeUtils.LogUtil;
import com.expedia.bookings.launch.propertytypes.PropertyTypesCarouselItemFactory;
import com.expedia.bookings.launch.reviewcollection.RecentTripsReviewCollectionItemFactory;
import com.expedia.bookings.launch.trip.SavedUpComingTripsItemFactory;
import com.expedia.bookings.launch.valueprop.ValuePropCarouselItemFactory;
import com.expedia.bookings.launch.widget.LaunchListLogic;
import com.expedia.bookings.oneidentity.OneIdentityItemFactory;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.storefront.airattach.AirAttachCardFactory;
import com.expedia.bookings.storefront.categoricalrecommendations.CategoricalRecommendationsItemFactory;
import com.expedia.bookings.storefront.collections.CollectionsBucketingHelper;
import com.expedia.bookings.storefront.collections.FlightsCollectionCarouselItemFactory;
import com.expedia.bookings.storefront.collections.PackagesCollectionCarouselItemFactory;
import com.expedia.bookings.storefront.destinationrecommendation.DestinationRecommendationItemFactory;
import com.expedia.bookings.storefront.globalnav.AbandonedCheckoutItemFactory;
import com.expedia.bookings.storefront.merch.MerchSectionFactory;
import com.expedia.bookings.storefront.mojo.mojofactory.SDUIMojoDataFactory;
import com.expedia.bookings.storefront.priceinsight.PriceInsightItemFactory;
import com.expedia.bookings.storefront.referFriend.ReferFriendSectionFactory;
import com.expedia.bookings.storefront.rewards.LaunchRewardsDataItemFactory;
import com.expedia.bookings.storefront.searchentry.GlobalNavHeaderWithFocusedSearchEntryFactory;
import com.expedia.bookings.storefront.searchentry.ProductSelectorItemFactory;
import com.expedia.bookings.storefront.sponsoredcontent.marquee.MarqueeItemFactory;
import com.expedia.bookings.storefront.uniquestays.UniqueStaysCarouselItemFactory;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.vac.AIAgentItemFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class StorefrontItemFactoryImpl_Factory implements InterfaceC86007c<StorefrontItemFactoryImpl> {
    private final InterfaceC83974a<AbandonedCheckoutItemFactory> abandonedCheckoutItemFactoryProvider;
    private final InterfaceC83974a<AIAgentItemFactory> aiAgentItemFactoryProvider;
    private final InterfaceC83974a<AirAttachCardFactory> airAttachCardFactoryProvider;
    private final InterfaceC83974a<BlockInfoFactory> blockInfoFactoryProvider;
    private final InterfaceC83974a<BookedTripFilter> bookedTripFilterProvider;
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<CategoricalRecommendationsItemFactory> categoricalRecommendationsItemFactoryProvider;
    private final InterfaceC83974a<CollectionsBucketingHelper> collectionsBucketingHelperProvider;
    private final InterfaceC83974a<CollectionsCarouselItemFactory> collectionsCarouselItemFactoryProvider;
    private final InterfaceC83974a<DestinationRecommendationItemFactory> destinationRecommendationItemFactoryProvider;
    private final InterfaceC83974a<EgMagazineItemFactory> egMagazineItemFactoryProvider;
    private final InterfaceC83974a<EngagementBucketingUtil> engagementBucketingUtilProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<FlightsCollectionCarouselItemFactory> flightsCollectionCarouselItemFactoryProvider;
    private final InterfaceC83974a<GlobalNavHeaderFactory> globalNavHeaderFactoryProvider;
    private final InterfaceC83974a<GlobalNavHeaderWithFocusedSearchEntryFactory> globalNavHeaderWithFocusedSearchEntryFactoryProvider;
    private final InterfaceC83974a<OneKeyEnabledSource> isOneKeyEnabledSourceProvider;
    private final InterfaceC83974a<LaunchListLogic> launchListLogicProvider;
    private final InterfaceC83974a<LogUtil> logUtilProvider;
    private final InterfaceC83974a<MarqueeItemFactory> marqueeItemFactoryProvider;
    private final InterfaceC83974a<MerchItemFactory> merchItemFactoryProvider;
    private final InterfaceC83974a<MerchSectionFactory> merchSectionFactoryProvider;
    private final InterfaceC83974a<SDUIMojoDataFactory> mojoFactoryProvider;
    private final InterfaceC83974a<OneIdentityItemFactory> oneIdentityFactoryProvider;
    private final InterfaceC83974a<PackagesCollectionCarouselItemFactory> packagesCollectionCarouselItemFactoryProvider;
    private final InterfaceC83974a<PriceInsightItemFactory> priceInsightItemFactoryProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<ProductSelectorItemFactory> productSelectorItemFactoryProvider;
    private final InterfaceC83974a<PropertyTypesCarouselItemFactory> propertyTypesCarouselItemFactoryProvider;
    private final InterfaceC83974a<RecentTripsReviewCollectionItemFactory> recentTripsReviewCollectionItemFactoryProvider;
    private final InterfaceC83974a<ReferFriendSectionFactory> referFriendSectionFactoryProvider;
    private final InterfaceC83974a<LaunchRewardsDataItemFactory> rewardItemFactoryProvider;
    private final InterfaceC83974a<SavedUpComingTripsItemFactory> savedUpcomingTripsItemFactoryProvider;
    private final InterfaceC83974a<SettingUtilsWrapper> settingUtilsProvider;
    private final InterfaceC83974a<SignInPromptItemFactory> signInPromptItemFactoryProvider;
    private final InterfaceC83974a<SweepstakesItemFactory> sweepstakesItemFactoryProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlTestEvaluatorProvider;
    private final InterfaceC83974a<TravelAdvisorBannerItemFactory> travelAdvisorBannerProvider;
    private final InterfaceC83974a<TravelShopFactory> travelShopFactoryProvider;
    private final InterfaceC83974a<UniqueStaysCarouselItemFactory> uniqueStaysCarouselItemFactoryProvider;
    private final InterfaceC83974a<ValuePropCarouselItemFactory> valuePropCarouselItemFactoryProvider;

    public StorefrontItemFactoryImpl_Factory(InterfaceC83974a<SignInPromptItemFactory> interfaceC83974a, InterfaceC83974a<GlobalNavHeaderFactory> interfaceC83974a2, InterfaceC83974a<MerchItemFactory> interfaceC83974a3, InterfaceC83974a<MarqueeItemFactory> interfaceC83974a4, InterfaceC83974a<ValuePropCarouselItemFactory> interfaceC83974a5, InterfaceC83974a<BookedTripFilter> interfaceC83974a6, InterfaceC83974a<AirAttachCardFactory> interfaceC83974a7, InterfaceC83974a<FeatureSource> interfaceC83974a8, InterfaceC83974a<LaunchListLogic> interfaceC83974a9, InterfaceC83974a<ReferFriendSectionFactory> interfaceC83974a10, InterfaceC83974a<MerchSectionFactory> interfaceC83974a11, InterfaceC83974a<PriceInsightItemFactory> interfaceC83974a12, InterfaceC83974a<TnLEvaluator> interfaceC83974a13, InterfaceC83974a<LaunchRewardsDataItemFactory> interfaceC83974a14, InterfaceC83974a<OneIdentityItemFactory> interfaceC83974a15, InterfaceC83974a<SavedUpComingTripsItemFactory> interfaceC83974a16, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a17, InterfaceC83974a<PropertyTypesCarouselItemFactory> interfaceC83974a18, InterfaceC83974a<RecentTripsReviewCollectionItemFactory> interfaceC83974a19, InterfaceC83974a<AIAgentItemFactory> interfaceC83974a20, InterfaceC83974a<EngagementBucketingUtil> interfaceC83974a21, InterfaceC83974a<SweepstakesItemFactory> interfaceC83974a22, InterfaceC83974a<GlobalNavHeaderWithFocusedSearchEntryFactory> interfaceC83974a23, InterfaceC83974a<ProductSelectorItemFactory> interfaceC83974a24, InterfaceC83974a<CollectionsCarouselItemFactory> interfaceC83974a25, InterfaceC83974a<UniqueStaysCarouselItemFactory> interfaceC83974a26, InterfaceC83974a<TravelAdvisorBannerItemFactory> interfaceC83974a27, InterfaceC83974a<OneKeyEnabledSource> interfaceC83974a28, InterfaceC83974a<TravelShopFactory> interfaceC83974a29, InterfaceC83974a<EgMagazineItemFactory> interfaceC83974a30, InterfaceC83974a<AbandonedCheckoutItemFactory> interfaceC83974a31, InterfaceC83974a<PackagesCollectionCarouselItemFactory> interfaceC83974a32, InterfaceC83974a<FlightsCollectionCarouselItemFactory> interfaceC83974a33, InterfaceC83974a<DestinationRecommendationItemFactory> interfaceC83974a34, InterfaceC83974a<CategoricalRecommendationsItemFactory> interfaceC83974a35, InterfaceC83974a<BlockInfoFactory> interfaceC83974a36, InterfaceC83974a<CollectionsBucketingHelper> interfaceC83974a37, InterfaceC83974a<BuildConfigProvider> interfaceC83974a38, InterfaceC83974a<LogUtil> interfaceC83974a39, InterfaceC83974a<SettingUtilsWrapper> interfaceC83974a40, InterfaceC83974a<SDUIMojoDataFactory> interfaceC83974a41) {
        this.signInPromptItemFactoryProvider = interfaceC83974a;
        this.globalNavHeaderFactoryProvider = interfaceC83974a2;
        this.merchItemFactoryProvider = interfaceC83974a3;
        this.marqueeItemFactoryProvider = interfaceC83974a4;
        this.valuePropCarouselItemFactoryProvider = interfaceC83974a5;
        this.bookedTripFilterProvider = interfaceC83974a6;
        this.airAttachCardFactoryProvider = interfaceC83974a7;
        this.featureSourceProvider = interfaceC83974a8;
        this.launchListLogicProvider = interfaceC83974a9;
        this.referFriendSectionFactoryProvider = interfaceC83974a10;
        this.merchSectionFactoryProvider = interfaceC83974a11;
        this.priceInsightItemFactoryProvider = interfaceC83974a12;
        this.tnlTestEvaluatorProvider = interfaceC83974a13;
        this.rewardItemFactoryProvider = interfaceC83974a14;
        this.oneIdentityFactoryProvider = interfaceC83974a15;
        this.savedUpcomingTripsItemFactoryProvider = interfaceC83974a16;
        this.productFlavourFeatureConfigProvider = interfaceC83974a17;
        this.propertyTypesCarouselItemFactoryProvider = interfaceC83974a18;
        this.recentTripsReviewCollectionItemFactoryProvider = interfaceC83974a19;
        this.aiAgentItemFactoryProvider = interfaceC83974a20;
        this.engagementBucketingUtilProvider = interfaceC83974a21;
        this.sweepstakesItemFactoryProvider = interfaceC83974a22;
        this.globalNavHeaderWithFocusedSearchEntryFactoryProvider = interfaceC83974a23;
        this.productSelectorItemFactoryProvider = interfaceC83974a24;
        this.collectionsCarouselItemFactoryProvider = interfaceC83974a25;
        this.uniqueStaysCarouselItemFactoryProvider = interfaceC83974a26;
        this.travelAdvisorBannerProvider = interfaceC83974a27;
        this.isOneKeyEnabledSourceProvider = interfaceC83974a28;
        this.travelShopFactoryProvider = interfaceC83974a29;
        this.egMagazineItemFactoryProvider = interfaceC83974a30;
        this.abandonedCheckoutItemFactoryProvider = interfaceC83974a31;
        this.packagesCollectionCarouselItemFactoryProvider = interfaceC83974a32;
        this.flightsCollectionCarouselItemFactoryProvider = interfaceC83974a33;
        this.destinationRecommendationItemFactoryProvider = interfaceC83974a34;
        this.categoricalRecommendationsItemFactoryProvider = interfaceC83974a35;
        this.blockInfoFactoryProvider = interfaceC83974a36;
        this.collectionsBucketingHelperProvider = interfaceC83974a37;
        this.buildConfigProvider = interfaceC83974a38;
        this.logUtilProvider = interfaceC83974a39;
        this.settingUtilsProvider = interfaceC83974a40;
        this.mojoFactoryProvider = interfaceC83974a41;
    }

    public static StorefrontItemFactoryImpl_Factory create(InterfaceC83974a<SignInPromptItemFactory> interfaceC83974a, InterfaceC83974a<GlobalNavHeaderFactory> interfaceC83974a2, InterfaceC83974a<MerchItemFactory> interfaceC83974a3, InterfaceC83974a<MarqueeItemFactory> interfaceC83974a4, InterfaceC83974a<ValuePropCarouselItemFactory> interfaceC83974a5, InterfaceC83974a<BookedTripFilter> interfaceC83974a6, InterfaceC83974a<AirAttachCardFactory> interfaceC83974a7, InterfaceC83974a<FeatureSource> interfaceC83974a8, InterfaceC83974a<LaunchListLogic> interfaceC83974a9, InterfaceC83974a<ReferFriendSectionFactory> interfaceC83974a10, InterfaceC83974a<MerchSectionFactory> interfaceC83974a11, InterfaceC83974a<PriceInsightItemFactory> interfaceC83974a12, InterfaceC83974a<TnLEvaluator> interfaceC83974a13, InterfaceC83974a<LaunchRewardsDataItemFactory> interfaceC83974a14, InterfaceC83974a<OneIdentityItemFactory> interfaceC83974a15, InterfaceC83974a<SavedUpComingTripsItemFactory> interfaceC83974a16, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a17, InterfaceC83974a<PropertyTypesCarouselItemFactory> interfaceC83974a18, InterfaceC83974a<RecentTripsReviewCollectionItemFactory> interfaceC83974a19, InterfaceC83974a<AIAgentItemFactory> interfaceC83974a20, InterfaceC83974a<EngagementBucketingUtil> interfaceC83974a21, InterfaceC83974a<SweepstakesItemFactory> interfaceC83974a22, InterfaceC83974a<GlobalNavHeaderWithFocusedSearchEntryFactory> interfaceC83974a23, InterfaceC83974a<ProductSelectorItemFactory> interfaceC83974a24, InterfaceC83974a<CollectionsCarouselItemFactory> interfaceC83974a25, InterfaceC83974a<UniqueStaysCarouselItemFactory> interfaceC83974a26, InterfaceC83974a<TravelAdvisorBannerItemFactory> interfaceC83974a27, InterfaceC83974a<OneKeyEnabledSource> interfaceC83974a28, InterfaceC83974a<TravelShopFactory> interfaceC83974a29, InterfaceC83974a<EgMagazineItemFactory> interfaceC83974a30, InterfaceC83974a<AbandonedCheckoutItemFactory> interfaceC83974a31, InterfaceC83974a<PackagesCollectionCarouselItemFactory> interfaceC83974a32, InterfaceC83974a<FlightsCollectionCarouselItemFactory> interfaceC83974a33, InterfaceC83974a<DestinationRecommendationItemFactory> interfaceC83974a34, InterfaceC83974a<CategoricalRecommendationsItemFactory> interfaceC83974a35, InterfaceC83974a<BlockInfoFactory> interfaceC83974a36, InterfaceC83974a<CollectionsBucketingHelper> interfaceC83974a37, InterfaceC83974a<BuildConfigProvider> interfaceC83974a38, InterfaceC83974a<LogUtil> interfaceC83974a39, InterfaceC83974a<SettingUtilsWrapper> interfaceC83974a40, InterfaceC83974a<SDUIMojoDataFactory> interfaceC83974a41) {
        return new StorefrontItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25, interfaceC83974a26, interfaceC83974a27, interfaceC83974a28, interfaceC83974a29, interfaceC83974a30, interfaceC83974a31, interfaceC83974a32, interfaceC83974a33, interfaceC83974a34, interfaceC83974a35, interfaceC83974a36, interfaceC83974a37, interfaceC83974a38, interfaceC83974a39, interfaceC83974a40, interfaceC83974a41);
    }

    public static StorefrontItemFactoryImpl newInstance(SignInPromptItemFactory signInPromptItemFactory, GlobalNavHeaderFactory globalNavHeaderFactory, MerchItemFactory merchItemFactory, MarqueeItemFactory marqueeItemFactory, ValuePropCarouselItemFactory valuePropCarouselItemFactory, BookedTripFilter bookedTripFilter, AirAttachCardFactory airAttachCardFactory, FeatureSource featureSource, LaunchListLogic launchListLogic, ReferFriendSectionFactory referFriendSectionFactory, MerchSectionFactory merchSectionFactory, PriceInsightItemFactory priceInsightItemFactory, TnLEvaluator tnLEvaluator, LaunchRewardsDataItemFactory launchRewardsDataItemFactory, OneIdentityItemFactory oneIdentityItemFactory, SavedUpComingTripsItemFactory savedUpComingTripsItemFactory, ProductFlavourFeatureConfig productFlavourFeatureConfig, PropertyTypesCarouselItemFactory propertyTypesCarouselItemFactory, RecentTripsReviewCollectionItemFactory recentTripsReviewCollectionItemFactory, AIAgentItemFactory aIAgentItemFactory, EngagementBucketingUtil engagementBucketingUtil, SweepstakesItemFactory sweepstakesItemFactory, GlobalNavHeaderWithFocusedSearchEntryFactory globalNavHeaderWithFocusedSearchEntryFactory, ProductSelectorItemFactory productSelectorItemFactory, CollectionsCarouselItemFactory collectionsCarouselItemFactory, UniqueStaysCarouselItemFactory uniqueStaysCarouselItemFactory, TravelAdvisorBannerItemFactory travelAdvisorBannerItemFactory, OneKeyEnabledSource oneKeyEnabledSource, TravelShopFactory travelShopFactory, EgMagazineItemFactory egMagazineItemFactory, AbandonedCheckoutItemFactory abandonedCheckoutItemFactory, PackagesCollectionCarouselItemFactory packagesCollectionCarouselItemFactory, FlightsCollectionCarouselItemFactory flightsCollectionCarouselItemFactory, DestinationRecommendationItemFactory destinationRecommendationItemFactory, CategoricalRecommendationsItemFactory categoricalRecommendationsItemFactory, BlockInfoFactory blockInfoFactory, CollectionsBucketingHelper collectionsBucketingHelper, BuildConfigProvider buildConfigProvider, LogUtil logUtil, SettingUtilsWrapper settingUtilsWrapper, SDUIMojoDataFactory sDUIMojoDataFactory) {
        return new StorefrontItemFactoryImpl(signInPromptItemFactory, globalNavHeaderFactory, merchItemFactory, marqueeItemFactory, valuePropCarouselItemFactory, bookedTripFilter, airAttachCardFactory, featureSource, launchListLogic, referFriendSectionFactory, merchSectionFactory, priceInsightItemFactory, tnLEvaluator, launchRewardsDataItemFactory, oneIdentityItemFactory, savedUpComingTripsItemFactory, productFlavourFeatureConfig, propertyTypesCarouselItemFactory, recentTripsReviewCollectionItemFactory, aIAgentItemFactory, engagementBucketingUtil, sweepstakesItemFactory, globalNavHeaderWithFocusedSearchEntryFactory, productSelectorItemFactory, collectionsCarouselItemFactory, uniqueStaysCarouselItemFactory, travelAdvisorBannerItemFactory, oneKeyEnabledSource, travelShopFactory, egMagazineItemFactory, abandonedCheckoutItemFactory, packagesCollectionCarouselItemFactory, flightsCollectionCarouselItemFactory, destinationRecommendationItemFactory, categoricalRecommendationsItemFactory, blockInfoFactory, collectionsBucketingHelper, buildConfigProvider, logUtil, settingUtilsWrapper, sDUIMojoDataFactory);
    }

    @Override // xt3.InterfaceC83974a
    public StorefrontItemFactoryImpl get() {
        return newInstance(this.signInPromptItemFactoryProvider.get(), this.globalNavHeaderFactoryProvider.get(), this.merchItemFactoryProvider.get(), this.marqueeItemFactoryProvider.get(), this.valuePropCarouselItemFactoryProvider.get(), this.bookedTripFilterProvider.get(), this.airAttachCardFactoryProvider.get(), this.featureSourceProvider.get(), this.launchListLogicProvider.get(), this.referFriendSectionFactoryProvider.get(), this.merchSectionFactoryProvider.get(), this.priceInsightItemFactoryProvider.get(), this.tnlTestEvaluatorProvider.get(), this.rewardItemFactoryProvider.get(), this.oneIdentityFactoryProvider.get(), this.savedUpcomingTripsItemFactoryProvider.get(), this.productFlavourFeatureConfigProvider.get(), this.propertyTypesCarouselItemFactoryProvider.get(), this.recentTripsReviewCollectionItemFactoryProvider.get(), this.aiAgentItemFactoryProvider.get(), this.engagementBucketingUtilProvider.get(), this.sweepstakesItemFactoryProvider.get(), this.globalNavHeaderWithFocusedSearchEntryFactoryProvider.get(), this.productSelectorItemFactoryProvider.get(), this.collectionsCarouselItemFactoryProvider.get(), this.uniqueStaysCarouselItemFactoryProvider.get(), this.travelAdvisorBannerProvider.get(), this.isOneKeyEnabledSourceProvider.get(), this.travelShopFactoryProvider.get(), this.egMagazineItemFactoryProvider.get(), this.abandonedCheckoutItemFactoryProvider.get(), this.packagesCollectionCarouselItemFactoryProvider.get(), this.flightsCollectionCarouselItemFactoryProvider.get(), this.destinationRecommendationItemFactoryProvider.get(), this.categoricalRecommendationsItemFactoryProvider.get(), this.blockInfoFactoryProvider.get(), this.collectionsBucketingHelperProvider.get(), this.buildConfigProvider.get(), this.logUtilProvider.get(), this.settingUtilsProvider.get(), this.mojoFactoryProvider.get());
    }
}
