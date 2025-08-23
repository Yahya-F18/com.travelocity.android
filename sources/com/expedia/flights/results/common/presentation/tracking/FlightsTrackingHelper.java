package com.expedia.flights.results.common.presentation.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTrackingImplKt;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.p063eg.clickstream.Event;
import java.util.Iterator;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: FlightsTrackingHelper.kt */
@Metadata(m122959d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0006\n\u0002\b\u0004*\u0001-\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b0\n¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u00020\u000e2\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b0\n¢\u0006\u0004\b\u0011\u0010\u0010J#\u0010\u0015\u001a\u00020\u000e2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u001a\u001a\u00020\u000e2\n\u0010\u0019\u001a\u00060\u0017j\u0002`\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R$\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u001f\u0010\u0019\u001a\u00060\u0017j\u0002`\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Lcom/expedia/flights/results/common/presentation/tracking/FlightsTrackingHelper;", "Ltz2/w;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "pageIdentityProvider", "<init>", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;)V", "", "Lkotlin/Pair;", "", "analyticsList", "", "trackClickEvent", "(Ljava/util/List;)V", "trackImpressionEvent", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "updateExtensions", "(Ljava/util/Map;)V", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "setLegNumber", "(I)V", "Ltz2/v;", "getTracking", "()Ltz2/v;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "Ljava/util/Map;", "Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "parentView", "Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "", "legNumberSetter", "Ljava/lang/Number;", "legNumber$delegate", "Lkotlin/Lazy;", "getLegNumber", "()I", "com/expedia/flights/results/common/presentation/tracking/FlightsTrackingHelper$tracker$1", "tracker", "Lcom/expedia/flights/results/common/presentation/tracking/FlightsTrackingHelper$tracker$1;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsTrackingHelper implements InterfaceC74591w {
    public static final int $stable = 8;
    private Map<String, ? extends Object> extensions;

    /* renamed from: legNumber$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy legNumber;
    private Number legNumberSetter;

    @NotNull
    private final FlightsPageIdentityProvider pageIdentityProvider;
    private UISPrimeData.ParentView parentView;

    @NotNull
    private final ParentViewProvider parentViewProvider;

    @NotNull
    private final FlightsTrackingHelper$tracker$1 tracker;

    @NotNull
    private final UISPrimeTracking uisPrimeTracking;

    /* JADX WARN: Type inference failed for: r2v3, types: [com.expedia.flights.results.common.presentation.tracking.FlightsTrackingHelper$tracker$1] */
    public FlightsTrackingHelper(@NotNull UISPrimeTracking uisPrimeTracking, @NotNull ParentViewProvider parentViewProvider, @NotNull FlightsPageIdentityProvider pageIdentityProvider) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(pageIdentityProvider, "pageIdentityProvider");
        this.uisPrimeTracking = uisPrimeTracking;
        this.parentViewProvider = parentViewProvider;
        this.pageIdentityProvider = pageIdentityProvider;
        this.legNumber = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.common.presentation.tracking.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(FlightsTrackingHelper.legNumber_delegate$lambda$0(this.f52156d));
            }
        });
        this.tracker = new InterfaceC74590v() { // from class: com.expedia.flights.results.common.presentation.tracking.FlightsTrackingHelper$tracker$1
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
                UISPrimeData.ParentView parentView = null;
                if (this.this$0.extensions == null) {
                    parentView = this.this$0.parentViewProvider.getParentView((Map<String, ? extends Object>) null);
                } else {
                    UISPrimeData.ParentView parentView2 = this.this$0.parentView;
                    if (parentView2 == null) {
                        Intrinsics.m123828w("parentView");
                    } else {
                        parentView = parentView2;
                    }
                }
                UISPrimeTracking uISPrimeTracking = this.this$0.uisPrimeTracking;
                if (linkName == null) {
                    linkName = "";
                }
                uISPrimeTracking.trackReferrer(C41062e.m123518e(new Pair(eventName, linkName)), this.this$0.pageIdentityProvider.getResultsPageIdentity(this.this$0.getLegNumber()), parentView, FlightsRateDetailsTrackingImplKt.getEventType(eventType));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getLegNumber() {
        return ((Number) this.legNumber.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int legNumber_delegate$lambda$0(FlightsTrackingHelper flightsTrackingHelper) {
        Number number = flightsTrackingHelper.legNumberSetter;
        if (number == null) {
            Intrinsics.m123828w("legNumberSetter");
            number = null;
        }
        return number.intValue();
    }

    @Override // tz2.InterfaceC74591w
    @NotNull
    public InterfaceC74590v getTracking() {
        return this.tracker;
    }

    public final void setLegNumber(int legNumber) {
        this.legNumberSetter = Integer.valueOf(legNumber);
    }

    public final void trackClickEvent(@NotNull List<Pair<String, String>> analyticsList) {
        Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
        if (this.extensions == null) {
            return;
        }
        Iterator<T> it = analyticsList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            UISPrimeTracking uISPrimeTracking = this.uisPrimeTracking;
            List<Pair<String, String>> listM123518e = C41062e.m123518e(pair);
            UISPrimeData.PageIdentity resultsPageIdentity = this.pageIdentityProvider.getResultsPageIdentity(getLegNumber());
            UISPrimeData.ParentView parentView = this.parentView;
            if (parentView == null) {
                Intrinsics.m123828w("parentView");
                parentView = null;
            }
            uISPrimeTracking.trackReferrer(listM123518e, resultsPageIdentity, parentView, EventType.Click.INSTANCE);
        }
    }

    public final void trackImpressionEvent(@NotNull List<Pair<String, String>> analyticsList) {
        Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
        if (this.extensions == null) {
            return;
        }
        Iterator<T> it = analyticsList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            UISPrimeTracking uISPrimeTracking = this.uisPrimeTracking;
            List<Pair<String, String>> listM123518e = C41062e.m123518e(pair);
            UISPrimeData.PageIdentity resultsPageIdentity = this.pageIdentityProvider.getResultsPageIdentity(getLegNumber());
            UISPrimeData.ParentView parentView = this.parentView;
            if (parentView == null) {
                Intrinsics.m123828w("parentView");
                parentView = null;
            }
            uISPrimeTracking.trackReferrer(listM123518e, resultsPageIdentity, parentView, EventType.Impression.INSTANCE);
        }
    }

    public final void updateExtensions(@NotNull Map<String, ? extends Object> extensions) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        this.extensions = extensions;
        ParentViewProvider parentViewProvider = this.parentViewProvider;
        if (extensions == null) {
            Intrinsics.m123828w(GraphQLAction.JSON_PROPERTY_EXTENSIONS);
            extensions = null;
        }
        this.parentView = parentViewProvider.getParentView(extensions);
    }
}
