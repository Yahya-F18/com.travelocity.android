package com.expedia.packages.psr.search.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.cars.utils.CarConstants;
import com.expedia.packages.psr.common.tracking.BasePackagesTrackingImpl;
import com.expedia.packages.psr.common.tracking.PackageSearchResultsPageLoadOmnitureTracking;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: PackageSearchResultsScreenTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BA\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J#\u0010\u001e\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010$\u001a\u00020\u00132\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0!0 H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010'J#\u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0!0 *\u00020\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010*¨\u0006+"}, m122960d2 = {"Lcom/expedia/packages/psr/search/tracking/PackageSearchResultsScreenTrackingImpl;", "Lcom/expedia/packages/psr/search/tracking/PackageSearchResultsScreenTracking;", "Lcom/expedia/packages/psr/common/tracking/BasePackagesTrackingImpl;", "Lcom/expedia/analytics/legacy/AppAnalytics;", "appAnalytics", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;", "pageLoadOmnitureTracking", "Ltz2/v;", "clickstreamTracking", "<init>", "(Lcom/expedia/analytics/legacy/AppAnalytics;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;Ltz2/v;)V", "", "trackPSRPageLoad", "()V", "Lke/l;", "analytics", "trackPSRImpression", "(Lke/l;)V", "trackPSRClickEvent", "", "loadTimeInMillis", "nonSupplyOverHead", "trackPSRPageUsableTime", "(Ljava/lang/Long;Ljava/lang/Long;)V", "", "Lkotlin/Pair;", "", "data", "trackMicroMessages", "(Ljava/util/List;)V", "getPageName", "()Ljava/lang/String;", "toAnalytics", "(Lke/l;)Ljava/util/List;", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackageSearchResultsScreenTrackingImpl extends BasePackagesTrackingImpl implements PackageSearchResultsScreenTracking {
    public static final int $stable = 8;

    @NotNull
    private final UISPrimeData.PageIdentity pageIdentity;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageSearchResultsScreenTrackingImpl(@NotNull AppAnalytics appAnalytics, @NotNull ParentViewProvider parentViewProvider, @NotNull UISPrimeTracking uisPrimeTracking, @NotNull UISPrimeData.PageIdentity pageIdentity, @NotNull ExtensionProvider extensionProvider, @NotNull PackageSearchResultsPageLoadOmnitureTracking pageLoadOmnitureTracking, @NotNull InterfaceC74590v clickstreamTracking) {
        super(appAnalytics, parentViewProvider, uisPrimeTracking, pageIdentity, extensionProvider, pageLoadOmnitureTracking, clickstreamTracking);
        Intrinsics.checkNotNullParameter(appAnalytics, "appAnalytics");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        Intrinsics.checkNotNullParameter(pageLoadOmnitureTracking, "pageLoadOmnitureTracking");
        Intrinsics.checkNotNullParameter(clickstreamTracking, "clickstreamTracking");
        this.pageIdentity = pageIdentity;
    }

    @Override // com.expedia.packages.psr.search.tracking.PackageSearchResultsScreenTracking
    @NotNull
    public String getPageName() {
        return this.pageIdentity.getPageIdentifier();
    }

    @NotNull
    public final List<Pair<String, String>> toAnalytics(@NotNull ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(clientSideAnalytics, "<this>");
        return C41062e.m123518e(TuplesKt.m122991a(clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName()));
    }

    @Override // com.expedia.packages.psr.search.tracking.PackageSearchResultsScreenTracking
    public void trackMicroMessages(@NotNull List<Pair<String, String>> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        trackCustomMicroMessages$packages_release(data, EventType.Unknown.INSTANCE);
    }

    @Override // com.expedia.packages.psr.search.tracking.PackageSearchResultsScreenTracking
    public void trackPSRClickEvent(ClientSideAnalytics analytics) {
        List<Pair<String, String>> analytics2;
        if (analytics == null || (analytics2 = toAnalytics(analytics)) == null) {
            return;
        }
        trackClickEvent$packages_release(analytics2);
    }

    @Override // com.expedia.packages.psr.search.tracking.PackageSearchResultsScreenTracking
    public void trackPSRImpression(ClientSideAnalytics analytics) {
        List<Pair<String, String>> analytics2;
        if (analytics == null || (analytics2 = toAnalytics(analytics)) == null) {
            return;
        }
        trackImpression$packages_release(analytics2);
    }

    @Override // com.expedia.packages.psr.search.tracking.PackageSearchResultsScreenTracking
    public void trackPSRPageLoad() {
        BasePackagesTrackingImpl.trackPageLoad$packages_release$default(this, false, 1, null);
    }

    @Override // com.expedia.packages.psr.search.tracking.PackageSearchResultsScreenTracking
    public void trackPSRPageUsableTime(Long loadTimeInMillis, Long nonSupplyOverHead) {
        trackPageUsableTime$packages_release(loadTimeInMillis, nonSupplyOverHead);
    }
}
