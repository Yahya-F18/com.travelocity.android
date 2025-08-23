package com.expedia.packages.psr.detailsPage.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.cars.utils.CarConstants;
import com.expedia.flights.network.extensions.FlightsSearchGraphQLExtensionsKt;
import com.expedia.packages.psr.common.tracking.BasePackagesTrackingImpl;
import com.expedia.packages.psr.common.tracking.PackageSearchResultsPageLoadOmnitureTracking;
import com.p063eg.clickstream.Event;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: PackageDetailsPageTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\b\u0007*\u0001,\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BC\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001e\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u0012\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u000fH\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010)R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010*R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010+R\u001b\u00101\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00062"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/tracking/PackageDetailsPageTrackingImpl;", "Lcom/expedia/packages/psr/detailsPage/tracking/PackageDetailsPageTracking;", "Lcom/expedia/packages/psr/common/tracking/BasePackagesTrackingImpl;", "Lcom/expedia/analytics/legacy/AppAnalytics;", "appAnalytics", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;", "pageLoadOmnitureTracking", "Ltz2/v;", "clickstreamTracking", "<init>", "(Lcom/expedia/analytics/legacy/AppAnalytics;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;Ltz2/v;)V", "Lke/l;", "analytics", "", "trackImpressionEvent", "(Lke/l;)V", "trackClickEvent", "trackPackageDetailsPageLoad", "()V", "", "loadTimeInMillis", "nonSupplyOverHead", "trackPackageDetailsPageUsableTime", "(Ljava/lang/Long;Ljava/lang/Long;)V", "", "getPageName", "()Ljava/lang/String;", "", "", "getExtensions", "()Ljava/util/Map;", "getTracking", "()Ltz2/v;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "com/expedia/packages/psr/detailsPage/tracking/PackageDetailsPageTrackingImpl$tracker$2$1", "tracker$delegate", "Lkotlin/Lazy;", "getTracker", "()Lcom/expedia/packages/psr/detailsPage/tracking/PackageDetailsPageTrackingImpl$tracker$2$1;", "tracker", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackageDetailsPageTrackingImpl extends BasePackagesTrackingImpl implements PackageDetailsPageTracking {
    public static final int $stable = 8;

    @NotNull
    private final ExtensionProvider extensionProvider;

    @NotNull
    private final UISPrimeData.PageIdentity pageIdentity;

    /* renamed from: tracker$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tracker;

    @NotNull
    private final UISPrimeTracking uisPrimeTracking;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageDetailsPageTrackingImpl(@NotNull AppAnalytics appAnalytics, @NotNull ParentViewProvider parentViewProvider, @NotNull UISPrimeTracking uisPrimeTracking, @NotNull UISPrimeData.PageIdentity pageIdentity, @NotNull ExtensionProvider extensionProvider, @NotNull PackageSearchResultsPageLoadOmnitureTracking pageLoadOmnitureTracking, @NotNull InterfaceC74590v clickstreamTracking) {
        super(appAnalytics, parentViewProvider, uisPrimeTracking, pageIdentity, extensionProvider, pageLoadOmnitureTracking, clickstreamTracking);
        Intrinsics.checkNotNullParameter(appAnalytics, "appAnalytics");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        Intrinsics.checkNotNullParameter(pageLoadOmnitureTracking, "pageLoadOmnitureTracking");
        Intrinsics.checkNotNullParameter(clickstreamTracking, "clickstreamTracking");
        this.uisPrimeTracking = uisPrimeTracking;
        this.pageIdentity = pageIdentity;
        this.extensionProvider = extensionProvider;
        this.tracker = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.psr.detailsPage.tracking.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageDetailsPageTrackingImpl.tracker_delegate$lambda$0(this.f53690d);
            }
        });
    }

    private final PackageDetailsPageTrackingImpl$tracker$2$1 getTracker() {
        return (PackageDetailsPageTrackingImpl$tracker$2$1) this.tracker.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.expedia.packages.psr.detailsPage.tracking.PackageDetailsPageTrackingImpl$tracker$2$1] */
    public static final PackageDetailsPageTrackingImpl$tracker$2$1 tracker_delegate$lambda$0(final PackageDetailsPageTrackingImpl packageDetailsPageTrackingImpl) {
        return new InterfaceC74590v() { // from class: com.expedia.packages.psr.detailsPage.tracking.PackageDetailsPageTrackingImpl$tracker$2$1
            @Override // tz2.InterfaceC74590v
            public void track(Event event, String str) {
                InterfaceC74590v.a.m234667a(this, event, str);
            }

            @Override // tz2.InterfaceC74590v
            @Deprecated
            public void trackEvent(com.p063eg.clickstream.schema_v5.Event event, String str, String str2) {
                InterfaceC74590v.a.m234669c(this, event, str, str2);
            }

            @Override // tz2.InterfaceC74590v
            public void trackEvent(String eventName, String linkName, String eventType, Map<String, String> properties) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(properties, "properties");
                UISPrimeTracking uISPrimeTracking = this.this$0.uisPrimeTracking;
                if (linkName == null) {
                    linkName = "";
                }
                List<Pair<String, String>> listM123518e = C41062e.m123518e(new Pair(eventName, linkName));
                UISPrimeData.PageIdentity pageIdentity = this.this$0.pageIdentity;
                UISPrimeData.ParentView parentView$packages_release = this.this$0.getParentView$packages_release();
                EventType.Companion companion = EventType.INSTANCE;
                if (eventType == null) {
                    eventType = "click";
                }
                uISPrimeTracking.trackReferrer(listM123518e, pageIdentity, parentView$packages_release, companion.fromString(eventType));
            }
        };
    }

    @Override // com.expedia.packages.psr.common.tracking.BasePackagesTrackingImpl, com.expedia.packages.psr.common.tracking.BasePackagesTracking
    public Map<String, Object> getExtensions() {
        return this.extensionProvider.getExtension(Component.UDPPackageDetail.INSTANCE);
    }

    @Override // com.expedia.packages.psr.detailsPage.tracking.PackageDetailsPageTracking
    @NotNull
    public String getPageName() {
        return this.pageIdentity.getPageIdentifier();
    }

    @Override // com.expedia.packages.psr.common.tracking.BasePackagesTrackingImpl, com.expedia.packages.psr.common.tracking.BasePackagesTracking, tz2.InterfaceC74591w
    @NotNull
    public InterfaceC74590v getTracking() {
        return getTracker();
    }

    @Override // com.expedia.packages.psr.detailsPage.tracking.PackageDetailsPageTracking
    public void trackClickEvent(ClientSideAnalytics analytics) {
        List<Pair<String, String>> analytics2;
        if (analytics == null || (analytics2 = FlightsSearchGraphQLExtensionsKt.toAnalytics(analytics)) == null) {
            return;
        }
        trackClickEvent$packages_release(analytics2);
    }

    @Override // com.expedia.packages.psr.detailsPage.tracking.PackageDetailsPageTracking
    public void trackImpressionEvent(ClientSideAnalytics analytics) {
        List<Pair<String, String>> analytics2;
        if (analytics == null || (analytics2 = FlightsSearchGraphQLExtensionsKt.toAnalytics(analytics)) == null) {
            return;
        }
        trackImpression$packages_release(analytics2);
    }

    @Override // com.expedia.packages.psr.detailsPage.tracking.PackageDetailsPageTracking
    public void trackPackageDetailsPageLoad() {
        BasePackagesTrackingImpl.trackPageLoad$packages_release$default(this, false, 1, null);
    }

    @Override // com.expedia.packages.psr.detailsPage.tracking.PackageDetailsPageTracking
    public void trackPackageDetailsPageUsableTime(Long loadTimeInMillis, Long nonSupplyOverHead) {
        trackPageUsableTime$packages_release(loadTimeInMillis, nonSupplyOverHead);
    }
}
