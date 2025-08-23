package com.expedia.packages.udp.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.cars.utils.CarConstants;
import com.expedia.packages.psr.common.tracking.BasePackagesTrackingImpl;
import com.expedia.packages.psr.common.tracking.PackageSearchResultsPageLoadOmnitureTracking;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import com.p063eg.clickstream.Event;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: PackagesUDPTrackingV2Impl.kt */
@Metadata(m122959d1 = {"\u0000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0007*\u0001)\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001f\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010 R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010!R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\"R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010#R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010$R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Lcom/expedia/packages/udp/tracking/PackagesUDPTrackingV2Impl;", "Lcom/expedia/packages/udp/tracking/PackagesUDPTrackingV2;", "Lcom/expedia/packages/psr/common/tracking/BasePackagesTrackingImpl;", "Lcom/expedia/analytics/legacy/AppAnalytics;", "appAnalytics", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;", "packagesPageIdentityProvider", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;", "pageLoadOmnitureTracking", "Ltz2/v;", "clickstreamTracking", "<init>", "(Lcom/expedia/analytics/legacy/AppAnalytics;Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;Ltz2/v;)V", "", "", "", "provideExtension", "()Ljava/util/Map;", "", "mergeTraces", "", "trackPageLoadEvent", "(Z)V", "getTracking", "()Ltz2/v;", "getExtensions", "Lcom/expedia/analytics/legacy/AppAnalytics;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;", "Ltz2/v;", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "com/expedia/packages/udp/tracking/PackagesUDPTrackingV2Impl$tracker$2$1", "tracker$delegate", "Lkotlin/Lazy;", "getTracker", "()Lcom/expedia/packages/udp/tracking/PackagesUDPTrackingV2Impl$tracker$2$1;", "tracker", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesUDPTrackingV2Impl extends BasePackagesTrackingImpl implements PackagesUDPTrackingV2 {
    public static final int $stable = 8;

    @NotNull
    private final AppAnalytics appAnalytics;

    @NotNull
    private final InterfaceC74590v clickstreamTracking;

    @NotNull
    private final ExtensionProvider extensionProvider;

    @NotNull
    private final UISPrimeData.PageIdentity pageIdentity;

    @NotNull
    private final PackageSearchResultsPageLoadOmnitureTracking pageLoadOmnitureTracking;

    @NotNull
    private final ParentViewProvider parentViewProvider;

    /* renamed from: tracker$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tracker;

    @NotNull
    private final UISPrimeTracking uisPrimeTracking;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackagesUDPTrackingV2Impl(@NotNull AppAnalytics appAnalytics, @NotNull UISPrimeTracking uisPrimeTracking, @NotNull ExtensionProvider extensionProvider, @NotNull PackagesPageIdentityProvider packagesPageIdentityProvider, @NotNull ParentViewProvider parentViewProvider, @NotNull PackageSearchResultsPageLoadOmnitureTracking pageLoadOmnitureTracking, @NotNull InterfaceC74590v clickstreamTracking) {
        super(appAnalytics, parentViewProvider, uisPrimeTracking, packagesPageIdentityProvider.getRateDetailsPageIdentity(), extensionProvider, pageLoadOmnitureTracking, clickstreamTracking);
        Intrinsics.checkNotNullParameter(appAnalytics, "appAnalytics");
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        Intrinsics.checkNotNullParameter(packagesPageIdentityProvider, "packagesPageIdentityProvider");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(pageLoadOmnitureTracking, "pageLoadOmnitureTracking");
        Intrinsics.checkNotNullParameter(clickstreamTracking, "clickstreamTracking");
        this.appAnalytics = appAnalytics;
        this.uisPrimeTracking = uisPrimeTracking;
        this.extensionProvider = extensionProvider;
        this.parentViewProvider = parentViewProvider;
        this.pageLoadOmnitureTracking = pageLoadOmnitureTracking;
        this.clickstreamTracking = clickstreamTracking;
        this.pageIdentity = packagesPageIdentityProvider.getRateDetailsPageIdentity();
        this.tracker = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.udp.tracking.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackagesUDPTrackingV2Impl.tracker_delegate$lambda$0(this.f54013d);
            }
        });
    }

    private final PackagesUDPTrackingV2Impl$tracker$2$1 getTracker() {
        return (PackagesUDPTrackingV2Impl$tracker$2$1) this.tracker.getValue();
    }

    private final Map<String, Object> provideExtension() {
        return this.extensionProvider.getExtension(Component.UDPPackageDetail.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.expedia.packages.udp.tracking.PackagesUDPTrackingV2Impl$tracker$2$1] */
    public static final PackagesUDPTrackingV2Impl$tracker$2$1 tracker_delegate$lambda$0(final PackagesUDPTrackingV2Impl packagesUDPTrackingV2Impl) {
        return new InterfaceC74590v() { // from class: com.expedia.packages.udp.tracking.PackagesUDPTrackingV2Impl$tracker$2$1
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
        return provideExtension();
    }

    @Override // com.expedia.packages.psr.common.tracking.BasePackagesTrackingImpl, com.expedia.packages.psr.common.tracking.BasePackagesTracking, tz2.InterfaceC74591w
    @NotNull
    public InterfaceC74590v getTracking() {
        return getTracker();
    }

    @Override // com.expedia.packages.udp.tracking.PackagesUDPTrackingV2
    public void trackPageLoadEvent(boolean mergeTraces) {
        trackPageLoad$packages_release(mergeTraces);
    }
}
