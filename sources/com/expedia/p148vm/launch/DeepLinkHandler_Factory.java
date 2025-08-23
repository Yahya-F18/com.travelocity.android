package com.expedia.p148vm.launch;

import com.expedia.analytics.platformentry.PlatformEntryDataCollector;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.deeplink.DeepLinkHandlerUtil;
import com.expedia.bookings.deeplink.DeepLinkIntentExtra;
import com.expedia.bookings.deeplink.DeepLinkLogger;
import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import com.expedia.bookings.notification.INotificationUtils;
import com.expedia.bookings.utils.DeepLinkUtils;
import com.expedia.bookings.utils.HttpUrlParser;
import com.expedia.bookings.utils.SEOCIDProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DeepLinkHandler_Factory implements InterfaceC86007c<DeepLinkHandler> {
    private final InterfaceC83974a<DeepLinkHandlerUtil> deepLinkHandlerUtilProvider;
    private final InterfaceC83974a<DeepLinkIntentExtra> deepLinkIntentExtraProvider;
    private final InterfaceC83974a<DeepLinkLogger> deepLinkLoggerProvider;
    private final InterfaceC83974a<DeepLinkUtils> deepLinkUtilsProvider;
    private final InterfaceC83974a<GoogleEngageTelemetry> googleEngageTelemetryProvider;
    private final InterfaceC83974a<HttpUrlParser> httpUrlParserProvider;
    private final InterfaceC83974a<INotificationUtils> notificationUtilsProvider;
    private final InterfaceC83974a<PlatformEntryDataCollector> platformEntryDataCollectorProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<SEOCIDProvider> seocidProvider;

    public DeepLinkHandler_Factory(InterfaceC83974a<DeepLinkUtils> interfaceC83974a, InterfaceC83974a<HttpUrlParser> interfaceC83974a2, InterfaceC83974a<DeepLinkHandlerUtil> interfaceC83974a3, InterfaceC83974a<SEOCIDProvider> interfaceC83974a4, InterfaceC83974a<DeepLinkIntentExtra> interfaceC83974a5, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a6, InterfaceC83974a<DeepLinkLogger> interfaceC83974a7, InterfaceC83974a<INotificationUtils> interfaceC83974a8, InterfaceC83974a<PlatformEntryDataCollector> interfaceC83974a9, InterfaceC83974a<GoogleEngageTelemetry> interfaceC83974a10) {
        this.deepLinkUtilsProvider = interfaceC83974a;
        this.httpUrlParserProvider = interfaceC83974a2;
        this.deepLinkHandlerUtilProvider = interfaceC83974a3;
        this.seocidProvider = interfaceC83974a4;
        this.deepLinkIntentExtraProvider = interfaceC83974a5;
        this.productFlavourFeatureConfigProvider = interfaceC83974a6;
        this.deepLinkLoggerProvider = interfaceC83974a7;
        this.notificationUtilsProvider = interfaceC83974a8;
        this.platformEntryDataCollectorProvider = interfaceC83974a9;
        this.googleEngageTelemetryProvider = interfaceC83974a10;
    }

    public static DeepLinkHandler_Factory create(InterfaceC83974a<DeepLinkUtils> interfaceC83974a, InterfaceC83974a<HttpUrlParser> interfaceC83974a2, InterfaceC83974a<DeepLinkHandlerUtil> interfaceC83974a3, InterfaceC83974a<SEOCIDProvider> interfaceC83974a4, InterfaceC83974a<DeepLinkIntentExtra> interfaceC83974a5, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a6, InterfaceC83974a<DeepLinkLogger> interfaceC83974a7, InterfaceC83974a<INotificationUtils> interfaceC83974a8, InterfaceC83974a<PlatformEntryDataCollector> interfaceC83974a9, InterfaceC83974a<GoogleEngageTelemetry> interfaceC83974a10) {
        return new DeepLinkHandler_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10);
    }

    public static DeepLinkHandler newInstance(DeepLinkUtils deepLinkUtils, HttpUrlParser httpUrlParser, DeepLinkHandlerUtil deepLinkHandlerUtil, SEOCIDProvider sEOCIDProvider, DeepLinkIntentExtra deepLinkIntentExtra, ProductFlavourFeatureConfig productFlavourFeatureConfig, DeepLinkLogger deepLinkLogger, INotificationUtils iNotificationUtils, PlatformEntryDataCollector platformEntryDataCollector, GoogleEngageTelemetry googleEngageTelemetry) {
        return new DeepLinkHandler(deepLinkUtils, httpUrlParser, deepLinkHandlerUtil, sEOCIDProvider, deepLinkIntentExtra, productFlavourFeatureConfig, deepLinkLogger, iNotificationUtils, platformEntryDataCollector, googleEngageTelemetry);
    }

    @Override // xt3.InterfaceC83974a
    public DeepLinkHandler get() {
        return newInstance(this.deepLinkUtilsProvider.get(), this.httpUrlParserProvider.get(), this.deepLinkHandlerUtilProvider.get(), this.seocidProvider.get(), this.deepLinkIntentExtraProvider.get(), this.productFlavourFeatureConfigProvider.get(), this.deepLinkLoggerProvider.get(), this.notificationUtilsProvider.get(), this.platformEntryDataCollectorProvider.get(), this.googleEngageTelemetryProvider.get());
    }
}
