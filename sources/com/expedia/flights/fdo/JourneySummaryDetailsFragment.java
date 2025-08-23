package com.expedia.flights.fdo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC1524s;
import androidx.view.C1525t;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.flights.fdo.JourneySummaryDetailsFragment;
import com.expedia.flights.fdo.domain.SelectedFareData;
import com.expedia.flights.fdo.presentation.JourneySummaryDetailsViewModel;
import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import com.expedia.shopping.flights.fragments.NavHost;
import com.p063eg.shareduicomponents.flights.flightDetails.mapper.Toolbar;
import hz2.C33416e;
import kotlin.AbstractC33737j0;
import kotlin.C33721b0;
import kotlin.C33747p;
import kotlin.C53493s2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import o32.C56938s;
import org.jetbrains.annotations.NotNull;
import p338j7.C36208j;
import p504p4.C59462a;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import r32.AbstractC63616a;

/* compiled from: JourneySummaryDetailsFragment.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R(\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b1\u00102\u0012\u0004\b7\u0010\u0003\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00068"}, m122960d2 = {"Lcom/expedia/flights/fdo/JourneySummaryDetailsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroidx/compose/ui/platform/ComposeView;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroidx/compose/ui/platform/ComposeView;", "Landroid/view/View;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Li7/b0;", "navController", "Li7/b0;", "getNavController", "()Li7/b0;", "setNavController", "(Li7/b0;)V", "Lcom/expedia/shopping/flights/fragments/NavHost;", "navHostFragment", "Lcom/expedia/shopping/flights/fragments/NavHost;", "getNavHostFragment", "()Lcom/expedia/shopping/flights/fragments/NavHost;", "setNavHostFragment", "(Lcom/expedia/shopping/flights/fragments/NavHost;)V", "Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "viewModelFactory", "Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "getViewModelFactory", "()Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "setViewModelFactory", "(Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;)V", "Lcom/expedia/flights/fdo/presentation/JourneySummaryDetailsViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/flights/fdo/presentation/JourneySummaryDetailsViewModel;", "viewModel", "Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "toolbar", "Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "", "tripType", "Ljava/lang/String;", "getTripType", "()Ljava/lang/String;", "setTripType", "(Ljava/lang/String;)V", "getTripType$annotations", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class JourneySummaryDetailsFragment extends Fragment {
    public static final int $stable = 8;
    public C33721b0 navController;

    @NotNull
    private NavHost navHostFragment = new NavHost();
    private Toolbar toolbar;
    public String tripType;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public FlightViewModelFactory viewModelFactory;

    public JourneySummaryDetailsFragment() {
        Function0 function0 = new Function0() { // from class: com.expedia.flights.fdo.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f51853d.getViewModelFactory();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.expedia.flights.fdo.JourneySummaryDetailsFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.flights.fdo.JourneySummaryDetailsFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC4101i1 invoke() {
                return (InterfaceC4101i1) function02.invoke();
            }
        });
        final Function0 function03 = null;
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(JourneySummaryDetailsViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.flights.fdo.JourneySummaryDetailsFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return C4030r0.m18441c(lazyM122955a).getViewModelStore();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.flights.fdo.JourneySummaryDetailsFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function04 = function03;
                if (function04 != null && (abstractC78835a = (AbstractC78835a) function04.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                return interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b;
            }
        }, function0);
    }

    @NotNull
    public final C33721b0 getNavController() {
        C33721b0 c33721b0 = this.navController;
        if (c33721b0 != null) {
            return c33721b0;
        }
        Intrinsics.m123828w("navController");
        return null;
    }

    @NotNull
    public final NavHost getNavHostFragment() {
        return this.navHostFragment;
    }

    @NotNull
    public final String getTripType() {
        String str = this.tripType;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("tripType");
        return null;
    }

    @NotNull
    public final JourneySummaryDetailsViewModel getViewModel() {
        return (JourneySummaryDetailsViewModel) this.viewModel.getValue();
    }

    @NotNull
    public final FlightViewModelFactory getViewModelFactory() {
        FlightViewModelFactory flightViewModelFactory = this.viewModelFactory;
        if (flightViewModelFactory != null) {
            return flightViewModelFactory;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        SelectedFareData selectedFareData;
        String string;
        Toolbar toolbar;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null && (toolbar = (Toolbar) arguments.getParcelable("toolbar")) != null) {
            this.toolbar = toolbar;
        }
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("selectedId") : null;
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string = arguments3.getString("tripType")) != null) {
            setTripType(string);
        }
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (selectedFareData = (SelectedFareData) arguments4.getParcelable("FLIGHT_SELECTED_FARE")) == null) {
            return;
        }
        getViewModel().getFlightDetails(selectedFareData, string2);
    }

    public final void setNavController(@NotNull C33721b0 c33721b0) {
        Intrinsics.checkNotNullParameter(c33721b0, "<set-?>");
        this.navController = c33721b0;
    }

    public final void setNavHostFragment(@NotNull NavHost navHost) {
        Intrinsics.checkNotNullParameter(navHost, "<set-?>");
        this.navHostFragment = navHost;
    }

    public final void setTripType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tripType = str;
    }

    public final void setViewModelFactory(@NotNull FlightViewModelFactory flightViewModelFactory) {
        Intrinsics.checkNotNullParameter(flightViewModelFactory, "<set-?>");
        this.viewModelFactory = flightViewModelFactory;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public ComposeView onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return C59462a.m185969a(this, C76975c.m241306c(-135456363, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.fdo.JourneySummaryDetailsFragment.onCreateView.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                C1525t onBackPressedDispatcher;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-135456363, i14, -1, "com.expedia.flights.fdo.JourneySummaryDetailsFragment.onCreateView.<anonymous> (JourneySummaryDetailsFragment.kt:48)");
                }
                final JourneySummaryDetailsFragment journeySummaryDetailsFragment = JourneySummaryDetailsFragment.this;
                AbstractC1524s abstractC1524s = new AbstractC1524s() { // from class: com.expedia.flights.fdo.JourneySummaryDetailsFragment$onCreateView$1$onBackPressedCallback$1
                    {
                        super(true);
                    }

                    @Override // androidx.view.AbstractC1524s
                    public void handleOnBackPressed() {
                        C33747p c33747pFindNavController = journeySummaryDetailsFragment.getNavHostFragment().findNavController(journeySummaryDetailsFragment);
                        if (journeySummaryDetailsFragment.getNavController().m100283f0()) {
                            return;
                        }
                        c33747pFindNavController.m100281d0();
                    }
                };
                FragmentActivity activity = JourneySummaryDetailsFragment.this.getActivity();
                if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                    InterfaceC4149x viewLifecycleOwner = JourneySummaryDetailsFragment.this.getViewLifecycleOwner();
                    Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                    onBackPressedDispatcher.m4805i(viewLifecycleOwner, abstractC1524s);
                }
                JourneySummaryDetailsFragment.this.setNavController(C36208j.m108295e(new AbstractC33737j0[0], interfaceC3048a, 0));
                final JourneySummaryDetailsFragment journeySummaryDetailsFragment2 = JourneySummaryDetailsFragment.this;
                AppThemeKt.AppTheme(C76975c.m241308e(1965354442, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.fdo.JourneySummaryDetailsFragment.onCreateView.1.1

                    /* compiled from: JourneySummaryDetailsFragment.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.flights.fdo.JourneySummaryDetailsFragment$onCreateView$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C894471 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ JourneySummaryDetailsFragment this$0;

                        public C894471(JourneySummaryDetailsFragment journeySummaryDetailsFragment) {
                            this.this$0 = journeySummaryDetailsFragment;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(JourneySummaryDetailsFragment journeySummaryDetailsFragment) {
                            C1525t onBackPressedDispatcher;
                            FragmentActivity activity = journeySummaryDetailsFragment.getActivity();
                            if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                                onBackPressedDispatcher.m4808l();
                            }
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$4$lambda$3(final JourneySummaryDetailsFragment journeySummaryDetailsFragment) {
                            journeySummaryDetailsFragment.getViewModel().retry(new Function0() { // from class: com.expedia.flights.fdo.i
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return JourneySummaryDetailsFragment.C144471.AnonymousClass1.C894471.invoke$lambda$4$lambda$3$lambda$2(journeySummaryDetailsFragment);
                                }
                            });
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$4$lambda$3$lambda$2(JourneySummaryDetailsFragment journeySummaryDetailsFragment) {
                            C1525t onBackPressedDispatcher;
                            FragmentActivity activity = journeySummaryDetailsFragment.getActivity();
                            if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                                onBackPressedDispatcher.m4808l();
                            }
                            return Unit.f159932a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                            Toolbar toolbar;
                            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-1319504094, i14, -1, "com.expedia.flights.fdo.JourneySummaryDetailsFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (JourneySummaryDetailsFragment.kt:65)");
                            }
                            AbstractC63616a abstractC63616a = (AbstractC63616a) C53493s2.m167615b(this.this$0.getViewModel().getUiState(), null, interfaceC3048a, 0, 1).getValue();
                            Toolbar toolbar2 = this.this$0.toolbar;
                            if (toolbar2 == null) {
                                Intrinsics.m123828w("toolbar");
                                toolbar = null;
                            } else {
                                toolbar = toolbar2;
                            }
                            String tripType = this.this$0.getTripType();
                            interfaceC3048a.mo12271u(1859191504);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                            final JourneySummaryDetailsFragment journeySummaryDetailsFragment = this.this$0;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function0() { // from class: com.expedia.flights.fdo.g
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return JourneySummaryDetailsFragment.C144471.AnonymousClass1.C894471.invoke$lambda$1$lambda$0(journeySummaryDetailsFragment);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            Function0 function0 = (Function0) objMo12199O;
                            interfaceC3048a.mo12262r();
                            interfaceC3048a.mo12271u(1859195928);
                            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
                            final JourneySummaryDetailsFragment journeySummaryDetailsFragment2 = this.this$0;
                            Object objMo12199O2 = interfaceC3048a.mo12199O();
                            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O2 = new Function0() { // from class: com.expedia.flights.fdo.h
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return JourneySummaryDetailsFragment.C144471.AnonymousClass1.C894471.invoke$lambda$4$lambda$3(journeySummaryDetailsFragment2);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O2);
                            }
                            interfaceC3048a.mo12262r();
                            C56938s.m177549q(abstractC63616a, toolbar, tripType, null, null, function0, (Function0) objMo12199O2, interfaceC3048a, AbstractC63616a.f253836a | (Toolbar.f45366g << 3), 24);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1965354442, i15, -1, "com.expedia.flights.fdo.JourneySummaryDetailsFragment.onCreateView.<anonymous>.<anonymous> (JourneySummaryDetailsFragment.kt:64)");
                        }
                        C33416e.f126056a.m99020b(C76975c.m241308e(-1319504094, true, new C894471(journeySummaryDetailsFragment2), interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    public static /* synthetic */ void getTripType$annotations() {
    }
}
