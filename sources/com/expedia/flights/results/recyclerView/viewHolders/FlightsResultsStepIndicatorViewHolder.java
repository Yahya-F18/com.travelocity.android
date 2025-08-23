package com.expedia.flights.results.recyclerView.viewHolders;

import android.view.View;
import com.egcomponents.stepIndicator.price.StepIndicatorWithPriceWidget;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.androidcommon.commerce.action.analytics.Analytics;
import com.expedia.bookings.androidcommon.commerce.uimodels.cells.stepindicator.ResultTemplateStepIndicatorItemData;
import com.expedia.bookings.androidcommon.extensions.GenericExtensionKt;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.flights.C14424R;
import com.expedia.flights.data.StepIndicatorState;
import com.expedia.flights.results.tracking.FlightStepIndicatorTracking;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.search.params.FlightSearchTriggerSource;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.p063eg.android.p064ui.components.skeleton.EGDSSkeleton;
import e30.AndroidMultiItemStepIndicatorQuery;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import md0.InsuranceCriteriaInput;
import n43.C53689h;
import n43.InterfaceC53684c;
import org.jetbrains.annotations.NotNull;
import p43.InterfaceViewOnClickListenerC59475d;
import p43.PriceLockUp;
import p43.StepIndicatorData;
import p587rx.APIIcon;
import s43.InterfaceC67911a;

/* compiled from: FlightsResultsStepIndicatorViewHolder.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010 R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010!R \u0010#\u001a\u00020\"8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010$\u0012\u0004\b'\u0010(\u001a\u0004\b%\u0010&R \u0010*\u001a\u00020)8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010+\u0012\u0004\b.\u0010(\u001a\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsStepIndicatorViewHolder;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsViewHolder;", "Landroid/view/View;", "root", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "flightsNavigationSource", "Lcom/expedia/flights/search/FlightsSearchHandler;", "flightsSearchHandler", "Lcom/expedia/flights/results/tracking/FlightStepIndicatorTracking;", "stepIndicatorTracking", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "resultsPageIdentity", "<init>", "(Landroid/view/View;Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;Lcom/expedia/flights/search/FlightsSearchHandler;Lcom/expedia/flights/results/tracking/FlightStepIndicatorTracking;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;)V", "Lcom/expedia/flights/data/StepIndicatorState;", "result", "", "setStepIndicatorView", "(Lcom/expedia/flights/data/StepIndicatorState;)V", "Lp43/c;", "data", "Ln43/h;", "getStepIndicatorWidgetVM", "(Lp43/c;)Ln43/h;", "", "bind", "(Ljava/lang/Object;)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "Lcom/expedia/flights/search/FlightsSearchHandler;", "Lcom/expedia/flights/results/tracking/FlightStepIndicatorTracking;", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "Lcom/egcomponents/stepIndicator/price/StepIndicatorWithPriceWidget;", "stepIndicatorView", "Lcom/egcomponents/stepIndicator/price/StepIndicatorWithPriceWidget;", "getStepIndicatorView", "()Lcom/egcomponents/stepIndicator/price/StepIndicatorWithPriceWidget;", "getStepIndicatorView$annotations", "()V", "Lcom/eg/android/ui/components/skeleton/EGDSSkeleton;", "stepIndicatorShimmer", "Lcom/eg/android/ui/components/skeleton/EGDSSkeleton;", "getStepIndicatorShimmer", "()Lcom/eg/android/ui/components/skeleton/EGDSSkeleton;", "getStepIndicatorShimmer$annotations", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsResultsStepIndicatorViewHolder extends FlightsResultsViewHolder {
    public static final int $stable = 8;

    @NotNull
    private final FlightsNavigationSource flightsNavigationSource;

    @NotNull
    private final FlightsSearchHandler flightsSearchHandler;

    @NotNull
    private final NamedDrawableFinder namedDrawableFinder;

    @NotNull
    private final UISPrimeData.PageIdentity resultsPageIdentity;

    @NotNull
    private final EGDSSkeleton stepIndicatorShimmer;

    @NotNull
    private final FlightStepIndicatorTracking stepIndicatorTracking;

    @NotNull
    private final StepIndicatorWithPriceWidget stepIndicatorView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsResultsStepIndicatorViewHolder(@NotNull View root, @NotNull FlightsNavigationSource flightsNavigationSource, @NotNull FlightsSearchHandler flightsSearchHandler, @NotNull FlightStepIndicatorTracking stepIndicatorTracking, @NotNull NamedDrawableFinder namedDrawableFinder, @NotNull UISPrimeData.PageIdentity resultsPageIdentity) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(flightsNavigationSource, "flightsNavigationSource");
        Intrinsics.checkNotNullParameter(flightsSearchHandler, "flightsSearchHandler");
        Intrinsics.checkNotNullParameter(stepIndicatorTracking, "stepIndicatorTracking");
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        Intrinsics.checkNotNullParameter(resultsPageIdentity, "resultsPageIdentity");
        this.flightsNavigationSource = flightsNavigationSource;
        this.flightsSearchHandler = flightsSearchHandler;
        this.stepIndicatorTracking = stepIndicatorTracking;
        this.namedDrawableFinder = namedDrawableFinder;
        this.resultsPageIdentity = resultsPageIdentity;
        View viewFindViewById = root.findViewById(C14424R.id.step_indicator);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.stepIndicatorView = (StepIndicatorWithPriceWidget) viewFindViewById;
        View viewFindViewById2 = root.findViewById(C14424R.id.skeleton_placeholder);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.stepIndicatorShimmer = (EGDSSkeleton) viewFindViewById2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C53689h getStepIndicatorWidgetVM(final StepIndicatorData data) {
        AndroidMultiItemStepIndicatorQuery.Badge1 badge;
        AndroidMultiItemStepIndicatorQuery.Graphic graphic;
        APIIcon aPIIcon;
        List<InterfaceViewOnClickListenerC59475d> listM186023c = data.m186023c();
        InterfaceC53684c interfaceC53684c = new InterfaceC53684c() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsStepIndicatorViewHolder.getStepIndicatorWidgetVM.1
            @Override // n43.InterfaceC53684c
            public void onStepIndicatorItemClick(int legNumber) throws Throwable {
                InterfaceViewOnClickListenerC59475d interfaceViewOnClickListenerC59475d = data.m186023c().get(legNumber);
                if (interfaceViewOnClickListenerC59475d instanceof ResultTemplateStepIndicatorItemData) {
                    ResultTemplateStepIndicatorItemData resultTemplateStepIndicatorItemData = (ResultTemplateStepIndicatorItemData) interfaceViewOnClickListenerC59475d;
                    if (resultTemplateStepIndicatorItemData.getAction() != null) {
                        ResultsTemplateActions action = resultTemplateStepIndicatorItemData.getAction();
                        if (action instanceof ResultsTemplateActions.FlightsStepIndicatorItemAction) {
                            ResultsTemplateActions.FlightsStepIndicatorItemAction flightsStepIndicatorItemAction = (ResultsTemplateActions.FlightsStepIndicatorItemAction) action;
                            FlightsSearchHandler.doFlightSearch$default(this.flightsSearchHandler, legNumber, flightsStepIndicatorItemAction.getStepIndicatorJCID(), flightsStepIndicatorItemAction.getStepIndicatorJCID(), (List) null, FlightSearchTriggerSource.INITIAL_SEARCH, (String) null, (InsuranceCriteriaInput) null, this.flightsSearchHandler.getObid(), 96, (Object) null);
                            this.flightsNavigationSource.handleChangeFlight(legNumber);
                            FlightStepIndicatorTracking flightStepIndicatorTracking = this.stepIndicatorTracking;
                            Set<Analytics.Click> analytics = flightsStepIndicatorItemAction.getAnalytics();
                            ArrayList arrayList = new ArrayList(C41064g.m123540y(analytics, 10));
                            for (Analytics.Click click : analytics) {
                                arrayList.add(new Pair<>(click.getReferrerId(), click.getLinkName()));
                            }
                            flightStepIndicatorTracking.trackClick(arrayList, this.resultsPageIdentity);
                            return;
                        }
                        if (action != null) {
                            this.flightsNavigationSource.handleChangeAction(action);
                        }
                        if (action instanceof ResultsTemplateActions.PackagesStepIndicatorItemAction) {
                            FlightStepIndicatorTracking flightStepIndicatorTracking2 = this.stepIndicatorTracking;
                            Set<Analytics.Click> analytics2 = ((ResultsTemplateActions.PackagesStepIndicatorItemAction) action).getAnalytics();
                            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(analytics2, 10));
                            for (Analytics.Click click2 : analytics2) {
                                arrayList2.add(new Pair<>(click2.getReferrerId(), click2.getLinkName()));
                            }
                            flightStepIndicatorTracking2.trackClick(arrayList2, this.resultsPageIdentity);
                        }
                    }
                }
            }
        };
        NamedDrawableFinder namedDrawableFinder = this.namedDrawableFinder;
        PriceLockUp priceLockUp = data.getPriceLockUp();
        return new C53689h(listM186023c, 0, 0, interfaceC53684c, namedDrawableFinder.getIconDrawableIdFromName((priceLockUp == null || (badge = priceLockUp.getBadge()) == null || (graphic = badge.getGraphic()) == null || (aPIIcon = graphic.getAPIIcon()) == null) ? null : aPIIcon.getId()));
    }

    private final void setStepIndicatorView(StepIndicatorState result) {
        if (result instanceof StepIndicatorState.Loading) {
            this.stepIndicatorShimmer.setVisibility(0);
            this.stepIndicatorView.setVisibility(8);
            return;
        }
        if (!(result instanceof StepIndicatorState.Success)) {
            this.stepIndicatorView.setVisibility(8);
            this.stepIndicatorShimmer.setVisibility(8);
            return;
        }
        StepIndicatorState.Success success = (StepIndicatorState.Success) result;
        if (!success.getStepIndicatorData().m186023c().isEmpty() || GenericExtensionKt.isNotNull(success.getStepIndicatorData().getPriceLockUp())) {
            this.stepIndicatorView.setVisibility(0);
            this.stepIndicatorShimmer.setVisibility(8);
            this.stepIndicatorView.setStepIndicatorWidgetVM(new InterfaceC67911a(result, this) { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsStepIndicatorViewHolder.setStepIndicatorView.1
                private final int firstItemStartPadding;
                private final int lastItemEndPadding;
                private final PriceLockUp priceLockUp;
                private final List<InterfaceViewOnClickListenerC59475d> stepIndicatorItemDataList;
                private final C53689h stepIndicatorWidgetVM;

                {
                    StepIndicatorState.Success success2 = (StepIndicatorState.Success) result;
                    this.stepIndicatorItemDataList = success2.getStepIndicatorData().m186023c();
                    this.priceLockUp = success2.getStepIndicatorData().getPriceLockUp();
                    this.stepIndicatorWidgetVM = this.getStepIndicatorWidgetVM(success2.getStepIndicatorData());
                }

                public int getFirstItemStartPadding() {
                    return this.firstItemStartPadding;
                }

                public int getLastItemEndPadding() {
                    return this.lastItemEndPadding;
                }

                @Override // s43.InterfaceC67911a
                public PriceLockUp getPriceLockUp() {
                    return this.priceLockUp;
                }

                public List<InterfaceViewOnClickListenerC59475d> getStepIndicatorItemDataList() {
                    return this.stepIndicatorItemDataList;
                }

                @Override // s43.InterfaceC67911a
                public C53689h getStepIndicatorWidgetVM() {
                    return this.stepIndicatorWidgetVM;
                }
            });
        }
    }

    @Override // com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder
    public void bind(@NotNull Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data instanceof StepIndicatorState) {
            setStepIndicatorView((StepIndicatorState) data);
        }
    }

    @NotNull
    public final EGDSSkeleton getStepIndicatorShimmer() {
        return this.stepIndicatorShimmer;
    }

    @NotNull
    public final StepIndicatorWithPriceWidget getStepIndicatorView() {
        return this.stepIndicatorView;
    }

    public static /* synthetic */ void getStepIndicatorShimmer$annotations() {
    }

    public static /* synthetic */ void getStepIndicatorView$annotations() {
    }
}
