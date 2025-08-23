package com.expedia.bookings.sdui;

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
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC4088e0;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4106k0;
import androidx.view.InterfaceC4121o;
import androidx.view.InterfaceC4149x;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.extensions.FragmentExtensionsKt;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.sdui.navigation.TripsRouter;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.trips.common.navigation.TripsNavigationActionExtensionsKt;
import com.expedia.trips.duetSurvey.TripsQualtricsSurveyImpl;
import hz2.C33416e;
import java.util.List;
import kotlin.C33736j;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C53482q;
import kotlin.C53504v1;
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
import kotlin.reflect.KFunction;
import mv2.C53250e;
import org.jetbrains.annotations.NotNull;
import p373k7.C38792d;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import sw3.AbstractC70099b;
import tv2.C74268v;
import vj0.InterfaceC77835d;
import wt2.InterfaceC80868c;

/* compiled from: TripsItineraryFragment.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u0003J-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u0003R(\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001b\u0010\b\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010,\u001a\u0004\b8\u00109R!\u0010?\u001a\b\u0012\u0004\u0012\u00020;0:8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b<\u0010,\u001a\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010,\u001a\u0004\bB\u0010CR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010T\u001a\u00020S8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010Y¨\u0006Z"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsItineraryFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "isInModalActivity", "()Z", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "action", "animateTransition", "", "navigate", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;Z)V", "onBackClickAction", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/trips/duetSurvey/TripsQualtricsSurveyImpl;", "tripsQualtricsSurveyImpl", "Lcom/expedia/trips/duetSurvey/TripsQualtricsSurveyImpl;", "getTripsQualtricsSurveyImpl", "()Lcom/expedia/trips/duetSurvey/TripsQualtricsSurveyImpl;", "setTripsQualtricsSurveyImpl", "(Lcom/expedia/trips/duetSurvey/TripsQualtricsSurveyImpl;)V", "Lcom/expedia/bookings/sdui/TripsItineraryFragmentViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/bookings/sdui/TripsItineraryFragmentViewModel;", "viewModel", "Lcom/expedia/bookings/sdui/TripsFragmentArgs;", "args$delegate", "Li7/j;", "getArgs", "()Lcom/expedia/bookings/sdui/TripsFragmentArgs;", "args", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction$TripsViewAction;", "action$delegate", "getAction", "()Lcom/expedia/bookings/androidcommon/navigation/TripsAction$TripsViewAction;", "", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "deepLinkStack$delegate", "getDeepLinkStack", "()Ljava/util/List;", "deepLinkStack", "", "tripViewId$delegate", "getTripViewId", "()Ljava/lang/String;", "tripViewId", "Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "router", "Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "getRouter", "()Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "setRouter", "(Lcom/expedia/bookings/sdui/navigation/TripsRouter;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "testEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTestEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTestEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lvj0/d;", "egSignalProvider", "Lvj0/d;", "getEgSignalProvider", "()Lvj0/d;", "setEgSignalProvider", "(Lvj0/d;)V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsItineraryFragment extends Fragment {
    public static final int $stable = 8;

    /* renamed from: action$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy action;

    /* renamed from: args$delegate, reason: from kotlin metadata */
    @NotNull
    private final C33736j args;

    /* renamed from: deepLinkStack$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy deepLinkStack;
    public InterfaceC77835d egSignalProvider;
    public TripsRouter router;
    public TnLEvaluator testEvaluator;

    /* renamed from: tripViewId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tripViewId;
    public TripsQualtricsSurveyImpl tripsQualtricsSurveyImpl;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelFactory;

    public TripsItineraryFragment() {
        super(C9867R.layout.trip_itineary_layout);
        Function0 function0 = new Function0() { // from class: com.expedia.bookings.sdui.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f49048d.getViewModelFactory();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.expedia.bookings.sdui.TripsItineraryFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.bookings.sdui.TripsItineraryFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(TripsItineraryFragmentViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.sdui.TripsItineraryFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                C4098h1 viewModelStore = C4030r0.m18441c(lazyM122955a).getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.sdui.TripsItineraryFragment$special$$inlined$viewModels$default$4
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
                AbstractC78835a defaultViewModelCreationExtras = interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? AbstractC78835a.a.f323498b : defaultViewModelCreationExtras;
            }
        }, function0);
        this.args = new C33736j(Reflection.m123839c(TripsFragmentArgs.class), new Function0<Bundle>() { // from class: com.expedia.bookings.sdui.TripsItineraryFragment$special$$inlined$navArgs$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Bundle invoke() {
                Bundle arguments = this.getArguments();
                if (arguments != null) {
                    return arguments;
                }
                throw new IllegalStateException("Fragment " + this + " has null arguments");
            }
        });
        this.action = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.sdui.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TripsItineraryFragment.action_delegate$lambda$1(this.f49049d);
            }
        });
        this.deepLinkStack = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.sdui.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TripsItineraryFragment.deepLinkStack_delegate$lambda$2(this.f49050d);
            }
        });
        this.tripViewId = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.sdui.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TripsItineraryFragment.tripViewId_delegate$lambda$3(this.f49051d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TripsAction.TripsViewAction action_delegate$lambda$1(TripsItineraryFragment tripsItineraryFragment) {
        AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
        String actionJson = tripsItineraryFragment.getArgs().getActionJson();
        companion.getSerializersModule();
        return (TripsAction.TripsViewAction) companion.mo175548b(TripsAction.TripsViewAction.INSTANCE.serializer(), actionJson);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List deepLinkStack_delegate$lambda$2(TripsItineraryFragment tripsItineraryFragment) {
        return tripsItineraryFragment.getAction().getDeepLinkStackBuilderArgs();
    }

    private final TripsAction.TripsViewAction getAction() {
        return (TripsAction.TripsViewAction) this.action.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final TripsFragmentArgs getArgs() {
        return (TripsFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getTripViewId() {
        return (String) this.tripViewId.getValue();
    }

    private final TripsItineraryFragmentViewModel getViewModel() {
        return (TripsItineraryFragmentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isInModalActivity() {
        Bundle arguments;
        C33744n c33744nM100249A = C38792d.m115975a(this).m100249A();
        if (c33744nM100249A == null || (arguments = c33744nM100249A.getArguments()) == null) {
            return false;
        }
        return arguments.getBoolean("isInModalActivity");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigate(TripsAction action, boolean animateTransition) {
        TripsRouter router = getRouter();
        C33747p c33747pM115975a = C38792d.m115975a(this);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        router.navigate(action, c33747pM115975a, contextRequireContext, animateTransition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBackClickAction() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String tripViewId_delegate$lambda$3(TripsItineraryFragment tripsItineraryFragment) {
        TripsViewArgs args = tripsItineraryFragment.getAction().getArgs();
        Intrinsics.m123813h(args, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.navigation.TripsViewArgs.TripItineary");
        return ((TripsViewArgs.TripItineary) args).getTripViewId();
    }

    @NotNull
    public final List<TripsViewArgs> getDeepLinkStack() {
        return (List) this.deepLinkStack.getValue();
    }

    @NotNull
    public final InterfaceC77835d getEgSignalProvider() {
        InterfaceC77835d interfaceC77835d = this.egSignalProvider;
        if (interfaceC77835d != null) {
            return interfaceC77835d;
        }
        Intrinsics.m123828w("egSignalProvider");
        return null;
    }

    @NotNull
    public final TripsRouter getRouter() {
        TripsRouter tripsRouter = this.router;
        if (tripsRouter != null) {
            return tripsRouter;
        }
        Intrinsics.m123828w("router");
        return null;
    }

    @NotNull
    public final TnLEvaluator getTestEvaluator() {
        TnLEvaluator tnLEvaluator = this.testEvaluator;
        if (tnLEvaluator != null) {
            return tnLEvaluator;
        }
        Intrinsics.m123828w("testEvaluator");
        return null;
    }

    @NotNull
    public final TripsQualtricsSurveyImpl getTripsQualtricsSurveyImpl() {
        TripsQualtricsSurveyImpl tripsQualtricsSurveyImpl = this.tripsQualtricsSurveyImpl;
        if (tripsQualtricsSurveyImpl != null) {
            return tripsQualtricsSurveyImpl;
        }
        Intrinsics.m123828w("tripsQualtricsSurveyImpl");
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
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        getViewModel().onCreateView();
        return super.onCreateView(inflater, container, savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getViewModel().onResume();
        FragmentExtensionsKt.addNavigateUpOnBackPressedCallback(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        TripsItineraryFragmentViewModel viewModel = getViewModel();
        viewModel.handleDeepLinkStack(getDeepLinkStack());
        AbstractC4088e0<Event<TripsAction>> launchDeeplink = viewModel.getLaunchDeeplink();
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        launchDeeplink.m18669j(viewLifecycleOwner, new InterfaceC4106k0() { // from class: com.expedia.bookings.sdui.TripsItineraryFragment$onViewCreated$lambda$6$$inlined$observeEvent$1
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Event<? extends T> event) {
                Intrinsics.checkNotNullParameter(event, "event");
                T contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    this.this$0.navigate((TripsAction) contentIfNotHandled, false);
                }
            }
        });
        AbstractC4088e0<Event<Unit>> forceRefreshItinScreen = viewModel.getForceRefreshItinScreen();
        InterfaceC4149x viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        forceRefreshItinScreen.m18669j(viewLifecycleOwner2, new InterfaceC4106k0() { // from class: com.expedia.bookings.sdui.TripsItineraryFragment$onViewCreated$lambda$6$$inlined$observeEvent$2
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Event<? extends T> event) {
                Intrinsics.checkNotNullParameter(event, "event");
                T contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    this.this$0.getEgSignalProvider().publish(new C74268v());
                }
            }
        });
        final ComposeView composeView = (ComposeView) view;
        composeView.setContent(C76975c.m241306c(-114019554, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.sdui.TripsItineraryFragment$onViewCreated$2$1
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
                    C3049b.m12472S(-114019554, i14, -1, "com.expedia.bookings.sdui.TripsItineraryFragment.onViewCreated.<anonymous>.<anonymous> (TripsItineraryFragment.kt:90)");
                }
                final TripsItineraryFragment tripsItineraryFragment = this.this$0;
                final ComposeView composeView2 = composeView;
                final View view2 = view;
                kotlin.Function0.m31514c(C76975c.m241308e(-471514093, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.sdui.TripsItineraryFragment$onViewCreated$2$1.1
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
                            C3049b.m12472S(-471514093, i15, -1, "com.expedia.bookings.sdui.TripsItineraryFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (TripsItineraryFragment.kt:91)");
                        }
                        C33416e c33416e = C33416e.f126056a;
                        final TripsItineraryFragment tripsItineraryFragment2 = tripsItineraryFragment;
                        final ComposeView composeView3 = composeView2;
                        final View view3 = view2;
                        c33416e.m99020b(C76975c.m241308e(215721835, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.sdui.TripsItineraryFragment.onViewCreated.2.1.1.1

                            /* compiled from: TripsItineraryFragment.kt */
                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @SourceDebugExtension
                            /* renamed from: com.expedia.bookings.sdui.TripsItineraryFragment$onViewCreated$2$1$1$1$1, reason: invalid class name and collision with other inner class name */
                            public static final class C894151 implements Function2<InterfaceC3048a, Integer, Unit> {
                                final /* synthetic */ ComposeView $this_apply;
                                final /* synthetic */ View $view;
                                final /* synthetic */ TripsItineraryFragment this$0;

                                public C894151(TripsItineraryFragment tripsItineraryFragment, ComposeView composeView, View view) {
                                    this.this$0 = tripsItineraryFragment;
                                    this.$this_apply = composeView;
                                    this.$view = view;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$2$lambda$1(ComposeView composeView, View view, TripsItineraryFragment tripsItineraryFragment, InterfaceC80868c action) {
                                    Intrinsics.checkNotNullParameter(action, "action");
                                    Context context = composeView.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    TripsNavigationActionExtensionsKt.performNavigation$default(action, context, view, tripsItineraryFragment.isInModalActivity(), null, 8, null);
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
                                        C3049b.m12472S(251206699, i14, -1, "com.expedia.bookings.sdui.TripsItineraryFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TripsItineraryFragment.kt:95)");
                                    }
                                    String tripViewId = this.this$0.getTripViewId();
                                    TripsItineraryFragment tripsItineraryFragment = this.this$0;
                                    interfaceC3048a.mo12271u(791188941);
                                    boolean zMo12203Q = interfaceC3048a.mo12203Q(tripsItineraryFragment);
                                    Object objMo12199O = interfaceC3048a.mo12199O();
                                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O = new TripsItineraryFragment$onViewCreated$2$1$1$1$1$1$1(tripsItineraryFragment);
                                        interfaceC3048a.mo12187I(objMo12199O);
                                    }
                                    interfaceC3048a.mo12262r();
                                    Function0 function0 = (Function0) ((KFunction) objMo12199O);
                                    interfaceC3048a.mo12271u(791190766);
                                    boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.$this_apply) | interfaceC3048a.mo12203Q(this.$view) | interfaceC3048a.mo12203Q(this.this$0);
                                    final ComposeView composeView = this.$this_apply;
                                    final View view = this.$view;
                                    final TripsItineraryFragment tripsItineraryFragment2 = this.this$0;
                                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O2 = 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x007f: CONSTRUCTOR (r4v1 'objMo12199O2' java.lang.Object) = 
                                              (r2v8 'composeView' androidx.compose.ui.platform.ComposeView A[DONT_INLINE])
                                              (r3v0 'view' android.view.View A[DONT_INLINE])
                                              (r6v1 'tripsItineraryFragment2' com.expedia.bookings.sdui.TripsItineraryFragment A[DONT_INLINE])
                                             A[MD:(androidx.compose.ui.platform.ComposeView, android.view.View, com.expedia.bookings.sdui.TripsItineraryFragment):void (m)] (LINE:15) call: com.expedia.bookings.sdui.k.<init>(androidx.compose.ui.platform.ComposeView, android.view.View, com.expedia.bookings.sdui.TripsItineraryFragment):void type: CONSTRUCTOR in method: com.expedia.bookings.sdui.TripsItineraryFragment.onViewCreated.2.1.1.1.1.invoke(androidx.compose.runtime.a, int):void, file: classes3.dex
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
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.bookings.sdui.k, state: NOT_LOADED
                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                            	... 25 more
                                            */
                                        /*
                                            this = this;
                                            r0 = r8 & 3
                                            r1 = 2
                                            if (r0 != r1) goto L10
                                            boolean r0 = r7.mo12229d()
                                            if (r0 != 0) goto Lc
                                            goto L10
                                        Lc:
                                            r7.mo12256p()
                                            return
                                        L10:
                                            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                                            if (r0 == 0) goto L1f
                                            r0 = -1
                                            java.lang.String r1 = "com.expedia.bookings.sdui.TripsItineraryFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TripsItineraryFragment.kt:95)"
                                            r2 = 251206699(0xef91c2b, float:6.1410364E-30)
                                            androidx.compose.runtime.C3049b.m12472S(r2, r8, r0, r1)
                                        L1f:
                                            com.expedia.bookings.sdui.TripsItineraryFragment r8 = r6.this$0
                                            java.lang.String r0 = com.expedia.bookings.sdui.TripsItineraryFragment.access$getTripViewId(r8)
                                            com.expedia.bookings.sdui.TripsItineraryFragment r8 = r6.this$0
                                            r1 = 791188941(0x2f2895cd, float:1.5332731E-10)
                                            r7.mo12271u(r1)
                                            boolean r1 = r7.mo12203Q(r8)
                                            java.lang.Object r2 = r7.mo12199O()
                                            if (r1 != 0) goto L3f
                                            androidx.compose.runtime.a$a r1 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                            java.lang.Object r1 = r1.m12453a()
                                            if (r2 != r1) goto L47
                                        L3f:
                                            com.expedia.bookings.sdui.TripsItineraryFragment$onViewCreated$2$1$1$1$1$1$1 r2 = new com.expedia.bookings.sdui.TripsItineraryFragment$onViewCreated$2$1$1$1$1$1$1
                                            r2.<init>(r8)
                                            r7.mo12187I(r2)
                                        L47:
                                            kotlin.reflect.KFunction r2 = (kotlin.reflect.KFunction) r2
                                            r7.mo12262r()
                                            r1 = r2
                                            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
                                            r8 = 791190766(0x2f289cee, float:1.5335264E-10)
                                            r7.mo12271u(r8)
                                            androidx.compose.ui.platform.ComposeView r8 = r6.$this_apply
                                            boolean r8 = r7.mo12203Q(r8)
                                            android.view.View r2 = r6.$view
                                            boolean r2 = r7.mo12203Q(r2)
                                            r8 = r8 | r2
                                            com.expedia.bookings.sdui.TripsItineraryFragment r2 = r6.this$0
                                            boolean r2 = r7.mo12203Q(r2)
                                            r8 = r8 | r2
                                            androidx.compose.ui.platform.ComposeView r2 = r6.$this_apply
                                            android.view.View r3 = r6.$view
                                            com.expedia.bookings.sdui.TripsItineraryFragment r6 = r6.this$0
                                            java.lang.Object r4 = r7.mo12199O()
                                            if (r8 != 0) goto L7d
                                            androidx.compose.runtime.a$a r8 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                            java.lang.Object r8 = r8.m12453a()
                                            if (r4 != r8) goto L85
                                        L7d:
                                            com.expedia.bookings.sdui.k r4 = new com.expedia.bookings.sdui.k
                                            r4.<init>(r2, r3, r6)
                                            r7.mo12187I(r4)
                                        L85:
                                            r2 = r4
                                            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
                                            r7.mo12262r()
                                            r4 = 0
                                            r5 = 0
                                            r3 = r7
                                            pw2.C61508z1.m192074g(r0, r1, r2, r3, r4, r5)
                                            boolean r6 = androidx.compose.runtime.C3049b.m12463J()
                                            if (r6 == 0) goto L9a
                                            androidx.compose.runtime.C3049b.m12471R()
                                        L9a:
                                            return
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.TripsItineraryFragment$onViewCreated$2$1.C121891.AnonymousClass1.C894151.invoke(androidx.compose.runtime.a, int):void");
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
                                        C3049b.m12472S(215721835, i16, -1, "com.expedia.bookings.sdui.TripsItineraryFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TripsItineraryFragment.kt:92)");
                                    }
                                    C53482q.m167585a(C53250e.m167043c().m167645d(tripsItineraryFragment2.getTripsQualtricsSurveyImpl()), C76975c.m241308e(251206699, true, new C894151(tripsItineraryFragment2, composeView3, view3), interfaceC3048a3, 54), interfaceC3048a3, C53504v1.f214261i | 48);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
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

        public final void setEgSignalProvider(@NotNull InterfaceC77835d interfaceC77835d) {
            Intrinsics.checkNotNullParameter(interfaceC77835d, "<set-?>");
            this.egSignalProvider = interfaceC77835d;
        }

        public final void setRouter(@NotNull TripsRouter tripsRouter) {
            Intrinsics.checkNotNullParameter(tripsRouter, "<set-?>");
            this.router = tripsRouter;
        }

        public final void setTestEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
            Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
            this.testEvaluator = tnLEvaluator;
        }

        public final void setTripsQualtricsSurveyImpl(@NotNull TripsQualtricsSurveyImpl tripsQualtricsSurveyImpl) {
            Intrinsics.checkNotNullParameter(tripsQualtricsSurveyImpl, "<set-?>");
            this.tripsQualtricsSurveyImpl = tripsQualtricsSurveyImpl;
        }

        public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "<set-?>");
            this.viewModelFactory = cVar;
        }

        public static /* synthetic */ void getViewModelFactory$annotations() {
        }
    }
