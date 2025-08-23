package com.expedia.flights.sortAndFilter.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.cars.utils.CarConstants;
import com.expedia.flights.network.extensions.FlightsSearchGraphQLExtensionsKt;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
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
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: FlightsSortAndFilterTrackingProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0004*\u00012\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r0\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u001a\u001a\u00020\u00102\n\u0010\u0019\u001a\u00060\u0017j\u0002`\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"R+\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010&\u001a\u0004\b/\u00100R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, m122960d2 = {"Lcom/expedia/flights/sortAndFilter/tracking/FlightsSortAndFilterTrackingProviderImpl;", "Lcom/expedia/flights/sortAndFilter/tracking/FlightsSortAndFilterTrackingProvider;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "flightsPageIdentityProvider", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "<init>", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;)V", "", "Lkotlin/Pair;", "", "analytics", "", "trackClickEvent", "(Ljava/util/List;)V", "Lke/l;", "clientSideAnalytics", "trackSortAndFilterPageLoad", "(Lke/l;)V", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "createPageIdentity", "(I)V", "Ltz2/v;", "getTracking", "()Ltz2/v;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "", "", "extensions$delegate", "Lkotlin/Lazy;", "getExtensions", "()Ljava/util/Map;", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "parentView$delegate", "getParentView", "()Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "parentView", "com/expedia/flights/sortAndFilter/tracking/FlightsSortAndFilterTrackingProviderImpl$tracker$1", "tracker", "Lcom/expedia/flights/sortAndFilter/tracking/FlightsSortAndFilterTrackingProviderImpl$tracker$1;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsSortAndFilterTrackingProviderImpl implements FlightsSortAndFilterTrackingProvider {
    public static final int $stable = 8;

    @NotNull
    private final ExtensionProvider extensionProvider;

    /* renamed from: extensions$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy extensions;

    @NotNull
    private final FlightsPageIdentityProvider flightsPageIdentityProvider;
    private UISPrimeData.PageIdentity pageIdentity;

    /* renamed from: parentView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parentView;

    @NotNull
    private final ParentViewProvider parentViewProvider;

    @NotNull
    private final FlightsSortAndFilterTrackingProviderImpl$tracker$1 tracker;

    @NotNull
    private final UISPrimeTracking uisPrimeTracking;

    /* JADX WARN: Type inference failed for: r2v5, types: [com.expedia.flights.sortAndFilter.tracking.FlightsSortAndFilterTrackingProviderImpl$tracker$1] */
    public FlightsSortAndFilterTrackingProviderImpl(@NotNull UISPrimeTracking uisPrimeTracking, @NotNull FlightsPageIdentityProvider flightsPageIdentityProvider, @NotNull ParentViewProvider parentViewProvider, @NotNull ExtensionProvider extensionProvider) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(flightsPageIdentityProvider, "flightsPageIdentityProvider");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        this.uisPrimeTracking = uisPrimeTracking;
        this.flightsPageIdentityProvider = flightsPageIdentityProvider;
        this.parentViewProvider = parentViewProvider;
        this.extensionProvider = extensionProvider;
        this.extensions = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.sortAndFilter.tracking.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsSortAndFilterTrackingProviderImpl.extensions_delegate$lambda$0(this.f52442d);
            }
        });
        this.parentView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.sortAndFilter.tracking.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsSortAndFilterTrackingProviderImpl.parentView_delegate$lambda$1(this.f52443d);
            }
        });
        this.tracker = new InterfaceC74590v() { // from class: com.expedia.flights.sortAndFilter.tracking.FlightsSortAndFilterTrackingProviderImpl$tracker$1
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
                if (pageIdentity == null) {
                    Intrinsics.m123828w(CarConstants.KEY_PAGE_IDENTITY);
                    pageIdentity = null;
                }
                uISPrimeTracking.trackReferrer(listM123518e, pageIdentity, this.this$0.getParentView(), EventType.Click.INSTANCE);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map extensions_delegate$lambda$0(FlightsSortAndFilterTrackingProviderImpl flightsSortAndFilterTrackingProviderImpl) {
        return flightsSortAndFilterTrackingProviderImpl.extensionProvider.getExtension(Component.Results.INSTANCE);
    }

    private final Map<String, Object> getExtensions() {
        return (Map) this.extensions.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UISPrimeData.ParentView getParentView() {
        return (UISPrimeData.ParentView) this.parentView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UISPrimeData.ParentView parentView_delegate$lambda$1(FlightsSortAndFilterTrackingProviderImpl flightsSortAndFilterTrackingProviderImpl) {
        return flightsSortAndFilterTrackingProviderImpl.parentViewProvider.getParentView(flightsSortAndFilterTrackingProviderImpl.getExtensions());
    }

    private final void trackClickEvent(List<Pair<String, String>> analytics) {
        UISPrimeTracking uISPrimeTracking = this.uisPrimeTracking;
        UISPrimeData.PageIdentity pageIdentity = this.pageIdentity;
        if (pageIdentity == null) {
            Intrinsics.m123828w(CarConstants.KEY_PAGE_IDENTITY);
            pageIdentity = null;
        }
        uISPrimeTracking.trackReferrer(analytics, pageIdentity, getParentView(), EventType.Click.INSTANCE);
    }

    @Override // com.expedia.flights.sortAndFilter.tracking.FlightsSortAndFilterTrackingProvider
    public void createPageIdentity(int legNumber) {
        this.pageIdentity = this.flightsPageIdentityProvider.getResultsPageIdentity(legNumber);
    }

    @Override // com.expedia.flights.sortAndFilter.tracking.FlightsSortAndFilterTrackingProvider, tz2.InterfaceC74591w
    @NotNull
    public InterfaceC74590v getTracking() {
        return this.tracker;
    }

    @Override // com.expedia.flights.sortAndFilter.tracking.FlightsSortAndFilterTrackingProvider
    public void trackSortAndFilterPageLoad(ClientSideAnalytics clientSideAnalytics) {
        if (clientSideAnalytics != null) {
            trackClickEvent(FlightsSearchGraphQLExtensionsKt.toAnalytics(clientSideAnalytics));
        }
    }
}
