package com.expedia.flights.rateDetails.seatMap;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.C4041x;
import androidx.fragment.app.Fragment;
import com.expedia.bookings.androidcommon.utils.FragmentBackPress;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.flights.rateDetails.ancillary.tracking.FlightsAncillaryTracking;
import com.expedia.flights.rateDetails.seatMap.viewmodel.FlightsSeatMapViewModel;
import com.expedia.flights.shared.FlightsConstants;
import hz2.C33416e;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import l22.FlightAncillaryToolbarData;
import ma.AbstractC46506w0;
import md0.EnumC51946zk;
import md0.FlightsAncillaryCriteriaInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.p01;
import n22.MessagingCardUiModel;
import org.jetbrains.annotations.NotNull;
import p373k7.C38792d;
import p658v0.C76975c;
import p688w0.C78648b;
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import p786yr.FlightsAncillarySeatsUpdateMutation;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import rz2.C66903q;
import uz2.AbstractC76863d;
import w22.AncillarySeatSelectionDataModel;
import w22.C78736i;
import xt3.InterfaceC83974a;
import z22.C86674o0;

/* compiled from: FlightsSeatMapFragment.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\f2\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006>"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/seatMap/FlightsSeatMapFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/expedia/bookings/androidcommon/utils/FragmentBackPress;", "<init>", "()V", "Luz2/d;", "Lyr/c$b;", "result", "Landroid/os/Bundle;", "getResultBundle", "(Luz2/d;)Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/expedia/flights/rateDetails/seatMap/FlightsSeatMapData;", "dataModel", "showContent", "(Lcom/expedia/flights/rateDetails/seatMap/FlightsSeatMapData;Landroidx/compose/runtime/a;I)V", "onBookingResult", "(Luz2/d;)V", "", "onBackPressed", "()Z", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "viewModelFactory", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "getViewModelFactory", "()Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "setViewModelFactory", "(Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;)V", "Lxt3/a;", "Lcom/expedia/flights/rateDetails/seatMap/viewmodel/FlightsSeatMapViewModel;", "seatMapViewModelProvider", "Lxt3/a;", "getSeatMapViewModelProvider", "()Lxt3/a;", "setSeatMapViewModelProvider", "(Lxt3/a;)V", "flightsSeatMapViewModel", "Lcom/expedia/flights/rateDetails/seatMap/viewmodel/FlightsSeatMapViewModel;", "getFlightsSeatMapViewModel", "()Lcom/expedia/flights/rateDetails/seatMap/viewmodel/FlightsSeatMapViewModel;", "setFlightsSeatMapViewModel", "(Lcom/expedia/flights/rateDetails/seatMap/viewmodel/FlightsSeatMapViewModel;)V", "Lw22/b;", "seatSelectionLoadingData", "Lw22/b;", "getSeatSelectionLoadingData", "()Lw22/b;", "setSeatSelectionLoadingData", "(Lw22/b;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsSeatMapFragment extends Fragment implements FragmentBackPress {
    public static final int $stable = 8;
    public FlightsSeatMapViewModel flightsSeatMapViewModel;
    public InterfaceC83974a<FlightsSeatMapViewModel> seatMapViewModelProvider;
    public AncillarySeatSelectionDataModel seatSelectionLoadingData;
    public ViewModelFactory viewModelFactory;

    private final Bundle getResultBundle(AbstractC76863d<FlightsAncillarySeatsUpdateMutation.Data> result) {
        FlightsAncillarySeatsUpdateMutation.FlightsAncillaryUpdate flightsAncillaryUpdate;
        FlightsAncillarySeatsUpdateMutation.FlightsAncillaryUpdate flightsAncillaryUpdate2;
        Bundle bundle = new Bundle();
        FlightsAncillarySeatsUpdateMutation.Data dataMo240752a = result.mo240752a();
        String ancillaryId = null;
        bundle.putString(FlightsConstants.FLIGHTS_ANCILLARY_ERROR, (dataMo240752a == null || (flightsAncillaryUpdate2 = dataMo240752a.getFlightsAncillaryUpdate()) == null) ? null : flightsAncillaryUpdate2.getError());
        FlightsAncillarySeatsUpdateMutation.Data dataMo240752a2 = result.mo240752a();
        if (dataMo240752a2 != null && (flightsAncillaryUpdate = dataMo240752a2.getFlightsAncillaryUpdate()) != null) {
            ancillaryId = flightsAncillaryUpdate.getAncillaryId();
        }
        bundle.putString(FlightsConstants.FLIGHTS_ANCILLARY_ID, ancillaryId);
        bundle.putSerializable(FlightsConstants.FLIGHTS_ANCILLARY_TYPE, FlightsConstants.FlightsAncillaryType.SEAT);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showContent$lambda$2$lambda$1(FlightsSeatMapFragment flightsSeatMapFragment) {
        flightsSeatMapFragment.requireActivity().getOnBackPressedDispatcher().m4808l();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showContent$lambda$5$lambda$4(FlightsSeatMapFragment flightsSeatMapFragment) {
        C38792d.m115975a(flightsSeatMapFragment).m100283f0();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showContent$lambda$6(FlightsSeatMapFragment flightsSeatMapFragment, FlightsSeatMapData flightsSeatMapData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsSeatMapFragment.showContent(flightsSeatMapData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    public final FlightsSeatMapViewModel getFlightsSeatMapViewModel() {
        FlightsSeatMapViewModel flightsSeatMapViewModel = this.flightsSeatMapViewModel;
        if (flightsSeatMapViewModel != null) {
            return flightsSeatMapViewModel;
        }
        Intrinsics.m123828w("flightsSeatMapViewModel");
        return null;
    }

    @NotNull
    public final InterfaceC83974a<FlightsSeatMapViewModel> getSeatMapViewModelProvider() {
        InterfaceC83974a<FlightsSeatMapViewModel> interfaceC83974a = this.seatMapViewModelProvider;
        if (interfaceC83974a != null) {
            return interfaceC83974a;
        }
        Intrinsics.m123828w("seatMapViewModelProvider");
        return null;
    }

    @NotNull
    public final AncillarySeatSelectionDataModel getSeatSelectionLoadingData() {
        AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel = this.seatSelectionLoadingData;
        if (ancillarySeatSelectionDataModel != null) {
            return ancillarySeatSelectionDataModel;
        }
        Intrinsics.m123828w("seatSelectionLoadingData");
        return null;
    }

    @NotNull
    public final ViewModelFactory getViewModelFactory() {
        ViewModelFactory viewModelFactory = this.viewModelFactory;
        if (viewModelFactory != null) {
            return viewModelFactory;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.utils.FragmentBackPress
    public boolean onBackPressed() {
        return true;
    }

    public final void onBookingResult(@NotNull AbstractC76863d<FlightsAncillarySeatsUpdateMutation.Data> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if ((result instanceof AbstractC76863d.Success) || (result instanceof AbstractC76863d.Error)) {
            C4041x.m18522b(this, FlightsConstants.FLIGHTS_ANCILLARY_BOOKING_RESULT, getResultBundle(result));
            C38792d.m115975a(this).m100283f0();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (this.viewModelFactory == null || this.seatMapViewModelProvider == null) {
            return;
        }
        setFlightsSeatMapViewModel((FlightsSeatMapViewModel) getViewModelFactory().newViewModel((Fragment) this, (InterfaceC83974a) getSeatMapViewModelProvider()));
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new ComposeView(contextRequireContext, null, 0, 6, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (this.flightsSeatMapViewModel == null) {
            C38792d.m115975a(this).m100283f0();
        } else {
            ((ComposeView) view).setContent(C76975c.m241306c(-963221568, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.seatMap.FlightsSeatMapFragment$onViewCreated$1$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-963221568, i14, -1, "com.expedia.flights.rateDetails.seatMap.FlightsSeatMapFragment.onViewCreated.<anonymous>.<anonymous> (FlightsSeatMapFragment.kt:69)");
                    }
                    FlightsSeatMapData flightsSeatMapData = (FlightsSeatMapData) C78648b.m246992a(this.this$0.getFlightsSeatMapViewModel().getFlightsSeatMapData(), interfaceC3048a, 0).getValue();
                    if (flightsSeatMapData != null) {
                        this.this$0.showContent(flightsSeatMapData, interfaceC3048a, AndroidFlightsAncillarySummaryLoadingQuery.SeatAncillaryDetails.f263917c | AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails.f263920c);
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }
    }

    public final void setFlightsSeatMapViewModel(@NotNull FlightsSeatMapViewModel flightsSeatMapViewModel) {
        Intrinsics.checkNotNullParameter(flightsSeatMapViewModel, "<set-?>");
        this.flightsSeatMapViewModel = flightsSeatMapViewModel;
    }

    public final void setSeatMapViewModelProvider(@NotNull InterfaceC83974a<FlightsSeatMapViewModel> interfaceC83974a) {
        Intrinsics.checkNotNullParameter(interfaceC83974a, "<set-?>");
        this.seatMapViewModelProvider = interfaceC83974a;
    }

    public final void setSeatSelectionLoadingData(@NotNull AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel) {
        Intrinsics.checkNotNullParameter(ancillarySeatSelectionDataModel, "<set-?>");
        this.seatSelectionLoadingData = ancillarySeatSelectionDataModel;
    }

    public final void setViewModelFactory(@NotNull ViewModelFactory viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "<set-?>");
        this.viewModelFactory = viewModelFactory;
    }

    public final void showContent(@NotNull final FlightsSeatMapData dataModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatAncillaryDetailsLoading onFlightsSeatAncillaryDetailsLoading;
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-464637419);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(dataModel) : interfaceC3048aMo12172C.mo12203Q(dataModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-464637419, i15, -1, "com.expedia.flights.rateDetails.seatMap.FlightsSeatMapFragment.showContent (FlightsSeatMapFragment.kt:76)");
            }
            p01 p01Var = p01.f197417j;
            String journeyContinuationId = dataModel.getJourneyContinuationId();
            AbstractC46506w0 abstractC46506w0M146518b = getFlightsSeatMapViewModel().isTripIdPresent() ? AbstractC46506w0.INSTANCE.m146518b(EnumC51946zk.f207681j) : getFlightsSeatMapViewModel().isPackageAncillaryPath() ? AbstractC46506w0.INSTANCE.m146518b(EnumC51946zk.f207678g) : AbstractC46506w0.INSTANCE.m146517a();
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            final FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput = new FlightsAncillaryCriteriaInput(null, companion.m146519c(dataModel.getAncillaryId()), null, abstractC46506w0M146518b, p01Var, null, companion.m146518b(getFlightsSeatMapViewModel().getFlightsDetailComponentCriteria()), journeyContinuationId, companion.m146519c(dataModel.getSelectedOfferToken()), 37, null);
            String journeyContinuationId2 = dataModel.getJourneyContinuationId();
            String toolbarTitle = dataModel.getToolbarTitle();
            interfaceC3048aMo12172C.mo12271u(-1045273056);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.flights.rateDetails.seatMap.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FlightsSeatMapFragment.showContent$lambda$2$lambda$1(this.f52132d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            FlightAncillaryToolbarData flightAncillaryToolbarData = new FlightAncillaryToolbarData(toolbarTitle, null, (Function0) objMo12199O, 2, null);
            AndroidFlightsAncillarySummaryLoadingQuery.SeatAncillaryDetails seatAncillaryDetails = dataModel.getSeatAncillaryDetails();
            AndroidFlightsAncillarySummaryLoadingQuery.ErrorMessage1 errorMessage = (seatAncillaryDetails == null || (onFlightsSeatAncillaryDetailsLoading = seatAncillaryDetails.getOnFlightsSeatAncillaryDetailsLoading()) == null) ? null : onFlightsSeatAncillaryDetailsLoading.getErrorMessage();
            interfaceC3048aMo12172C.mo12271u(-1045266760);
            MessagingCardUiModel messagingCardUiModelM272088l = errorMessage != null ? C86674o0.m272088l(errorMessage, interfaceC3048aMo12172C, AndroidFlightsAncillarySummaryLoadingQuery.ErrorMessage1.f263891c) : null;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1045265256);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new FlightsSeatMapFragment$showContent$2$1(this);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data> ancillaryLoadedPrefetchedData = getFlightsSeatMapViewModel().getAncillaryLoadedPrefetchedData();
            AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails = dataModel.getSeatCellDetails();
            FlightsDetailComponentsCriteriaInput flightsDetailComponentCriteria = getFlightsSeatMapViewModel().getFlightsDetailComponentCriteria();
            Function1 function1 = (Function1) ((KFunction) objMo12199O2);
            interfaceC3048aMo12172C.mo12271u(-1045260565);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.flights.rateDetails.seatMap.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FlightsSeatMapFragment.showContent$lambda$5$lambda$4(this.f52133d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            setSeatSelectionLoadingData(new AncillarySeatSelectionDataModel(journeyContinuationId2, flightAncillaryToolbarData, messagingCardUiModelM272088l, function1, flightsDetailComponentCriteria, ancillaryLoadedPrefetchedData, (Function0) objMo12199O3, null, seatCellDetails, null, 640, null));
            AppThemeKt.AppTheme(C76975c.m241308e(1464798154, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.seatMap.FlightsSeatMapFragment.showContent.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1464798154, i16, -1, "com.expedia.flights.rateDetails.seatMap.FlightsSeatMapFragment.showContent.<anonymous> (FlightsSeatMapFragment.kt:108)");
                    }
                    FlightsAncillaryTracking trackingProvider = FlightsSeatMapFragment.this.getFlightsSeatMapViewModel().getTrackingProvider();
                    final FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput2 = flightsAncillaryCriteriaInput;
                    final FlightsSeatMapFragment flightsSeatMapFragment = FlightsSeatMapFragment.this;
                    C66903q.m209707F(trackingProvider, C76975c.m241308e(1237409974, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.seatMap.FlightsSeatMapFragment.showContent.4.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a3, int i17) {
                            if ((i17 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(1237409974, i17, -1, "com.expedia.flights.rateDetails.seatMap.FlightsSeatMapFragment.showContent.<anonymous>.<anonymous> (FlightsSeatMapFragment.kt:109)");
                            }
                            C33416e c33416e = C33416e.f126056a;
                            final FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput3 = flightsAncillaryCriteriaInput2;
                            final FlightsSeatMapFragment flightsSeatMapFragment2 = flightsSeatMapFragment;
                            c33416e.m99020b(C76975c.m241308e(961855070, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.seatMap.FlightsSeatMapFragment.showContent.4.1.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                                    invoke(interfaceC3048a4, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a4, int i18) {
                                    if ((i18 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                                        interfaceC3048a4.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(961855070, i18, -1, "com.expedia.flights.rateDetails.seatMap.FlightsSeatMapFragment.showContent.<anonymous>.<anonymous>.<anonymous> (FlightsSeatMapFragment.kt:110)");
                                    }
                                    C78736i.m247362b(flightsAncillaryCriteriaInput3, flightsSeatMapFragment2.getFlightsSeatMapViewModel().getShoppingContext(), flightsSeatMapFragment2.getSeatSelectionLoadingData(), interfaceC3048a4, AncillarySeatSelectionDataModel.f322827k << 6, 0);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a3, 54), interfaceC3048a3, (C33416e.f126058c << 3) | 6);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, 48);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.rateDetails.seatMap.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsSeatMapFragment.showContent$lambda$6(this.f52134d, dataModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
