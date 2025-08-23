package com.expedia.analytics.tracking;

import com.expedia.analytics.legacy.LoggingProvider;
import com.expedia.analytics.legacy.cesc.CESCTrackingUtil;
import com.expedia.analytics.legacy.cras.CRASTrackingUtil;
import com.expedia.analytics.legacy.omniture.PageNameSetter;
import com.expedia.analytics.legacy.omnitureData.AdobeDataToAnalyticsMapper;
import com.expedia.analytics.legacy.omnitureData.AppAnalyticsFactory;
import com.expedia.bookings.androidcommon.featureconfig.SatelliteFeatureConfigManager;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.IAbacusServices;
import com.expedia.bookings.utils.DateFormatSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OmnitureTrackingDependencySource.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001By\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u0007HÆ\u0003J\t\u0010?\u001a\u00020\tHÆ\u0003J\t\u0010@\u001a\u00020\u000bHÆ\u0003J\t\u0010A\u001a\u00020\rHÆ\u0003J\t\u0010B\u001a\u00020\u000fHÆ\u0003J\t\u0010C\u001a\u00020\u0011HÆ\u0003J\t\u0010D\u001a\u00020\u0013HÆ\u0003J\t\u0010E\u001a\u00020\u0015HÆ\u0003J\t\u0010F\u001a\u00020\u0017HÆ\u0003J\t\u0010G\u001a\u00020\u0019HÆ\u0003J\t\u0010H\u001a\u00020\u001bHÆ\u0003J\t\u0010I\u001a\u00020\u001dHÆ\u0003J\u0095\u0001\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001dHÆ\u0001J\u0013\u0010K\u001a\u00020L2\b\u0010M\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010N\u001a\u00020OHÖ\u0001J\t\u0010P\u001a\u00020QHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;¨\u0006R"}, m122960d2 = {"Lcom/expedia/analytics/tracking/OmnitureTrackingDependencySource;", "", "userState", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "pointOfSale", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "duaidProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "loggingProvider", "Lcom/expedia/analytics/legacy/LoggingProvider;", "abTestEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abacusServices", "Lcom/expedia/bookings/services/IAbacusServices;", "cescTrackingUtil", "Lcom/expedia/analytics/legacy/cesc/CESCTrackingUtil;", "appAnalyticsFactory", "Lcom/expedia/analytics/legacy/omnitureData/AppAnalyticsFactory;", "dateFormatSource", "Lcom/expedia/bookings/utils/DateFormatSource;", "pageNameSetter", "Lcom/expedia/analytics/legacy/omniture/PageNameSetter;", "adobeDataToAnalyticsMapper", "Lcom/expedia/analytics/legacy/omnitureData/AdobeDataToAnalyticsMapper;", SatelliteFeatureConfigManager.PREFS_FILE_NAME, "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "crasTrackingUtil", "Lcom/expedia/analytics/legacy/cras/CRASTrackingUtil;", "featureSource", "Lcom/expedia/bookings/features/FeatureSource;", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/analytics/legacy/LoggingProvider;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/services/IAbacusServices;Lcom/expedia/analytics/legacy/cesc/CESCTrackingUtil;Lcom/expedia/analytics/legacy/omnitureData/AppAnalyticsFactory;Lcom/expedia/bookings/utils/DateFormatSource;Lcom/expedia/analytics/legacy/omniture/PageNameSetter;Lcom/expedia/analytics/legacy/omnitureData/AdobeDataToAnalyticsMapper;Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;Lcom/expedia/analytics/legacy/cras/CRASTrackingUtil;Lcom/expedia/bookings/features/FeatureSource;)V", "getUserState", "()Lcom/expedia/bookings/platformfeatures/user/UserState;", "getPointOfSale", "()Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "getDuaidProvider", "()Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "getLoggingProvider", "()Lcom/expedia/analytics/legacy/LoggingProvider;", "getAbTestEvaluator", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getAbacusServices", "()Lcom/expedia/bookings/services/IAbacusServices;", "getCescTrackingUtil", "()Lcom/expedia/analytics/legacy/cesc/CESCTrackingUtil;", "getAppAnalyticsFactory", "()Lcom/expedia/analytics/legacy/omnitureData/AppAnalyticsFactory;", "getDateFormatSource", "()Lcom/expedia/bookings/utils/DateFormatSource;", "getPageNameSetter", "()Lcom/expedia/analytics/legacy/omniture/PageNameSetter;", "getAdobeDataToAnalyticsMapper", "()Lcom/expedia/analytics/legacy/omnitureData/AdobeDataToAnalyticsMapper;", "getFeatureConfig", "()Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "getCrasTrackingUtil", "()Lcom/expedia/analytics/legacy/cras/CRASTrackingUtil;", "getFeatureSource", "()Lcom/expedia/bookings/features/FeatureSource;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "", "toString", "", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class OmnitureTrackingDependencySource {

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final IAbacusServices abacusServices;

    @NotNull
    private final AdobeDataToAnalyticsMapper adobeDataToAnalyticsMapper;

    @NotNull
    private final AppAnalyticsFactory appAnalyticsFactory;

    @NotNull
    private final CESCTrackingUtil cescTrackingUtil;

    @NotNull
    private final CRASTrackingUtil crasTrackingUtil;

    @NotNull
    private final DateFormatSource dateFormatSource;

    @NotNull
    private final DeviceUserAgentIdProvider duaidProvider;

    @NotNull
    private final BaseFeatureConfigurationInterface featureConfig;

    @NotNull
    private final FeatureSource featureSource;

    @NotNull
    private final LoggingProvider loggingProvider;

    @NotNull
    private final PageNameSetter pageNameSetter;

    @NotNull
    private final PointOfSaleSource pointOfSale;

    @NotNull
    private final UserState userState;

    public OmnitureTrackingDependencySource(@NotNull UserState userState, @NotNull PointOfSaleSource pointOfSale, @NotNull DeviceUserAgentIdProvider duaidProvider, @NotNull LoggingProvider loggingProvider, @NotNull ABTestEvaluator abTestEvaluator, @NotNull IAbacusServices abacusServices, @NotNull CESCTrackingUtil cescTrackingUtil, @NotNull AppAnalyticsFactory appAnalyticsFactory, @NotNull DateFormatSource dateFormatSource, @NotNull PageNameSetter pageNameSetter, @NotNull AdobeDataToAnalyticsMapper adobeDataToAnalyticsMapper, @NotNull BaseFeatureConfigurationInterface featureConfig, @NotNull CRASTrackingUtil crasTrackingUtil, @NotNull FeatureSource featureSource) {
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        Intrinsics.checkNotNullParameter(loggingProvider, "loggingProvider");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(abacusServices, "abacusServices");
        Intrinsics.checkNotNullParameter(cescTrackingUtil, "cescTrackingUtil");
        Intrinsics.checkNotNullParameter(appAnalyticsFactory, "appAnalyticsFactory");
        Intrinsics.checkNotNullParameter(dateFormatSource, "dateFormatSource");
        Intrinsics.checkNotNullParameter(pageNameSetter, "pageNameSetter");
        Intrinsics.checkNotNullParameter(adobeDataToAnalyticsMapper, "adobeDataToAnalyticsMapper");
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        Intrinsics.checkNotNullParameter(crasTrackingUtil, "crasTrackingUtil");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        this.userState = userState;
        this.pointOfSale = pointOfSale;
        this.duaidProvider = duaidProvider;
        this.loggingProvider = loggingProvider;
        this.abTestEvaluator = abTestEvaluator;
        this.abacusServices = abacusServices;
        this.cescTrackingUtil = cescTrackingUtil;
        this.appAnalyticsFactory = appAnalyticsFactory;
        this.dateFormatSource = dateFormatSource;
        this.pageNameSetter = pageNameSetter;
        this.adobeDataToAnalyticsMapper = adobeDataToAnalyticsMapper;
        this.featureConfig = featureConfig;
        this.crasTrackingUtil = crasTrackingUtil;
        this.featureSource = featureSource;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final UserState getUserState() {
        return this.userState;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final PageNameSetter getPageNameSetter() {
        return this.pageNameSetter;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final AdobeDataToAnalyticsMapper getAdobeDataToAnalyticsMapper() {
        return this.adobeDataToAnalyticsMapper;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final BaseFeatureConfigurationInterface getFeatureConfig() {
        return this.featureConfig;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final CRASTrackingUtil getCrasTrackingUtil() {
        return this.crasTrackingUtil;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final FeatureSource getFeatureSource() {
        return this.featureSource;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final PointOfSaleSource getPointOfSale() {
        return this.pointOfSale;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final DeviceUserAgentIdProvider getDuaidProvider() {
        return this.duaidProvider;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final LoggingProvider getLoggingProvider() {
        return this.loggingProvider;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final ABTestEvaluator getAbTestEvaluator() {
        return this.abTestEvaluator;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final IAbacusServices getAbacusServices() {
        return this.abacusServices;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final CESCTrackingUtil getCescTrackingUtil() {
        return this.cescTrackingUtil;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final AppAnalyticsFactory getAppAnalyticsFactory() {
        return this.appAnalyticsFactory;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final DateFormatSource getDateFormatSource() {
        return this.dateFormatSource;
    }

    @NotNull
    public final OmnitureTrackingDependencySource copy(@NotNull UserState userState, @NotNull PointOfSaleSource pointOfSale, @NotNull DeviceUserAgentIdProvider duaidProvider, @NotNull LoggingProvider loggingProvider, @NotNull ABTestEvaluator abTestEvaluator, @NotNull IAbacusServices abacusServices, @NotNull CESCTrackingUtil cescTrackingUtil, @NotNull AppAnalyticsFactory appAnalyticsFactory, @NotNull DateFormatSource dateFormatSource, @NotNull PageNameSetter pageNameSetter, @NotNull AdobeDataToAnalyticsMapper adobeDataToAnalyticsMapper, @NotNull BaseFeatureConfigurationInterface featureConfig, @NotNull CRASTrackingUtil crasTrackingUtil, @NotNull FeatureSource featureSource) {
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        Intrinsics.checkNotNullParameter(loggingProvider, "loggingProvider");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(abacusServices, "abacusServices");
        Intrinsics.checkNotNullParameter(cescTrackingUtil, "cescTrackingUtil");
        Intrinsics.checkNotNullParameter(appAnalyticsFactory, "appAnalyticsFactory");
        Intrinsics.checkNotNullParameter(dateFormatSource, "dateFormatSource");
        Intrinsics.checkNotNullParameter(pageNameSetter, "pageNameSetter");
        Intrinsics.checkNotNullParameter(adobeDataToAnalyticsMapper, "adobeDataToAnalyticsMapper");
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        Intrinsics.checkNotNullParameter(crasTrackingUtil, "crasTrackingUtil");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        return new OmnitureTrackingDependencySource(userState, pointOfSale, duaidProvider, loggingProvider, abTestEvaluator, abacusServices, cescTrackingUtil, appAnalyticsFactory, dateFormatSource, pageNameSetter, adobeDataToAnalyticsMapper, featureConfig, crasTrackingUtil, featureSource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OmnitureTrackingDependencySource)) {
            return false;
        }
        OmnitureTrackingDependencySource omnitureTrackingDependencySource = (OmnitureTrackingDependencySource) other;
        return Intrinsics.m123810e(this.userState, omnitureTrackingDependencySource.userState) && Intrinsics.m123810e(this.pointOfSale, omnitureTrackingDependencySource.pointOfSale) && Intrinsics.m123810e(this.duaidProvider, omnitureTrackingDependencySource.duaidProvider) && Intrinsics.m123810e(this.loggingProvider, omnitureTrackingDependencySource.loggingProvider) && Intrinsics.m123810e(this.abTestEvaluator, omnitureTrackingDependencySource.abTestEvaluator) && Intrinsics.m123810e(this.abacusServices, omnitureTrackingDependencySource.abacusServices) && Intrinsics.m123810e(this.cescTrackingUtil, omnitureTrackingDependencySource.cescTrackingUtil) && Intrinsics.m123810e(this.appAnalyticsFactory, omnitureTrackingDependencySource.appAnalyticsFactory) && Intrinsics.m123810e(this.dateFormatSource, omnitureTrackingDependencySource.dateFormatSource) && Intrinsics.m123810e(this.pageNameSetter, omnitureTrackingDependencySource.pageNameSetter) && Intrinsics.m123810e(this.adobeDataToAnalyticsMapper, omnitureTrackingDependencySource.adobeDataToAnalyticsMapper) && Intrinsics.m123810e(this.featureConfig, omnitureTrackingDependencySource.featureConfig) && Intrinsics.m123810e(this.crasTrackingUtil, omnitureTrackingDependencySource.crasTrackingUtil) && Intrinsics.m123810e(this.featureSource, omnitureTrackingDependencySource.featureSource);
    }

    @NotNull
    public final ABTestEvaluator getAbTestEvaluator() {
        return this.abTestEvaluator;
    }

    @NotNull
    public final IAbacusServices getAbacusServices() {
        return this.abacusServices;
    }

    @NotNull
    public final AdobeDataToAnalyticsMapper getAdobeDataToAnalyticsMapper() {
        return this.adobeDataToAnalyticsMapper;
    }

    @NotNull
    public final AppAnalyticsFactory getAppAnalyticsFactory() {
        return this.appAnalyticsFactory;
    }

    @NotNull
    public final CESCTrackingUtil getCescTrackingUtil() {
        return this.cescTrackingUtil;
    }

    @NotNull
    public final CRASTrackingUtil getCrasTrackingUtil() {
        return this.crasTrackingUtil;
    }

    @NotNull
    public final DateFormatSource getDateFormatSource() {
        return this.dateFormatSource;
    }

    @NotNull
    public final DeviceUserAgentIdProvider getDuaidProvider() {
        return this.duaidProvider;
    }

    @NotNull
    public final BaseFeatureConfigurationInterface getFeatureConfig() {
        return this.featureConfig;
    }

    @NotNull
    public final FeatureSource getFeatureSource() {
        return this.featureSource;
    }

    @NotNull
    public final LoggingProvider getLoggingProvider() {
        return this.loggingProvider;
    }

    @NotNull
    public final PageNameSetter getPageNameSetter() {
        return this.pageNameSetter;
    }

    @NotNull
    public final PointOfSaleSource getPointOfSale() {
        return this.pointOfSale;
    }

    @NotNull
    public final UserState getUserState() {
        return this.userState;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.userState.hashCode() * 31) + this.pointOfSale.hashCode()) * 31) + this.duaidProvider.hashCode()) * 31) + this.loggingProvider.hashCode()) * 31) + this.abTestEvaluator.hashCode()) * 31) + this.abacusServices.hashCode()) * 31) + this.cescTrackingUtil.hashCode()) * 31) + this.appAnalyticsFactory.hashCode()) * 31) + this.dateFormatSource.hashCode()) * 31) + this.pageNameSetter.hashCode()) * 31) + this.adobeDataToAnalyticsMapper.hashCode()) * 31) + this.featureConfig.hashCode()) * 31) + this.crasTrackingUtil.hashCode()) * 31) + this.featureSource.hashCode();
    }

    @NotNull
    public String toString() {
        return "OmnitureTrackingDependencySource(userState=" + this.userState + ", pointOfSale=" + this.pointOfSale + ", duaidProvider=" + this.duaidProvider + ", loggingProvider=" + this.loggingProvider + ", abTestEvaluator=" + this.abTestEvaluator + ", abacusServices=" + this.abacusServices + ", cescTrackingUtil=" + this.cescTrackingUtil + ", appAnalyticsFactory=" + this.appAnalyticsFactory + ", dateFormatSource=" + this.dateFormatSource + ", pageNameSetter=" + this.pageNameSetter + ", adobeDataToAnalyticsMapper=" + this.adobeDataToAnalyticsMapper + ", featureConfig=" + this.featureConfig + ", crasTrackingUtil=" + this.crasTrackingUtil + ", featureSource=" + this.featureSource + ")";
    }
}
