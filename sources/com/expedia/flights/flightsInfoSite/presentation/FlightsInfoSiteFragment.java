package com.expedia.flights.flightsInfoSite.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2821u2;
import androidx.compose.material.C2831w2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC4126q;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import androidx.view.InterfaceC4149x;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.flights.detailsAndFares.data.UpgradedSelectedFareData;
import com.expedia.flights.detailsAndFares.p114vm.DetailsAndFaresViewModel;
import com.expedia.flights.detailsAndFares.utils.DetailsAndFaresExtensionsKt;
import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteToolbarData;
import com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment;
import com.expedia.flights.flightsInfoSite.presentation.flightInfoScreen.FlightsInfoScreenToolbarKt;
import com.expedia.flights.rateDetails.detailsAndFares.DetailsAndFaresRateDetailsVM;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.dialogState.FlightsDialogStateProvider;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.flights.shared.navigation.FlightsNavigationSourceProviderFactory;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import com.expedia.shopping.flights.fragments.NavHost;
import com.expediagroup.egds.components.core.composables.C18467w0;
import db3.C21574e;
import du3.C23268a;
import e52.C24064h;
import e52.C24080m0;
import e52.InterfaceC24057e1;
import hz2.C33416e;
import kotlin.AbstractC33737j0;
import kotlin.C33721b0;
import kotlin.C33747p;
import kotlin.C33752u;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53493s2;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import md0.mc1;
import org.jetbrains.annotations.NotNull;
import p163d.C21020d;
import p338j7.C36208j;
import p42.C59471b;
import p504p4.C59462a;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p714wr.FlightsDetailsAndFaresPresentation;
import p92.C59779a;
import sb3.EnumC68193r;
import x42.AbstractC81561a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsInfoSiteFragment.kt */
@Metadata(m122959d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J;\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H\u0007¢\u0006\u0004\b'\u0010(J!\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0004H\u0007¢\u0006\u0004\b-\u0010(J\u000f\u0010.\u001a\u00020\u0004H\u0007¢\u0006\u0004\b.\u0010(J\u001f\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020/2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b1\u00102R\"\u0010\u0007\u001a\u00020/8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0007\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010X\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010_\u001a\u00020^8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010f\u001a\u00020e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u001b\u0010q\u001a\u00020l8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\u001b\u0010v\u001a\u00020r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010n\u001a\u0004\bt\u0010uR\u001b\u0010{\u001a\u00020w8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010n\u001a\u0004\by\u0010z¨\u0006\u007f²\u0006\u0014\u0010~\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010}0|8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "callFlightsInfoSiteCall", "Li7/p;", "navController", "HandleBackPress", "(Li7/p;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/material/h3;", "snackbarHostState", "FlightsInfoSiteActions", "(Landroidx/compose/material/h3;Landroidx/compose/runtime/a;I)V", "observeFlightsInfoSiteState", "", FlightsConstants.LEG_NUMBER, "Lwr/k6;", "upgradeData", "fareScrollIndex", "Lmd0/c81;", "selectedTokensInput", "displayDetailsAndFares", "(ILwr/k6;ILmd0/c81;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroidx/compose/ui/platform/ComposeView;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroidx/compose/ui/platform/ComposeView;", "DeeplinkStateHandler", "(Landroidx/compose/runtime/a;I)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "FlightsInfoSiteLoadingComponent", "FlightsInfoSiteRootComponent", "Li7/b0;", "navHostController", "onBackPressInvoked", "(Li7/b0;Li7/p;)V", "Li7/b0;", "getNavController", "()Li7/b0;", "setNavController", "(Li7/b0;)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "flightsNavigationSource", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "Lcom/expedia/shopping/flights/fragments/NavHost;", "navHostFragment", "Lcom/expedia/shopping/flights/fragments/NavHost;", "getNavHostFragment", "()Lcom/expedia/shopping/flights/fragments/NavHost;", "setNavHostFragment", "(Lcom/expedia/shopping/flights/fragments/NavHost;)V", "Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "viewModelFactory", "Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "getViewModelFactory", "()Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "setViewModelFactory", "(Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;)V", "Le52/e1;", "flightsLinkLauncher", "Le52/e1;", "getFlightsLinkLauncher", "()Le52/e1;", "setFlightsLinkLauncher", "(Le52/e1;)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "flightsNavigationSourceProviderFactory", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "getFlightsNavigationSourceProviderFactory", "()Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "setFlightsNavigationSourceProviderFactory", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;)V", "Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;", "dialogStateProvider", "Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;", "getDialogStateProvider", "()Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;", "setDialogStateProvider", "(Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;)V", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "growthViewModel", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "getGrowthViewModel", "()Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "setGrowthViewModel", "(Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;)V", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "flightsSharedViewModel", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "getFlightsSharedViewModel", "()Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "setFlightsSharedViewModel", "(Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;)V", "Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteViewModel;", "flightsInfoSiteViewModel$delegate", "Lkotlin/Lazy;", "getFlightsInfoSiteViewModel", "()Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteViewModel;", "flightsInfoSiteViewModel", "Lp92/a;", "insurtechQueryDialogViewModel$delegate", "getInsurtechQueryDialogViewModel", "()Lp92/a;", "insurtechQueryDialogViewModel", "Lcom/expedia/flights/rateDetails/detailsAndFares/DetailsAndFaresRateDetailsVM;", "detailsAndFaresViewModel$delegate", "getDetailsAndFaresViewModel", "()Lcom/expedia/flights/rateDetails/detailsAndFares/DetailsAndFaresRateDetailsVM;", "detailsAndFaresViewModel", "Law3/i0;", "Lcom/expedia/flights/flightsInfoSite/presentation/FlightsNavigationActions;", "flightsNavigationActions", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsInfoSiteFragment extends Fragment {
    public static final int $stable = 8;

    /* renamed from: detailsAndFaresViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy detailsAndFaresViewModel;
    public FlightsDialogStateProvider dialogStateProvider;

    /* renamed from: flightsInfoSiteViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flightsInfoSiteViewModel;
    public InterfaceC24057e1 flightsLinkLauncher;
    private FlightsNavigationSource flightsNavigationSource;
    public FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory;
    public FlightsSharedViewModel flightsSharedViewModel;
    public NewGrowthViewModel growthViewModel;

    /* renamed from: insurtechQueryDialogViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy insurtechQueryDialogViewModel;
    public C33721b0 navController;

    @NotNull
    private NavHost navHostFragment = new NavHost();
    public FlightViewModelFactory viewModelFactory;

    /* compiled from: FlightsInfoSiteFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$FlightsInfoSiteRootComponent$1 */
    public static final class C144971 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ mc1 $currentStep;
        final /* synthetic */ String $displayName;
        final /* synthetic */ FlightsInfoSiteToolbarData $toolbarData;

        public C144971(mc1 mc1Var, FlightsInfoSiteToolbarData flightsInfoSiteToolbarData, String str) {
            this.$currentStep = mc1Var;
            this.$toolbarData = flightsInfoSiteToolbarData;
            this.$displayName = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(FlightsInfoSiteFragment flightsInfoSiteFragment) {
            flightsInfoSiteFragment.getFlightsInfoSiteViewModel().trackReverseProgression();
            flightsInfoSiteFragment.onBackPressInvoked(flightsInfoSiteFragment.getNavController(), flightsInfoSiteFragment.getNavHostFragment().findNavController(flightsInfoSiteFragment));
            return Unit.f159932a;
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
                C3049b.m12472S(-983054418, i14, -1, "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.FlightsInfoSiteRootComponent.<anonymous> (FlightsInfoSiteFragment.kt:193)");
            }
            FlightsInfoSiteViewModel flightsInfoSiteViewModel = FlightsInfoSiteFragment.this.getFlightsInfoSiteViewModel();
            NewGrowthViewModel growthViewModel = FlightsInfoSiteFragment.this.getGrowthViewModel();
            mc1 mc1Var = this.$currentStep;
            FlightsInfoSiteToolbarData flightsInfoSiteToolbarData = this.$toolbarData;
            String str = this.$displayName;
            interfaceC3048a.mo12271u(-1283848601);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(FlightsInfoSiteFragment.this);
            final FlightsInfoSiteFragment flightsInfoSiteFragment = FlightsInfoSiteFragment.this;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.flights.flightsInfoSite.presentation.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FlightsInfoSiteFragment.C144971.invoke$lambda$1$lambda$0(flightsInfoSiteFragment);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            FlightsInfoScreenToolbarKt.FlightsInfoSiteToolbar(mc1Var, flightsInfoSiteViewModel, growthViewModel, flightsInfoSiteToolbarData, str, (Function0) objMo12199O, interfaceC3048a, 24576);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: FlightsInfoSiteFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$observeFlightsInfoSiteState$1", m123675f = "FlightsInfoSiteFragment.kt", m123676l = {385}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$observeFlightsInfoSiteState$1 */
    public static final class C145001 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: FlightsInfoSiteFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$observeFlightsInfoSiteState$1$1", m123675f = "FlightsInfoSiteFragment.kt", m123676l = {386}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$observeFlightsInfoSiteState$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ FlightsInfoSiteFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FlightsInfoSiteFragment flightsInfoSiteFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = flightsInfoSiteFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5595d0<Pair<Integer, UpgradedSelectedFareData>> upgradeFareSelectedFlow = this.this$0.getDetailsAndFaresViewModel().getUpgradeFareSelectedFlow();
                    final FlightsInfoSiteFragment flightsInfoSiteFragment = this.this$0;
                    InterfaceC5606j<? super Pair<Integer, UpgradedSelectedFareData>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.observeFlightsInfoSiteState.1.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((Pair<Integer, UpgradedSelectedFareData>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(Pair<Integer, UpgradedSelectedFareData> pair, Continuation<? super Unit> continuation) {
                            flightsInfoSiteFragment.getFlightsInfoSiteViewModel().onUpgradeFareSelected(pair.m122971f());
                            flightsInfoSiteFragment.getFlightsInfoSiteViewModel().manageViewState(AbstractC81561a.b.f337144a);
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (upgradeFareSelectedFlow.collect(interfaceC5606j, this) == objM68194g) {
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
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C145001(Continuation<? super C145001> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsInfoSiteFragment.this.new C145001(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = FlightsInfoSiteFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(FlightsInfoSiteFragment.this, null);
                this.label = 1;
                if (C4124p0.m18742b(viewLifecycleOwner, bVar, anonymousClass1, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C145001) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public FlightsInfoSiteFragment() {
        Function0 function0 = new Function0() { // from class: com.expedia.flights.flightsInfoSite.presentation.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f51878d.getViewModelFactory();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$special$$inlined$viewModels$default$1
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
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f159891f;
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new Function0<InterfaceC4101i1>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$special$$inlined$viewModels$default$2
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
        this.flightsInfoSiteViewModel = C4030r0.m18440b(this, Reflection.m123839c(FlightsInfoSiteViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return C4030r0.m18441c(lazyM122955a).getViewModelStore();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$special$$inlined$viewModels$default$4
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
        final Function0<Fragment> function04 = new Function0<Fragment>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$special$$inlined$viewModels$default$6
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
        final Lazy lazyM122955a2 = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new Function0<InterfaceC4101i1>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC4101i1 invoke() {
                return (InterfaceC4101i1) function04.invoke();
            }
        });
        this.insurtechQueryDialogViewModel = C4030r0.m18440b(this, Reflection.m123839c(C59779a.class), new Function0<C4098h1>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$special$$inlined$viewModels$default$8
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return C4030r0.m18441c(lazyM122955a2).getViewModelStore();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$special$$inlined$viewModels$default$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function05 = function03;
                if (function05 != null && (abstractC78835a = (AbstractC78835a) function05.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a2);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                return interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b;
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$special$$inlined$viewModels$default$10
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                C4095g1.c defaultViewModelProviderFactory;
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a2);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                return (interfaceC4121o == null || (defaultViewModelProviderFactory = interfaceC4121o.getDefaultViewModelProviderFactory()) == null) ? this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        Function0 function05 = new Function0() { // from class: com.expedia.flights.flightsInfoSite.presentation.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f51880d.getViewModelFactory();
            }
        };
        final Function0<Fragment> function06 = new Function0<Fragment>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$special$$inlined$viewModels$default$11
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
        final Lazy lazyM122955a3 = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new Function0<InterfaceC4101i1>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$special$$inlined$viewModels$default$12
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC4101i1 invoke() {
                return (InterfaceC4101i1) function06.invoke();
            }
        });
        this.detailsAndFaresViewModel = C4030r0.m18440b(this, Reflection.m123839c(DetailsAndFaresRateDetailsVM.class), new Function0<C4098h1>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$special$$inlined$viewModels$default$13
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return C4030r0.m18441c(lazyM122955a3).getViewModelStore();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$special$$inlined$viewModels$default$14
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function07 = function03;
                if (function07 != null && (abstractC78835a = (AbstractC78835a) function07.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a3);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                return interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b;
            }
        }, function05);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeeplinkStateHandler$lambda$2(FlightsInfoSiteFragment flightsInfoSiteFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsInfoSiteFragment.DeeplinkStateHandler(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void FlightsInfoSiteActions(C2749h3 c2749h3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final FlightsInfoSiteFragment flightsInfoSiteFragment;
        final C2749h3 c2749h32;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1729066943);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(c2749h3) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            flightsInfoSiteFragment = this;
            c2749h32 = c2749h3;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1729066943, i15, -1, "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.FlightsInfoSiteActions (FlightsInfoSiteFragment.kt:279)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(getFlightsInfoSiteViewModel().getFlightsNavigationActionFlow(), interfaceC3048aMo12172C, 0);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1441904403);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M167631r) | interfaceC3048aMo12172C.mo12203Q(this) | ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                flightsInfoSiteFragment = this;
                c2749h32 = c2749h3;
                FlightsInfoSiteFragment$FlightsInfoSiteActions$1$1 flightsInfoSiteFragment$FlightsInfoSiteActions$1$1 = new FlightsInfoSiteFragment$FlightsInfoSiteActions$1$1(interfaceC53426d3M167631r, flightsInfoSiteFragment, context, c2749h32, null);
                interfaceC3048aMo12172C.mo12187I(flightsInfoSiteFragment$FlightsInfoSiteActions$1$1);
                objMo12199O = flightsInfoSiteFragment$FlightsInfoSiteActions$1$1;
            } else {
                flightsInfoSiteFragment = this;
                c2749h32 = c2749h3;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.flightsInfoSite.presentation.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsInfoSiteFragment.FlightsInfoSiteActions$lambda$14(this.f51893d, c2749h32, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC5605i0<FlightsNavigationActions> FlightsInfoSiteActions$lambda$12(InterfaceC53426d3<? extends InterfaceC5605i0<? extends FlightsNavigationActions>> interfaceC53426d3) {
        return (InterfaceC5605i0) interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsInfoSiteActions$lambda$14(FlightsInfoSiteFragment flightsInfoSiteFragment, C2749h3 c2749h3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsInfoSiteFragment.FlightsInfoSiteActions(c2749h3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsInfoSiteLoadingComponent$lambda$4(FlightsInfoSiteFragment flightsInfoSiteFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsInfoSiteFragment.FlightsInfoSiteLoadingComponent(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsInfoSiteRootComponent$lambda$7(FlightsInfoSiteFragment flightsInfoSiteFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsInfoSiteFragment.FlightsInfoSiteRootComponent(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void HandleBackPress(final C33747p c33747p, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(383497071);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c33747p) ? 4 : 2) | i14;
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
                C3049b.m12472S(383497071, i15, -1, "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.HandleBackPress (FlightsInfoSiteFragment.kt:249)");
            }
            interfaceC3048aMo12172C.mo12271u(-1238222623);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this) | interfaceC3048aMo12172C.mo12203Q(c33747p);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.flights.flightsInfoSite.presentation.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FlightsInfoSiteFragment.HandleBackPress$lambda$9$lambda$8(this.f51902d, c33747p);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21020d.m61607a(true, (Function0) objMo12199O, interfaceC3048aMo12172C, 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.flightsInfoSite.presentation.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsInfoSiteFragment.HandleBackPress$lambda$10(this.f51908d, c33747p, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleBackPress$lambda$10(FlightsInfoSiteFragment flightsInfoSiteFragment, C33747p c33747p, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsInfoSiteFragment.HandleBackPress(c33747p, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleBackPress$lambda$9$lambda$8(FlightsInfoSiteFragment flightsInfoSiteFragment, C33747p c33747p) {
        flightsInfoSiteFragment.onBackPressInvoked(flightsInfoSiteFragment.getNavController(), c33747p);
        return Unit.f159932a;
    }

    private final void callFlightsInfoSiteCall() {
        getFlightsInfoSiteViewModel().callFlightsInfoSiteNetworkCalls(getFlightsSharedViewModel().getSearchParams(), getFlightsSharedViewModel().isFlightsStandalone());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void displayDetailsAndFares(int legNumber, FlightsDetailsAndFaresPresentation upgradeData, int fareScrollIndex, FlightsOneClickFareLastSelectedTokensInput selectedTokensInput) {
        Pair<FlightsDetailsAndFaresPresentation, FlightsOneClickFareLastSelectedTokensInput> detailsAndFarePresentationData = getFlightsInfoSiteViewModel().getDetailsAndFarePresentationData(legNumber);
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentationM122970e = detailsAndFarePresentationData != null ? detailsAndFarePresentationData.m122970e() : null;
        FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInputM122971f = detailsAndFarePresentationData != null ? detailsAndFarePresentationData.m122971f() : null;
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation = upgradeData == null ? flightsDetailsAndFaresPresentationM122970e : upgradeData;
        if (flightsDetailsAndFaresPresentation != null) {
            DetailsAndFaresViewModel.setPresentationData$default(getDetailsAndFaresViewModel(), flightsDetailsAndFaresPresentation, legNumber, false, fareScrollIndex, selectedTokensInput == null ? flightsOneClickFareLastSelectedTokensInputM122971f : selectedTokensInput, null, false, 96, null);
            C24080m0.f85030a.m70970c(DetailsAndFaresExtensionsKt.getDialogIdString$default(flightsDetailsAndFaresPresentation, false, 1, null), getDialogStateProvider().getDialogState());
        }
    }

    public static /* synthetic */ void displayDetailsAndFares$default(FlightsInfoSiteFragment flightsInfoSiteFragment, int i14, FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, int i15, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = 0;
        }
        if ((i16 & 2) != 0) {
            flightsDetailsAndFaresPresentation = null;
        }
        if ((i16 & 4) != 0) {
            i15 = 0;
        }
        if ((i16 & 8) != 0) {
            flightsOneClickFareLastSelectedTokensInput = null;
        }
        flightsInfoSiteFragment.displayDetailsAndFares(i14, flightsDetailsAndFaresPresentation, i15, flightsOneClickFareLastSelectedTokensInput);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DetailsAndFaresRateDetailsVM getDetailsAndFaresViewModel() {
        return (DetailsAndFaresRateDetailsVM) this.detailsAndFaresViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FlightsInfoSiteViewModel getFlightsInfoSiteViewModel() {
        return (FlightsInfoSiteViewModel) this.flightsInfoSiteViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C59779a getInsurtechQueryDialogViewModel() {
        return (C59779a) this.insurtechQueryDialogViewModel.getValue();
    }

    private final void observeFlightsInfoSiteState() {
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C145001(null), 3, null);
    }

    public final void DeeplinkStateHandler(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1281666765);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1281666765, i15, -1, "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.DeeplinkStateHandler (FlightsInfoSiteFragment.kt:147)");
            }
            if (((Boolean) C53493s2.m167615b(getFlightsInfoSiteViewModel().getOnDeeplinkResolved(), null, interfaceC3048aMo12172C, 0, 1).getValue()).booleanValue()) {
                interfaceC3048aMo12172C.mo12271u(1868741655);
                kotlin.Function0.m31514c(C76975c.m241308e(431913693, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.DeeplinkStateHandler.1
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
                            C3049b.m12472S(431913693, i16, -1, "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.DeeplinkStateHandler.<anonymous> (FlightsInfoSiteFragment.kt:151)");
                        }
                        C33416e c33416e = C33416e.f126056a;
                        final FlightsInfoSiteFragment flightsInfoSiteFragment = FlightsInfoSiteFragment.this;
                        c33416e.m99020b(C76975c.m241308e(-2103667659, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.DeeplinkStateHandler.1.1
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
                                    C3049b.m12472S(-2103667659, i17, -1, "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.DeeplinkStateHandler.<anonymous>.<anonymous> (FlightsInfoSiteFragment.kt:152)");
                                }
                                final FlightsInfoSiteFragment flightsInfoSiteFragment2 = flightsInfoSiteFragment;
                                C53482q.m167586b(new C53504v1[0], C76975c.m241308e(580270325, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.DeeplinkStateHandler.1.1.1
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
                                            C3049b.m12472S(580270325, i18, -1, "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.DeeplinkStateHandler.<anonymous>.<anonymous>.<anonymous> (FlightsInfoSiteFragment.kt:153)");
                                        }
                                        flightsInfoSiteFragment2.FlightsInfoSiteRootComponent(interfaceC3048a4, 0);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }, interfaceC3048a3, 54), interfaceC3048a3, 48);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1868989624);
                FlightsInfoSiteLoadingComponent(interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.flightsInfoSite.presentation.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsInfoSiteFragment.DeeplinkStateHandler$lambda$2(this.f51940d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void FlightsInfoSiteLoadingComponent(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(927556783);
        if ((i14 & 1) == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(927556783, i14, -1, "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.FlightsInfoSiteLoadingComponent (FlightsInfoSiteFragment.kt:168)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C59471b.m186010b(C3519q2.m15206a(C2043r1.m7571f(companion, 0.0f, 1, null), "FlightsStepperInfoLoading"), interfaceC3048aMo12172C, 6, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.flightsInfoSite.presentation.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsInfoSiteFragment.FlightsInfoSiteLoadingComponent$lambda$4(this.f51898d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void FlightsInfoSiteRootComponent(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        SuggestionV4 destination;
        SuggestionV4.RegionNames regionNames;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1823513623);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1823513623, i15, -1, "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.FlightsInfoSiteRootComponent (FlightsInfoSiteFragment.kt:179)");
            }
            mc1 mc1Var = (mc1) C53493s2.m167615b(getFlightsInfoSiteViewModel().getCurrentStep(), null, interfaceC3048aMo12172C, 0, 1).getValue();
            final C2831w2 c2831w2M11213g = C2821u2.m11213g(null, null, interfaceC3048aMo12172C, 0, 3);
            interfaceC3048aMo12172C.mo12271u(221228586);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = getFlightsSharedViewModel().getSearchParams();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            FlightSearchParams flightSearchParams = (FlightSearchParams) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(221231157);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = (flightSearchParams == null || (destination = flightSearchParams.getDestination()) == null || (regionNames = destination.regionNames) == null) ? null : regionNames.displayName;
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2821u2.m11207a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), c2831w2M11213g, C76975c.m241308e(-983054418, true, new C144971(mc1Var, getFlightsInfoSiteViewModel().getCachedToolbarData(mc1Var, flightSearchParams, getFlightsSharedViewModel().isFlightsStandalone()), (String) objMo12199O2), interfaceC3048aMo12172C, 54), null, C76975c.m241308e(-988239198, true, new Function3<C2749h3, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.FlightsInfoSiteRootComponent.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(C2749h3 c2749h3, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(c2749h3, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(C2749h3 it, InterfaceC3048a interfaceC3048a2, int i16) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if ((i16 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-988239198, i16, -1, "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.FlightsInfoSiteRootComponent.<anonymous> (FlightsInfoSiteFragment.kt:209)");
                    }
                    C18467w0.m46480b(C3519q2.m15206a(Modifier.INSTANCE, "FlightsStepperInfoSnackBarHost"), c2831w2M11213g.getSnackbarHostState(), EnumC68193r.f272842d, interfaceC3048a2, 390, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(670834343, true, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.FlightsInfoSiteRootComponent.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC2006f1, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a2, int i16) {
                    int i17;
                    Intrinsics.checkNotNullParameter(padding, "padding");
                    if ((i16 & 6) == 0) {
                        i17 = i16 | (interfaceC3048a2.mo12268t(padding) ? 4 : 2);
                    } else {
                        i17 = i16;
                    }
                    if ((i17 & 19) == 18 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(670834343, i17, -1, "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.FlightsInfoSiteRootComponent.<anonymous> (FlightsInfoSiteFragment.kt:216)");
                    }
                    C33721b0 navController = FlightsInfoSiteFragment.this.getNavController();
                    Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6778d(C1998d1.m7347j(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), padding), C21574e.f74567a.m63399a(interfaceC3048a2, C21574e.f74568b).m11277c(), null, 2, null), "FlightsStepperInfoScreen");
                    FlightsInfoSiteViewModel flightsInfoSiteViewModel = FlightsInfoSiteFragment.this.getFlightsInfoSiteViewModel();
                    C24064h c24064h = new C24064h((Context) interfaceC3048a2.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), FlightsInfoSiteFragment.this.getFlightsLinkLauncher(), null, FlightsInfoSiteFragment.this.getFlightsInfoSiteViewModel().handleActionData(), 4, null);
                    FlightsDialogStateProvider dialogStateProvider = FlightsInfoSiteFragment.this.getDialogStateProvider();
                    DetailsAndFaresRateDetailsVM detailsAndFaresViewModel = FlightsInfoSiteFragment.this.getDetailsAndFaresViewModel();
                    InterfaceC24057e1 flightsLinkLauncher = FlightsInfoSiteFragment.this.getFlightsLinkLauncher();
                    C59779a insurtechQueryDialogViewModel = FlightsInfoSiteFragment.this.getInsurtechQueryDialogViewModel();
                    FlightViewModelFactory viewModelFactory = FlightsInfoSiteFragment.this.getViewModelFactory();
                    final FlightsInfoSiteFragment flightsInfoSiteFragment = FlightsInfoSiteFragment.this;
                    FlightsStepperInfoScreenKt.FlightsInfoSiteContent(modifierM15206a, navController, flightsInfoSiteViewModel, c24064h, dialogStateProvider, detailsAndFaresViewModel, flightsLinkLauncher, insurtechQueryDialogViewModel, C76975c.m241308e(1118936285, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.FlightsInfoSiteRootComponent.3.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a3, int i18) {
                            if ((i18 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(1118936285, i18, -1, "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.FlightsInfoSiteRootComponent.<anonymous>.<anonymous> (FlightsInfoSiteFragment.kt:235)");
                            }
                            FlightsInfoSiteFragment flightsInfoSiteFragment2 = flightsInfoSiteFragment;
                            flightsInfoSiteFragment2.HandleBackPress(flightsInfoSiteFragment2.getNavHostFragment().findNavController(flightsInfoSiteFragment), interfaceC3048a3, 0);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), viewModelFactory, interfaceC3048a2, (C24064h.f84918e << 9) | 100663296 | (C59779a.f237485f << 21), 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 24966, 12582912, 131048);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            FlightsInfoSiteActions(c2831w2M11213g.getSnackbarHostState(), interfaceC3048aMo12172C, (i15 << 3) & 112);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.flightsInfoSite.presentation.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsInfoSiteFragment.FlightsInfoSiteRootComponent$lambda$7(this.f51943d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final FlightsDialogStateProvider getDialogStateProvider() {
        FlightsDialogStateProvider flightsDialogStateProvider = this.dialogStateProvider;
        if (flightsDialogStateProvider != null) {
            return flightsDialogStateProvider;
        }
        Intrinsics.m123828w("dialogStateProvider");
        return null;
    }

    @NotNull
    public final InterfaceC24057e1 getFlightsLinkLauncher() {
        InterfaceC24057e1 interfaceC24057e1 = this.flightsLinkLauncher;
        if (interfaceC24057e1 != null) {
            return interfaceC24057e1;
        }
        Intrinsics.m123828w("flightsLinkLauncher");
        return null;
    }

    @NotNull
    public final FlightsNavigationSourceProviderFactory getFlightsNavigationSourceProviderFactory() {
        FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory = this.flightsNavigationSourceProviderFactory;
        if (flightsNavigationSourceProviderFactory != null) {
            return flightsNavigationSourceProviderFactory;
        }
        Intrinsics.m123828w("flightsNavigationSourceProviderFactory");
        return null;
    }

    @NotNull
    public final FlightsSharedViewModel getFlightsSharedViewModel() {
        FlightsSharedViewModel flightsSharedViewModel = this.flightsSharedViewModel;
        if (flightsSharedViewModel != null) {
            return flightsSharedViewModel;
        }
        Intrinsics.m123828w("flightsSharedViewModel");
        return null;
    }

    @NotNull
    public final NewGrowthViewModel getGrowthViewModel() {
        NewGrowthViewModel newGrowthViewModel = this.growthViewModel;
        if (newGrowthViewModel != null) {
            return newGrowthViewModel;
        }
        Intrinsics.m123828w("growthViewModel");
        return null;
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
    public final FlightViewModelFactory getViewModelFactory() {
        FlightViewModelFactory flightViewModelFactory = this.viewModelFactory;
        if (flightViewModelFactory != null) {
            return flightViewModelFactory;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        FlightsNavigationSource flightsNavSourceProvider = getFlightsNavigationSourceProviderFactory().getFlightsNavSourceProvider(context);
        this.flightsNavigationSource = flightsNavSourceProvider;
        FlightsNavigationSource flightsNavigationSource = null;
        if (flightsNavSourceProvider == null) {
            Intrinsics.m123828w("flightsNavigationSource");
            flightsNavSourceProvider = null;
        }
        flightsNavSourceProvider.setFragmentArguments(getArguments());
        DetailsAndFaresRateDetailsVM detailsAndFaresViewModel = getDetailsAndFaresViewModel();
        FlightsNavigationSource flightsNavigationSource2 = this.flightsNavigationSource;
        if (flightsNavigationSource2 == null) {
            Intrinsics.m123828w("flightsNavigationSource");
        } else {
            flightsNavigationSource = flightsNavigationSource2;
        }
        detailsAndFaresViewModel.setNavigationSource(flightsNavigationSource);
    }

    public final void onBackPressInvoked(@NotNull C33721b0 navHostController, @NotNull C33747p navController) {
        String str;
        Intrinsics.checkNotNullParameter(navHostController, "navHostController");
        Intrinsics.checkNotNullParameter(navController, "navController");
        if (!navHostController.m100283f0()) {
            navController.m100281d0();
        }
        C33752u c33752uM100252C = navHostController.m100252C();
        if (c33752uM100252C != null && (str = c33752uM100252C.getCom.google.android.libraries.places.api.model.PlaceTypes.ROUTE java.lang.String()) != null) {
            getFlightsInfoSiteViewModel().changeCurrentStep(getFlightsInfoSiteViewModel().getCurrentFlightsStep(str));
            getFlightsInfoSiteViewModel().manageViewState(AbstractC81561a.c.f337145a);
        }
        getFlightsInfoSiteViewModel().manageViewState(new AbstractC81561a.TogglePriceSummaryVisibility(true));
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getFlightsInfoSiteViewModel().initializeDataInputs(getFlightsSharedViewModel().getFlightsRateDetailsFragmentDataHandler(), getFlightsSharedViewModel().getSearchHandler(), getFlightsSharedViewModel().getTripType());
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(Codes.SEARCH_PARAMS) : null;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString(Codes.RATE_DETAIL_META_PARAMS) : null;
        Bundle arguments3 = getArguments();
        String string3 = arguments3 != null ? arguments3.getString(Codes.SEARCH_META_PARAMS) : null;
        if (string3 != null) {
            getFlightsInfoSiteViewModel().setSearchParams(string, string2, string3);
        } else {
            getFlightsInfoSiteViewModel().updateDeeplinkState(true);
            callFlightsInfoSiteCall();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        observeFlightsInfoSiteState();
    }

    public final void setDialogStateProvider(@NotNull FlightsDialogStateProvider flightsDialogStateProvider) {
        Intrinsics.checkNotNullParameter(flightsDialogStateProvider, "<set-?>");
        this.dialogStateProvider = flightsDialogStateProvider;
    }

    public final void setFlightsLinkLauncher(@NotNull InterfaceC24057e1 interfaceC24057e1) {
        Intrinsics.checkNotNullParameter(interfaceC24057e1, "<set-?>");
        this.flightsLinkLauncher = interfaceC24057e1;
    }

    public final void setFlightsNavigationSourceProviderFactory(@NotNull FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory) {
        Intrinsics.checkNotNullParameter(flightsNavigationSourceProviderFactory, "<set-?>");
        this.flightsNavigationSourceProviderFactory = flightsNavigationSourceProviderFactory;
    }

    public final void setFlightsSharedViewModel(@NotNull FlightsSharedViewModel flightsSharedViewModel) {
        Intrinsics.checkNotNullParameter(flightsSharedViewModel, "<set-?>");
        this.flightsSharedViewModel = flightsSharedViewModel;
    }

    public final void setGrowthViewModel(@NotNull NewGrowthViewModel newGrowthViewModel) {
        Intrinsics.checkNotNullParameter(newGrowthViewModel, "<set-?>");
        this.growthViewModel = newGrowthViewModel;
    }

    public final void setNavController(@NotNull C33721b0 c33721b0) {
        Intrinsics.checkNotNullParameter(c33721b0, "<set-?>");
        this.navController = c33721b0;
    }

    public final void setNavHostFragment(@NotNull NavHost navHost) {
        Intrinsics.checkNotNullParameter(navHost, "<set-?>");
        this.navHostFragment = navHost;
    }

    public final void setViewModelFactory(@NotNull FlightViewModelFactory flightViewModelFactory) {
        Intrinsics.checkNotNullParameter(flightViewModelFactory, "<set-?>");
        this.viewModelFactory = flightViewModelFactory;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public ComposeView onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return C59462a.m185969a(this, C76975c.m241306c(820830062, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.onCreateView.1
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
                    C3049b.m12472S(820830062, i14, -1, "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment.onCreateView.<anonymous> (FlightsInfoSiteFragment.kt:140)");
                }
                C10637Ui.setFullScreen(FlightsInfoSiteFragment.this.getContext(), false);
                FlightsInfoSiteFragment.this.setNavController(C36208j.m108295e(new AbstractC33737j0[0], interfaceC3048a, 0));
                FlightsInfoSiteFragment.this.DeeplinkStateHandler(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }
}
