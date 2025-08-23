package com.expedia.flights.results.flexSearch.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.cars.utils.CarConstants;
import com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTrackingImplKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.p063eg.clickstream.Event;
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
import tz2.InterfaceC74591w;

/* compiled from: FlexSearchTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000I\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0005*\u0001 \b\u0007\u0018\u00002\u00020\u0001:\u0001#B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R+\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/tracking/FlexSearchTrackingImpl;", "Ltz2/w;", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "<init>", "(Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;)V", "Ltz2/v;", "getTracking", "()Ltz2/v;", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "", "", "", "extensions$delegate", "Lkotlin/Lazy;", "getExtensions", "()Ljava/util/Map;", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "parentView$delegate", "getParentView", "()Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "parentView", "com/expedia/flights/results/flexSearch/tracking/FlexSearchTrackingImpl$tracker$1", "tracker", "Lcom/expedia/flights/results/flexSearch/tracking/FlexSearchTrackingImpl$tracker$1;", "Factory", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlexSearchTrackingImpl implements InterfaceC74591w {
    public static final int $stable = 8;

    @NotNull
    private final ExtensionProvider extensionProvider;

    /* renamed from: extensions$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy extensions;

    @NotNull
    private final UISPrimeData.PageIdentity pageIdentity;

    /* renamed from: parentView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parentView;

    @NotNull
    private final ParentViewProvider parentViewProvider;

    @NotNull
    private final FlexSearchTrackingImpl$tracker$1 tracker;

    @NotNull
    private final UISPrimeTracking uisPrimeTracking;

    /* compiled from: FlexSearchTrackingImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/tracking/FlexSearchTrackingImpl$Factory;", "", "create", "Lcom/expedia/flights/results/flexSearch/tracking/FlexSearchTrackingImpl;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        FlexSearchTrackingImpl create(@NotNull UISPrimeData.PageIdentity pageIdentity);
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [com.expedia.flights.results.flexSearch.tracking.FlexSearchTrackingImpl$tracker$1] */
    public FlexSearchTrackingImpl(@NotNull ParentViewProvider parentViewProvider, @NotNull UISPrimeTracking uisPrimeTracking, @NotNull UISPrimeData.PageIdentity pageIdentity, @NotNull ExtensionProvider extensionProvider) {
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        this.parentViewProvider = parentViewProvider;
        this.uisPrimeTracking = uisPrimeTracking;
        this.pageIdentity = pageIdentity;
        this.extensionProvider = extensionProvider;
        this.extensions = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.flexSearch.tracking.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlexSearchTrackingImpl.extensions_delegate$lambda$0(this.f52168d);
            }
        });
        this.parentView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.flexSearch.tracking.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlexSearchTrackingImpl.parentView_delegate$lambda$1(this.f52169d);
            }
        });
        this.tracker = new InterfaceC74590v() { // from class: com.expedia.flights.results.flexSearch.tracking.FlexSearchTrackingImpl$tracker$1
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
                uISPrimeTracking.trackReferrer(C41062e.m123518e(new Pair(eventName, linkName)), this.this$0.pageIdentity, this.this$0.getParentView(), FlightsRateDetailsTrackingImplKt.getEventType(eventType));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map extensions_delegate$lambda$0(FlexSearchTrackingImpl flexSearchTrackingImpl) {
        return flexSearchTrackingImpl.extensionProvider.getExtension(Component.Results.INSTANCE);
    }

    private final Map<String, Object> getExtensions() {
        return (Map) this.extensions.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UISPrimeData.ParentView getParentView() {
        return (UISPrimeData.ParentView) this.parentView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UISPrimeData.ParentView parentView_delegate$lambda$1(FlexSearchTrackingImpl flexSearchTrackingImpl) {
        return flexSearchTrackingImpl.parentViewProvider.getParentView(flexSearchTrackingImpl.getExtensions());
    }

    @Override // tz2.InterfaceC74591w
    @NotNull
    public InterfaceC74590v getTracking() {
        return this.tracker;
    }
}
