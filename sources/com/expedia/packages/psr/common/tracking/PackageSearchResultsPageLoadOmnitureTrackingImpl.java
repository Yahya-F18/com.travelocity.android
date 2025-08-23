package com.expedia.packages.psr.common.tracking;

import com.expedia.analytics.tracking.OmnitureTracking;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageSearchResultsPageLoadOmnitureTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J&\u0010\u0005\u001a\u00020\u00062\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, m122960d2 = {"Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTrackingImpl;", "Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "trackBEXAPIResults", "", "analyticsData", "", "", "", "mergeTraces", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackageSearchResultsPageLoadOmnitureTrackingImpl extends OmnitureTracking implements PackageSearchResultsPageLoadOmnitureTracking {
    public static final int $stable = 0;

    @Override // com.expedia.packages.psr.common.tracking.PackageSearchResultsPageLoadOmnitureTracking
    public void trackBEXAPIResults(@NotNull Map<String, ? extends Object> analyticsData, boolean mergeTraces) {
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        OmnitureTracking.adobeDataToAnalyticsMapper.trackBEXResponse(analyticsData, mergeTraces);
    }
}
