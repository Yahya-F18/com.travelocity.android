package com.expedia.bookings.storefront.fastnfurious;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.globalnav.GlobalNavHeaderFactory;
import com.expedia.bookings.engagement.TravelShopFactory;
import com.expedia.bookings.launch.CollectionsCarouselItemFactory;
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
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FnFStorefrontItemFactoryImpl_Factory implements InterfaceC86007c<FnFStorefrontItemFactoryImpl> {
    private final InterfaceC83974a<AbandonedCheckoutItemFactory> abandonedCheckoutItemFactoryProvider;
    private final InterfaceC83974a<AIAgentItemFactory> aiAgentItemFactoryProvider;
    private final InterfaceC83974a<CollectionsBucketingHelper> collectionsBucketingHelperProvider;
    private final InterfaceC83974a<CollectionsCarouselItemFactory> collectionsCarouselItemFactoryProvider;
    private final InterfaceC83974a<DestinationRecommendationItemFactory> destinationRecommendationItemFactoryProvider;
    private final InterfaceC83974a<FlightsCollectionCarouselItemFactory> flightsCollectionCarouselItemFactoryProvider;
    private final InterfaceC83974a<GlobalNavHeaderFactory> globalNavHeaderFactoryProvider;
    private final InterfaceC83974a<MarqueeItemFactory> marqueeItemFactoryProvider;
    private final InterfaceC83974a<OneIdentityItemFactory> oneIdentityFactoryProvider;
    private final InterfaceC83974a<PackagesCollectionCarouselItemFactory> packagesCollectionCarouselItemFactoryProvider;
    private final InterfaceC83974a<PriceInsightItemFactory> priceInsightItemFactoryProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<ProductSelectorItemFactory> productSelectorItemFactoryProvider;
    private final InterfaceC83974a<PropertyTypesCarouselItemFactory> propertyTypesCarouselItemFactoryProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlTestEvaluatorProvider;
    private final InterfaceC83974a<TravelShopFactory> travelShopFactoryProvider;

    public FnFStorefrontItemFactoryImpl_Factory(InterfaceC83974a<GlobalNavHeaderFactory> interfaceC83974a, InterfaceC83974a<MarqueeItemFactory> interfaceC83974a2, InterfaceC83974a<PriceInsightItemFactory> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<OneIdentityItemFactory> interfaceC83974a5, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a6, InterfaceC83974a<PropertyTypesCarouselItemFactory> interfaceC83974a7, InterfaceC83974a<AIAgentItemFactory> interfaceC83974a8, InterfaceC83974a<ProductSelectorItemFactory> interfaceC83974a9, InterfaceC83974a<CollectionsCarouselItemFactory> interfaceC83974a10, InterfaceC83974a<TravelShopFactory> interfaceC83974a11, InterfaceC83974a<AbandonedCheckoutItemFactory> interfaceC83974a12, InterfaceC83974a<PackagesCollectionCarouselItemFactory> interfaceC83974a13, InterfaceC83974a<FlightsCollectionCarouselItemFactory> interfaceC83974a14, InterfaceC83974a<DestinationRecommendationItemFactory> interfaceC83974a15, InterfaceC83974a<CollectionsBucketingHelper> interfaceC83974a16) {
        this.globalNavHeaderFactoryProvider = interfaceC83974a;
        this.marqueeItemFactoryProvider = interfaceC83974a2;
        this.priceInsightItemFactoryProvider = interfaceC83974a3;
        this.tnlTestEvaluatorProvider = interfaceC83974a4;
        this.oneIdentityFactoryProvider = interfaceC83974a5;
        this.productFlavourFeatureConfigProvider = interfaceC83974a6;
        this.propertyTypesCarouselItemFactoryProvider = interfaceC83974a7;
        this.aiAgentItemFactoryProvider = interfaceC83974a8;
        this.productSelectorItemFactoryProvider = interfaceC83974a9;
        this.collectionsCarouselItemFactoryProvider = interfaceC83974a10;
        this.travelShopFactoryProvider = interfaceC83974a11;
        this.abandonedCheckoutItemFactoryProvider = interfaceC83974a12;
        this.packagesCollectionCarouselItemFactoryProvider = interfaceC83974a13;
        this.flightsCollectionCarouselItemFactoryProvider = interfaceC83974a14;
        this.destinationRecommendationItemFactoryProvider = interfaceC83974a15;
        this.collectionsBucketingHelperProvider = interfaceC83974a16;
    }

    public static FnFStorefrontItemFactoryImpl_Factory create(InterfaceC83974a<GlobalNavHeaderFactory> interfaceC83974a, InterfaceC83974a<MarqueeItemFactory> interfaceC83974a2, InterfaceC83974a<PriceInsightItemFactory> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<OneIdentityItemFactory> interfaceC83974a5, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a6, InterfaceC83974a<PropertyTypesCarouselItemFactory> interfaceC83974a7, InterfaceC83974a<AIAgentItemFactory> interfaceC83974a8, InterfaceC83974a<ProductSelectorItemFactory> interfaceC83974a9, InterfaceC83974a<CollectionsCarouselItemFactory> interfaceC83974a10, InterfaceC83974a<TravelShopFactory> interfaceC83974a11, InterfaceC83974a<AbandonedCheckoutItemFactory> interfaceC83974a12, InterfaceC83974a<PackagesCollectionCarouselItemFactory> interfaceC83974a13, InterfaceC83974a<FlightsCollectionCarouselItemFactory> interfaceC83974a14, InterfaceC83974a<DestinationRecommendationItemFactory> interfaceC83974a15, InterfaceC83974a<CollectionsBucketingHelper> interfaceC83974a16) {
        return new FnFStorefrontItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16);
    }

    public static FnFStorefrontItemFactoryImpl newInstance(GlobalNavHeaderFactory globalNavHeaderFactory, MarqueeItemFactory marqueeItemFactory, PriceInsightItemFactory priceInsightItemFactory, TnLEvaluator tnLEvaluator, OneIdentityItemFactory oneIdentityItemFactory, ProductFlavourFeatureConfig productFlavourFeatureConfig, PropertyTypesCarouselItemFactory propertyTypesCarouselItemFactory, AIAgentItemFactory aIAgentItemFactory, ProductSelectorItemFactory productSelectorItemFactory, CollectionsCarouselItemFactory collectionsCarouselItemFactory, TravelShopFactory travelShopFactory, AbandonedCheckoutItemFactory abandonedCheckoutItemFactory, PackagesCollectionCarouselItemFactory packagesCollectionCarouselItemFactory, FlightsCollectionCarouselItemFactory flightsCollectionCarouselItemFactory, DestinationRecommendationItemFactory destinationRecommendationItemFactory, CollectionsBucketingHelper collectionsBucketingHelper) {
        return new FnFStorefrontItemFactoryImpl(globalNavHeaderFactory, marqueeItemFactory, priceInsightItemFactory, tnLEvaluator, oneIdentityItemFactory, productFlavourFeatureConfig, propertyTypesCarouselItemFactory, aIAgentItemFactory, productSelectorItemFactory, collectionsCarouselItemFactory, travelShopFactory, abandonedCheckoutItemFactory, packagesCollectionCarouselItemFactory, flightsCollectionCarouselItemFactory, destinationRecommendationItemFactory, collectionsBucketingHelper);
    }

    @Override // xt3.InterfaceC83974a
    public FnFStorefrontItemFactoryImpl get() {
        return newInstance(this.globalNavHeaderFactoryProvider.get(), this.marqueeItemFactoryProvider.get(), this.priceInsightItemFactoryProvider.get(), this.tnlTestEvaluatorProvider.get(), this.oneIdentityFactoryProvider.get(), this.productFlavourFeatureConfigProvider.get(), this.propertyTypesCarouselItemFactoryProvider.get(), this.aiAgentItemFactoryProvider.get(), this.productSelectorItemFactoryProvider.get(), this.collectionsCarouselItemFactoryProvider.get(), this.travelShopFactoryProvider.get(), this.abandonedCheckoutItemFactoryProvider.get(), this.packagesCollectionCarouselItemFactoryProvider.get(), this.flightsCollectionCarouselItemFactoryProvider.get(), this.destinationRecommendationItemFactoryProvider.get(), this.collectionsBucketingHelperProvider.get());
    }
}
