package com.expedia.bookings.dagger;

import com.expedia.bookings.data.pos.PointOfSaleProvider;
import com.expedia.bookings.deeplink.ActivityDeepLinkParser;
import com.expedia.bookings.deeplink.AffiliateShopDeeplinkParser;
import com.expedia.bookings.deeplink.CommunicationCenterDeepLinkParserHelper;
import com.expedia.bookings.deeplink.DeepLinkIntentExtra;
import com.expedia.bookings.deeplink.DeepLinkLogger;
import com.expedia.bookings.deeplink.FlightsMetaDeepLinkParser;
import com.expedia.bookings.deeplink.HomeDeepLinkParserHelper;
import com.expedia.bookings.deeplink.LandingDeepLinkParserHelper;
import com.expedia.bookings.deeplink.LegParser;
import com.expedia.bookings.deeplink.MarketingDeepLinkData;
import com.expedia.bookings.deeplink.MerchandisingCampaignDeepLinkParserHelper;
import com.expedia.bookings.deeplink.PointOfSaleDateFormatSource;
import com.expedia.bookings.deeplink.TripsDeepLinkParserHelper;
import com.expedia.bookings.deeplink.UniversalDeepLinkParser;
import com.expedia.bookings.deeplink.VrboDeepLinkParserHelper;
import com.expedia.bookings.deeplink.helper.AppGrowthParserHelper;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.sdui.deeplink.TripsDeepLinkParser;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterCommonModule_ProvideUniversalDeepLinkParserFactory implements InterfaceC86007c<UniversalDeepLinkParser> {
    private final InterfaceC83974a<ActivityDeepLinkParser> activityDeepLinkParserProvider;
    private final InterfaceC83974a<AffiliateShopDeeplinkParser> affiliateShopDeeplinkParserProvider;
    private final InterfaceC83974a<AppGrowthParserHelper> appGrowthParserHelperProvider;
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<CommunicationCenterDeepLinkParserHelper> communicationCenterDeepLinkParserHelperProvider;
    private final InterfaceC83974a<MarketingDeepLinkData> couponDeepLinkDataProvider;
    private final InterfaceC83974a<DeepLinkIntentExtra> deepLinkIntentExtraProvider;
    private final InterfaceC83974a<DeepLinkLogger> deepLinkLoggerProvider;
    private final InterfaceC83974a<Set<String>> domainSetProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<FlightsMetaDeepLinkParser> flightsMetaDeepLinkParserProvider;
    private final InterfaceC83974a<HomeDeepLinkParserHelper> homeDeepLinkParserHelperProvider;
    private final InterfaceC83974a<LandingDeepLinkParserHelper> landingDeepLinkParserHelperProvider;
    private final InterfaceC83974a<LegParser> legParserProvider;
    private final InterfaceC83974a<MerchandisingCampaignDeepLinkParserHelper> merchandisingCampaignDeepLinkParserHelperProvider;
    private final DeepLinkRouterCommonModule module;
    private final InterfaceC83974a<PointOfSaleDateFormatSource> pointOfSaleDateFormatSourceProvider;
    private final InterfaceC83974a<PointOfSaleProvider> pointOfSaleProvider;
    private final InterfaceC83974a<TripsDeepLinkParserHelper> tripsDeepLinkParserHelperProvider;
    private final InterfaceC83974a<TripsDeepLinkParser> tripsDeepLinkParserProvider;
    private final InterfaceC83974a<VrboDeepLinkParserHelper> vrboDeepLinkParserHelperProvider;

    public DeepLinkRouterCommonModule_ProvideUniversalDeepLinkParserFactory(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<PointOfSaleDateFormatSource> interfaceC83974a, InterfaceC83974a<TripsDeepLinkParserHelper> interfaceC83974a2, InterfaceC83974a<AppGrowthParserHelper> interfaceC83974a3, InterfaceC83974a<LegParser> interfaceC83974a4, InterfaceC83974a<FeatureSource> interfaceC83974a5, InterfaceC83974a<HomeDeepLinkParserHelper> interfaceC83974a6, InterfaceC83974a<ActivityDeepLinkParser> interfaceC83974a7, InterfaceC83974a<FlightsMetaDeepLinkParser> interfaceC83974a8, InterfaceC83974a<TripsDeepLinkParser> interfaceC83974a9, InterfaceC83974a<MerchandisingCampaignDeepLinkParserHelper> interfaceC83974a10, InterfaceC83974a<LandingDeepLinkParserHelper> interfaceC83974a11, InterfaceC83974a<PointOfSaleProvider> interfaceC83974a12, InterfaceC83974a<DeepLinkIntentExtra> interfaceC83974a13, InterfaceC83974a<Set<String>> interfaceC83974a14, InterfaceC83974a<VrboDeepLinkParserHelper> interfaceC83974a15, InterfaceC83974a<DeepLinkLogger> interfaceC83974a16, InterfaceC83974a<BuildConfigProvider> interfaceC83974a17, InterfaceC83974a<MarketingDeepLinkData> interfaceC83974a18, InterfaceC83974a<CommunicationCenterDeepLinkParserHelper> interfaceC83974a19, InterfaceC83974a<AffiliateShopDeeplinkParser> interfaceC83974a20) {
        this.module = deepLinkRouterCommonModule;
        this.pointOfSaleDateFormatSourceProvider = interfaceC83974a;
        this.tripsDeepLinkParserHelperProvider = interfaceC83974a2;
        this.appGrowthParserHelperProvider = interfaceC83974a3;
        this.legParserProvider = interfaceC83974a4;
        this.featureSourceProvider = interfaceC83974a5;
        this.homeDeepLinkParserHelperProvider = interfaceC83974a6;
        this.activityDeepLinkParserProvider = interfaceC83974a7;
        this.flightsMetaDeepLinkParserProvider = interfaceC83974a8;
        this.tripsDeepLinkParserProvider = interfaceC83974a9;
        this.merchandisingCampaignDeepLinkParserHelperProvider = interfaceC83974a10;
        this.landingDeepLinkParserHelperProvider = interfaceC83974a11;
        this.pointOfSaleProvider = interfaceC83974a12;
        this.deepLinkIntentExtraProvider = interfaceC83974a13;
        this.domainSetProvider = interfaceC83974a14;
        this.vrboDeepLinkParserHelperProvider = interfaceC83974a15;
        this.deepLinkLoggerProvider = interfaceC83974a16;
        this.buildConfigProvider = interfaceC83974a17;
        this.couponDeepLinkDataProvider = interfaceC83974a18;
        this.communicationCenterDeepLinkParserHelperProvider = interfaceC83974a19;
        this.affiliateShopDeeplinkParserProvider = interfaceC83974a20;
    }

    public static DeepLinkRouterCommonModule_ProvideUniversalDeepLinkParserFactory create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<PointOfSaleDateFormatSource> interfaceC83974a, InterfaceC83974a<TripsDeepLinkParserHelper> interfaceC83974a2, InterfaceC83974a<AppGrowthParserHelper> interfaceC83974a3, InterfaceC83974a<LegParser> interfaceC83974a4, InterfaceC83974a<FeatureSource> interfaceC83974a5, InterfaceC83974a<HomeDeepLinkParserHelper> interfaceC83974a6, InterfaceC83974a<ActivityDeepLinkParser> interfaceC83974a7, InterfaceC83974a<FlightsMetaDeepLinkParser> interfaceC83974a8, InterfaceC83974a<TripsDeepLinkParser> interfaceC83974a9, InterfaceC83974a<MerchandisingCampaignDeepLinkParserHelper> interfaceC83974a10, InterfaceC83974a<LandingDeepLinkParserHelper> interfaceC83974a11, InterfaceC83974a<PointOfSaleProvider> interfaceC83974a12, InterfaceC83974a<DeepLinkIntentExtra> interfaceC83974a13, InterfaceC83974a<Set<String>> interfaceC83974a14, InterfaceC83974a<VrboDeepLinkParserHelper> interfaceC83974a15, InterfaceC83974a<DeepLinkLogger> interfaceC83974a16, InterfaceC83974a<BuildConfigProvider> interfaceC83974a17, InterfaceC83974a<MarketingDeepLinkData> interfaceC83974a18, InterfaceC83974a<CommunicationCenterDeepLinkParserHelper> interfaceC83974a19, InterfaceC83974a<AffiliateShopDeeplinkParser> interfaceC83974a20) {
        return new DeepLinkRouterCommonModule_ProvideUniversalDeepLinkParserFactory(deepLinkRouterCommonModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20);
    }

    public static UniversalDeepLinkParser provideUniversalDeepLinkParser(DeepLinkRouterCommonModule deepLinkRouterCommonModule, PointOfSaleDateFormatSource pointOfSaleDateFormatSource, TripsDeepLinkParserHelper tripsDeepLinkParserHelper, AppGrowthParserHelper appGrowthParserHelper, LegParser legParser, FeatureSource featureSource, HomeDeepLinkParserHelper homeDeepLinkParserHelper, ActivityDeepLinkParser activityDeepLinkParser, FlightsMetaDeepLinkParser flightsMetaDeepLinkParser, TripsDeepLinkParser tripsDeepLinkParser, MerchandisingCampaignDeepLinkParserHelper merchandisingCampaignDeepLinkParserHelper, LandingDeepLinkParserHelper landingDeepLinkParserHelper, PointOfSaleProvider pointOfSaleProvider, DeepLinkIntentExtra deepLinkIntentExtra, Set<String> set, VrboDeepLinkParserHelper vrboDeepLinkParserHelper, DeepLinkLogger deepLinkLogger, BuildConfigProvider buildConfigProvider, MarketingDeepLinkData marketingDeepLinkData, CommunicationCenterDeepLinkParserHelper communicationCenterDeepLinkParserHelper, AffiliateShopDeeplinkParser affiliateShopDeeplinkParser) {
        return (UniversalDeepLinkParser) C86010f.m270122e(deepLinkRouterCommonModule.provideUniversalDeepLinkParser(pointOfSaleDateFormatSource, tripsDeepLinkParserHelper, appGrowthParserHelper, legParser, featureSource, homeDeepLinkParserHelper, activityDeepLinkParser, flightsMetaDeepLinkParser, tripsDeepLinkParser, merchandisingCampaignDeepLinkParserHelper, landingDeepLinkParserHelper, pointOfSaleProvider, deepLinkIntentExtra, set, vrboDeepLinkParserHelper, deepLinkLogger, buildConfigProvider, marketingDeepLinkData, communicationCenterDeepLinkParserHelper, affiliateShopDeeplinkParser));
    }

    @Override // xt3.InterfaceC83974a
    public UniversalDeepLinkParser get() {
        return provideUniversalDeepLinkParser(this.module, this.pointOfSaleDateFormatSourceProvider.get(), this.tripsDeepLinkParserHelperProvider.get(), this.appGrowthParserHelperProvider.get(), this.legParserProvider.get(), this.featureSourceProvider.get(), this.homeDeepLinkParserHelperProvider.get(), this.activityDeepLinkParserProvider.get(), this.flightsMetaDeepLinkParserProvider.get(), this.tripsDeepLinkParserProvider.get(), this.merchandisingCampaignDeepLinkParserHelperProvider.get(), this.landingDeepLinkParserHelperProvider.get(), this.pointOfSaleProvider.get(), this.deepLinkIntentExtraProvider.get(), this.domainSetProvider.get(), this.vrboDeepLinkParserHelperProvider.get(), this.deepLinkLoggerProvider.get(), this.buildConfigProvider.get(), this.couponDeepLinkDataProvider.get(), this.communicationCenterDeepLinkParserHelperProvider.get(), this.affiliateShopDeeplinkParserProvider.get());
    }
}
