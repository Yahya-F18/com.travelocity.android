package com.expedia.flights.details.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.cars.utils.CarConstants;
import com.expedia.flights.details.tracking.FlightsDetailsTrackingImpl;
import com.expedia.flights.pricedrop.data.PriceDropProtectionToggleCard;
import com.expedia.flights.shared.navigation.LegProvider;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAnalytics;
import p714wr.FlightsStandardOffer;

/* compiled from: FlightsDetailsTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\u001f\u001a\u00020 2\u0018\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120#0\"H\u0016J\b\u0010$\u001a\u00020 H\u0016J\"\u0010%\u001a\u00020 2\u0018\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120#0\"H\u0016J\u0018\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0016J\"\u0010+\u001a\u00020 2\u0018\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120#0\"H\u0016J\"\u0010-\u001a\u00020 2\u0018\u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120#0\"H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001c\u0010\u001d¨\u0006/"}, m122960d2 = {"Lcom/expedia/flights/details/tracking/FlightsDetailsTrackingImpl;", "Lcom/expedia/flights/details/tracking/FlightsDetailsTracking;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "sharedViewModel", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "legProvider", "Lcom/expedia/flights/shared/navigation/LegProvider;", "flightsPageIdentityProvider", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "parentViewProvider", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "extensionProvider", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "<init>", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;Lcom/expedia/flights/shared/navigation/LegProvider;Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;)V", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "", "", "getExtensions", "()Ljava/util/Map;", "extensions$delegate", "Lkotlin/Lazy;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "parentView", "Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "getParentView", "()Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "parentView$delegate", "trackClickEvent", "", "analyticsList", "", "Lkotlin/Pair;", "trackCovidWidgetDisplay", "trackImpressionEvent", "trackPriceDropProtectionSwitch", "isChecked", "", "card", "Lcom/expedia/flights/pricedrop/data/PriceDropProtectionToggleCard;", "trackPriceDropProtectionImpression", "displayAnalytics", "trackPriceDropProtectionLearnMoreClick", "clickAnalytics", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsDetailsTrackingImpl implements FlightsDetailsTracking {
    public static final int $stable = 8;

    @NotNull
    private final ExtensionProvider extensionProvider;

    /* renamed from: extensions$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy extensions;

    @NotNull
    private final LegProvider legProvider;

    @NotNull
    private final UISPrimeData.PageIdentity pageIdentity;

    /* renamed from: parentView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parentView;

    @NotNull
    private final ParentViewProvider parentViewProvider;

    @NotNull
    private final FlightsSharedViewModel sharedViewModel;

    @NotNull
    private final UISPrimeTracking uisPrimeTracking;

    public FlightsDetailsTrackingImpl(@NotNull UISPrimeTracking uisPrimeTracking, @NotNull FlightsSharedViewModel sharedViewModel, @NotNull LegProvider legProvider, @NotNull FlightsPageIdentityProvider flightsPageIdentityProvider, @NotNull ParentViewProvider parentViewProvider, @NotNull ExtensionProvider extensionProvider) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        Intrinsics.checkNotNullParameter(legProvider, "legProvider");
        Intrinsics.checkNotNullParameter(flightsPageIdentityProvider, "flightsPageIdentityProvider");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        this.uisPrimeTracking = uisPrimeTracking;
        this.sharedViewModel = sharedViewModel;
        this.legProvider = legProvider;
        this.parentViewProvider = parentViewProvider;
        this.extensionProvider = extensionProvider;
        this.extensions = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: j73.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsDetailsTrackingImpl.extensions_delegate$lambda$0(this.f139008d);
            }
        });
        this.pageIdentity = flightsPageIdentityProvider.getResultsPageIdentity(legProvider.getLegNumber());
        this.parentView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: j73.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsDetailsTrackingImpl.parentView_delegate$lambda$1(this.f139009d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map extensions_delegate$lambda$0(FlightsDetailsTrackingImpl flightsDetailsTrackingImpl) {
        return flightsDetailsTrackingImpl.extensionProvider.getExtension(Component.Results.INSTANCE);
    }

    private final Map<String, Object> getExtensions() {
        return (Map) this.extensions.getValue();
    }

    private final UISPrimeData.ParentView getParentView() {
        return (UISPrimeData.ParentView) this.parentView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UISPrimeData.ParentView parentView_delegate$lambda$1(FlightsDetailsTrackingImpl flightsDetailsTrackingImpl) {
        return flightsDetailsTrackingImpl.parentViewProvider.getParentView(flightsDetailsTrackingImpl.getExtensions());
    }

    @Override // com.expedia.flights.details.tracking.FlightsFareChoiceTracking, com.expedia.flights.details.tracking.FlightsDetailsViewTracking
    public void trackClickEvent(@NotNull List<Pair<String, String>> analyticsList) {
        Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
        this.uisPrimeTracking.trackReferrer(analyticsList, this.pageIdentity, getParentView(), EventType.Click.INSTANCE);
    }

    @Override // com.expedia.flights.details.tracking.FlightsDetailsViewTracking
    public void trackCovidWidgetDisplay() {
        FlightsStandardOffer.DisplayAction displayAction;
        FlightsStandardOffer.HygieneAmenitiesPresentation covidHygieneData = this.sharedViewModel.getFlightsDetailsFragmentDataHandler().getCovidHygieneData(this.legProvider.getLegNumber());
        FlightsStandardOffer.OnViewedAnalytics onViewedAnalytics = (covidHygieneData == null || (displayAction = covidHygieneData.getDisplayAction()) == null) ? null : displayAction.getOnViewedAnalytics();
        FlightsAnalytics flightsAnalytics = onViewedAnalytics != null ? onViewedAnalytics.getFlightsAnalytics() : null;
        if (flightsAnalytics != null) {
            trackImpressionEvent(C41062e.m123518e(TuplesKt.m122991a(flightsAnalytics.getReferrerId(), flightsAnalytics.getLinkName())));
        }
    }

    @Override // com.expedia.flights.details.tracking.FlightsFareChoiceTracking, com.expedia.flights.details.tracking.FlightsDetailsViewTracking
    public void trackImpressionEvent(@NotNull List<Pair<String, String>> analyticsList) {
        Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
        this.uisPrimeTracking.trackReferrer(analyticsList, this.pageIdentity, getParentView(), EventType.Impression.INSTANCE);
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
}
