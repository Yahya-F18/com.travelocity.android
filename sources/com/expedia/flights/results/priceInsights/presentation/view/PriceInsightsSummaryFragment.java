package com.expedia.flights.results.priceInsights.presentation.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC4126q;
import androidx.view.C4095g1;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import androidx.view.InterfaceC4149x;
import aw3.C5608k;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.flights.results.common.presentation.tracking.FlightsTrackingHelper;
import com.expedia.flights.results.priceInsights.presentation.viewmodel.PriceInsightsToggleViewModelImpl;
import com.expedia.flights.results.priceInsights.presentation.viewmodel.PriceInsightsViewModel;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import du3.C23268a;
import hz2.C33416e;
import java.util.Map;
import kotlin.Function0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.PriceInsightsSearchContextInput;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import rz2.C66903q;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PriceInsightsSummaryFragment.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J&\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u001a\u0010(\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020#2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010*\u001a\u00020\u001fH\u0002J\b\u0010+\u001a\u00020\u001fH\u0007R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000¨\u0006-"}, m122960d2 = {"Lcom/expedia/flights/results/priceInsights/presentation/view/PriceInsightsSummaryFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "viewModelFactory", "Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "getViewModelFactory", "()Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "setViewModelFactory", "(Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;)V", "flightsSharedViewModel", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "getFlightsSharedViewModel", "()Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "setFlightsSharedViewModel", "(Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;)V", "signInLauncher", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "getSignInLauncher", "()Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "setSignInLauncher", "(Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;)V", "viewModel", "Lcom/expedia/flights/results/priceInsights/presentation/viewmodel/PriceInsightsViewModel;", "getViewModel", "()Lcom/expedia/flights/results/priceInsights/presentation/viewmodel/PriceInsightsViewModel;", "setViewModel", "(Lcom/expedia/flights/results/priceInsights/presentation/viewmodel/PriceInsightsViewModel;)V", "toggleViewModel", "Lcom/expedia/flights/results/priceInsights/presentation/viewmodel/PriceInsightsToggleViewModelImpl;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "collectSubscriptionEvent", "handleSignIn", "Companion", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PriceInsightsSummaryFragment extends Fragment {

    @NotNull
    public static final String TAG = "PriceInsightsSummaryFragment";
    public FlightsSharedViewModel flightsSharedViewModel;
    public SignInLauncher signInLauncher;
    private PriceInsightsToggleViewModelImpl toggleViewModel;
    public PriceInsightsViewModel viewModel;
    public FlightViewModelFactory viewModelFactory;
    public static final int $stable = 8;

    /* compiled from: PriceInsightsSummaryFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment$collectSubscriptionEvent$1", m123675f = "PriceInsightsSummaryFragment.kt", m123676l = {93}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment$collectSubscriptionEvent$1 */
    public static final class C149421 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: PriceInsightsSummaryFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment$collectSubscriptionEvent$1$1", m123675f = "PriceInsightsSummaryFragment.kt", m123676l = {94}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment$collectSubscriptionEvent$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ PriceInsightsSummaryFragment this$0;

            /* compiled from: PriceInsightsSummaryFragment.kt */
            @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H\n"}, m122960d2 = {"<anonymous>", "", "extension", "", "", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment$collectSubscriptionEvent$1$1$1", m123675f = "PriceInsightsSummaryFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment$collectSubscriptionEvent$1$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C894771 extends SuspendLambda implements Function2<Map<String, ? extends Object>, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ PriceInsightsSummaryFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C894771(PriceInsightsSummaryFragment priceInsightsSummaryFragment, Continuation<? super C894771> continuation) {
                    super(2, continuation);
                    this.this$0 = priceInsightsSummaryFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C894771 c894771 = new C894771(this.this$0, continuation);
                    c894771.L$0 = obj;
                    return c894771;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    this.this$0.getViewModel().updateExtensions((Map) this.L$0);
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Map<String, ? extends Object> map, Continuation<? super Unit> continuation) {
                    return ((C894771) create(map, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PriceInsightsSummaryFragment priceInsightsSummaryFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = priceInsightsSummaryFragment;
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
                    PriceInsightsToggleViewModelImpl priceInsightsToggleViewModelImpl = this.this$0.toggleViewModel;
                    if (priceInsightsToggleViewModelImpl == null) {
                        Intrinsics.m123828w("toggleViewModel");
                        priceInsightsToggleViewModelImpl = null;
                    }
                    InterfaceC5625s0<Map<String, Object>> extensions = priceInsightsToggleViewModelImpl.getExtensions();
                    C894771 c894771 = new C894771(this.this$0, null);
                    this.label = 1;
                    if (C5608k.m25696k(extensions, c894771, this) == objM68194g) {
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
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C149421(Continuation<? super C149421> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PriceInsightsSummaryFragment.this.new C149421(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = PriceInsightsSummaryFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(PriceInsightsSummaryFragment.this, null);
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
            return ((C149421) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    private final void collectSubscriptionEvent() {
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C149421(null), 3, null);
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
    public final SignInLauncher getSignInLauncher() {
        SignInLauncher signInLauncher = this.signInLauncher;
        if (signInLauncher != null) {
            return signInLauncher;
        }
        Intrinsics.m123828w("signInLauncher");
        return null;
    }

    @NotNull
    public final PriceInsightsViewModel getViewModel() {
        PriceInsightsViewModel priceInsightsViewModel = this.viewModel;
        if (priceInsightsViewModel != null) {
            return priceInsightsViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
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

    public final void handleSignIn() {
        SignInLauncher signInLauncher = getSignInLauncher();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        signInLauncher.goToSignIn(contextRequireContext, new SignInOptions(false, false, null, false, null, null, 54, null));
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Fragment fragmentRequireParentFragment = requireParentFragment();
        Intrinsics.checkNotNullExpressionValue(fragmentRequireParentFragment, "requireParentFragment(...)");
        setViewModel((PriceInsightsViewModel) new C4095g1(fragmentRequireParentFragment, getViewModelFactory()).m18687a(PriceInsightsViewModel.class));
        Fragment fragmentRequireParentFragment2 = requireParentFragment();
        Intrinsics.checkNotNullExpressionValue(fragmentRequireParentFragment2, "requireParentFragment(...)");
        this.toggleViewModel = (PriceInsightsToggleViewModelImpl) new C4095g1(fragmentRequireParentFragment2, getViewModelFactory()).m18687a(PriceInsightsToggleViewModelImpl.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        composeView.setContent(C76975c.m241306c(-377477045, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment$onCreateView$1$1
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
                    C3049b.m12472S(-377477045, i14, -1, "com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment.onCreateView.<anonymous>.<anonymous> (PriceInsightsSummaryFragment.kt:63)");
                }
                C33416e c33416e = C33416e.f126056a;
                final PriceInsightsSummaryFragment priceInsightsSummaryFragment = this.this$0;
                c33416e.m99020b(C76975c.m241308e(191745011, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment$onCreateView$1$1.1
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
                            C3049b.m12472S(191745011, i15, -1, "com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (PriceInsightsSummaryFragment.kt:64)");
                        }
                        FlightsTrackingHelper flightsTrackingHelper = priceInsightsSummaryFragment.getViewModel().getFlightsTrackingHelper();
                        final PriceInsightsSummaryFragment priceInsightsSummaryFragment2 = priceInsightsSummaryFragment;
                        C66903q.m209707F(flightsTrackingHelper, C76975c.m241308e(-548726137, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment.onCreateView.1.1.1.1

                            /* compiled from: PriceInsightsSummaryFragment.kt */
                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @SourceDebugExtension
                            /* renamed from: com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment$onCreateView$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                            public static final class C894781 implements Function2<InterfaceC3048a, Integer, Unit> {
                                final /* synthetic */ PriceInsightsSummaryFragment this$0;

                                public C894781(PriceInsightsSummaryFragment priceInsightsSummaryFragment) {
                                    this.this$0 = priceInsightsSummaryFragment;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(PriceInsightsSummaryFragment priceInsightsSummaryFragment) {
                                    priceInsightsSummaryFragment.handleSignIn();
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
                                        C3049b.m12472S(1714115644, i14, -1, "com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PriceInsightsSummaryFragment.kt:66)");
                                    }
                                    PriceInsightsSearchContextInput priceInsightsSearchContextInput = new PriceInsightsSearchContextInput(null, this.this$0.getViewModel().getFlightSearchCriteria(), null, 5, null);
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    ContextInput priceInsightsContextInput = this.this$0.getViewModel().getPriceInsightsContextInput();
                                    PriceInsightsToggleViewModelImpl priceInsightsToggleViewModelImpl = this.this$0.toggleViewModel;
                                    if (priceInsightsToggleViewModelImpl == null) {
                                        Intrinsics.m123828w("toggleViewModel");
                                        priceInsightsToggleViewModelImpl = null;
                                    }
                                    PriceInsightsToggleViewModelImpl priceInsightsToggleViewModelImpl2 = priceInsightsToggleViewModelImpl;
                                    boolean zIsFSROptimisedPriceInsightsEnabled = this.this$0.getViewModel().isFSROptimisedPriceInsightsEnabled();
                                    interfaceC3048a.mo12271u(1423005796);
                                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                                    final PriceInsightsSummaryFragment priceInsightsSummaryFragment = this.this$0;
                                    Object objMo12199O = interfaceC3048a.mo12199O();
                                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O = 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0076: CONSTRUCTOR (r0v3 'objMo12199O' java.lang.Object) = 
                                              (r12v1 'priceInsightsSummaryFragment' com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment A[DONT_INLINE])
                                             A[MD:(com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment):void (m)] (LINE:15) call: com.expedia.flights.results.priceInsights.presentation.view.a.<init>(com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment):void type: CONSTRUCTOR in method: com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment.onCreateView.1.1.1.1.1.invoke(androidx.compose.runtime.a, int):void, file: classes5.dex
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
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.flights.results.priceInsights.presentation.view.a, state: NOT_LOADED
                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                            	... 25 more
                                            */
                                        /*
                                            this = this;
                                            r0 = r14 & 3
                                            r1 = 2
                                            if (r0 != r1) goto L10
                                            boolean r0 = r13.mo12229d()
                                            if (r0 != 0) goto Lc
                                            goto L10
                                        Lc:
                                            r13.mo12256p()
                                            return
                                        L10:
                                            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                                            if (r0 == 0) goto L1f
                                            r0 = -1
                                            java.lang.String r1 = "com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PriceInsightsSummaryFragment.kt:66)"
                                            r2 = 1714115644(0x662b543c, float:2.0226963E23)
                                            androidx.compose.runtime.C3049b.m12472S(r2, r14, r0, r1)
                                        L1f:
                                            md0.eu2 r3 = new md0.eu2
                                            com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment r14 = r12.this$0
                                            com.expedia.flights.results.priceInsights.presentation.viewmodel.PriceInsightsViewModel r14 = r14.getViewModel()
                                            ma.w0 r5 = r14.getFlightSearchCriteria()
                                            r7 = 5
                                            r8 = 0
                                            r4 = 0
                                            r6 = 0
                                            r3.<init>(r4, r5, r6, r7, r8)
                                            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.p019ui.Modifier.INSTANCE
                                            com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment r14 = r12.this$0
                                            com.expedia.flights.results.priceInsights.presentation.viewmodel.PriceInsightsViewModel r14 = r14.getViewModel()
                                            md0.u40 r5 = r14.getPriceInsightsContextInput()
                                            com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment r14 = r12.this$0
                                            com.expedia.flights.results.priceInsights.presentation.viewmodel.PriceInsightsToggleViewModelImpl r14 = com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment.access$getToggleViewModel$p(r14)
                                            if (r14 != 0) goto L4d
                                            java.lang.String r14 = "toggleViewModel"
                                            kotlin.jvm.internal.Intrinsics.m123828w(r14)
                                            r14 = 0
                                        L4d:
                                            r6 = r14
                                            com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment r14 = r12.this$0
                                            com.expedia.flights.results.priceInsights.presentation.viewmodel.PriceInsightsViewModel r14 = r14.getViewModel()
                                            boolean r7 = r14.isFSROptimisedPriceInsightsEnabled()
                                            r14 = 1423005796(0x54d15864, float:7.1930489E12)
                                            r13.mo12271u(r14)
                                            com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment r14 = r12.this$0
                                            boolean r14 = r13.mo12203Q(r14)
                                            com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment r12 = r12.this$0
                                            java.lang.Object r0 = r13.mo12199O()
                                            if (r14 != 0) goto L74
                                            androidx.compose.runtime.a$a r14 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                            java.lang.Object r14 = r14.m12453a()
                                            if (r0 != r14) goto L7c
                                        L74:
                                            com.expedia.flights.results.priceInsights.presentation.view.a r0 = new com.expedia.flights.results.priceInsights.presentation.view.a
                                            r0.<init>(r12)
                                            r13.mo12187I(r0)
                                        L7c:
                                            r8 = r0
                                            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
                                            r13.mo12262r()
                                            r10 = 48
                                            r11 = 0
                                            r9 = r13
                                            kl2.C40822z.m122501c(r3, r4, r5, r6, r7, r8, r9, r10, r11)
                                            boolean r12 = androidx.compose.runtime.C3049b.m12463J()
                                            if (r12 == 0) goto L92
                                            androidx.compose.runtime.C3049b.m12471R()
                                        L92:
                                            return
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment$onCreateView$1$1.C149431.AnonymousClass1.C894781.invoke(androidx.compose.runtime.a, int):void");
                                    }
                                }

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
                                        C3049b.m12472S(-548726137, i16, -1, "com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PriceInsightsSummaryFragment.kt:65)");
                                    }
                                    Function0.m31514c(C76975c.m241308e(1714115644, true, new C894781(priceInsightsSummaryFragment2), interfaceC3048a3, 54), interfaceC3048a3, 6);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a2, 54), interfaceC3048a2, 48);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
            return composeView;
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            collectSubscriptionEvent();
        }

        public final void setFlightsSharedViewModel(@NotNull FlightsSharedViewModel flightsSharedViewModel) {
            Intrinsics.checkNotNullParameter(flightsSharedViewModel, "<set-?>");
            this.flightsSharedViewModel = flightsSharedViewModel;
        }

        public final void setSignInLauncher(@NotNull SignInLauncher signInLauncher) {
            Intrinsics.checkNotNullParameter(signInLauncher, "<set-?>");
            this.signInLauncher = signInLauncher;
        }

        public final void setViewModel(@NotNull PriceInsightsViewModel priceInsightsViewModel) {
            Intrinsics.checkNotNullParameter(priceInsightsViewModel, "<set-?>");
            this.viewModel = priceInsightsViewModel;
        }

        public final void setViewModelFactory(@NotNull FlightViewModelFactory flightViewModelFactory) {
            Intrinsics.checkNotNullParameter(flightViewModelFactory, "<set-?>");
            this.viewModelFactory = flightViewModelFactory;
        }
    }
