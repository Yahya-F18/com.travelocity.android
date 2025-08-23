package com.expedia.flights.results.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.cars.utils.CarConstants;
import com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTrackingImplKt;
import com.expedia.flights.results.LegNumberKt;
import com.expedia.flights.results.trackPricesWidget.TrackPricesUtil;
import com.expedia.flights.results.trackPricesWidget.tracking.FlightsPriceAlertTracking;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.tracking.FlightsPageLoadOmnitureTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.p063eg.clickstream.Event;
import com.p063eg.clickstream.Tracker;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAnalytics;
import p714wr.FlightsListingMessagingCard;
import tz2.InterfaceC74590v;

/* compiled from: FlightsResultsTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000\u00ad\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0004*\u0001T\b\u0007\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001e\u001a\u00020\u00182\u0012\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c0\u001b\"\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00182\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J#\u0010'\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010&\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00182\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010+\u001a\u00020\u00182\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-H\u0016¢\u0006\u0004\b+\u0010/J\u001d\u00100\u001a\u00020\u00182\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0-H\u0016¢\u0006\u0004\b0\u0010/J\u001b\u00104\u001a\u00020\u00182\n\u00103\u001a\u000601j\u0002`2H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010:R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010;R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010<R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010=R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010>R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010?R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010@R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010AR+\u0010H\u001a\u0012\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010C\u0018\u00010B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR+\u0010K\u001a\u0012\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010C\u0018\u00010B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010E\u001a\u0004\bJ\u0010GR\u001b\u0010P\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010E\u001a\u0004\bN\u0010OR\u001b\u0010S\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010E\u001a\u0004\bR\u0010OR\u0014\u0010U\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006W"}, m122960d2 = {"Lcom/expedia/flights/results/tracking/FlightsResultsTrackingImpl;", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "Lcom/expedia/flights/shared/tracking/FlightsPageLoadOmnitureTracking;", "pageLoadOmnitureTracking", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "Lcom/expedia/flights/results/trackPricesWidget/TrackPricesUtil;", "trackPricesUtil", "Lcom/expedia/flights/results/trackPricesWidget/tracking/FlightsPriceAlertTracking;", "priceAlertTracking", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "mesoEventCollectorDataSource", "Lcom/eg/clickstream/Tracker;", "clickstreamTracker", "<init>", "(Lcom/expedia/flights/shared/tracking/FlightsPageLoadOmnitureTracking;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/flights/results/trackPricesWidget/TrackPricesUtil;Lcom/expedia/flights/results/trackPricesWidget/tracking/FlightsPriceAlertTracking;Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;Lcom/eg/clickstream/Tracker;)V", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "tripType", "", "trackAbacusData", "(Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;)V", "", "Lcom/expedia/bookings/platformfeatures/abacus/ABTest;", "abTest", "trackExperimentExposure", "([Lcom/expedia/bookings/platformfeatures/abacus/ABTest;)V", "", "url", "track", "(Ljava/lang/String;)V", "", "loadTimeInMillis", "nonSupplyOverHead", "trackPageUsableTime", "(Ljava/lang/Long;Ljava/lang/Long;)V", "Llq/q2;", "analytics", "trackImpression", "(Llq/q2;)V", "", "Lwr/ka$a;", "(Ljava/util/List;)V", "trackClick", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "trackPageLoad", "(I)V", "Ltz2/v;", "getTracking", "()Ltz2/v;", "Lcom/expedia/flights/shared/tracking/FlightsPageLoadOmnitureTracking;", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "Lcom/expedia/flights/results/trackPricesWidget/TrackPricesUtil;", "Lcom/expedia/flights/results/trackPricesWidget/tracking/FlightsPriceAlertTracking;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "Lcom/eg/clickstream/Tracker;", "", "", "extensions$delegate", "Lkotlin/Lazy;", "getExtensions", "()Ljava/util/Map;", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "extensionsResultTracking$delegate", "getExtensionsResultTracking", "extensionsResultTracking", "Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "extensionsResultTrackingParentView$delegate", "getExtensionsResultTrackingParentView", "()Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "extensionsResultTrackingParentView", "parentView$delegate", "getParentView", "parentView", "com/expedia/flights/results/tracking/FlightsResultsTrackingImpl$tracking$1", "tracking", "Lcom/expedia/flights/results/tracking/FlightsResultsTrackingImpl$tracking$1;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsResultsTrackingImpl implements FlightsResultsTracking {
    public static final int $stable = 8;

    @NotNull
    private final Tracker clickstreamTracker;

    @NotNull
    private final ExtensionProvider extensionProvider;

    /* renamed from: extensions$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy extensions;

    /* renamed from: extensionsResultTracking$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy extensionsResultTracking;

    /* renamed from: extensionsResultTrackingParentView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy extensionsResultTrackingParentView;

    @NotNull
    private final MesoEventCollectorDataSource mesoEventCollectorDataSource;

    @NotNull
    private final UISPrimeData.PageIdentity pageIdentity;

    @NotNull
    private final FlightsPageLoadOmnitureTracking pageLoadOmnitureTracking;

    /* renamed from: parentView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parentView;

    @NotNull
    private final ParentViewProvider parentViewProvider;

    @NotNull
    private final FlightsPriceAlertTracking priceAlertTracking;

    @NotNull
    private final TrackPricesUtil trackPricesUtil;

    @NotNull
    private final FlightsResultsTrackingImpl$tracking$1 tracking;

    @NotNull
    private final UISPrimeTracking uisPrimeTracking;

    /* JADX WARN: Type inference failed for: r2v9, types: [com.expedia.flights.results.tracking.FlightsResultsTrackingImpl$tracking$1] */
    public FlightsResultsTrackingImpl(@NotNull FlightsPageLoadOmnitureTracking pageLoadOmnitureTracking, @NotNull ParentViewProvider parentViewProvider, @NotNull TrackPricesUtil trackPricesUtil, @NotNull FlightsPriceAlertTracking priceAlertTracking, @NotNull UISPrimeTracking uisPrimeTracking, @NotNull UISPrimeData.PageIdentity pageIdentity, @NotNull ExtensionProvider extensionProvider, @NotNull MesoEventCollectorDataSource mesoEventCollectorDataSource, @NotNull Tracker clickstreamTracker) {
        Intrinsics.checkNotNullParameter(pageLoadOmnitureTracking, "pageLoadOmnitureTracking");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(trackPricesUtil, "trackPricesUtil");
        Intrinsics.checkNotNullParameter(priceAlertTracking, "priceAlertTracking");
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        Intrinsics.checkNotNullParameter(mesoEventCollectorDataSource, "mesoEventCollectorDataSource");
        Intrinsics.checkNotNullParameter(clickstreamTracker, "clickstreamTracker");
        this.pageLoadOmnitureTracking = pageLoadOmnitureTracking;
        this.parentViewProvider = parentViewProvider;
        this.trackPricesUtil = trackPricesUtil;
        this.priceAlertTracking = priceAlertTracking;
        this.uisPrimeTracking = uisPrimeTracking;
        this.pageIdentity = pageIdentity;
        this.extensionProvider = extensionProvider;
        this.mesoEventCollectorDataSource = mesoEventCollectorDataSource;
        this.clickstreamTracker = clickstreamTracker;
        this.extensions = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.tracking.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsResultsTrackingImpl.extensions_delegate$lambda$0(this.f52355d);
            }
        });
        this.extensionsResultTracking = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.tracking.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsResultsTrackingImpl.extensionsResultTracking_delegate$lambda$1(this.f52356d);
            }
        });
        this.extensionsResultTrackingParentView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.tracking.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsResultsTrackingImpl.extensionsResultTrackingParentView_delegate$lambda$2(this.f52357d);
            }
        });
        this.parentView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.tracking.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsResultsTrackingImpl.parentView_delegate$lambda$3(this.f52358d);
            }
        });
        this.tracking = new InterfaceC74590v() { // from class: com.expedia.flights.results.tracking.FlightsResultsTrackingImpl$tracking$1
            @Override // tz2.InterfaceC74590v
            public void track(Event event, String serverPayload) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.this$0.clickstreamTracker.track(event, serverPayload);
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
                if (properties.isEmpty()) {
                    UISPrimeTracking uISPrimeTracking = this.this$0.uisPrimeTracking;
                    if (linkName == null) {
                        linkName = "";
                    }
                    uISPrimeTracking.trackReferrer(C41062e.m123518e(new Pair(eventName, linkName)), this.this$0.pageIdentity, this.this$0.getParentView(), FlightsRateDetailsTrackingImplKt.getEventType(eventType));
                    return;
                }
                UISPrimeTracking uISPrimeTracking2 = this.this$0.uisPrimeTracking;
                if (linkName == null) {
                    linkName = "";
                }
                List<Pair<String, String>> listM123518e = C41062e.m123518e(new Pair(eventName, linkName));
                UISPrimeData.PageIdentity pageIdentity2 = this.this$0.pageIdentity;
                UISPrimeData.ParentView parentView = this.this$0.getParentView();
                EventType eventType2 = FlightsRateDetailsTrackingImplKt.getEventType(eventType);
                ArrayList arrayList = new ArrayList(properties.size());
                for (Map.Entry<String, String> entry : properties.entrySet()) {
                    arrayList.add(new Pair<>(entry.getKey(), entry.getValue()));
                }
                uISPrimeTracking2.trackMicroMessageWithReferrer(listM123518e, arrayList, pageIdentity2, parentView, eventType2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UISPrimeData.ParentView extensionsResultTrackingParentView_delegate$lambda$2(FlightsResultsTrackingImpl flightsResultsTrackingImpl) {
        return flightsResultsTrackingImpl.parentViewProvider.getParentView(flightsResultsTrackingImpl.getExtensionsResultTracking());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map extensionsResultTracking_delegate$lambda$1(FlightsResultsTrackingImpl flightsResultsTrackingImpl) {
        return flightsResultsTrackingImpl.extensionProvider.getExtension(Component.FlightResults.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map extensions_delegate$lambda$0(FlightsResultsTrackingImpl flightsResultsTrackingImpl) {
        return flightsResultsTrackingImpl.extensionProvider.getExtension(Component.Results.INSTANCE);
    }

    private final Map<String, Object> getExtensions() {
        return (Map) this.extensions.getValue();
    }

    private final Map<String, Object> getExtensionsResultTracking() {
        return (Map) this.extensionsResultTracking.getValue();
    }

    private final UISPrimeData.ParentView getExtensionsResultTrackingParentView() {
        return (UISPrimeData.ParentView) this.extensionsResultTrackingParentView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UISPrimeData.ParentView getParentView() {
        return (UISPrimeData.ParentView) this.parentView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UISPrimeData.ParentView parentView_delegate$lambda$3(FlightsResultsTrackingImpl flightsResultsTrackingImpl) {
        return flightsResultsTrackingImpl.parentViewProvider.getParentView(flightsResultsTrackingImpl.getExtensions());
    }

    @Override // com.expedia.flights.results.tracking.FlightsResultsTracking, tz2.InterfaceC74591w
    @NotNull
    public InterfaceC74590v getTracking() {
        return this.tracking;
    }

    @Override // com.expedia.flights.results.tracking.FlightsResultsTracking
    public void track(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.mesoEventCollectorDataSource.fireBeacon(url);
    }

    @Override // com.expedia.flights.results.tracking.FlightsResultsTracking
    public void trackAbacusData(FlightSearchParams.TripType tripType) {
        this.uisPrimeTracking.trackAbacusData(C41063f.m123527n(), this.pageIdentity, getParentView());
    }

    @Override // com.expedia.flights.results.tracking.FlightsResultsTracking
    public void trackClick(@NotNull List<FlightsAnalytics> analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        UISPrimeTracking uISPrimeTracking = this.uisPrimeTracking;
        List<FlightsAnalytics> list = analytics;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (FlightsAnalytics flightsAnalytics : list) {
            arrayList.add(new Pair<>(flightsAnalytics.getReferrerId(), flightsAnalytics.getLinkName()));
        }
        uISPrimeTracking.trackReferrer(arrayList, this.pageIdentity, getParentView(), EventType.Click.INSTANCE);
    }

    @Override // com.expedia.flights.results.tracking.FlightsResultsTracking
    public void trackExperimentExposure(@NotNull ABTest... abTest) {
        Intrinsics.checkNotNullParameter(abTest, "abTest");
        this.uisPrimeTracking.trackAbacusData(ArraysKt___ArraysKt.m123250c1(abTest), this.pageIdentity, getParentView());
    }

    @Override // com.expedia.flights.results.tracking.FlightsResultsTracking
    public void trackImpression(@NotNull FlightsAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.uisPrimeTracking.trackReferrer(C41062e.m123518e(new Pair(analytics.getReferrerId(), analytics.getLinkName())), this.pageIdentity, getParentView(), EventType.Impression.INSTANCE);
    }

    @Override // com.expedia.flights.results.tracking.FlightsResultsTracking
    public void trackPageLoad(int legNumber) {
        Map<String, ? extends Object> extensionsResultTracking = getExtensionsResultTracking();
        if (extensionsResultTracking != null) {
            this.pageLoadOmnitureTracking.trackBEXAPIResults(extensionsResultTracking, true);
        }
        if (LegNumberKt.isFirstLeg(legNumber) && this.trackPricesUtil.areNotificationsDisabled()) {
            this.priceAlertTracking.trackPriceAlertOnNotificationOff();
        }
    }

    @Override // com.expedia.flights.results.tracking.FlightsResultsTracking
    public void trackPageUsableTime(Long loadTimeInMillis, Long nonSupplyOverHead) {
        if (loadTimeInMillis != null) {
            this.uisPrimeTracking.trackPageUsableTime(loadTimeInMillis.longValue(), nonSupplyOverHead != null ? Double.valueOf(nonSupplyOverHead.longValue()) : null, this.pageIdentity, getExtensionsResultTrackingParentView());
        }
    }

    @Override // com.expedia.flights.results.tracking.FlightsResultsTracking
    public void trackImpression(List<FlightsListingMessagingCard.DisplayAnalytic> analytics) {
        if (analytics != null) {
            UISPrimeTracking uISPrimeTracking = this.uisPrimeTracking;
            List<FlightsListingMessagingCard.DisplayAnalytic> list = analytics;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (FlightsListingMessagingCard.DisplayAnalytic displayAnalytic : list) {
                arrayList.add(new Pair<>(displayAnalytic.getClientSideAnalytics().getReferrerId(), displayAnalytic.getClientSideAnalytics().getLinkName()));
            }
            uISPrimeTracking.trackReferrer(arrayList, this.pageIdentity, getParentView(), EventType.Impression.INSTANCE);
        }
    }
}
