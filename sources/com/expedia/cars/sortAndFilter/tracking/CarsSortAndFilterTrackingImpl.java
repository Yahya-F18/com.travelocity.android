package com.expedia.cars.sortAndFilter.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.cars.common.CarsPageIdentityProvider;
import com.expedia.cars.utils.AnalyticsExtensionsKt;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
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
import p813zj.ShoppingSortAndFilterAction;
import p813zj.ShoppingSortAndFilters;
import p813zj.UiFloatingActionButton;
import tz2.InterfaceC74590v;

/* compiled from: CarsSortAndFilterTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0006*\u00010\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0013\u001a\u00020\u00122\u0018\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f0\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR+\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\"\u001a\u0004\b2\u00103¨\u00065"}, m122960d2 = {"Lcom/expedia/cars/sortAndFilter/tracking/CarsSortAndFilterTrackingImpl;", "Lcom/expedia/cars/sortAndFilter/tracking/CarsSortAndFilterTracking;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "Ltz2/v;", "clickstreamTracking", "Lcom/expedia/cars/common/CarsPageIdentityProvider;", "carsPageIdentityProvider", "<init>", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;Ltz2/v;Lcom/expedia/cars/common/CarsPageIdentityProvider;)V", "", "Lkotlin/Pair;", "", "analytics", "", "trackClickEvent", "(Ljava/util/List;)V", "Lzj/cb;", "sortAndFilters", "trackSortAndFilterPageLoad", "(Lzj/cb;)V", "getTracking", "()Ltz2/v;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "Ltz2/v;", "", "", "extensions$delegate", "Lkotlin/Lazy;", "getExtensions", "()Ljava/util/Map;", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "pageIdentity$delegate", "getPageIdentity", "()Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "parentView$delegate", "getParentView", "()Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "parentView", "com/expedia/cars/sortAndFilter/tracking/CarsSortAndFilterTrackingImpl$tracker$2$1", "tracker$delegate", "getTracker", "()Lcom/expedia/cars/sortAndFilter/tracking/CarsSortAndFilterTrackingImpl$tracker$2$1;", "tracker", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarsSortAndFilterTrackingImpl implements CarsSortAndFilterTracking {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC74590v clickstreamTracking;

    @NotNull
    private final ExtensionProvider extensionProvider;

    /* renamed from: extensions$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy extensions;

    /* renamed from: pageIdentity$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy pageIdentity;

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

    public CarsSortAndFilterTrackingImpl(@NotNull UISPrimeTracking uisPrimeTracking, @NotNull ParentViewProvider parentViewProvider, @NotNull ExtensionProvider extensionProvider, @NotNull InterfaceC74590v clickstreamTracking, @NotNull final CarsPageIdentityProvider carsPageIdentityProvider) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        Intrinsics.checkNotNullParameter(clickstreamTracking, "clickstreamTracking");
        Intrinsics.checkNotNullParameter(carsPageIdentityProvider, "carsPageIdentityProvider");
        this.uisPrimeTracking = uisPrimeTracking;
        this.parentViewProvider = parentViewProvider;
        this.extensionProvider = extensionProvider;
        this.clickstreamTracking = clickstreamTracking;
        this.extensions = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.cars.sortAndFilter.tracking.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CarsSortAndFilterTrackingImpl.extensions_delegate$lambda$0(this.f51409d);
            }
        });
        this.pageIdentity = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.cars.sortAndFilter.tracking.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CarsSortAndFilterTrackingImpl.pageIdentity_delegate$lambda$1(carsPageIdentityProvider, this);
            }
        });
        this.parentView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.cars.sortAndFilter.tracking.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CarsSortAndFilterTrackingImpl.parentView_delegate$lambda$2(this.f51412d);
            }
        });
        this.tracker = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.cars.sortAndFilter.tracking.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CarsSortAndFilterTrackingImpl.tracker_delegate$lambda$3(this.f51413d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map extensions_delegate$lambda$0(CarsSortAndFilterTrackingImpl carsSortAndFilterTrackingImpl) {
        return carsSortAndFilterTrackingImpl.extensionProvider.getExtension(Component.Results.INSTANCE);
    }

    private final Map<String, Object> getExtensions() {
        return (Map) this.extensions.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UISPrimeData.PageIdentity getPageIdentity() {
        return (UISPrimeData.PageIdentity) this.pageIdentity.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UISPrimeData.ParentView getParentView() {
        return (UISPrimeData.ParentView) this.parentView.getValue();
    }

    private final CarsSortAndFilterTrackingImpl$tracker$2$1 getTracker() {
        return (CarsSortAndFilterTrackingImpl$tracker$2$1) this.tracker.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UISPrimeData.PageIdentity pageIdentity_delegate$lambda$1(CarsPageIdentityProvider carsPageIdentityProvider, CarsSortAndFilterTrackingImpl carsSortAndFilterTrackingImpl) {
        return carsPageIdentityProvider.getResultsPageIdentity(carsSortAndFilterTrackingImpl.getExtensions());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UISPrimeData.ParentView parentView_delegate$lambda$2(CarsSortAndFilterTrackingImpl carsSortAndFilterTrackingImpl) {
        return carsSortAndFilterTrackingImpl.parentViewProvider.getParentView(carsSortAndFilterTrackingImpl.getExtensions());
    }

    private final void trackClickEvent(List<Pair<String, String>> analytics) {
        this.uisPrimeTracking.trackReferrer(analytics, getPageIdentity(), getParentView(), EventType.Click.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.expedia.cars.sortAndFilter.tracking.CarsSortAndFilterTrackingImpl$tracker$2$1] */
    public static final CarsSortAndFilterTrackingImpl$tracker$2$1 tracker_delegate$lambda$3(final CarsSortAndFilterTrackingImpl carsSortAndFilterTrackingImpl) {
        return new InterfaceC74590v() { // from class: com.expedia.cars.sortAndFilter.tracking.CarsSortAndFilterTrackingImpl$tracker$2$1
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
                uISPrimeTracking.trackReferrer(C41062e.m123518e(new Pair(eventName, linkName)), this.this$0.getPageIdentity(), this.this$0.getParentView(), EventType.Click.INSTANCE);
            }
        };
    }

    @Override // com.expedia.cars.sortAndFilter.tracking.CarsSortAndFilterTracking, tz2.InterfaceC74591w
    @NotNull
    public InterfaceC74590v getTracking() {
        return getTracker();
    }

    @Override // com.expedia.cars.sortAndFilter.tracking.CarsSortAndFilterTracking
    public void trackSortAndFilterPageLoad(ShoppingSortAndFilters sortAndFilters) {
        ShoppingSortAndFilters.RevealAction revealAction;
        UiFloatingActionButton uiFloatingActionButton;
        UiFloatingActionButton.Action action;
        ShoppingSortAndFilterAction shoppingSortAndFilterAction;
        ShoppingSortAndFilterAction.Analytics analytics;
        if (sortAndFilters == null || (revealAction = sortAndFilters.getRevealAction()) == null || (uiFloatingActionButton = revealAction.getUiFloatingActionButton()) == null || (action = uiFloatingActionButton.getAction()) == null || (shoppingSortAndFilterAction = action.getShoppingSortAndFilterAction()) == null || (analytics = shoppingSortAndFilterAction.getAnalytics()) == null) {
            return;
        }
        trackClickEvent(AnalyticsExtensionsKt.toAnalytics(analytics.getClientSideAnalytics()));
    }
}
