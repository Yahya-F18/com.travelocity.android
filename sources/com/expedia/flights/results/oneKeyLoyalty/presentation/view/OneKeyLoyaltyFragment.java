package com.expedia.flights.results.oneKeyLoyalty.presentation.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.androidcommon.signin.AccountTab;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.flights.results.oneKeyLoyalty.presentation.viewmodel.OneKeyLoyaltyViewModel;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.flights.shared.navigation.FlightsNavigationSourceProviderFactory;
import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import hz2.C33416e;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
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
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p92.C59779a;

/* compiled from: OneKeyLoyaltyFragment.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 J2\u00020\u0001:\u0001JB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00042\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001b\u00107\u001a\u0002028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R(\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b9\u0010:\u0012\u0004\b?\u0010\u0003\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020@8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bA\u00104\u001a\u0004\bB\u0010CR!\u0010F\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00190E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I¨\u0006K"}, m122960d2 = {"Lcom/expedia/flights/results/oneKeyLoyalty/presentation/view/OneKeyLoyaltyFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "handleInsurtechPrDP", "handleSignIn", "handleSignUp", "", "link", "handlePrDP", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/expedia/flights/results/oneKeyLoyalty/presentation/view/UiState;", "state", "handleEvent", "(Lcom/expedia/flights/results/oneKeyLoyalty/presentation/view/UiState;)V", "Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "viewModelFactory", "Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "getViewModelFactory", "()Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "setViewModelFactory", "(Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;)V", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "getSignInLauncher", "()Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "setSignInLauncher", "(Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "flightsNavigationSourceProviderFactory", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "getFlightsNavigationSourceProviderFactory", "()Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "setFlightsNavigationSourceProviderFactory", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;)V", "Lp92/a;", "insurtechQueryDialogViewModel$delegate", "Lkotlin/Lazy;", "getInsurtechQueryDialogViewModel", "()Lp92/a;", "insurtechQueryDialogViewModel", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navigationSource", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "getNavigationSource", "()Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "setNavigationSource", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;)V", "getNavigationSource$annotations", "Lcom/expedia/flights/results/oneKeyLoyalty/presentation/viewmodel/OneKeyLoyaltyViewModel;", "viewModel$delegate", "getViewModel", "()Lcom/expedia/flights/results/oneKeyLoyalty/presentation/viewmodel/OneKeyLoyaltyViewModel;", "viewModel", "Ln0/i1;", "uiState", "Ln0/i1;", "getUiState", "()Ln0/i1;", "Companion", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class OneKeyLoyaltyFragment extends Fragment {

    @NotNull
    public static final String CREATE_ACCOUNT = "CREATE_ACCOUNT";

    @NotNull
    public static final String DEFAULT = "DEFAULT";

    @NotNull
    public static final String INSURTECH_PRICE_DROP_PROTECTION_INFO = "INSURTECH_PRICE_DROP_PROTECTION_INFO";

    @NotNull
    public static final String PRICE_DROP_PROTECTION_INFO = "PRICE_DROP_PROTECTION_INFO";

    @NotNull
    public static final String SIGN_IN = "SIGN_IN";

    @NotNull
    public static final String TAG = "OneKeyFragment";
    public FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory;

    /* renamed from: insurtechQueryDialogViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy insurtechQueryDialogViewModel;
    public FlightsNavigationSource navigationSource;
    public SignInLauncher signInLauncher;

    @NotNull
    private final InterfaceC53449i1<UiState<?>> uiState;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public FlightViewModelFactory viewModelFactory;
    public static final int $stable = 8;

    public OneKeyLoyaltyFragment() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC4101i1 invoke() {
                return (InterfaceC4101i1) function0.invoke();
            }
        });
        final Function0 function02 = null;
        this.insurtechQueryDialogViewModel = C4030r0.m18440b(this, Reflection.m123839c(C59779a.class), new Function0<C4098h1>() { // from class: com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return C4030r0.m18441c(lazyM122955a).getViewModelStore();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function03 = function02;
                if (function03 != null && (abstractC78835a = (AbstractC78835a) function03.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                return interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b;
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                C4095g1.c defaultViewModelProviderFactory;
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                return (interfaceC4121o == null || (defaultViewModelProviderFactory = interfaceC4121o.getDefaultViewModelProviderFactory()) == null) ? this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        this.viewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.oneKeyLoyalty.presentation.view.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OneKeyLoyaltyFragment.viewModel_delegate$lambda$0(this.f52194d);
            }
        });
        this.uiState = C53513x2.m167685f(new UiState(DEFAULT, null, 2, null), null, 2, null);
    }

    private final void handleInsurtechPrDP() {
        getInsurtechQueryDialogViewModel().m186884q3();
    }

    private final void handlePrDP(String link) {
        getNavigationSource().navigateToPriceDropProtectionTermsFromFlightResults(link);
    }

    private final void handleSignIn() {
        SignInLauncher signInLauncher = getSignInLauncher();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        signInLauncher.goToSignIn(contextRequireContext, new SignInOptions(false, false, null, false, null, null, 54, null));
    }

    private final void handleSignUp() {
        SignInLauncher signInLauncher = getSignInLauncher();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        signInLauncher.goToSignIn(contextRequireContext, new SignInOptions(false, false, AccountTab.CREATE_ACCOUNT, false, null, null, 50, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OneKeyLoyaltyViewModel viewModel_delegate$lambda$0(OneKeyLoyaltyFragment oneKeyLoyaltyFragment) {
        Fragment fragmentRequireParentFragment = oneKeyLoyaltyFragment.requireParentFragment();
        Intrinsics.checkNotNullExpressionValue(fragmentRequireParentFragment, "requireParentFragment(...)");
        return (OneKeyLoyaltyViewModel) new C4095g1(fragmentRequireParentFragment, oneKeyLoyaltyFragment.getViewModelFactory()).m18687a(OneKeyLoyaltyViewModel.class);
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
    public final C59779a getInsurtechQueryDialogViewModel() {
        return (C59779a) this.insurtechQueryDialogViewModel.getValue();
    }

    @NotNull
    public final FlightsNavigationSource getNavigationSource() {
        FlightsNavigationSource flightsNavigationSource = this.navigationSource;
        if (flightsNavigationSource != null) {
            return flightsNavigationSource;
        }
        Intrinsics.m123828w("navigationSource");
        return null;
    }

    @NotNull
    public final SignInLauncher getSignInLauncher() {
        SignInLauncher signInLauncher = this.signInLauncher;
        if (signInLauncher != null) {
            return signInLauncher;
        }
        Intrinsics.m123828w("signInLauncher");
        return null;
    }

    @NotNull
    public final InterfaceC53449i1<UiState<?>> getUiState() {
        return this.uiState;
    }

    @NotNull
    public final OneKeyLoyaltyViewModel getViewModel() {
        return (OneKeyLoyaltyViewModel) this.viewModel.getValue();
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

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public final void handleEvent(@NotNull UiState<?> state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.uiState.setValue(state);
        String key = state.getKey();
        switch (key.hashCode()) {
            case -1488690457:
                if (key.equals(SIGN_IN)) {
                    handleSignIn();
                    break;
                }
                break;
            case -557247910:
                if (key.equals(PRICE_DROP_PROTECTION_INFO)) {
                    Object data = this.uiState.getValue().getData();
                    Intrinsics.m123813h(data, "null cannot be cast to non-null type kotlin.String");
                    handlePrDP((String) data);
                    break;
                }
                break;
            case -206531126:
                if (key.equals(CREATE_ACCOUNT)) {
                    handleSignUp();
                    break;
                }
                break;
            case 1861294424:
                if (key.equals(INSURTECH_PRICE_DROP_PROTECTION_INFO)) {
                    handleInsurtechPrDP();
                    break;
                }
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        setNavigationSource(getFlightsNavigationSourceProviderFactory().getFlightsNavSourceProvider(context));
        getNavigationSource().setFragmentArguments(getArguments());
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(C76975c.m241306c(468939078, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment$onCreateView$1$1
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
                    C3049b.m12472S(468939078, i14, -1, "com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment.onCreateView.<anonymous>.<anonymous> (OneKeyLoyaltyFragment.kt:61)");
                }
                final OneKeyLoyaltyFragment oneKeyLoyaltyFragment = this.this$0;
                kotlin.Function0.m31514c(C76975c.m241308e(790650097, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment$onCreateView$1$1.1

                    /* compiled from: OneKeyLoyaltyFragment.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment$onCreateView$1$1$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ OneKeyLoyaltyFragment this$0;

                        public AnonymousClass1(OneKeyLoyaltyFragment oneKeyLoyaltyFragment) {
                            this.this$0 = oneKeyLoyaltyFragment;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(OneKeyLoyaltyFragment oneKeyLoyaltyFragment, UiState uiEvent) {
                            Intrinsics.checkNotNullParameter(uiEvent, "uiEvent");
                            oneKeyLoyaltyFragment.handleEvent(uiEvent);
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
                                C3049b.m12472S(1450800281, i14, -1, "com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OneKeyLoyaltyFragment.kt:63)");
                            }
                            OneKeyLoyaltyViewModel viewModel = this.this$0.getViewModel();
                            interfaceC3048a.mo12271u(148321636);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                            final OneKeyLoyaltyFragment oneKeyLoyaltyFragment = this.this$0;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0043: CONSTRUCTOR (r2v1 'objMo12199O' java.lang.Object) = 
                                      (r1v1 'oneKeyLoyaltyFragment' com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment A[DONT_INLINE])
                                     A[MD:(com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment):void (m)] (LINE:7) call: com.expedia.flights.results.oneKeyLoyalty.presentation.view.e.<init>(com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment):void type: CONSTRUCTOR in method: com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment.onCreateView.1.1.1.1.invoke(androidx.compose.runtime.a, int):void, file: classes5.dex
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
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.flights.results.oneKeyLoyalty.presentation.view.e, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 25 more
                                    */
                                /*
                                    this = this;
                                    r0 = r11 & 3
                                    r1 = 2
                                    if (r0 != r1) goto L10
                                    boolean r0 = r10.mo12229d()
                                    if (r0 != 0) goto Lc
                                    goto L10
                                Lc:
                                    r10.mo12256p()
                                    return
                                L10:
                                    boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                                    if (r0 == 0) goto L1f
                                    r0 = -1
                                    java.lang.String r1 = "com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OneKeyLoyaltyFragment.kt:63)"
                                    r2 = 1450800281(0x56797499, float:6.8569795E13)
                                    androidx.compose.runtime.C3049b.m12472S(r2, r11, r0, r1)
                                L1f:
                                    com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment r11 = r9.this$0
                                    com.expedia.flights.results.oneKeyLoyalty.presentation.viewmodel.OneKeyLoyaltyViewModel r11 = r11.getViewModel()
                                    r0 = 148321636(0x8d73564, float:1.2952394E-33)
                                    r10.mo12271u(r0)
                                    com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment r0 = r9.this$0
                                    boolean r0 = r10.mo12203Q(r0)
                                    com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment r1 = r9.this$0
                                    java.lang.Object r2 = r10.mo12199O()
                                    if (r0 != 0) goto L41
                                    androidx.compose.runtime.a$a r0 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                    java.lang.Object r0 = r0.m12453a()
                                    if (r2 != r0) goto L49
                                L41:
                                    com.expedia.flights.results.oneKeyLoyalty.presentation.view.e r2 = new com.expedia.flights.results.oneKeyLoyalty.presentation.view.e
                                    r2.<init>(r1)
                                    r10.mo12187I(r2)
                                L49:
                                    kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
                                    r10.mo12262r()
                                    r0 = 0
                                    com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyCardKt.OneKeyLoyaltyCard(r11, r2, r10, r0)
                                    com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment r11 = r9.this$0
                                    com.expedia.flights.results.oneKeyLoyalty.presentation.viewmodel.OneKeyLoyaltyViewModel r11 = r11.getViewModel()
                                    java.lang.String r0 = r11.getDialogId()
                                    if (r0 != 0) goto L5f
                                    goto L76
                                L5f:
                                    com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment r9 = r9.this$0
                                    wz2.a r3 = wz2.EnumC81214a.f335355e
                                    uz2.f r4 = uz2.EnumC76865f.f311915g
                                    p92.a r5 = r9.getInsurtechQueryDialogViewModel()
                                    int r9 = p92.C59779a.f237485f
                                    int r9 = r9 << 15
                                    r7 = r9 | 27648(0x6c00, float:3.8743E-41)
                                    r8 = 6
                                    r1 = 0
                                    r2 = 0
                                    r6 = r10
                                    m92.C46434d0.m146245f(r0, r1, r2, r3, r4, r5, r6, r7, r8)
                                L76:
                                    boolean r9 = androidx.compose.runtime.C3049b.m12463J()
                                    if (r9 == 0) goto L7f
                                    androidx.compose.runtime.C3049b.m12471R()
                                L7f:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment$onCreateView$1$1.C149311.AnonymousClass1.invoke(androidx.compose.runtime.a, int):void");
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
                                C3049b.m12472S(790650097, i15, -1, "com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (OneKeyLoyaltyFragment.kt:62)");
                            }
                            C33416e.f126056a.m99020b(C76975c.m241308e(1450800281, true, new AnonymousClass1(oneKeyLoyaltyFragment), interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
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

        public final void setFlightsNavigationSourceProviderFactory(@NotNull FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory) {
            Intrinsics.checkNotNullParameter(flightsNavigationSourceProviderFactory, "<set-?>");
            this.flightsNavigationSourceProviderFactory = flightsNavigationSourceProviderFactory;
        }

        public final void setNavigationSource(@NotNull FlightsNavigationSource flightsNavigationSource) {
            Intrinsics.checkNotNullParameter(flightsNavigationSource, "<set-?>");
            this.navigationSource = flightsNavigationSource;
        }

        public final void setSignInLauncher(@NotNull SignInLauncher signInLauncher) {
            Intrinsics.checkNotNullParameter(signInLauncher, "<set-?>");
            this.signInLauncher = signInLauncher;
        }

        public final void setViewModelFactory(@NotNull FlightViewModelFactory flightViewModelFactory) {
            Intrinsics.checkNotNullParameter(flightViewModelFactory, "<set-?>");
            this.viewModelFactory = flightViewModelFactory;
        }

        public static /* synthetic */ void getNavigationSource$annotations() {
        }
    }
