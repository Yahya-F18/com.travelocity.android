package com.expedia.bookings.sdui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4151y;
import androidx.view.InterfaceC4149x;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.android.trips.C9867R;
import com.expedia.android.trips.databinding.TripsMultiPaneFragmentBinding;
import com.expedia.bookings.sdui.multipane.TripsMultiPaneViewModel;
import com.expedia.bookings.tabletmap.TripData;
import com.expedia.trips.common.navigation.NavigatorImpl;
import com.expedia.trips.common.navigation.TripsNavGraphSetter;
import com.expedia.trips.common.navigation.TripsNavigator;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import du3.C23268a;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.C53493s2;
import kotlin.C53504v1;
import kotlin.Function0;
import kotlin.InterfaceC53426d3;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import uz2.EnumC76865f;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wz2.EnumC81214a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zw2.C88795i;

/* compiled from: TripsParentFragment.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0003R(\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010-\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006>²\u0006\f\u0010;\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010=\u001a\u00020<8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsParentFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "setUpMapComponent", "", "showSecondaryPane", "updatePanesForLargerDevices", "(Z)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "setUpNavGraph", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/bookings/sdui/multipane/TripsMultiPaneViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/bookings/sdui/multipane/TripsMultiPaneViewModel;", "viewModel", "Lcom/expedia/android/trips/databinding/TripsMultiPaneFragmentBinding;", "binding", "Lcom/expedia/android/trips/databinding/TripsMultiPaneFragmentBinding;", "getBinding", "()Lcom/expedia/android/trips/databinding/TripsMultiPaneFragmentBinding;", "setBinding", "(Lcom/expedia/android/trips/databinding/TripsMultiPaneFragmentBinding;)V", "Lcom/expedia/trips/common/navigation/TripsNavigator;", "tripsNavigator", "Lcom/expedia/trips/common/navigation/TripsNavigator;", "getTripsNavigator", "()Lcom/expedia/trips/common/navigation/TripsNavigator;", "setTripsNavigator", "(Lcom/expedia/trips/common/navigation/TripsNavigator;)V", "Lcom/expedia/trips/common/navigation/TripsNavGraphSetter;", "tripsNavGraphSetter", "Lcom/expedia/trips/common/navigation/TripsNavGraphSetter;", "getTripsNavGraphSetter", "()Lcom/expedia/trips/common/navigation/TripsNavGraphSetter;", "setTripsNavGraphSetter", "(Lcom/expedia/trips/common/navigation/TripsNavGraphSetter;)V", "Companion", "isMultiPaneApplicableForPage", "Lcom/expedia/bookings/tabletmap/TripData;", "tripData", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsParentFragment extends Fragment {
    public static final long ANIMATION_DURATION = 300;
    public TripsMultiPaneFragmentBinding binding;
    public TripsNavGraphSetter tripsNavGraphSetter;
    public TripsNavigator tripsNavigator;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelFactory;
    public static final int $stable = 8;

    /* compiled from: TripsParentFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.TripsParentFragment$onViewCreated$1", m123675f = "TripsParentFragment.kt", m123676l = {RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.TripsParentFragment$onViewCreated$1 */
    public static final class C121951 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C121951(Continuation<? super C121951> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsParentFragment.this.new C121951(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<Boolean> interfaceC5625s0IsMultiPaneApplicableForPage = TripsParentFragment.this.getViewModel().isMultiPaneApplicableForPage();
                final TripsParentFragment tripsParentFragment = TripsParentFragment.this;
                InterfaceC5606j<? super Boolean> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.TripsParentFragment.onViewCreated.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                        tripsParentFragment.updatePanesForLargerDevices(z14);
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5625s0IsMultiPaneApplicableForPage.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C121951) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsParentFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.sdui.TripsParentFragment$setUpMapComponent$1 */
    public static final class C121961 implements Function2<InterfaceC3048a, Integer, Unit> {
        public C121961() {
        }

        private static final boolean invoke$lambda$0(InterfaceC53426d3<Boolean> interfaceC53426d3) {
            return interfaceC53426d3.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TripData invoke$lambda$1(InterfaceC53426d3<TripData> interfaceC53426d3) {
            return interfaceC53426d3.getValue();
        }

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
                C3049b.m12472S(-464419567, i14, -1, "com.expedia.bookings.sdui.TripsParentFragment.setUpMapComponent.<anonymous> (TripsParentFragment.kt:85)");
            }
            if (invoke$lambda$0(C53493s2.m167615b(TripsParentFragment.this.getViewModel().isMultiPaneApplicableForPage(), null, interfaceC3048a, 0, 1))) {
                final InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(TripsParentFragment.this.getViewModel().getTripData(), null, interfaceC3048a, 0, 1);
                final TripsParentFragment tripsParentFragment = TripsParentFragment.this;
                Function0.m31516e(C76975c.m241308e(-262812666, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.sdui.TripsParentFragment.setUpMapComponent.1.1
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
                            C3049b.m12472S(-262812666, i15, -1, "com.expedia.bookings.sdui.TripsParentFragment.setUpMapComponent.<anonymous>.<anonymous> (TripsParentFragment.kt:89)");
                        }
                        AbstractC53500u1<InterfaceC80867b> abstractC53500u1M255875f = C80871f.m255875f();
                        TripsNavigator tripsNavigator = tripsParentFragment.getTripsNavigator();
                        Context contextRequireContext = tripsParentFragment.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        C53504v1<InterfaceC80867b> c53504v1M167645d = abstractC53500u1M255875f.m167645d(new NavigatorImpl(tripsNavigator, contextRequireContext, false));
                        final InterfaceC53426d3<TripData> interfaceC53426d3 = interfaceC53426d3M167615b;
                        C53482q.m167585a(c53504v1M167645d, C76975c.m241308e(42029254, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.sdui.TripsParentFragment.setUpMapComponent.1.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                invoke(interfaceC3048a3, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                    interfaceC3048a3.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(42029254, i16, -1, "com.expedia.bookings.sdui.TripsParentFragment.setUpMapComponent.<anonymous>.<anonymous>.<anonymous> (TripsParentFragment.kt:96)");
                                }
                                C88795i.m279052b(null, C121961.invoke$lambda$1(interfaceC53426d3).getTripId(), AbstractC46506w0.INSTANCE.m146519c(C121961.invoke$lambda$1(interfaceC53426d3).getTripItemId()), EnumC81214a.f335356f, EnumC76865f.f311916h, null, false, null, null, null, Modifier.INSTANCE, null, interfaceC3048a3, 27648, 54, 993);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public TripsParentFragment() {
        final kotlin.jvm.functions.Function0 function0 = null;
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(TripsMultiPaneViewModel.class), new kotlin.jvm.functions.Function0<C4098h1>() { // from class: com.expedia.bookings.sdui.TripsParentFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                C4098h1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new kotlin.jvm.functions.Function0<AbstractC78835a>() { // from class: com.expedia.bookings.sdui.TripsParentFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                kotlin.jvm.functions.Function0 function02 = function0;
                if (function02 != null && (abstractC78835a = (AbstractC78835a) function02.invoke()) != null) {
                    return abstractC78835a;
                }
                AbstractC78835a defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new kotlin.jvm.functions.Function0() { // from class: com.expedia.bookings.sdui.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f49064d.getViewModelFactory();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TripsMultiPaneViewModel getViewModel() {
        return (TripsMultiPaneViewModel) this.viewModel.getValue();
    }

    private final void setUpMapComponent() {
        ComposeView composeView = getBinding().detailContainer;
        if (composeView != null) {
            composeView.setContent(C76975c.m241306c(-464419567, true, new C121961()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePanesForLargerDevices(boolean showSecondaryPane) {
        if (!showSecondaryPane) {
            ComposeView composeView = getBinding().detailContainer;
            if (composeView != null) {
                composeView.setVisibility(8);
                return;
            }
            return;
        }
        ComposeView composeView2 = getBinding().detailContainer;
        if (composeView2 != null) {
            composeView2.setAlpha(0.0f);
            composeView2.setVisibility(0);
            composeView2.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator()).start();
        }
    }

    @NotNull
    public final TripsMultiPaneFragmentBinding getBinding() {
        TripsMultiPaneFragmentBinding tripsMultiPaneFragmentBinding = this.binding;
        if (tripsMultiPaneFragmentBinding != null) {
            return tripsMultiPaneFragmentBinding;
        }
        Intrinsics.m123828w("binding");
        return null;
    }

    @NotNull
    public final TripsNavGraphSetter getTripsNavGraphSetter() {
        TripsNavGraphSetter tripsNavGraphSetter = this.tripsNavGraphSetter;
        if (tripsNavGraphSetter != null) {
            return tripsNavGraphSetter;
        }
        Intrinsics.m123828w("tripsNavGraphSetter");
        return null;
    }

    @NotNull
    public final TripsNavigator getTripsNavigator() {
        TripsNavigator tripsNavigator = this.tripsNavigator;
        if (tripsNavigator != null) {
            return tripsNavigator;
        }
        Intrinsics.m123828w("tripsNavigator");
        return null;
    }

    @NotNull
    public final C4095g1.c getViewModelFactory() {
        C4095g1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setBinding(TripsMultiPaneFragmentBinding.inflate(inflater, container, false));
        getViewModel().setSecondaryPaneAvailability(getBinding().detailContainer != null);
        View root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setUpNavGraph();
        setUpMapComponent();
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C121951(null), 3, null);
    }

    public final void setBinding(@NotNull TripsMultiPaneFragmentBinding tripsMultiPaneFragmentBinding) {
        Intrinsics.checkNotNullParameter(tripsMultiPaneFragmentBinding, "<set-?>");
        this.binding = tripsMultiPaneFragmentBinding;
    }

    public final void setTripsNavGraphSetter(@NotNull TripsNavGraphSetter tripsNavGraphSetter) {
        Intrinsics.checkNotNullParameter(tripsNavGraphSetter, "<set-?>");
        this.tripsNavGraphSetter = tripsNavGraphSetter;
    }

    public final void setTripsNavigator(@NotNull TripsNavigator tripsNavigator) {
        Intrinsics.checkNotNullParameter(tripsNavigator, "<set-?>");
        this.tripsNavigator = tripsNavigator;
    }

    public final void setUpNavGraph() {
        Fragment fragmentM18174n0 = getChildFragmentManager().m18174n0(C9867R.id.nav_host_fragment_content_main);
        Intrinsics.m123813h(fragmentM18174n0, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        getTripsNavGraphSetter().setNavGraph(((NavHostFragment) fragmentM18174n0).getNavController(), C9867R.navigation.trips_sdui_nav_graph, C9867R.id.trips_home_fragment, C9867R.id.trips_template_view_fragment_v2);
    }

    public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public static /* synthetic */ void getViewModelFactory$annotations() {
    }
}
