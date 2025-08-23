package com.expedia.analytics.tracking;

import com.expedia.analytics.legacy.LoggingProvider;
import com.expedia.analytics.legacy.cesc.CESCTrackingUtil;
import com.expedia.analytics.legacy.cras.CRASTrackingUtil;
import com.expedia.analytics.legacy.omniture.PageNameSetter;
import com.expedia.analytics.legacy.omnitureData.AdobeDataToAnalyticsMapper;
import com.expedia.analytics.legacy.omnitureData.AppAnalyticsFactory;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.IAbacusServices;
import com.expedia.bookings.utils.DateFormatSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class OmnitureTrackingDependencySource_Factory implements InterfaceC86007c<OmnitureTrackingDependencySource> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<IAbacusServices> abacusServicesProvider;
    private final InterfaceC83974a<AdobeDataToAnalyticsMapper> adobeDataToAnalyticsMapperProvider;
    private final InterfaceC83974a<AppAnalyticsFactory> appAnalyticsFactoryProvider;
    private final InterfaceC83974a<CESCTrackingUtil> cescTrackingUtilProvider;
    private final InterfaceC83974a<CRASTrackingUtil> crasTrackingUtilProvider;
    private final InterfaceC83974a<DateFormatSource> dateFormatSourceProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;
    private final InterfaceC83974a<BaseFeatureConfigurationInterface> featureConfigProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<LoggingProvider> loggingProvider;
    private final InterfaceC83974a<PageNameSetter> pageNameSetterProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public OmnitureTrackingDependencySource_Factory(InterfaceC83974a<UserState> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3, InterfaceC83974a<LoggingProvider> interfaceC83974a4, InterfaceC83974a<ABTestEvaluator> interfaceC83974a5, InterfaceC83974a<IAbacusServices> interfaceC83974a6, InterfaceC83974a<CESCTrackingUtil> interfaceC83974a7, InterfaceC83974a<AppAnalyticsFactory> interfaceC83974a8, InterfaceC83974a<DateFormatSource> interfaceC83974a9, InterfaceC83974a<PageNameSetter> interfaceC83974a10, InterfaceC83974a<AdobeDataToAnalyticsMapper> interfaceC83974a11, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a12, InterfaceC83974a<CRASTrackingUtil> interfaceC83974a13, InterfaceC83974a<FeatureSource> interfaceC83974a14) {
        this.userStateProvider = interfaceC83974a;
        this.pointOfSaleProvider = interfaceC83974a2;
        this.duaidProvider = interfaceC83974a3;
        this.loggingProvider = interfaceC83974a4;
        this.abTestEvaluatorProvider = interfaceC83974a5;
        this.abacusServicesProvider = interfaceC83974a6;
        this.cescTrackingUtilProvider = interfaceC83974a7;
        this.appAnalyticsFactoryProvider = interfaceC83974a8;
        this.dateFormatSourceProvider = interfaceC83974a9;
        this.pageNameSetterProvider = interfaceC83974a10;
        this.adobeDataToAnalyticsMapperProvider = interfaceC83974a11;
        this.featureConfigProvider = interfaceC83974a12;
        this.crasTrackingUtilProvider = interfaceC83974a13;
        this.featureSourceProvider = interfaceC83974a14;
    }

    public static OmnitureTrackingDependencySource_Factory create(InterfaceC83974a<UserState> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3, InterfaceC83974a<LoggingProvider> interfaceC83974a4, InterfaceC83974a<ABTestEvaluator> interfaceC83974a5, InterfaceC83974a<IAbacusServices> interfaceC83974a6, InterfaceC83974a<CESCTrackingUtil> interfaceC83974a7, InterfaceC83974a<AppAnalyticsFactory> interfaceC83974a8, InterfaceC83974a<DateFormatSource> interfaceC83974a9, InterfaceC83974a<PageNameSetter> interfaceC83974a10, InterfaceC83974a<AdobeDataToAnalyticsMapper> interfaceC83974a11, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a12, InterfaceC83974a<CRASTrackingUtil> interfaceC83974a13, InterfaceC83974a<FeatureSource> interfaceC83974a14) {
        return new OmnitureTrackingDependencySource_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14);
    }

    public static OmnitureTrackingDependencySource newInstance(UserState userState, PointOfSaleSource pointOfSaleSource, DeviceUserAgentIdProvider deviceUserAgentIdProvider, LoggingProvider loggingProvider, ABTestEvaluator aBTestEvaluator, IAbacusServices iAbacusServices, CESCTrackingUtil cESCTrackingUtil, AppAnalyticsFactory appAnalyticsFactory, DateFormatSource dateFormatSource, PageNameSetter pageNameSetter, AdobeDataToAnalyticsMapper adobeDataToAnalyticsMapper, BaseFeatureConfigurationInterface baseFeatureConfigurationInterface, CRASTrackingUtil cRASTrackingUtil, FeatureSource featureSource) {
        return new OmnitureTrackingDependencySource(userState, pointOfSaleSource, deviceUserAgentIdProvider, loggingProvider, aBTestEvaluator, iAbacusServices, cESCTrackingUtil, appAnalyticsFactory, dateFormatSource, pageNameSetter, adobeDataToAnalyticsMapper, baseFeatureConfigurationInterface, cRASTrackingUtil, featureSource);
    }

    @Override // xt3.InterfaceC83974a
    public OmnitureTrackingDependencySource get() {
        return newInstance(this.userStateProvider.get(), this.pointOfSaleProvider.get(), this.duaidProvider.get(), this.loggingProvider.get(), this.abTestEvaluatorProvider.get(), this.abacusServicesProvider.get(), this.cescTrackingUtilProvider.get(), this.appAnalyticsFactoryProvider.get(), this.dateFormatSourceProvider.get(), this.pageNameSetterProvider.get(), this.adobeDataToAnalyticsMapperProvider.get(), this.featureConfigProvider.get(), this.crasTrackingUtilProvider.get(), this.featureSourceProvider.get());
    }
}
