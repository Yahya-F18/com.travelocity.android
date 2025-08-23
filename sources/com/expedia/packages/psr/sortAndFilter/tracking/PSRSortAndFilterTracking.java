package com.expedia.packages.psr.sortAndFilter.tracking;

import com.expedia.packages.psr.common.tracking.BasePackagesTracking;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;
import tz2.InterfaceC74590v;

/* compiled from: PSRSortAndFilterTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/packages/psr/sortAndFilter/tracking/PSRSortAndFilterTracking;", "Lcom/expedia/packages/psr/common/tracking/BasePackagesTracking;", "Lzj/cb;", "sortAndFilters", "", "trackSortAndFilterPageLoad", "(Lzj/cb;)V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PSRSortAndFilterTracking extends BasePackagesTracking {

    /* compiled from: PSRSortAndFilterTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static Map<String, Object> getExtensions(@NotNull PSRSortAndFilterTracking pSRSortAndFilterTracking) {
            return BasePackagesTracking.DefaultImpls.getExtensions(pSRSortAndFilterTracking);
        }
    }

    @Override // com.expedia.packages.psr.common.tracking.BasePackagesTracking, tz2.InterfaceC74591w
    @NotNull
    /* synthetic */ InterfaceC74590v getTracking();

    void trackSortAndFilterPageLoad(ShoppingSortAndFilters sortAndFilters);
}
