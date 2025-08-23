package com.expedia.bookings.storefront.fastnfurious;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.globalnav.GlobalNavHeaderFactory;
import com.expedia.bookings.androidcommon.uilistitem.MojoItem;
import com.expedia.bookings.androidcommon.uilistitem.PickUpWhereYouLeftOffHeaderItem;
import com.expedia.bookings.androidcommon.uilistitem.PriceInsightItem;
import com.expedia.bookings.androidcommon.uilistitem.RecentlyViewedPropertiesV2Item;
import com.expedia.bookings.engagement.TravelShopFactory;
import com.expedia.bookings.launch.CollectionsCarouselItemFactory;
import com.expedia.bookings.launch.HomeContinueUserStateModules;
import com.expedia.bookings.launch.MojoCollection;
import com.expedia.bookings.launch.propertytypes.PropertyTypesCarouselItemFactory;
import com.expedia.bookings.oneidentity.OneIdentityItemFactory;
import com.expedia.bookings.storefront.collections.CollectionsBucketingHelper;
import com.expedia.bookings.storefront.collections.FlightsCollectionCarouselItemFactory;
import com.expedia.bookings.storefront.collections.PackagesCollectionCarouselItemFactory;
import com.expedia.bookings.storefront.destinationrecommendation.DestinationRecommendationItemFactory;
import com.expedia.bookings.storefront.globalnav.AbandonedCheckoutItemFactory;
import com.expedia.bookings.storefront.priceinsight.PriceInsightItemFactory;
import com.expedia.bookings.storefront.searchentry.ProductSelectorItemFactory;
import com.expedia.bookings.storefront.sponsoredcontent.marquee.MarqueeItemFactory;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.vac.AIAgentItemFactory;
import fo.DiscoveryRecentActivityModuleQuery;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import md0.s73;
import org.jetbrains.annotations.NotNull;
import ss.AbandonedCheckoutQuery;
import uz2.AbstractC76863d;

/* compiled from: FnFStoreFrontItemFactory.kt */
@Metadata(m122959d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u0089\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J!\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b)\u0010*J7\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b0\u00101J5\u00102\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b2\u00103Jå\u0001\u0010U\u001a\b\u0012\u0004\u0012\u00020M072\u0006\u00104\u001a\u00020(2\u0006\u00106\u001a\u0002052\f\u00109\u001a\b\u0012\u0004\u0012\u000208072\b\u0010.\u001a\u0004\u0018\u00010-2\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020:\u0018\u0001072\b\u0010=\u001a\u0004\u0018\u00010<2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010?\u001a\u0004\u0018\u00010>2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020>072\b\u0010B\u001a\u0004\u0018\u00010A2\b\u0010D\u001a\u0004\u0018\u00010C2\b\u0010F\u001a\u0004\u0018\u00010E2\b\u0010H\u001a\u0004\u0018\u00010G2\b\u0010J\u001a\u0004\u0018\u00010I2\b\u0010L\u001a\u0004\u0018\u00010K2\b\u0010N\u001a\u0004\u0018\u00010M2\b\u0010P\u001a\u0004\u0018\u00010O2\b\u0010R\u001a\u0004\u0018\u00010Q2\u0006\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bU\u0010VR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010WR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010XR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010YR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010ZR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010[R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\\R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010]R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010^R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010_R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010`R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010aR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010bR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010cR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010eR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010f¨\u0006g"}, m122960d2 = {"Lcom/expedia/bookings/storefront/fastnfurious/FnFStorefrontItemFactoryImpl;", "Lcom/expedia/bookings/storefront/fastnfurious/FnFStoreFrontItemFactory;", "Lcom/expedia/bookings/androidcommon/globalnav/GlobalNavHeaderFactory;", "globalNavHeaderFactory", "Lcom/expedia/bookings/storefront/sponsoredcontent/marquee/MarqueeItemFactory;", "marqueeItemFactory", "Lcom/expedia/bookings/storefront/priceinsight/PriceInsightItemFactory;", "priceInsightItemFactory", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlTestEvaluator", "Lcom/expedia/bookings/oneidentity/OneIdentityItemFactory;", "oneIdentityFactory", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/launch/propertytypes/PropertyTypesCarouselItemFactory;", "propertyTypesCarouselItemFactory", "Lcom/expedia/bookings/vac/AIAgentItemFactory;", "aiAgentItemFactory", "Lcom/expedia/bookings/storefront/searchentry/ProductSelectorItemFactory;", "productSelectorItemFactory", "Lcom/expedia/bookings/launch/CollectionsCarouselItemFactory;", "collectionsCarouselItemFactory", "Lcom/expedia/bookings/engagement/TravelShopFactory;", "travelShopFactory", "Lcom/expedia/bookings/storefront/globalnav/AbandonedCheckoutItemFactory;", "abandonedCheckoutItemFactory", "Lcom/expedia/bookings/storefront/collections/PackagesCollectionCarouselItemFactory;", "packagesCollectionCarouselItemFactory", "Lcom/expedia/bookings/storefront/collections/FlightsCollectionCarouselItemFactory;", "flightsCollectionCarouselItemFactory", "Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationItemFactory;", "destinationRecommendationItemFactory", "Lcom/expedia/bookings/storefront/collections/CollectionsBucketingHelper;", "collectionsBucketingHelper", "<init>", "(Lcom/expedia/bookings/androidcommon/globalnav/GlobalNavHeaderFactory;Lcom/expedia/bookings/storefront/sponsoredcontent/marquee/MarqueeItemFactory;Lcom/expedia/bookings/storefront/priceinsight/PriceInsightItemFactory;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/oneidentity/OneIdentityItemFactory;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/launch/propertytypes/PropertyTypesCarouselItemFactory;Lcom/expedia/bookings/vac/AIAgentItemFactory;Lcom/expedia/bookings/storefront/searchentry/ProductSelectorItemFactory;Lcom/expedia/bookings/launch/CollectionsCarouselItemFactory;Lcom/expedia/bookings/engagement/TravelShopFactory;Lcom/expedia/bookings/storefront/globalnav/AbandonedCheckoutItemFactory;Lcom/expedia/bookings/storefront/collections/PackagesCollectionCarouselItemFactory;Lcom/expedia/bookings/storefront/collections/FlightsCollectionCarouselItemFactory;Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationItemFactory;Lcom/expedia/bookings/storefront/collections/CollectionsBucketingHelper;)V", "Lmd0/s73;", "lob", "Lcom/expedia/bookings/launch/MojoCollection;", "mojoCollection", "", "checkMojoRecentSearchesForLob", "(Lmd0/s73;Lcom/expedia/bookings/launch/MojoCollection;)Z", "Lcom/expedia/bookings/launch/HomeContinueUserStateModules;", "homeContinueUserStateModules", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;", "priceInsight", "Lcom/expedia/bookings/androidcommon/uilistitem/PickUpWhereYouLeftOffHeaderItem;", "createPUWYLOHeaderItem", "(Lmd0/s73;Lcom/expedia/bookings/launch/MojoCollection;Lcom/expedia/bookings/launch/HomeContinueUserStateModules;Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;)Lcom/expedia/bookings/androidcommon/uilistitem/PickUpWhereYouLeftOffHeaderItem;", "shouldDisplayPUWYLOHeader", "(Lmd0/s73;Lcom/expedia/bookings/launch/MojoCollection;Lcom/expedia/bookings/launch/HomeContinueUserStateModules;Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;)Z", "isSignedIn", "Lcom/expedia/bookings/launch/HomeFYBState;", "homeFYBV2State", "", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "tripFolders", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightLivePriceItem;", "priceInsightLivePrices", "Lcom/expedia/bookings/androidcommon/uilistitem/CouponCardItem;", "couponCard", "Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;", "merchHero", "merchCampaigns", "Lcom/expedia/bookings/launch/DestinationDiscoveryModules;", "destinationDiscoveryState", "Lcom/expedia/bookings/launch/ReferralCollectionState;", "referralCollectionState", "Lcom/expedia/bookings/androidcommon/uilistitem/OneKeyLoyaltyBannerItem;", "oneKeyLoyaltyBannerItem", "Lzf/a$b;", "inlineNotificationData", "Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;", "warmStartNameItem", "Lcom/expedia/bookings/launch/UpcomingSavedTripsAndReviewCollection;", "upcomingSavedTripsAndReviewCollections", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "storiesCard", "Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;", "locationInfoItem", "Lcom/expedia/bookings/launch/HomeCollectionsAndRecommendations;", "homeCollectionsAndRecommendations", "", "templateState", "fnfStoreFrontItems", "(ZLcom/expedia/bookings/launch/HomeFYBState;Ljava/util/List;Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;Ljava/util/List;Lcom/expedia/bookings/androidcommon/uilistitem/CouponCardItem;Lcom/expedia/bookings/launch/HomeContinueUserStateModules;Lcom/expedia/bookings/launch/MojoCollection;Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;Ljava/util/List;Lcom/expedia/bookings/launch/DestinationDiscoveryModules;Lcom/expedia/bookings/launch/ReferralCollectionState;Lcom/expedia/bookings/androidcommon/uilistitem/OneKeyLoyaltyBannerItem;Lzf/a$b;Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;Lcom/expedia/bookings/launch/UpcomingSavedTripsAndReviewCollection;Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;Lcom/expedia/bookings/launch/HomeCollectionsAndRecommendations;Ljava/lang/Object;)Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/globalnav/GlobalNavHeaderFactory;", "Lcom/expedia/bookings/storefront/sponsoredcontent/marquee/MarqueeItemFactory;", "Lcom/expedia/bookings/storefront/priceinsight/PriceInsightItemFactory;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/oneidentity/OneIdentityItemFactory;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/bookings/launch/propertytypes/PropertyTypesCarouselItemFactory;", "Lcom/expedia/bookings/vac/AIAgentItemFactory;", "Lcom/expedia/bookings/storefront/searchentry/ProductSelectorItemFactory;", "Lcom/expedia/bookings/launch/CollectionsCarouselItemFactory;", "Lcom/expedia/bookings/engagement/TravelShopFactory;", "Lcom/expedia/bookings/storefront/globalnav/AbandonedCheckoutItemFactory;", "Lcom/expedia/bookings/storefront/collections/PackagesCollectionCarouselItemFactory;", "Lcom/expedia/bookings/storefront/collections/FlightsCollectionCarouselItemFactory;", "Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationItemFactory;", "Lcom/expedia/bookings/storefront/collections/CollectionsBucketingHelper;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FnFStorefrontItemFactoryImpl implements FnFStoreFrontItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final AbandonedCheckoutItemFactory abandonedCheckoutItemFactory;

    @NotNull
    private final AIAgentItemFactory aiAgentItemFactory;

    @NotNull
    private final CollectionsBucketingHelper collectionsBucketingHelper;

    @NotNull
    private final CollectionsCarouselItemFactory collectionsCarouselItemFactory;

    @NotNull
    private final DestinationRecommendationItemFactory destinationRecommendationItemFactory;

    @NotNull
    private final FlightsCollectionCarouselItemFactory flightsCollectionCarouselItemFactory;

    @NotNull
    private final GlobalNavHeaderFactory globalNavHeaderFactory;

    @NotNull
    private final MarqueeItemFactory marqueeItemFactory;

    @NotNull
    private final OneIdentityItemFactory oneIdentityFactory;

    @NotNull
    private final PackagesCollectionCarouselItemFactory packagesCollectionCarouselItemFactory;

    @NotNull
    private final PriceInsightItemFactory priceInsightItemFactory;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final ProductSelectorItemFactory productSelectorItemFactory;

    @NotNull
    private final PropertyTypesCarouselItemFactory propertyTypesCarouselItemFactory;

    @NotNull
    private final TnLEvaluator tnlTestEvaluator;

    @NotNull
    private final TravelShopFactory travelShopFactory;

    /* compiled from: FnFStoreFrontItemFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[s73.values().length];
            try {
                iArr[s73.f199654l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s73.f199653k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public FnFStorefrontItemFactoryImpl(@NotNull GlobalNavHeaderFactory globalNavHeaderFactory, @NotNull MarqueeItemFactory marqueeItemFactory, @NotNull PriceInsightItemFactory priceInsightItemFactory, @NotNull TnLEvaluator tnlTestEvaluator, @NotNull OneIdentityItemFactory oneIdentityFactory, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull PropertyTypesCarouselItemFactory propertyTypesCarouselItemFactory, @NotNull AIAgentItemFactory aiAgentItemFactory, @NotNull ProductSelectorItemFactory productSelectorItemFactory, @NotNull CollectionsCarouselItemFactory collectionsCarouselItemFactory, @NotNull TravelShopFactory travelShopFactory, @NotNull AbandonedCheckoutItemFactory abandonedCheckoutItemFactory, @NotNull PackagesCollectionCarouselItemFactory packagesCollectionCarouselItemFactory, @NotNull FlightsCollectionCarouselItemFactory flightsCollectionCarouselItemFactory, @NotNull DestinationRecommendationItemFactory destinationRecommendationItemFactory, @NotNull CollectionsBucketingHelper collectionsBucketingHelper) {
        Intrinsics.checkNotNullParameter(globalNavHeaderFactory, "globalNavHeaderFactory");
        Intrinsics.checkNotNullParameter(marqueeItemFactory, "marqueeItemFactory");
        Intrinsics.checkNotNullParameter(priceInsightItemFactory, "priceInsightItemFactory");
        Intrinsics.checkNotNullParameter(tnlTestEvaluator, "tnlTestEvaluator");
        Intrinsics.checkNotNullParameter(oneIdentityFactory, "oneIdentityFactory");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(propertyTypesCarouselItemFactory, "propertyTypesCarouselItemFactory");
        Intrinsics.checkNotNullParameter(aiAgentItemFactory, "aiAgentItemFactory");
        Intrinsics.checkNotNullParameter(productSelectorItemFactory, "productSelectorItemFactory");
        Intrinsics.checkNotNullParameter(collectionsCarouselItemFactory, "collectionsCarouselItemFactory");
        Intrinsics.checkNotNullParameter(travelShopFactory, "travelShopFactory");
        Intrinsics.checkNotNullParameter(abandonedCheckoutItemFactory, "abandonedCheckoutItemFactory");
        Intrinsics.checkNotNullParameter(packagesCollectionCarouselItemFactory, "packagesCollectionCarouselItemFactory");
        Intrinsics.checkNotNullParameter(flightsCollectionCarouselItemFactory, "flightsCollectionCarouselItemFactory");
        Intrinsics.checkNotNullParameter(destinationRecommendationItemFactory, "destinationRecommendationItemFactory");
        Intrinsics.checkNotNullParameter(collectionsBucketingHelper, "collectionsBucketingHelper");
        this.globalNavHeaderFactory = globalNavHeaderFactory;
        this.marqueeItemFactory = marqueeItemFactory;
        this.priceInsightItemFactory = priceInsightItemFactory;
        this.tnlTestEvaluator = tnlTestEvaluator;
        this.oneIdentityFactory = oneIdentityFactory;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.propertyTypesCarouselItemFactory = propertyTypesCarouselItemFactory;
        this.aiAgentItemFactory = aiAgentItemFactory;
        this.productSelectorItemFactory = productSelectorItemFactory;
        this.collectionsCarouselItemFactory = collectionsCarouselItemFactory;
        this.travelShopFactory = travelShopFactory;
        this.abandonedCheckoutItemFactory = abandonedCheckoutItemFactory;
        this.packagesCollectionCarouselItemFactory = packagesCollectionCarouselItemFactory;
        this.flightsCollectionCarouselItemFactory = flightsCollectionCarouselItemFactory;
        this.destinationRecommendationItemFactory = destinationRecommendationItemFactory;
        this.collectionsBucketingHelper = collectionsBucketingHelper;
    }

    private final boolean checkMojoRecentSearchesForLob(s73 lob, MojoCollection mojoCollection) {
        if ((mojoCollection != null ? mojoCollection.getMojoRecentSearches() : null) == null) {
            return false;
        }
        for (MojoItem mojoItem : mojoCollection.getMojoRecentSearches()) {
            if (mojoItem.getLob() == lob && mojoItem.getElement() != null) {
                return true;
            }
        }
        return false;
    }

    private final PickUpWhereYouLeftOffHeaderItem createPUWYLOHeaderItem(s73 lob, MojoCollection mojoCollection, HomeContinueUserStateModules homeContinueUserStateModules, PriceInsightItem priceInsight) {
        if (C41063f.m123530q(s73.f199651i, s73.f199652j, s73.f199656n).contains(lob)) {
            return null;
        }
        return new PickUpWhereYouLeftOffHeaderItem(null, lob, shouldDisplayPUWYLOHeader(lob, mojoCollection, homeContinueUserStateModules, priceInsight), 1, null);
    }

    private final boolean shouldDisplayPUWYLOHeader(s73 lob, MojoCollection mojoCollection, HomeContinueUserStateModules homeContinueUserStateModules, PriceInsightItem priceInsight) {
        RecentlyViewedPropertiesV2Item recentlyViewedV2;
        AbstractC76863d<DiscoveryRecentActivityModuleQuery.Data> data;
        AbandonedCheckoutQuery.Data abandonedCheckout;
        int i14 = WhenMappings.$EnumSwitchMapping$0[lob.ordinal()];
        if (i14 != 1) {
            return i14 != 2 ? checkMojoRecentSearchesForLob(lob, mojoCollection) : priceInsight != null || checkMojoRecentSearchesForLob(s73.f199653k, mojoCollection);
        }
        if (((homeContinueUserStateModules == null || (abandonedCheckout = homeContinueUserStateModules.getAbandonedCheckout()) == null) ? null : abandonedCheckout.getAbandonedCheckout()) == null && !checkMojoRecentSearchesForLob(s73.f199654l, mojoCollection)) {
            if (((homeContinueUserStateModules == null || (recentlyViewedV2 = homeContinueUserStateModules.getRecentlyViewedV2()) == null || (data = recentlyViewedV2.getData()) == null) ? null : data.mo240752a()) != null) {
                DiscoveryRecentActivityModuleQuery.Data dataMo240752a = homeContinueUserStateModules.getRecentlyViewedV2().getData().mo240752a();
                if ((dataMo240752a != null ? dataMo240752a.getRecentActivitiesModule() : null) != null) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a6  */
    @Override // com.expedia.bookings.storefront.fastnfurious.FnFStoreFrontItemFactory
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.expedia.bookings.androidcommon.uilistitem.StorefrontItem> fnfStoreFrontItems(boolean r27, @org.jetbrains.annotations.NotNull com.expedia.bookings.launch.HomeFYBState r28, @org.jetbrains.annotations.NotNull java.util.List<com.expedia.bookings.itin.tripstore.data.TripFolder> r29, com.expedia.bookings.androidcommon.uilistitem.PriceInsightItem r30, java.util.List<com.expedia.bookings.androidcommon.uilistitem.PriceInsightLivePriceItem> r31, com.expedia.bookings.androidcommon.uilistitem.CouponCardItem r32, com.expedia.bookings.launch.HomeContinueUserStateModules r33, com.expedia.bookings.launch.MojoCollection r34, com.expedia.bookings.merchandising.data.MerchandisingCampaign r35, @org.jetbrains.annotations.NotNull java.util.List<com.expedia.bookings.merchandising.data.MerchandisingCampaign> r36, com.expedia.bookings.launch.DestinationDiscoveryModules r37, com.expedia.bookings.launch.ReferralCollectionState r38, com.expedia.bookings.androidcommon.uilistitem.OneKeyLoyaltyBannerItem r39, p809zf.InlineNotificationQuery.Data r40, com.expedia.bookings.androidcommon.uilistitem.WarmStartNameItem r41, com.expedia.bookings.launch.UpcomingSavedTripsAndReviewCollection r42, com.expedia.bookings.androidcommon.uilistitem.StorefrontItem r43, com.expedia.bookings.androidcommon.uilistitem.LocationInfoItem r44, com.expedia.bookings.launch.HomeCollectionsAndRecommendations r45, @org.jetbrains.annotations.NotNull java.lang.Object r46) {
        /*
            Method dump skipped, instructions count: 852
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.storefront.fastnfurious.FnFStorefrontItemFactoryImpl.fnfStoreFrontItems(boolean, com.expedia.bookings.launch.HomeFYBState, java.util.List, com.expedia.bookings.androidcommon.uilistitem.PriceInsightItem, java.util.List, com.expedia.bookings.androidcommon.uilistitem.CouponCardItem, com.expedia.bookings.launch.HomeContinueUserStateModules, com.expedia.bookings.launch.MojoCollection, com.expedia.bookings.merchandising.data.MerchandisingCampaign, java.util.List, com.expedia.bookings.launch.DestinationDiscoveryModules, com.expedia.bookings.launch.ReferralCollectionState, com.expedia.bookings.androidcommon.uilistitem.OneKeyLoyaltyBannerItem, zf.a$b, com.expedia.bookings.androidcommon.uilistitem.WarmStartNameItem, com.expedia.bookings.launch.UpcomingSavedTripsAndReviewCollection, com.expedia.bookings.androidcommon.uilistitem.StorefrontItem, com.expedia.bookings.androidcommon.uilistitem.LocationInfoItem, com.expedia.bookings.launch.HomeCollectionsAndRecommendations, java.lang.Object):java.util.List");
    }
}
