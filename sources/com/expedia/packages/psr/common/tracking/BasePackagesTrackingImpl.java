package com.expedia.packages.psr.common.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.AnalyticsMicroMessage;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.cars.utils.CarConstants;
import com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTrackingImplKt;
import com.expedia.packages.psr.common.tracking.BasePackagesTracking;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.p063eg.clickstream.Event;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: BasePackagesTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001:\b\u0017\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0019\u001a\u00020\u00162\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00130\u0012H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001f\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001aH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010!\u001a\u00020\u00162\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00130\u0012H\u0000¢\u0006\u0004\b \u0010\u0018J\u0019\u0010&\u001a\u00020\u00162\b\b\u0002\u0010#\u001a\u00020\"H\u0000¢\u0006\u0004\b$\u0010%J1\u0010,\u001a\u00020\u00162\u0018\u0010'\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010)\u001a\u00020(H\u0000¢\u0006\u0004\b*\u0010+J%\u0010,\u001a\u00020\u00162\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u00122\u0006\u0010/\u001a\u00020\"H\u0000¢\u0006\u0004\b*\u00100J\u000f\u00101\u001a\u00020\u000eH\u0016¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00105R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00106R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00107R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00108R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R$\u0010A\u001a\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010>\u0018\u00010=8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006F"}, m122960d2 = {"Lcom/expedia/packages/psr/common/tracking/BasePackagesTrackingImpl;", "Lcom/expedia/packages/psr/common/tracking/BasePackagesTracking;", "Lcom/expedia/analytics/legacy/AppAnalytics;", "appAnalytics", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;", "pageLoadOmnitureTracking", "Ltz2/v;", "clickstreamTracking", "<init>", "(Lcom/expedia/analytics/legacy/AppAnalytics;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;Ltz2/v;)V", "", "Lkotlin/Pair;", "", "analytics", "", "trackClickEvent$packages_release", "(Ljava/util/List;)V", "trackClickEvent", "", "loadTimeInMillis", "nonSupplyOverHead", "trackPageUsableTime$packages_release", "(Ljava/lang/Long;Ljava/lang/Long;)V", "trackPageUsableTime", "trackImpression$packages_release", "trackImpression", "", "mergeTraces", "trackPageLoad$packages_release", "(Z)V", "trackPageLoad", "microMessage", "Lcom/expedia/analytics/tracking/uisPrime/EventType;", ProductTemplateFailureEventKeys.EVENT_TYPE, "trackCustomMicroMessages$packages_release", "(Ljava/util/List;Lcom/expedia/analytics/tracking/uisPrime/EventType;)V", "trackCustomMicroMessages", "Lcom/expedia/analytics/tracking/data/UISPrimeData;", C20312i.f69494e, "addPageIdentifier", "(Ljava/util/List;Z)V", "getTracking", "()Ltz2/v;", "Lcom/expedia/analytics/legacy/AppAnalytics;", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;", "Ltz2/v;", "com/expedia/packages/psr/common/tracking/BasePackagesTrackingImpl$tracker$1", "tracker", "Lcom/expedia/packages/psr/common/tracking/BasePackagesTrackingImpl$tracker$1;", "", "", "getExtension$packages_release", "()Ljava/util/Map;", "extension", "Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "getParentView$packages_release", "()Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "parentView", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public class BasePackagesTrackingImpl implements BasePackagesTracking {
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

    @NotNull
    private final BasePackagesTrackingImpl$tracker$1 tracker;

    @NotNull
    private final UISPrimeTracking uisPrimeTracking;

    /* JADX WARN: Type inference failed for: r2v1, types: [com.expedia.packages.psr.common.tracking.BasePackagesTrackingImpl$tracker$1] */
    public BasePackagesTrackingImpl(@NotNull AppAnalytics appAnalytics, @NotNull ParentViewProvider parentViewProvider, @NotNull UISPrimeTracking uisPrimeTracking, @NotNull UISPrimeData.PageIdentity pageIdentity, @NotNull ExtensionProvider extensionProvider, @NotNull PackageSearchResultsPageLoadOmnitureTracking pageLoadOmnitureTracking, @NotNull InterfaceC74590v clickstreamTracking) {
        Intrinsics.checkNotNullParameter(appAnalytics, "appAnalytics");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        Intrinsics.checkNotNullParameter(pageLoadOmnitureTracking, "pageLoadOmnitureTracking");
        Intrinsics.checkNotNullParameter(clickstreamTracking, "clickstreamTracking");
        this.appAnalytics = appAnalytics;
        this.parentViewProvider = parentViewProvider;
        this.uisPrimeTracking = uisPrimeTracking;
        this.pageIdentity = pageIdentity;
        this.extensionProvider = extensionProvider;
        this.pageLoadOmnitureTracking = pageLoadOmnitureTracking;
        this.clickstreamTracking = clickstreamTracking;
        this.tracker = new InterfaceC74590v() { // from class: com.expedia.packages.psr.common.tracking.BasePackagesTrackingImpl$tracker$1
            @Override // tz2.InterfaceC74590v
            public void track(Event event, String serverPayload) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.this$0.clickstreamTracking.track(event, serverPayload);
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
                uISPrimeTracking.trackReferrer(C41062e.m123518e(new Pair(eventName, linkName)), this.this$0.pageIdentity, this.this$0.getParentView$packages_release(), FlightsRateDetailsTrackingImplKt.getEventType(eventType));
            }
        };
    }

    public static /* synthetic */ void trackPageLoad$packages_release$default(BasePackagesTrackingImpl basePackagesTrackingImpl, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackPageLoad");
        }
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        basePackagesTrackingImpl.trackPageLoad$packages_release(z14);
    }

    public final Map<String, Object> getExtension$packages_release() {
        Map<String, Object> extensions = getExtensions();
        return extensions == null ? this.extensionProvider.getExtension(Component.Results.INSTANCE) : extensions;
    }

    @Override // com.expedia.packages.psr.common.tracking.BasePackagesTracking
    public Map<String, Object> getExtensions() {
        return BasePackagesTracking.DefaultImpls.getExtensions(this);
    }

    @NotNull
    public final UISPrimeData.ParentView getParentView$packages_release() {
        return this.parentViewProvider.getParentView(getExtension$packages_release());
    }

    @Override // com.expedia.packages.psr.common.tracking.BasePackagesTracking, tz2.InterfaceC74591w
    @NotNull
    public InterfaceC74590v getTracking() {
        return this.tracker;
    }

    public final void trackClickEvent$packages_release(@NotNull List<Pair<String, String>> analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        if (analytics.isEmpty()) {
            return;
        }
        this.uisPrimeTracking.trackReferrer(analytics, this.pageIdentity, getParentView$packages_release(), EventType.Click.INSTANCE);
    }

    public final void trackCustomMicroMessages$packages_release(@NotNull List<Pair<String, String>> microMessage, @NotNull EventType eventType) {
        Intrinsics.checkNotNullParameter(microMessage, "microMessage");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.uisPrimeTracking.trackMicroMessageWithReferrer(C41063f.m123527n(), microMessage, this.pageIdentity, getParentView$packages_release(), eventType);
    }

    public final void trackImpression$packages_release(@NotNull List<Pair<String, String>> analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.uisPrimeTracking.trackReferrer(analytics, this.pageIdentity, getParentView$packages_release(), EventType.Impression.INSTANCE);
    }

    public final void trackPageLoad$packages_release(boolean mergeTraces) {
        Map<String, ? extends Object> extension$packages_release = getExtension$packages_release();
        if (extension$packages_release != null) {
            this.pageLoadOmnitureTracking.trackBEXAPIResults(extension$packages_release, mergeTraces);
        }
    }

    public final void trackPageUsableTime$packages_release(Long loadTimeInMillis, Long nonSupplyOverHead) {
        if (loadTimeInMillis != null) {
            this.uisPrimeTracking.trackPageUsableTime(loadTimeInMillis.longValue(), nonSupplyOverHead != null ? Double.valueOf(nonSupplyOverHead.longValue()) : null, this.pageIdentity, getParentView$packages_release());
        }
    }

    public final void trackCustomMicroMessages$packages_release(@NotNull List<? extends UISPrimeData> messages, boolean addPageIdentifier) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (messages.isEmpty()) {
            return;
        }
        if (addPageIdentifier) {
            messages = CollectionsKt.m123319V0(C41063f.m123530q(this.pageIdentity, getParentView$packages_release()), messages);
        }
        AppAnalytics appAnalytics = this.appAnalytics;
        List<? extends UISPrimeData> list = messages;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (UISPrimeData uISPrimeData : list) {
            arrayList.add(new AnalyticsMicroMessage(uISPrimeData.getSchemaName(), uISPrimeData));
        }
        appAnalytics.trackCustomMicroMessages(arrayList);
    }
}
