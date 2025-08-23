package com.expedia.analytics.dagger;

import com.expedia.analytics.legacy.LegacyUISPrimeProvider;
import com.expedia.analytics.legacy.UISPrimeProviderImpl;
import com.expedia.analytics.legacy.omnitureData.UISPrimeDataMapper;
import com.expedia.analytics.legacy.omnitureData.UISPrimeDataMapperImpl;
import com.expedia.analytics.legacy.uisprime.OmnitureToUISPrimeDataMapper;
import com.expedia.analytics.legacy.uisprime.UISPrimeAbacusDataMapperImpl;
import com.expedia.analytics.legacy.uisprime.UISPrimeEventsDataMapperImpl;
import com.expedia.analytics.legacy.uisprime.UISPrimePageDataDataMapperImpl;
import com.expedia.analytics.legacy.uisprime.UISPrimePageUsableMetricsDataMapperImpl;
import com.expedia.analytics.legacy.uisprime.UISPrimeReferrerDataMapperImpl;
import com.expedia.analytics.tracking.data.UISPrimePageDataProvider;
import com.expedia.analytics.tracking.uisPrime.UUIDProvider;
import com.expedia.analytics.tracking.uisPrime.UUIDProviderImpl;
import com.expedia.bookings.launch.LaunchUISPrimePageDataProviderImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimeModule.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\rH'J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u000fH'J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0011H'J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0013H'J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0016H'J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u0019H'¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/analytics/dagger/UISPrimeModule;", "", "bindsUISPrimeProvider", "Lcom/expedia/analytics/legacy/LegacyUISPrimeProvider;", "impl", "Lcom/expedia/analytics/legacy/UISPrimeProviderImpl;", "bindsOmnitureReferrerToUISPrimeDataMapper", "Lcom/expedia/analytics/legacy/uisprime/OmnitureToUISPrimeDataMapper;", "Lcom/expedia/analytics/legacy/uisprime/UISPrimeReferrerDataMapperImpl;", "bindsUISPrimeDataMapper", "Lcom/expedia/analytics/legacy/omnitureData/UISPrimeDataMapper;", "Lcom/expedia/analytics/legacy/omnitureData/UISPrimeDataMapperImpl;", "bindsUISPrimeEventsDataMapperImpl", "Lcom/expedia/analytics/legacy/uisprime/UISPrimeEventsDataMapperImpl;", "bindsOmniturePerformanceMetricsDataMapperImpl", "Lcom/expedia/analytics/legacy/uisprime/UISPrimePageUsableMetricsDataMapperImpl;", "bindsUISPrimeAbacusDataMapperImpl", "Lcom/expedia/analytics/legacy/uisprime/UISPrimeAbacusDataMapperImpl;", "bindsUISPrimePageDataDataMapperImpl", "Lcom/expedia/analytics/legacy/uisprime/UISPrimePageDataDataMapperImpl;", "bindsLaunchUISPrimePageDataProvider", "Lcom/expedia/analytics/tracking/data/UISPrimePageDataProvider;", "Lcom/expedia/bookings/launch/LaunchUISPrimePageDataProviderImpl;", "bindsUUIDProvider", "Lcom/expedia/analytics/tracking/uisPrime/UUIDProvider;", "Lcom/expedia/analytics/tracking/uisPrime/UUIDProviderImpl;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface UISPrimeModule {
    @NotNull
    UISPrimePageDataProvider bindsLaunchUISPrimePageDataProvider(@NotNull LaunchUISPrimePageDataProviderImpl impl);

    @NotNull
    OmnitureToUISPrimeDataMapper bindsOmniturePerformanceMetricsDataMapperImpl(@NotNull UISPrimePageUsableMetricsDataMapperImpl impl);

    @NotNull
    OmnitureToUISPrimeDataMapper bindsOmnitureReferrerToUISPrimeDataMapper(@NotNull UISPrimeReferrerDataMapperImpl impl);

    @NotNull
    OmnitureToUISPrimeDataMapper bindsUISPrimeAbacusDataMapperImpl(@NotNull UISPrimeAbacusDataMapperImpl impl);

    @NotNull
    UISPrimeDataMapper bindsUISPrimeDataMapper(@NotNull UISPrimeDataMapperImpl impl);

    @NotNull
    OmnitureToUISPrimeDataMapper bindsUISPrimeEventsDataMapperImpl(@NotNull UISPrimeEventsDataMapperImpl impl);

    @NotNull
    OmnitureToUISPrimeDataMapper bindsUISPrimePageDataDataMapperImpl(@NotNull UISPrimePageDataDataMapperImpl impl);

    @NotNull
    LegacyUISPrimeProvider bindsUISPrimeProvider(@NotNull UISPrimeProviderImpl impl);

    @NotNull
    UUIDProvider bindsUUIDProvider(@NotNull UUIDProviderImpl impl);
}
