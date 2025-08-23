package com.expedia.packages.udp.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.cars.utils.CarConstants;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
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

/* compiled from: PackagesUDPTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000k\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0006*\u0001/\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0015\u001a\u00020\u00142\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00120\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0017\u001a\u00020\u00142\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00120\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019JK\u0010\u001d\u001a\u00020\u00142\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00120\u00112\u0018\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00120\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\fH\u0016¢\u0006\u0004\b\"\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u00102¨\u00064"}, m122960d2 = {"Lcom/expedia/packages/udp/tracking/PackagesUDPTrackingImpl;", "Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;", "packagesPageIdentityProvider", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "<init>", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;)V", "", "", "", "provideExtension", "()Ljava/util/Map;", "", "Lkotlin/Pair;", "analyticsList", "", "trackClickEvent", "(Ljava/util/List;)V", "trackImpressionEvent", "trackCovidWidgetDisplay", "()V", "microMessages", "Lcom/expedia/analytics/tracking/uisPrime/EventType;", ProductTemplateFailureEventKeys.EVENT_TYPE, "trackMicroMessageWithReferrer", "(Ljava/util/List;Ljava/util/List;Lcom/expedia/analytics/tracking/uisPrime/EventType;)V", "Ltz2/v;", "getTracking", "()Ltz2/v;", "getExtensions", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "parentView$delegate", "Lkotlin/Lazy;", "getParentView", "()Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "parentView", "com/expedia/packages/udp/tracking/PackagesUDPTrackingImpl$tracker$2$1", "tracker$delegate", "getTracker", "()Lcom/expedia/packages/udp/tracking/PackagesUDPTrackingImpl$tracker$2$1;", "tracker", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesUDPTrackingImpl implements PackagesUDPTracking {
    public static final int $stable = 8;

    @NotNull
    private final ExtensionProvider extensionProvider;

    @NotNull
    private final UISPrimeData.PageIdentity pageIdentity;

    /* renamed from: parentView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parentView;

    @NotNull
    private final ParentViewProvider parentViewProvider;

    /* renamed from: tracker$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tracker;

    @NotNull
    private final UISPrimeTracking uisPrimeTracking;

    public PackagesUDPTrackingImpl(@NotNull UISPrimeTracking uisPrimeTracking, @NotNull ExtensionProvider extensionProvider, @NotNull PackagesPageIdentityProvider packagesPageIdentityProvider, @NotNull ParentViewProvider parentViewProvider) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        Intrinsics.checkNotNullParameter(packagesPageIdentityProvider, "packagesPageIdentityProvider");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        this.uisPrimeTracking = uisPrimeTracking;
        this.extensionProvider = extensionProvider;
        this.parentViewProvider = parentViewProvider;
        this.pageIdentity = packagesPageIdentityProvider.getRateDetailsPageIdentity();
        this.parentView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.udp.tracking.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackagesUDPTrackingImpl.parentView_delegate$lambda$0(this.f54011d);
            }
        });
        this.tracker = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.udp.tracking.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackagesUDPTrackingImpl.tracker_delegate$lambda$1(this.f54012d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UISPrimeData.ParentView getParentView() {
        return (UISPrimeData.ParentView) this.parentView.getValue();
    }

    private final PackagesUDPTrackingImpl$tracker$2$1 getTracker() {
        return (PackagesUDPTrackingImpl$tracker$2$1) this.tracker.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UISPrimeData.ParentView parentView_delegate$lambda$0(PackagesUDPTrackingImpl packagesUDPTrackingImpl) {
        return packagesUDPTrackingImpl.parentViewProvider.getParentView(packagesUDPTrackingImpl.provideExtension());
    }

    private final Map<String, Object> provideExtension() {
        return this.extensionProvider.getExtension(Component.UDPPackageDetail.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.expedia.packages.udp.tracking.PackagesUDPTrackingImpl$tracker$2$1] */
    public static final PackagesUDPTrackingImpl$tracker$2$1 tracker_delegate$lambda$1(final PackagesUDPTrackingImpl packagesUDPTrackingImpl) {
        return new InterfaceC74590v() { // from class: com.expedia.packages.udp.tracking.PackagesUDPTrackingImpl$tracker$2$1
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
                UISPrimeData.ParentView parentView = this.this$0.getParentView();
                EventType.Companion companion = EventType.INSTANCE;
                if (eventType == null) {
                    eventType = "click";
                }
                uISPrimeTracking.trackReferrer(listM123518e, pageIdentity, parentView, companion.fromString(eventType));
            }
        };
    }

    @Override // com.expedia.packages.psr.common.tracking.BasePackagesTracking
    public Map<String, Object> getExtensions() {
        return provideExtension();
    }

    @Override // com.expedia.packages.udp.tracking.PackagesUDPTracking, com.expedia.packages.psr.common.tracking.BasePackagesTracking, tz2.InterfaceC74591w
    @NotNull
    public InterfaceC74590v getTracking() {
        return getTracker();
    }

    @Override // com.expedia.packages.udp.tracking.PackagesUDPTracking, com.expedia.flights.details.tracking.FlightsDetailsViewTracking
    public void trackClickEvent(@NotNull List<Pair<String, String>> analyticsList) {
        Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
        this.uisPrimeTracking.trackReferrer(analyticsList, this.pageIdentity, getParentView(), EventType.Click.INSTANCE);
    }

    @Override // com.expedia.flights.details.tracking.FlightsDetailsViewTracking
    public void trackImpressionEvent(@NotNull List<Pair<String, String>> analyticsList) {
        Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
        this.uisPrimeTracking.trackReferrer(analyticsList, this.pageIdentity, getParentView(), EventType.Impression.INSTANCE);
    }

    @Override // com.expedia.flights.rateDetails.messagingcard.tracking.FlightsMessagingCardTracking, com.expedia.flights.rateDetails.banners.tracking.FlightsBannerCardTracking
    public void trackMicroMessageWithReferrer(@NotNull List<Pair<String, String>> analyticsList, @NotNull List<Pair<String, String>> microMessages, @NotNull EventType eventType) {
        Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
        Intrinsics.checkNotNullParameter(microMessages, "microMessages");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.uisPrimeTracking.trackMicroMessageWithReferrer(analyticsList, microMessages, this.pageIdentity, getParentView(), eventType);
    }

    @Override // com.expedia.flights.details.tracking.FlightsDetailsViewTracking
    public void trackCovidWidgetDisplay() {
    }
}
