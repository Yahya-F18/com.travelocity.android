package com.expedia.packages.psr.common.tracking;

import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageSearchResultsPageLoadOmnitureTracking.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;", "", "trackBEXAPIResults", "", "analyticsData", "", "", "mergeTraces", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackageSearchResultsPageLoadOmnitureTracking {

    /* compiled from: PackageSearchResultsPageLoadOmnitureTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void trackBEXAPIResults$default(PackageSearchResultsPageLoadOmnitureTracking packageSearchResultsPageLoadOmnitureTracking, Map map, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackBEXAPIResults");
            }
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            packageSearchResultsPageLoadOmnitureTracking.trackBEXAPIResults(map, z14);
        }
    }

    void trackBEXAPIResults(@NotNull Map<String, ? extends Object> analyticsData, boolean mergeTraces);
}
