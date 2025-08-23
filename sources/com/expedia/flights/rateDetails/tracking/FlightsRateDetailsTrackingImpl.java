package com.expedia.flights.rateDetails.tracking;

import android.annotation.SuppressLint;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.cars.utils.CarConstants;
import com.expedia.flights.network.extensions.FlightsSearchGraphQLExtensionsKt;
import com.expedia.flights.pricedrop.data.PriceDropProtectionToggleCard;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import com.expedia.flights.shared.tracking.FlightsPageLoadOmnitureTracking;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.p063eg.clickstream.Event;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientSideAnalyticsList;
import p415lq.FlightsAction;
import p415lq.FlightsAnalytics;
import p415lq.FlightsPriceSummary;
import p714wr.FlightsToggle;
import tz2.InterfaceC74590v;

/* compiled from: FlightsRateDetailsTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0097\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0004*\u0001P\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u0012J\u000f\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u0012J\u000f\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u0012J\u000f\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010\u0012J)\u0010$\u001a\u00020\u00102\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0!0 H\u0016¢\u0006\u0004\b$\u0010%JK\u0010)\u001a\u00020\u00102\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0!0 2\u0018\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0!0 2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J)\u0010+\u001a\u00020\u00102\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0!0 H\u0016¢\u0006\u0004\b+\u0010%J\u000f\u0010,\u001a\u00020\u0010H\u0016¢\u0006\u0004\b,\u0010\u0012J\u001f\u00101\u001a\u00020\u00102\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J)\u00104\u001a\u00020\u00102\u0018\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0!0 H\u0016¢\u0006\u0004\b4\u0010%J)\u00106\u001a\u00020\u00102\u0018\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0!0 H\u0016¢\u0006\u0004\b6\u0010%J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010;R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010<R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010=R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR+\u0010H\u001a\u0012\u0012\u0004\u0012\u00020\"\u0012\u0006\u0012\u0004\u0018\u00010C\u0018\u00010B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001b\u0010M\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010E\u001a\u0004\bK\u0010LR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010NR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010OR\u0014\u0010Q\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006S"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTrackingImpl;", "Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/flights/shared/tracking/FlightsPageLoadOmnitureTracking;", "pageLoadOmnitureTracking", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "flightsPageIdentityProvider", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "<init>", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;Lcom/expedia/flights/shared/tracking/FlightsPageLoadOmnitureTracking;Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;)V", "", "trackBrandPoliciesWidgetExpandClick", "()V", "trackBrandPoliciesWidgetCollapseClick", "Lwr/pg;", "brandPolicies", "setBrandPolicies", "(Lwr/pg;)V", "Llq/hd;", "priceSummary", "setPriceSummary", "(Llq/hd;)V", "trackCheckOutButtonClick", "trackViewPriceSummaryClick", "trackPageLoad", "trackPageUsableTime", "", "Lkotlin/Pair;", "", "analyticsList", "trackClickEvent", "(Ljava/util/List;)V", "microMessages", "Lcom/expedia/analytics/tracking/uisPrime/EventType;", ProductTemplateFailureEventKeys.EVENT_TYPE, "trackMicroMessageWithReferrer", "(Ljava/util/List;Ljava/util/List;Lcom/expedia/analytics/tracking/uisPrime/EventType;)V", "trackImpressionEvent", "trackCovidWidgetDisplay", "", "isChecked", "Lcom/expedia/flights/pricedrop/data/PriceDropProtectionToggleCard;", "card", "trackPriceDropProtectionSwitch", "(ZLcom/expedia/flights/pricedrop/data/PriceDropProtectionToggleCard;)V", "displayAnalytics", "trackPriceDropProtectionImpression", "clickAnalytics", "trackPriceDropProtectionLearnMoreClick", "Ltz2/v;", "getTracking", "()Ltz2/v;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lcom/expedia/flights/shared/tracking/FlightsPageLoadOmnitureTracking;", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "", "", "extensions$delegate", "Lkotlin/Lazy;", "getExtensions", "()Ljava/util/Map;", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "parentView$delegate", "getParentView", "()Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "parentView", "Lwr/pg;", "Llq/hd;", "com/expedia/flights/rateDetails/tracking/FlightsRateDetailsTrackingImpl$tracking$1", "tracking", "Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTrackingImpl$tracking$1;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SuppressLint({"CheckResult"})
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsRateDetailsTrackingImpl implements FlightsRateDetailsTracking {
    public static final int $stable = 8;
    private FlightsToggle brandPolicies;

    @NotNull
    private final ExtensionProvider extensionProvider;

    /* renamed from: extensions$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy extensions;

    @NotNull
    private final UISPrimeData.PageIdentity pageIdentity;

    @NotNull
    private final FlightsPageLoadOmnitureTracking pageLoadOmnitureTracking;

    @NotNull
    private final PageUsableData pageUsableData;

    /* renamed from: parentView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parentView;

    @NotNull
    private final ParentViewProvider parentViewProvider;
    private FlightsPriceSummary priceSummary;

    @NotNull
    private final FlightsRateDetailsTrackingImpl$tracking$1 tracking;

    @NotNull
    private final UISPrimeTracking uisPrimeTracking;

    /* JADX WARN: Type inference failed for: r2v6, types: [com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTrackingImpl$tracking$1] */
    public FlightsRateDetailsTrackingImpl(@NotNull UISPrimeTracking uisPrimeTracking, @NotNull PageUsableData pageUsableData, @NotNull FlightsPageLoadOmnitureTracking pageLoadOmnitureTracking, @NotNull FlightsPageIdentityProvider flightsPageIdentityProvider, @NotNull ParentViewProvider parentViewProvider, @NotNull ExtensionProvider extensionProvider) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        Intrinsics.checkNotNullParameter(pageLoadOmnitureTracking, "pageLoadOmnitureTracking");
        Intrinsics.checkNotNullParameter(flightsPageIdentityProvider, "flightsPageIdentityProvider");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        this.uisPrimeTracking = uisPrimeTracking;
        this.pageUsableData = pageUsableData;
        this.pageLoadOmnitureTracking = pageLoadOmnitureTracking;
        this.parentViewProvider = parentViewProvider;
        this.extensionProvider = extensionProvider;
        this.pageIdentity = flightsPageIdentityProvider.getRateDetailsPageIdentity();
        this.extensions = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.rateDetails.tracking.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsRateDetailsTrackingImpl.extensions_delegate$lambda$0(this.f52140d);
            }
        });
        this.parentView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.rateDetails.tracking.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsRateDetailsTrackingImpl.parentView_delegate$lambda$1(this.f52141d);
            }
        });
        this.tracking = new InterfaceC74590v() { // from class: com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTrackingImpl$tracking$1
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
                UISPrimeData.PageIdentity pageIdentity = this.this$0.pageIdentity;
                UISPrimeData.ParentView parentView = this.this$0.getParentView();
                EventType eventType2 = FlightsRateDetailsTrackingImplKt.getEventType(eventType);
                ArrayList arrayList = new ArrayList(properties.size());
                for (Map.Entry<String, String> entry : properties.entrySet()) {
                    arrayList.add(new Pair<>(entry.getKey(), entry.getValue()));
                }
                uISPrimeTracking2.trackMicroMessageWithReferrer(listM123518e, arrayList, pageIdentity, parentView, eventType2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map extensions_delegate$lambda$0(FlightsRateDetailsTrackingImpl flightsRateDetailsTrackingImpl) {
        return flightsRateDetailsTrackingImpl.extensionProvider.getExtension(Component.RateDetails.INSTANCE);
    }

    private final Map<String, Object> getExtensions() {
        return (Map) this.extensions.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UISPrimeData.ParentView getParentView() {
        return (UISPrimeData.ParentView) this.parentView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UISPrimeData.ParentView parentView_delegate$lambda$1(FlightsRateDetailsTrackingImpl flightsRateDetailsTrackingImpl) {
        return flightsRateDetailsTrackingImpl.parentViewProvider.getParentView(flightsRateDetailsTrackingImpl.getExtensions());
    }

    @Override // com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking, tz2.InterfaceC74591w
    @NotNull
    public InterfaceC74590v getTracking() {
        return this.tracking;
    }

    @Override // com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking
    public void setBrandPolicies(FlightsToggle brandPolicies) {
        this.brandPolicies = brandPolicies;
    }

    @Override // com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking
    public void setPriceSummary(FlightsPriceSummary priceSummary) {
        this.priceSummary = priceSummary;
    }

    @Override // com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking
    public void trackBrandPoliciesWidgetCollapseClick() {
        FlightsToggle.CollapseActionable collapseActionable;
        FlightsToggle.Analytics1 analytics;
        FlightsAnalytics flightsAnalytics;
        List<Pair<String, String>> analytics2;
        FlightsToggle flightsToggle = this.brandPolicies;
        if (flightsToggle == null || (collapseActionable = flightsToggle.getCollapseActionable()) == null || (analytics = collapseActionable.getAnalytics()) == null || (flightsAnalytics = analytics.getFlightsAnalytics()) == null || (analytics2 = FlightsSearchGraphQLExtensionsKt.toAnalytics(flightsAnalytics)) == null) {
            return;
        }
        trackClickEvent(analytics2);
    }

    @Override // com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking
    public void trackBrandPoliciesWidgetExpandClick() {
        FlightsToggle.ExpandActionable expandActionable;
        FlightsToggle.Analytics analytics;
        FlightsAnalytics flightsAnalytics;
        List<Pair<String, String>> analytics2;
        FlightsToggle flightsToggle = this.brandPolicies;
        if (flightsToggle == null || (expandActionable = flightsToggle.getExpandActionable()) == null || (analytics = expandActionable.getAnalytics()) == null || (flightsAnalytics = analytics.getFlightsAnalytics()) == null || (analytics2 = FlightsSearchGraphQLExtensionsKt.toAnalytics(flightsAnalytics)) == null) {
            return;
        }
        trackClickEvent(analytics2);
    }

    @Override // com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking
    public void trackCheckOutButtonClick() {
        FlightsPriceSummary.ButtonAction buttonAction;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        FlightsPriceSummary flightsPriceSummary = this.priceSummary;
        List<FlightsPriceSummary.ClientSideAnalyticsList> listM140836a = (flightsPriceSummary == null || (buttonAction = flightsPriceSummary.getButtonAction()) == null) ? null : buttonAction.m140836a();
        if (listM140836a != null) {
            for (FlightsPriceSummary.ClientSideAnalyticsList clientSideAnalyticsList : listM140836a) {
                arrayList.add(new Pair<>(clientSideAnalyticsList.getClientSideAnalyticsList().getReferrerId(), clientSideAnalyticsList.getClientSideAnalyticsList().getLinkName()));
                List<ClientSideAnalyticsList.UisPrimeMessage> listM141391d = clientSideAnalyticsList.getClientSideAnalyticsList().m141391d();
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM141391d, 10));
                for (ClientSideAnalyticsList.UisPrimeMessage uisPrimeMessage : listM141391d) {
                    arrayList3.add(new Pair(uisPrimeMessage.getEGUisMicroMessage().getSchemaName(), uisPrimeMessage.getEGUisMicroMessage().getMessageContent()));
                }
                C41068k.m123544E(arrayList2, arrayList3);
            }
        }
        trackMicroMessageWithReferrer(arrayList, arrayList2, EventType.Click.INSTANCE);
    }

    @Override // com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking, com.expedia.flights.details.tracking.FlightsDetailsViewTracking
    public void trackClickEvent(@NotNull List<Pair<String, String>> analyticsList) {
        Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
        this.uisPrimeTracking.trackReferrer(analyticsList, this.pageIdentity, getParentView(), EventType.Click.INSTANCE);
    }

    @Override // com.expedia.flights.details.tracking.FlightsDetailsViewTracking
    public void trackImpressionEvent(@NotNull List<Pair<String, String>> analyticsList) {
        Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
        this.uisPrimeTracking.trackReferrer(analyticsList, this.pageIdentity, getParentView(), EventType.Impression.INSTANCE);
    }

    @Override // com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking, com.expedia.flights.rateDetails.messagingcard.tracking.FlightsMessagingCardTracking, com.expedia.flights.rateDetails.banners.tracking.FlightsBannerCardTracking
    public void trackMicroMessageWithReferrer(@NotNull List<Pair<String, String>> analyticsList, @NotNull List<Pair<String, String>> microMessages, @NotNull EventType eventType) {
        Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
        Intrinsics.checkNotNullParameter(microMessages, "microMessages");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.uisPrimeTracking.trackMicroMessageWithReferrer(analyticsList, microMessages, this.pageIdentity, getParentView(), eventType);
    }

    @Override // com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking
    public void trackPageLoad() {
        if (getExtensions() != null) {
            FlightsPageLoadOmnitureTracking flightsPageLoadOmnitureTracking = this.pageLoadOmnitureTracking;
            Map<String, Object> extensions = getExtensions();
            Intrinsics.m123812g(extensions);
            FlightsPageLoadOmnitureTracking.DefaultImpls.trackBEXAPIResults$default(flightsPageLoadOmnitureTracking, extensions, false, 2, null);
        }
    }

    @Override // com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking
    public void trackPageUsableTime() {
        if (this.pageUsableData.getLoadTimeInMillis() != null) {
            UISPrimeTracking.DefaultImpls.trackPageUsableTime$default(this.uisPrimeTracking, r0.longValue(), null, this.pageIdentity, getParentView(), 2, null);
        }
    }

    @Override // com.expedia.flights.details.tracking.FlightsFareChoiceTracking
    public void trackPriceDropProtectionImpression(@NotNull List<Pair<String, String>> displayAnalytics) {
        Intrinsics.checkNotNullParameter(displayAnalytics, "displayAnalytics");
        trackImpressionEvent(displayAnalytics);
    }

    @Override // com.expedia.flights.details.tracking.FlightsFareChoiceTracking
    public void trackPriceDropProtectionLearnMoreClick(@NotNull List<Pair<String, String>> clickAnalytics) {
        Intrinsics.checkNotNullParameter(clickAnalytics, "clickAnalytics");
        trackClickEvent(clickAnalytics);
    }

    @Override // com.expedia.flights.details.tracking.FlightsFareChoiceTracking
    public void trackPriceDropProtectionSwitch(boolean isChecked, @NotNull PriceDropProtectionToggleCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        if (isChecked) {
            List<Pair<String, String>> checkedAnalytics = card.getCheckedAnalytics();
            if (checkedAnalytics == null) {
                return;
            }
            trackClickEvent(checkedAnalytics);
            return;
        }
        List<Pair<String, String>> uncheckedAnalytics = card.getUncheckedAnalytics();
        if (uncheckedAnalytics == null) {
            return;
        }
        trackClickEvent(uncheckedAnalytics);
    }

    @Override // com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking
    public void trackViewPriceSummaryClick() {
        ArrayList<FlightsAnalytics> arrayList;
        FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary;
        FlightsPriceSummary.ViewPriceSummary viewPriceSummary;
        FlightsAction flightsAction;
        List<FlightsAction.AnalyticsList> listM141397b;
        FlightsPriceSummary flightsPriceSummary = this.priceSummary;
        if (flightsPriceSummary == null || (onFlightsLoadedPriceSummary = flightsPriceSummary.getOnFlightsLoadedPriceSummary()) == null || (viewPriceSummary = onFlightsLoadedPriceSummary.getViewPriceSummary()) == null || (flightsAction = viewPriceSummary.getFlightsAction()) == null || (listM141397b = flightsAction.m141397b()) == null) {
            arrayList = null;
        } else {
            List<FlightsAction.AnalyticsList> list = listM141397b;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((FlightsAction.AnalyticsList) it.next()).getFlightsAnalytics());
            }
        }
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
            for (FlightsAnalytics flightsAnalytics : arrayList) {
                arrayList2.add(new Pair<>(flightsAnalytics.getReferrerId(), flightsAnalytics.getLinkName()));
            }
            trackClickEvent(arrayList2);
        }
    }

    @Override // com.expedia.flights.details.tracking.FlightsDetailsViewTracking
    public void trackCovidWidgetDisplay() {
    }
}
