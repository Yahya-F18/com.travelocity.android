package com.expedia.flights.flightsInfoSite.presentation;

import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.socialshare.data.ShareData;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.flights.detailsAndFares.data.UpgradedSelectedFareData;
import com.expedia.flights.fdo.domain.SelectedFareData;
import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteQueryInput;
import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteToolbarData;
import com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.shared.FlightsConstants;
import e52.AbstractC24049c;
import e52.FlightsActionHandlerOnActionData;
import h42.FlightsInfoSiteErrorModel;
import java.util.List;
import k42.FlightInfoSiteDetailsStepInputParams;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import l42.AbstractC42983t;
import md0.ContextInput;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import md0.mc1;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsDialogFragment;
import p415lq.FlightsExperienceActionButton;
import p415lq.InsuranceCriteriaFragment;
import p650uq.FlightsOneClickFareUpgradeLoadedFragment;
import p714wr.FlightsDetailsAndFaresPresentation;
import q42.FlightInfoSitePriceSummaryInputParams;
import x42.AbstractC81561a;

/* compiled from: FlightsInfoSiteViewModel.kt */
@Metadata(m122959d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0007H&¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001a\u001a\u00020\u0004H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010 \u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001eH¦@¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0010H&¢\u0006\u0004\b\"\u0010\u0003J)\u0010(\u001a\u00020\u00102\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0#2\b\u0010'\u001a\u0004\u0018\u00010&H&¢\u0006\u0004\b(\u0010)J-\u0010/\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010$\u0012\u0006\u0012\u0004\u0018\u00010.\u0018\u00010-2\n\u0010,\u001a\u00060*j\u0002`+H&¢\u0006\u0004\b/\u00100J\u001f\u00104\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u000b2\u0006\u00103\u001a\u000202H&¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u00102\u0006\u00107\u001a\u000206H&¢\u0006\u0004\b8\u00109J+\u0010=\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u000b2\b\u0010;\u001a\u0004\u0018\u00010:2\b\u0010<\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b=\u0010>J\u000f\u0010@\u001a\u00020?H&¢\u0006\u0004\b@\u0010AJ#\u0010E\u001a\u00020\u00102\u0006\u0010B\u001a\u00020\u000b2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010CH&¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\u00072\u0006\u0010G\u001a\u00020\u0004H&¢\u0006\u0004\bH\u0010IJ+\u0010M\u001a\u00020\u00102\b\u0010J\u001a\u0004\u0018\u00010\u00042\b\u0010K\u001a\u0004\u0018\u00010\u00042\u0006\u0010L\u001a\u00020\u0004H&¢\u0006\u0004\bM\u0010NJ'\u0010T\u001a\u00020\u00102\u0006\u0010P\u001a\u00020O2\u0006\u0010R\u001a\u00020Q2\u0006\u0010S\u001a\u00020\u0004H&¢\u0006\u0004\bT\u0010UJ\u000f\u0010W\u001a\u00020VH&¢\u0006\u0004\bW\u0010XJ\u000f\u0010Z\u001a\u00020YH&¢\u0006\u0004\bZ\u0010[J\u0017\u0010^\u001a\u00020]2\u0006\u0010\\\u001a\u00020\u000bH&¢\u0006\u0004\b^\u0010_J\u0017\u0010a\u001a\u00020\u00102\u0006\u0010`\u001a\u00020\u000bH&¢\u0006\u0004\ba\u0010bJ!\u0010e\u001a\u00020\u00102\b\u0010d\u001a\u0004\u0018\u00010c2\u0006\u0010S\u001a\u00020\u0004H&¢\u0006\u0004\be\u0010fJ%\u0010i\u001a\u00020\u00102\f\u0010h\u001a\b\u0012\u0004\u0012\u00020g0#2\u0006\u0010S\u001a\u00020\u0004H&¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020\u0004H&¢\u0006\u0004\bk\u0010\u0006J\u0011\u0010l\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\bl\u0010\u0006J\u0017\u0010m\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\bm\u0010\u0018J\u000f\u0010n\u001a\u00020\u0010H&¢\u0006\u0004\bn\u0010\u0003J\u0017\u0010q\u001a\u00020\u00102\u0006\u0010p\u001a\u00020oH&¢\u0006\u0004\bq\u0010rJ\u000f\u0010t\u001a\u00020sH&¢\u0006\u0004\bt\u0010uJ\u000f\u0010v\u001a\u00020\u0010H&¢\u0006\u0004\bv\u0010\u0003J\u000f\u0010w\u001a\u00020\u0010H&¢\u0006\u0004\bw\u0010\u0003R\u001a\u0010|\u001a\b\u0012\u0004\u0012\u00020y0x8&X¦\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070x8&X¦\u0004¢\u0006\u0006\u001a\u0004\b}\u0010{R\u001c\u0010\u007f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0x8&X¦\u0004¢\u0006\u0006\u001a\u0004\b~\u0010{R\u0017\u0010\u0080\u0001\u001a\u00020\u000b8&X¦\u0004¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001e\u0010\u0083\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040x8&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010{R\u001e\u0010\u0085\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010]0x8&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010{R!\u0010\u008a\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0087\u00010\u0086\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001e\u0010\u008c\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Y0x8&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0001\u0010{R\u001c\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0x8&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008d\u0001\u0010{R*\u0010\u0090\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010C0-0x8&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008f\u0001\u0010{R\u001c\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0x8&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0091\u0001\u0010{R\u001e\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070\u0086\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0093\u0001\u0010\u0089\u0001¨\u0006\u0095\u0001"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "getTripType", "()Ljava/lang/String;", "Lmd0/mc1;", "flightsStep", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "flightsSearchParams", "", "isFlightsStandalone", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteToolbarData;", "getCachedToolbarData", "(Lmd0/mc1;Lcom/expedia/bookings/data/flights/FlightSearchParams;Z)Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteToolbarData;", "", "callFlightsInfoSiteNetworkCalls", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Z)V", "Lmd0/u40;", "getContextInput", "()Lmd0/u40;", "currentStep", "changeCurrentStep", "(Lmd0/mc1;)V", "cityName", "journeyContinuationId", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData$FlightInfo;", "getGrowthButtonData", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData$FlightInfo;", "Llq/a5;", "flightsDialogFragment", "addFlightDialogData", "(Llq/a5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearFlightDialogData", "", "Lwr/k6;", "data", "Luq/i0$e;", "lastSelectedToken", "setDetailsAndFarePresentationData", "(Ljava/util/List;Luq/i0$e;)V", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "Lkotlin/Pair;", "Lmd0/c81;", "getDetailsAndFarePresentationData", "(I)Lkotlin/Pair;", "checked", "Le52/c$i;", "action", "setInsuranceCriteriaDetails", "(ZLe52/c$i;)V", "Lcom/expedia/flights/detailsAndFares/data/UpgradedSelectedFareData;", "newFareData", "onUpgradeFareSelected", "(Lcom/expedia/flights/detailsAndFares/data/UpgradedSelectedFareData;)V", "Llq/bg$a;", "insuranceCriteriaInput", "jcidWithoutInsurance", "setPriceDropProtectionSelected", "(ZLlq/bg$a;Ljava/lang/String;)V", "Le52/i;", "handleActionData", "()Le52/i;", "showErrorScreen", "Lh42/c;", "flightsInfoSiteErrorModel", "displayErrorScreen", "(ZLh42/c;)V", "step", "getCurrentFlightsStep", "(Ljava/lang/String;)Lmd0/mc1;", "searchParams", "rateDetailMetaParams", "searchMetaParams", "setSearchParams", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsDataHandler;", "flightsRateDetailsFragmentDataHandler", "Lcom/expedia/flights/search/FlightsSearchHandler;", "searchHandler", "tripType", "initializeDataInputs", "(Lcom/expedia/flights/rateDetails/FlightsRateDetailsDataHandler;Lcom/expedia/flights/search/FlightsSearchHandler;Ljava/lang/String;)V", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInput;", "getFlightsDetailsQueryInputs", "()Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInput;", "Lq42/b;", "getPriceSummaryQueryInputs", "()Lq42/b;", "updateOCUCard", "Lk42/f;", "getFlightInfoSiteDetailsStepInputParams", "(Z)Lk42/f;", "shouldEmitDeeplink", "updateDeeplinkState", "(Z)V", "Llq/u5$c;", "dialogClientAction", "handleDialogClick", "(Llq/u5$c;Ljava/lang/String;)V", "Llq/a5$d;", "event", "handleDialogPresentedAnalytics", "(Ljava/util/List;Ljava/lang/String;)V", "getJourneyContinuationId", "getUpsellOfferToken", "updatePrefetchDone", "executePrefetchLogic", "Lx42/a;", "viewState", "manageViewState", "(Lx42/a;)V", "Lcom/expedia/flights/fdo/domain/SelectedFareData;", "getSelectedFareData", "()Lcom/expedia/flights/fdo/domain/SelectedFareData;", "trackReverseProgression", "handleErrorActionButtonClick", "Law3/s0;", "Ll42/t;", "getFlightsInfoSiteDetailsUiState", "()Law3/s0;", "flightsInfoSiteDetailsUiState", "getCurrentStep", "getSkipToCheckoutDialog", "skipToCheckoutDialog", "isPaddingOptimisationDnfEnabled", "()Z", "getPdrpDialogId", "pdrpDialogId", "getRefreshPageContent", "refreshPageContent", "Law3/i0;", "Lcom/expedia/flights/flightsInfoSite/presentation/FlightsNavigationActions;", "getFlightsNavigationActionFlow", "()Law3/i0;", "flightsNavigationActionFlow", "getRefreshPriceSummary", "refreshPriceSummary", "getShouldShowPriceSummary", "shouldShowPriceSummary", "getShowErrorScreenFlow", "showErrorScreenFlow", "getOnDeeplinkResolved", "onDeeplinkResolved", "getPrefetchNextStep", "prefetchNextStep", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class FlightsInfoSiteViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    public static /* synthetic */ void displayErrorScreen$default(FlightsInfoSiteViewModel flightsInfoSiteViewModel, boolean z14, FlightsInfoSiteErrorModel flightsInfoSiteErrorModel, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: displayErrorScreen");
        }
        if ((i14 & 2) != 0) {
            flightsInfoSiteErrorModel = null;
        }
        flightsInfoSiteViewModel.displayErrorScreen(z14, flightsInfoSiteErrorModel);
    }

    public static /* synthetic */ FlightsInfoSiteToolbarData getCachedToolbarData$default(FlightsInfoSiteViewModel flightsInfoSiteViewModel, mc1 mc1Var, FlightSearchParams flightSearchParams, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCachedToolbarData");
        }
        if ((i14 & 1) != 0) {
            mc1Var = mc1.f195658i;
        }
        return flightsInfoSiteViewModel.getCachedToolbarData(mc1Var, flightSearchParams, z14);
    }

    public abstract Object addFlightDialogData(@NotNull FlightsDialogFragment flightsDialogFragment, @NotNull Continuation<? super Unit> continuation);

    public abstract void callFlightsInfoSiteNetworkCalls(FlightSearchParams flightsSearchParams, boolean isFlightsStandalone);

    public abstract void changeCurrentStep(@NotNull mc1 currentStep);

    public abstract void clearFlightDialogData();

    public abstract void displayErrorScreen(boolean showErrorScreen, FlightsInfoSiteErrorModel flightsInfoSiteErrorModel);

    public abstract void executePrefetchLogic();

    public abstract FlightsInfoSiteToolbarData getCachedToolbarData(@NotNull mc1 flightsStep, FlightSearchParams flightsSearchParams, boolean isFlightsStandalone);

    @NotNull
    public abstract ContextInput getContextInput();

    @NotNull
    public abstract mc1 getCurrentFlightsStep(@NotNull String step);

    @NotNull
    public abstract InterfaceC5625s0<mc1> getCurrentStep();

    public abstract Pair<FlightsDetailsAndFaresPresentation, FlightsOneClickFareLastSelectedTokensInput> getDetailsAndFarePresentationData(int legNumber);

    @NotNull
    public abstract FlightInfoSiteDetailsStepInputParams getFlightInfoSiteDetailsStepInputParams(boolean updateOCUCard);

    @NotNull
    public abstract FlightsInfoSiteQueryInput getFlightsDetailsQueryInputs();

    @NotNull
    public abstract InterfaceC5625s0<AbstractC42983t> getFlightsInfoSiteDetailsUiState();

    @NotNull
    public abstract InterfaceC5605i0<FlightsNavigationActions> getFlightsNavigationActionFlow();

    @NotNull
    public abstract ShareData.FlightInfo getGrowthButtonData(String cityName, @NotNull String journeyContinuationId);

    @NotNull
    public abstract String getJourneyContinuationId();

    @NotNull
    public abstract InterfaceC5625s0<Boolean> getOnDeeplinkResolved();

    @NotNull
    public abstract InterfaceC5625s0<String> getPdrpDialogId();

    @NotNull
    public abstract InterfaceC5605i0<mc1> getPrefetchNextStep();

    @NotNull
    public abstract FlightInfoSitePriceSummaryInputParams getPriceSummaryQueryInputs();

    @NotNull
    public abstract InterfaceC5625s0<FlightInfoSiteDetailsStepInputParams> getRefreshPageContent();

    @NotNull
    public abstract InterfaceC5625s0<FlightInfoSitePriceSummaryInputParams> getRefreshPriceSummary();

    @NotNull
    public abstract SelectedFareData getSelectedFareData();

    @NotNull
    public abstract InterfaceC5625s0<Boolean> getShouldShowPriceSummary();

    @NotNull
    public abstract InterfaceC5625s0<Pair<Boolean, FlightsInfoSiteErrorModel>> getShowErrorScreenFlow();

    @NotNull
    public abstract InterfaceC5625s0<FlightsDialogFragment> getSkipToCheckoutDialog();

    @NotNull
    public abstract String getTripType();

    public abstract String getUpsellOfferToken();

    @NotNull
    public abstract FlightsActionHandlerOnActionData handleActionData();

    public abstract void handleDialogClick(FlightsExperienceActionButton.ClientAction dialogClientAction, @NotNull String tripType);

    public abstract void handleDialogPresentedAnalytics(@NotNull List<FlightsDialogFragment.EgcsDisplayAnalytic> event, @NotNull String tripType);

    public abstract void handleErrorActionButtonClick();

    public abstract void initializeDataInputs(@NotNull FlightsRateDetailsDataHandler flightsRateDetailsFragmentDataHandler, @NotNull FlightsSearchHandler searchHandler, @NotNull String tripType);

    public abstract boolean isPaddingOptimisationDnfEnabled();

    public abstract void manageViewState(@NotNull AbstractC81561a viewState);

    public abstract void onUpgradeFareSelected(@NotNull UpgradedSelectedFareData newFareData);

    public abstract void setDetailsAndFarePresentationData(@NotNull List<FlightsDetailsAndFaresPresentation> data, FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation lastSelectedToken);

    public abstract void setInsuranceCriteriaDetails(boolean checked, @NotNull AbstractC24049c.FlightsPriceDropProtectionToggleChange action);

    public abstract void setPriceDropProtectionSelected(boolean checked, InsuranceCriteriaFragment.InsuranceCriteria insuranceCriteriaInput, String jcidWithoutInsurance);

    public abstract void setSearchParams(String searchParams, String rateDetailMetaParams, @NotNull String searchMetaParams);

    public abstract void trackReverseProgression();

    public abstract void updateDeeplinkState(boolean shouldEmitDeeplink);

    public abstract void updatePrefetchDone(@NotNull mc1 flightsStep);
}
