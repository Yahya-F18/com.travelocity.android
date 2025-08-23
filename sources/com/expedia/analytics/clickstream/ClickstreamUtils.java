package com.expedia.analytics.clickstream;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ak2;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickstreamUtils.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/analytics/clickstream/ClickstreamUtils;", "", "<init>", "()V", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ClickstreamUtils {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: ClickstreamUtils.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007J\u001a\u0010\n\u001a\u0004\u0018\u00010\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0007¨\u0006\f"}, m122960d2 = {"Lcom/expedia/analytics/clickstream/ClickstreamUtils$Companion;", "", "<init>", "()V", "getSearchResultPageNameDetailedByMapAndPageLine", "", "isMapMode", "", "productLine", "isSchemaV5", "getPageLineByPackageType", "packageType", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Object getPageLineByPackageType(String packageType, boolean isSchemaV5) {
            ak2[] ak2VarArrM147296c = ak2.INSTANCE.m147296c();
            int length = ak2VarArrM147296c.length;
            boolean z14 = false;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    break;
                }
                if (Intrinsics.m123810e(ak2VarArrM147296c[i14].getRawValue(), packageType)) {
                    z14 = true;
                    break;
                }
                i14++;
            }
            return isSchemaV5 ? z14 ? ClickstreamConstants.PageLineV5.Package : ClickstreamConstants.PageLineV5.Lodging : z14 ? ClickstreamConstants.PageLineV4.Package : ClickstreamConstants.PageLineV4.Lodging;
        }

        public final String getSearchResultPageNameDetailedByMapAndPageLine(boolean isMapMode, @NotNull String productLine, boolean isSchemaV5) {
            Intrinsics.checkNotNullParameter(productLine, "productLine");
            if (isMapMode) {
                if (isSchemaV5) {
                    if (Intrinsics.m123810e(productLine, ClickstreamConstants.PageLineV5.Lodging.getPageProductLine().name())) {
                        return ClickstreamConstants.SEARCH_RESULTS_MAP_DATED_PAGE_DETAILED;
                    }
                    if (Intrinsics.m123810e(productLine, ClickstreamConstants.PageLineV5.Package.getPageProductLine().name())) {
                        return ClickstreamConstants.SEARCH_RESULTS_MAP_PACKAGE_PAGE_DETAILED;
                    }
                    return null;
                }
                if (Intrinsics.m123810e(productLine, ClickstreamConstants.PageLineV4.Lodging.getPageProductLine().name())) {
                    return ClickstreamConstants.SEARCH_RESULTS_MAP_DATED_PAGE_DETAILED;
                }
                if (Intrinsics.m123810e(productLine, ClickstreamConstants.PageLineV4.Package.getPageProductLine().name())) {
                    return ClickstreamConstants.SEARCH_RESULTS_MAP_PACKAGE_PAGE_DETAILED;
                }
                return null;
            }
            if (isSchemaV5) {
                if (Intrinsics.m123810e(productLine, ClickstreamConstants.PageLineV5.Lodging.getPageProductLine().name())) {
                    return ClickstreamConstants.SEARCH_RESULTS_DATED_PAGE_DETAILED;
                }
                if (Intrinsics.m123810e(productLine, ClickstreamConstants.PageLineV5.Package.getPageProductLine().name())) {
                    return ClickstreamConstants.SEARCH_RESULTS_PACKAGE_PAGE_DETAILED;
                }
                return null;
            }
            if (Intrinsics.m123810e(productLine, ClickstreamConstants.PageLineV4.Lodging.getPageProductLine().name())) {
                return ClickstreamConstants.SEARCH_RESULTS_DATED_PAGE_DETAILED;
            }
            if (Intrinsics.m123810e(productLine, ClickstreamConstants.PageLineV4.Package.getPageProductLine().name())) {
                return ClickstreamConstants.SEARCH_RESULTS_PACKAGE_PAGE_DETAILED;
            }
            return null;
        }

        private Companion() {
        }
    }
}
