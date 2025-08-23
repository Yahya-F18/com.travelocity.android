package com.expedia.flights.fdo;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.C4041x;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC1524s;
import androidx.view.C1525t;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModel;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import com.expedia.shopping.flights.fragments.NavHost;
import com.p063eg.shareduicomponents.flights.flightDetails.mapper.Toolbar;
import hz2.C33416e;
import kotlin.AbstractC33737j0;
import kotlin.C33721b0;
import kotlin.C33747p;
import kotlin.C53493s2;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p338j7.C36208j;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import r32.AbstractC63616a;

/* compiled from: FlightDetailSideSheetFragment.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020&8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R(\u00100\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b0\u00101\u0012\u0004\b6\u0010\u0003\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u00067"}, m122960d2 = {"Lcom/expedia/flights/fdo/FlightDetailSideSheetFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Li7/b0;", "navController", "Li7/b0;", "getNavController", "()Li7/b0;", "setNavController", "(Li7/b0;)V", "Lcom/expedia/shopping/flights/fragments/NavHost;", "navHostFragment", "Lcom/expedia/shopping/flights/fragments/NavHost;", "getNavHostFragment", "()Lcom/expedia/shopping/flights/fragments/NavHost;", "setNavHostFragment", "(Lcom/expedia/shopping/flights/fragments/NavHost;)V", "Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "viewModelFactory", "Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "getViewModelFactory", "()Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "setViewModelFactory", "(Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;)V", "Lcom/expedia/flights/fdo/presentation/FlightDetailSideSheetViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/flights/fdo/presentation/FlightDetailSideSheetViewModel;", "viewModel", "Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "toolbar", "Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "", "tripType", "Ljava/lang/String;", "getTripType", "()Ljava/lang/String;", "setTripType", "(Ljava/lang/String;)V", "getTripType$annotations", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightDetailSideSheetFragment extends Fragment {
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

    public FlightDetailSideSheetFragment() {
        final Function0 function0 = null;
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(FlightDetailSideSheetViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.flights.fdo.FlightDetailSideSheetFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.flights.fdo.FlightDetailSideSheetFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        }, new Function0() { // from class: com.expedia.flights.fdo.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f51848d.getViewModelFactory();
            }
        });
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
    public final FlightDetailSideSheetViewModel getViewModel() {
        return (FlightDetailSideSheetViewModel) this.viewModel.getValue();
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
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1525t onBackPressedDispatcher;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        AbstractC1524s abstractC1524s = new AbstractC1524s() { // from class: com.expedia.flights.fdo.FlightDetailSideSheetFragment$onCreateView$onBackPressedCallback$1
            {
                super(true);
            }

            @Override // androidx.view.AbstractC1524s
            public void handleOnBackPressed() {
                C33747p c33747pFindNavController = this.this$0.getNavHostFragment().findNavController(this.this$0);
                if (this.this$0.getNavController().m100283f0()) {
                    return;
                }
                c33747pFindNavController.m100281d0();
            }
        };
        FragmentActivity activity = getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            onBackPressedDispatcher.m4805i(viewLifecycleOwner, abstractC1524s);
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(C76975c.m241306c(-681933321, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.fdo.FlightDetailSideSheetFragment$onCreateView$1$1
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
                    C3049b.m12472S(-681933321, i14, -1, "com.expedia.flights.fdo.FlightDetailSideSheetFragment.onCreateView.<anonymous>.<anonymous> (FlightDetailSideSheetFragment.kt:65)");
                }
                this.this$0.setNavController(C36208j.m108295e(new AbstractC33737j0[0], interfaceC3048a, 0));
                final FlightDetailSideSheetFragment flightDetailSideSheetFragment = this.this$0;
                AppThemeKt.AppTheme(C76975c.m241308e(1178842402, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.fdo.FlightDetailSideSheetFragment$onCreateView$1$1.1

                    /* compiled from: FlightDetailSideSheetFragment.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.flights.fdo.FlightDetailSideSheetFragment$onCreateView$1$1$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ FlightDetailSideSheetFragment this$0;

                        public AnonymousClass1(FlightDetailSideSheetFragment flightDetailSideSheetFragment) {
                            this.this$0 = flightDetailSideSheetFragment;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1(FlightDetailSideSheetFragment flightDetailSideSheetFragment) {
                            C1525t onBackPressedDispatcher;
                            Bundle bundle = new Bundle();
                            Bundle arguments = flightDetailSideSheetFragment.getArguments();
                            if (arguments == null) {
                                throw new IllegalStateException("Flight selected view position not found");
                            }
                            bundle.putInt(FlightDetailSideSheetViewModelImpl.FLIGHT_SELECTED_VIEW_POSITION, arguments.getInt(FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX));
                            Unit unit = Unit.f159932a;
                            C4041x.m18522b(flightDetailSideSheetFragment, FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_ACTION_REQUEST_KEY, bundle);
                            FragmentActivity activity = flightDetailSideSheetFragment.getActivity();
                            if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                                onBackPressedDispatcher.m4808l();
                            }
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$4$lambda$3(FlightDetailSideSheetFragment flightDetailSideSheetFragment) {
                            C1525t onBackPressedDispatcher;
                            FragmentActivity activity = flightDetailSideSheetFragment.getActivity();
                            if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                                onBackPressedDispatcher.m4808l();
                            }
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$7$lambda$6(final FlightDetailSideSheetFragment flightDetailSideSheetFragment) {
                            flightDetailSideSheetFragment.getViewModel().retry(
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0009: INVOKE 
                                  (wrap:com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModel:0x0000: INVOKE (r2v0 'flightDetailSideSheetFragment' com.expedia.flights.fdo.FlightDetailSideSheetFragment) VIRTUAL call: com.expedia.flights.fdo.FlightDetailSideSheetFragment.getViewModel():com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModel A[MD:():com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModel (m), WRAPPED] (LINE:1))
                                  (wrap:kotlin.jvm.functions.Function0<kotlin.Unit>:0x0006: CONSTRUCTOR (r2v0 'flightDetailSideSheetFragment' com.expedia.flights.fdo.FlightDetailSideSheetFragment A[DONT_INLINE]) A[MD:(com.expedia.flights.fdo.FlightDetailSideSheetFragment):void (m), WRAPPED] (LINE:7) call: com.expedia.flights.fdo.b.<init>(com.expedia.flights.fdo.FlightDetailSideSheetFragment):void type: CONSTRUCTOR)
                                 VIRTUAL call: com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModel.retry(kotlin.jvm.functions.Function0):void A[MD:(kotlin.jvm.functions.Function0<kotlin.Unit>):void (m)] (LINE:10) in method: com.expedia.flights.fdo.FlightDetailSideSheetFragment.onCreateView.1.1.1.1.invoke$lambda$7$lambda$6(com.expedia.flights.fdo.FlightDetailSideSheetFragment):kotlin.Unit, file: classes5.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.flights.fdo.b, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	... 15 more
                                */
                            /*
                                com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModel r0 = r2.getViewModel()
                                com.expedia.flights.fdo.b r1 = new com.expedia.flights.fdo.b
                                r1.<init>(r2)
                                r0.retry(r1)
                                kotlin.Unit r2 = kotlin.Unit.f159932a
                                return r2
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.fdo.FlightDetailSideSheetFragment$onCreateView$1$1.C144401.AnonymousClass1.invoke$lambda$7$lambda$6(com.expedia.flights.fdo.FlightDetailSideSheetFragment):kotlin.Unit");
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$7$lambda$6$lambda$5(FlightDetailSideSheetFragment flightDetailSideSheetFragment) {
                            C1525t onBackPressedDispatcher;
                            FragmentActivity activity = flightDetailSideSheetFragment.getActivity();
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
                                C3049b.m12472S(180826314, i14, -1, "com.expedia.flights.fdo.FlightDetailSideSheetFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightDetailSideSheetFragment.kt:69)");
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
                            interfaceC3048a.mo12271u(941499043);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                            final FlightDetailSideSheetFragment flightDetailSideSheetFragment = this.this$0;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x006c: CONSTRUCTOR (r1v3 'objMo12199O' java.lang.Object) = (r0v3 'flightDetailSideSheetFragment' com.expedia.flights.fdo.FlightDetailSideSheetFragment A[DONT_INLINE]) A[MD:(com.expedia.flights.fdo.FlightDetailSideSheetFragment):void (m)] (LINE:11) call: com.expedia.flights.fdo.c.<init>(com.expedia.flights.fdo.FlightDetailSideSheetFragment):void type: CONSTRUCTOR in method: com.expedia.flights.fdo.FlightDetailSideSheetFragment.onCreateView.1.1.1.1.invoke(androidx.compose.runtime.a, int):void, file: classes5.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.flights.fdo.c, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 25 more
                                    */
                                /*
                                    this = this;
                                    r0 = r15 & 3
                                    r1 = 2
                                    if (r0 != r1) goto L10
                                    boolean r0 = r14.mo12229d()
                                    if (r0 != 0) goto Lc
                                    goto L10
                                Lc:
                                    r14.mo12256p()
                                    return
                                L10:
                                    boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                                    if (r0 == 0) goto L1f
                                    r0 = -1
                                    java.lang.String r1 = "com.expedia.flights.fdo.FlightDetailSideSheetFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightDetailSideSheetFragment.kt:69)"
                                    r2 = 180826314(0xac730ca, float:1.9181355E-32)
                                    androidx.compose.runtime.C3049b.m12472S(r2, r15, r0, r1)
                                L1f:
                                    com.expedia.flights.fdo.FlightDetailSideSheetFragment r15 = r13.this$0
                                    com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModel r15 = r15.getViewModel()
                                    aw3.s0 r15 = r15.getUiState()
                                    r0 = 0
                                    r1 = 1
                                    r2 = 0
                                    n0.d3 r15 = kotlin.C53493s2.m167615b(r15, r2, r14, r0, r1)
                                    java.lang.Object r15 = r15.getValue()
                                    r3 = r15
                                    r32.a r3 = (r32.AbstractC63616a) r3
                                    com.expedia.flights.fdo.FlightDetailSideSheetFragment r15 = r13.this$0
                                    com.eg.shareduicomponents.flights.flightDetails.mapper.Toolbar r15 = com.expedia.flights.fdo.FlightDetailSideSheetFragment.access$getToolbar$p(r15)
                                    if (r15 != 0) goto L47
                                    java.lang.String r15 = "toolbar"
                                    kotlin.jvm.internal.Intrinsics.m123828w(r15)
                                    r4 = r2
                                    goto L48
                                L47:
                                    r4 = r15
                                L48:
                                    com.expedia.flights.fdo.FlightDetailSideSheetFragment r15 = r13.this$0
                                    java.lang.String r5 = r15.getTripType()
                                    r15 = 941499043(0x381e22a3, float:3.7702393E-5)
                                    r14.mo12271u(r15)
                                    com.expedia.flights.fdo.FlightDetailSideSheetFragment r15 = r13.this$0
                                    boolean r15 = r14.mo12203Q(r15)
                                    com.expedia.flights.fdo.FlightDetailSideSheetFragment r0 = r13.this$0
                                    java.lang.Object r1 = r14.mo12199O()
                                    if (r15 != 0) goto L6a
                                    androidx.compose.runtime.a$a r15 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                    java.lang.Object r15 = r15.m12453a()
                                    if (r1 != r15) goto L72
                                L6a:
                                    com.expedia.flights.fdo.c r1 = new com.expedia.flights.fdo.c
                                    r1.<init>(r0)
                                    r14.mo12187I(r1)
                                L72:
                                    r7 = r1
                                    kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
                                    r14.mo12262r()
                                    r15 = 941519764(0x381e7394, float:3.7777776E-5)
                                    r14.mo12271u(r15)
                                    com.expedia.flights.fdo.FlightDetailSideSheetFragment r15 = r13.this$0
                                    boolean r15 = r14.mo12203Q(r15)
                                    com.expedia.flights.fdo.FlightDetailSideSheetFragment r0 = r13.this$0
                                    java.lang.Object r1 = r14.mo12199O()
                                    if (r15 != 0) goto L94
                                    androidx.compose.runtime.a$a r15 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                    java.lang.Object r15 = r15.m12453a()
                                    if (r1 != r15) goto L9c
                                L94:
                                    com.expedia.flights.fdo.d r1 = new com.expedia.flights.fdo.d
                                    r1.<init>(r0)
                                    r14.mo12187I(r1)
                                L9c:
                                    r8 = r1
                                    kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
                                    r14.mo12262r()
                                    r15 = 941524972(0x381e87ec, float:3.7796723E-5)
                                    r14.mo12271u(r15)
                                    com.expedia.flights.fdo.FlightDetailSideSheetFragment r15 = r13.this$0
                                    boolean r15 = r14.mo12203Q(r15)
                                    com.expedia.flights.fdo.FlightDetailSideSheetFragment r13 = r13.this$0
                                    java.lang.Object r0 = r14.mo12199O()
                                    if (r15 != 0) goto Lbe
                                    androidx.compose.runtime.a$a r15 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                    java.lang.Object r15 = r15.m12453a()
                                    if (r0 != r15) goto Lc6
                                Lbe:
                                    com.expedia.flights.fdo.e r0 = new com.expedia.flights.fdo.e
                                    r0.<init>(r13)
                                    r14.mo12187I(r0)
                                Lc6:
                                    r9 = r0
                                    kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
                                    r14.mo12262r()
                                    int r13 = r32.AbstractC63616a.f253836a
                                    int r15 = com.p063eg.shareduicomponents.flights.flightDetails.mapper.Toolbar.f45366g
                                    int r15 = r15 << 3
                                    r11 = r13 | r15
                                    r12 = 8
                                    r6 = 0
                                    r10 = r14
                                    o32.C56938s.m177549q(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                                    boolean r13 = androidx.compose.runtime.C3049b.m12463J()
                                    if (r13 == 0) goto Le4
                                    androidx.compose.runtime.C3049b.m12471R()
                                Le4:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.fdo.FlightDetailSideSheetFragment$onCreateView$1$1.C144401.AnonymousClass1.invoke(androidx.compose.runtime.a, int):void");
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
                                C3049b.m12472S(1178842402, i15, -1, "com.expedia.flights.fdo.FlightDetailSideSheetFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (FlightDetailSideSheetFragment.kt:68)");
                            }
                            C33416e.f126056a.m99020b(C76975c.m241308e(180826314, true, new AnonymousClass1(flightDetailSideSheetFragment), interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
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
            return composeView;
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
            String string;
            Toolbar toolbar;
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            Bundle arguments = getArguments();
            if (arguments != null && (toolbar = (Toolbar) arguments.getParcelable("toolbar")) != null) {
                this.toolbar = toolbar;
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null && (string = arguments2.getString("tripType")) != null) {
                setTripType(string);
            }
            Bundle arguments3 = getArguments();
            String string2 = arguments3 != null ? arguments3.getString(FlightDetailSideSheetViewModelImpl.FLIGHT_SEARCH_JOURNEY_CRITERIA) : null;
            if (string2 != null) {
                getViewModel().getFlightDetailBasisJCID(string2);
            }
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

        public static /* synthetic */ void getTripType$annotations() {
        }
    }
