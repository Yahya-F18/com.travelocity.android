package com.expedia.flights.rateDetails.bag;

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
import com.expedia.flights.rateDetails.ancillary.tracking.FlightsAncillaryTracking;
import com.expedia.flights.shared.FlightsConstants;
import cr.BaggageAncillaryDetailsLoadedQuery;
import cr.FlightsAncillaryBagUpdateMutation;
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
import org.jetbrains.annotations.NotNull;
import p373k7.C38792d;
import p658v0.C76975c;
import p688w0.C78648b;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import rz2.C66903q;
import u22.AncillaryBaggageSelectionDataModel;
import u22.BaggageErrorStateData;
import u22.C74692g0;
import uz2.AbstractC76863d;
import v22.C77194d;

/* compiled from: FlightsBagsSelectionFragment.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u00132\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/bag/FlightsBagsSelectionFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Luz2/d;", "Lcr/c$b;", "result", "Landroid/os/Bundle;", "getResultBundle", "(Luz2/d;)Landroid/os/Bundle;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/expedia/flights/rateDetails/bag/FlightsBaggageData;", "dataModel", "ShowBaggageSelection", "(Lcom/expedia/flights/rateDetails/bag/FlightsBaggageData;Landroidx/compose/runtime/a;I)V", "onBookingResult", "(Luz2/d;)V", "Lcom/expedia/flights/rateDetails/ancillary/tracking/FlightsAncillaryTracking;", "trackingProvider", "Lcom/expedia/flights/rateDetails/ancillary/tracking/FlightsAncillaryTracking;", "getTrackingProvider", "()Lcom/expedia/flights/rateDetails/ancillary/tracking/FlightsAncillaryTracking;", "setTrackingProvider", "(Lcom/expedia/flights/rateDetails/ancillary/tracking/FlightsAncillaryTracking;)V", "Lcom/expedia/flights/rateDetails/bag/FlightsBaggageAncillaryDataProvider;", "flightsBaggageAncillaryDataProvider", "Lcom/expedia/flights/rateDetails/bag/FlightsBaggageAncillaryDataProvider;", "getFlightsBaggageAncillaryDataProvider", "()Lcom/expedia/flights/rateDetails/bag/FlightsBaggageAncillaryDataProvider;", "setFlightsBaggageAncillaryDataProvider", "(Lcom/expedia/flights/rateDetails/bag/FlightsBaggageAncillaryDataProvider;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsBagsSelectionFragment extends Fragment {
    public static final int $stable = 8;
    public FlightsBaggageAncillaryDataProvider flightsBaggageAncillaryDataProvider;
    public FlightsAncillaryTracking trackingProvider;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowBaggageSelection$lambda$2$lambda$1(FlightsBagsSelectionFragment flightsBagsSelectionFragment) {
        flightsBagsSelectionFragment.requireActivity().getOnBackPressedDispatcher().m4808l();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowBaggageSelection$lambda$5$lambda$4(FlightsBagsSelectionFragment flightsBagsSelectionFragment) {
        C38792d.m115975a(flightsBagsSelectionFragment).m100283f0();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowBaggageSelection$lambda$6(FlightsBagsSelectionFragment flightsBagsSelectionFragment, FlightsBaggageData flightsBaggageData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsBagsSelectionFragment.ShowBaggageSelection(flightsBaggageData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final Bundle getResultBundle(AbstractC76863d<FlightsAncillaryBagUpdateMutation.Data> result) {
        FlightsAncillaryBagUpdateMutation.FlightsAncillaryUpdate flightsAncillaryUpdate;
        FlightsAncillaryBagUpdateMutation.FlightsAncillaryUpdate flightsAncillaryUpdate2;
        Bundle bundle = new Bundle();
        FlightsAncillaryBagUpdateMutation.Data dataMo240752a = result.mo240752a();
        String ancillaryId = null;
        bundle.putString(FlightsConstants.FLIGHTS_ANCILLARY_ERROR, (dataMo240752a == null || (flightsAncillaryUpdate2 = dataMo240752a.getFlightsAncillaryUpdate()) == null) ? null : flightsAncillaryUpdate2.getError());
        FlightsAncillaryBagUpdateMutation.Data dataMo240752a2 = result.mo240752a();
        if (dataMo240752a2 != null && (flightsAncillaryUpdate = dataMo240752a2.getFlightsAncillaryUpdate()) != null) {
            ancillaryId = flightsAncillaryUpdate.getAncillaryId();
        }
        bundle.putString(FlightsConstants.FLIGHTS_ANCILLARY_ID, ancillaryId);
        bundle.putSerializable(FlightsConstants.FLIGHTS_ANCILLARY_TYPE, FlightsConstants.FlightsAncillaryType.BAG);
        return bundle;
    }

    public final void ShowBaggageSelection(@NotNull final FlightsBaggageData dataModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsBaggageAncillaryDetailsLoading onFlightsBaggageAncillaryDetailsLoading;
        AndroidFlightsAncillarySummaryLoadingQuery.ErrorMessage errorMessage;
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-174375312);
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
                C3049b.m12472S(-174375312, i15, -1, "com.expedia.flights.rateDetails.bag.FlightsBagsSelectionFragment.ShowBaggageSelection (FlightsBagsSelectionFragment.kt:57)");
            }
            p01 p01Var = p01.f197415h;
            AbstractC46506w0 abstractC46506w0M146518b = getFlightsBaggageAncillaryDataProvider().isTripIdPresent() ? AbstractC46506w0.INSTANCE.m146518b(EnumC51946zk.f207681j) : getFlightsBaggageAncillaryDataProvider().isPackageAncillaryPath() ? AbstractC46506w0.INSTANCE.m146518b(EnumC51946zk.f207678g) : AbstractC46506w0.INSTANCE.m146517a();
            String journeyContinuationId = dataModel.getJourneyContinuationId();
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            final FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput = new FlightsAncillaryCriteriaInput(null, companion.m146519c(dataModel.getAncillaryId()), null, abstractC46506w0M146518b, p01Var, null, companion.m146519c(getFlightsBaggageAncillaryDataProvider().getFlightsDetailComponentsCriteria()), journeyContinuationId, companion.m146519c(dataModel.getSelectedOfferToken()), 37, null);
            String toolbarTitle = dataModel.getToolbarTitle();
            interfaceC3048aMo12172C.mo12271u(-595709794);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.flights.rateDetails.bag.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FlightsBagsSelectionFragment.ShowBaggageSelection$lambda$2$lambda$1(this.f52037d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            FlightAncillaryToolbarData flightAncillaryToolbarData = new FlightAncillaryToolbarData(toolbarTitle, null, (Function0) objMo12199O, 2, null);
            String journeyContinuationId2 = dataModel.getJourneyContinuationId();
            AndroidFlightsAncillarySummaryLoadingQuery.BaggageDetails baggageAncillaryDetails = dataModel.getBaggageAncillaryDetails();
            BaggageErrorStateData baggageErrorStateDataM242366a = (baggageAncillaryDetails == null || (onFlightsBaggageAncillaryDetailsLoading = baggageAncillaryDetails.getOnFlightsBaggageAncillaryDetailsLoading()) == null || (errorMessage = onFlightsBaggageAncillaryDetailsLoading.getErrorMessage()) == null) ? null : C77194d.m242366a(errorMessage);
            interfaceC3048aMo12172C.mo12271u(-595699626);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new C14685xa2ae1b1e(this);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data> ancillaryPrefetchedData = getFlightsBaggageAncillaryDataProvider().getAncillaryPrefetchedData();
            FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteria = getFlightsBaggageAncillaryDataProvider().getFlightsDetailComponentsCriteria();
            Function1 function1 = (Function1) ((KFunction) objMo12199O2);
            interfaceC3048aMo12172C.mo12271u(-595698101);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.flights.rateDetails.bag.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FlightsBagsSelectionFragment.ShowBaggageSelection$lambda$5$lambda$4(this.f52038d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            final AncillaryBaggageSelectionDataModel ancillaryBaggageSelectionDataModel = new AncillaryBaggageSelectionDataModel(journeyContinuationId2, flightAncillaryToolbarData, baggageErrorStateDataM242366a, function1, (Function0) objMo12199O3, ancillaryPrefetchedData, null, flightsDetailComponentsCriteria, null, 320, null);
            kotlin.Function0.m31514c(C76975c.m241308e(-2039716517, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.bag.FlightsBagsSelectionFragment.ShowBaggageSelection.1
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
                        C3049b.m12472S(-2039716517, i16, -1, "com.expedia.flights.rateDetails.bag.FlightsBagsSelectionFragment.ShowBaggageSelection.<anonymous> (FlightsBagsSelectionFragment.kt:84)");
                    }
                    FlightsAncillaryTracking trackingProvider = FlightsBagsSelectionFragment.this.getTrackingProvider();
                    final FlightsBagsSelectionFragment flightsBagsSelectionFragment = FlightsBagsSelectionFragment.this;
                    final FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput2 = flightsAncillaryCriteriaInput;
                    final AncillaryBaggageSelectionDataModel ancillaryBaggageSelectionDataModel2 = ancillaryBaggageSelectionDataModel;
                    C66903q.m209707F(trackingProvider, C76975c.m241308e(-1696004625, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.bag.FlightsBagsSelectionFragment.ShowBaggageSelection.1.1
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
                                C3049b.m12472S(-1696004625, i17, -1, "com.expedia.flights.rateDetails.bag.FlightsBagsSelectionFragment.ShowBaggageSelection.<anonymous>.<anonymous> (FlightsBagsSelectionFragment.kt:85)");
                            }
                            C33416e c33416e = C33416e.f126056a;
                            final FlightsBagsSelectionFragment flightsBagsSelectionFragment2 = flightsBagsSelectionFragment;
                            final FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput3 = flightsAncillaryCriteriaInput2;
                            final AncillaryBaggageSelectionDataModel ancillaryBaggageSelectionDataModel3 = ancillaryBaggageSelectionDataModel2;
                            c33416e.m99020b(C76975c.m241308e(1654107463, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.bag.FlightsBagsSelectionFragment.ShowBaggageSelection.1.1.1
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
                                        C3049b.m12472S(1654107463, i18, -1, "com.expedia.flights.rateDetails.bag.FlightsBagsSelectionFragment.ShowBaggageSelection.<anonymous>.<anonymous>.<anonymous> (FlightsBagsSelectionFragment.kt:86)");
                                    }
                                    C74692g0.m234881c(flightsAncillaryCriteriaInput3, flightsBagsSelectionFragment2.getFlightsBaggageAncillaryDataProvider().getShoppingContext(), ancillaryBaggageSelectionDataModel3, interfaceC3048a4, AncillaryBaggageSelectionDataModel.f301962j << 6);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.rateDetails.bag.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsBagsSelectionFragment.ShowBaggageSelection$lambda$6(this.f52039d, dataModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final FlightsBaggageAncillaryDataProvider getFlightsBaggageAncillaryDataProvider() {
        FlightsBaggageAncillaryDataProvider flightsBaggageAncillaryDataProvider = this.flightsBaggageAncillaryDataProvider;
        if (flightsBaggageAncillaryDataProvider != null) {
            return flightsBaggageAncillaryDataProvider;
        }
        Intrinsics.m123828w("flightsBaggageAncillaryDataProvider");
        return null;
    }

    @NotNull
    public final FlightsAncillaryTracking getTrackingProvider() {
        FlightsAncillaryTracking flightsAncillaryTracking = this.trackingProvider;
        if (flightsAncillaryTracking != null) {
            return flightsAncillaryTracking;
        }
        Intrinsics.m123828w("trackingProvider");
        return null;
    }

    public final void onBookingResult(@NotNull AbstractC76863d<FlightsAncillaryBagUpdateMutation.Data> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if ((result instanceof AbstractC76863d.Success) || (result instanceof AbstractC76863d.Error)) {
            C4041x.m18522b(this, FlightsConstants.FLIGHTS_ANCILLARY_BOOKING_RESULT, getResultBundle(result));
            C38792d.m115975a(this).m100283f0();
        }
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
        ((ComposeView) view).setContent(C76975c.m241306c(-1473918821, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.bag.FlightsBagsSelectionFragment$onViewCreated$1$1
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
                    C3049b.m12472S(-1473918821, i14, -1, "com.expedia.flights.rateDetails.bag.FlightsBagsSelectionFragment.onViewCreated.<anonymous>.<anonymous> (FlightsBagsSelectionFragment.kt:49)");
                }
                FlightsBaggageData flightsBaggageData = (FlightsBaggageData) C78648b.m246992a(this.this$0.getFlightsBaggageAncillaryDataProvider().getFlightsBaggageData(), interfaceC3048a, 0).getValue();
                if (flightsBaggageData != null) {
                    this.this$0.ShowBaggageSelection(flightsBaggageData, interfaceC3048a, AndroidFlightsAncillarySummaryLoadingQuery.BaggageDetails.f263881c);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    public final void setFlightsBaggageAncillaryDataProvider(@NotNull FlightsBaggageAncillaryDataProvider flightsBaggageAncillaryDataProvider) {
        Intrinsics.checkNotNullParameter(flightsBaggageAncillaryDataProvider, "<set-?>");
        this.flightsBaggageAncillaryDataProvider = flightsBaggageAncillaryDataProvider;
    }

    public final void setTrackingProvider(@NotNull FlightsAncillaryTracking flightsAncillaryTracking) {
        Intrinsics.checkNotNullParameter(flightsAncillaryTracking, "<set-?>");
        this.trackingProvider = flightsAncillaryTracking;
    }
}
