package com.expedia.trips.template;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4151y;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.extensions.FragmentExtensionsKt;
import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.utils.DeviceInfoProvider;
import com.expedia.bookings.sdui.multipane.TripsMultiPaneViewModel;
import com.expedia.bookings.sdui.navigation.TripsRouter;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.trips.common.navigation.TripsBottomNavigationBarVisibilityListener;
import com.expedia.trips.common.navigation.TripsNavigator;
import com.expedia.trips.duetSurvey.TripsQualtricsSurveyImpl;
import com.expedia.trips.legacy.TripsTemplateViewState;
import com.expedia.trips.provider.TripsUI;
import java.util.List;
import kotlin.C33747p;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p373k7.C38792d;
import p658v0.C76975c;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import rz2.C66903q;
import vj0.InterfaceC77835d;
import xv3.C84086k;

/* compiled from: TripsTemplateViewFragment.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J!\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0003R\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010-\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR(\u0010I\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bI\u0010J\u0012\u0004\bO\u0010\u0003\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR*\u0010Q\u001a\u0004\u0018\u00010P8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bQ\u0010R\u0012\u0004\bW\u0010\u0003\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u001b\u0010]\u001a\u00020X8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001b\u0010b\u001a\u00020^8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010Z\u001a\u0004\b`\u0010a¨\u0006c"}, m122960d2 = {"Lcom/expedia/trips/template/TripsTemplateViewFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "configureBackNavigation", "HandleDeeplinkStack", "(Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "action", "", "animateTransition", "navigate", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;Z)V", "onResume", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "collectViewModelInputs$trips_release", "collectViewModelInputs", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "handleNavigationError", "onDestroyView", "onPause", "Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "router", "Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "getRouter", "()Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "setRouter", "(Lcom/expedia/bookings/sdui/navigation/TripsRouter;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnlEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnlEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "locationProvider", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "getLocationProvider", "()Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "setLocationProvider", "(Lcom/expedia/bookings/androidcommon/location/LocationProvider;)V", "Lcom/expedia/bookings/androidcommon/utils/DeviceInfoProvider;", "deviceInfoProvider", "Lcom/expedia/bookings/androidcommon/utils/DeviceInfoProvider;", "getDeviceInfoProvider", "()Lcom/expedia/bookings/androidcommon/utils/DeviceInfoProvider;", "setDeviceInfoProvider", "(Lcom/expedia/bookings/androidcommon/utils/DeviceInfoProvider;)V", "Lcom/expedia/trips/duetSurvey/TripsQualtricsSurveyImpl;", "tripsQualtricsSurveyImpl", "Lcom/expedia/trips/duetSurvey/TripsQualtricsSurveyImpl;", "getTripsQualtricsSurveyImpl", "()Lcom/expedia/trips/duetSurvey/TripsQualtricsSurveyImpl;", "setTripsQualtricsSurveyImpl", "(Lcom/expedia/trips/duetSurvey/TripsQualtricsSurveyImpl;)V", "Lcom/expedia/trips/common/navigation/TripsNavigator;", "tripsNavigator", "Lcom/expedia/trips/common/navigation/TripsNavigator;", "getTripsNavigator", "()Lcom/expedia/trips/common/navigation/TripsNavigator;", "setTripsNavigator", "(Lcom/expedia/trips/common/navigation/TripsNavigator;)V", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/trips/common/navigation/TripsBottomNavigationBarVisibilityListener;", "tripsBottomNavigationBarVisibilityListener", "Lcom/expedia/trips/common/navigation/TripsBottomNavigationBarVisibilityListener;", "getTripsBottomNavigationBarVisibilityListener", "()Lcom/expedia/trips/common/navigation/TripsBottomNavigationBarVisibilityListener;", "setTripsBottomNavigationBarVisibilityListener", "(Lcom/expedia/trips/common/navigation/TripsBottomNavigationBarVisibilityListener;)V", "getTripsBottomNavigationBarVisibilityListener$annotations", "Lcom/expedia/bookings/sdui/multipane/TripsMultiPaneViewModel;", "parentViewModel$delegate", "Lkotlin/Lazy;", "getParentViewModel", "()Lcom/expedia/bookings/sdui/multipane/TripsMultiPaneViewModel;", "parentViewModel", "Lcom/expedia/trips/template/TripsTemplateFragmentViewModel;", "viewModel$delegate", "getViewModel", "()Lcom/expedia/trips/template/TripsTemplateFragmentViewModel;", "viewModel", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsTemplateViewFragment extends Hilt_TripsTemplateViewFragment {
    public static final int $stable = 8;
    public DeviceInfoProvider deviceInfoProvider;
    public LocationProvider locationProvider;

    /* renamed from: parentViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parentViewModel;
    public TripsRouter router;
    public TnLEvaluator tnlEvaluator;
    private TripsBottomNavigationBarVisibilityListener tripsBottomNavigationBarVisibilityListener;
    public TripsNavigator tripsNavigator;
    public TripsQualtricsSurveyImpl tripsQualtricsSurveyImpl;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelFactory;

    public TripsTemplateViewFragment() {
        super(C9867R.layout.trips_template_layout);
        final Function0 function0 = null;
        this.parentViewModel = C4030r0.m18440b(this, Reflection.m123839c(TripsMultiPaneViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.trips.template.TripsTemplateViewFragment$special$$inlined$activityViewModels$default$1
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
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.trips.template.TripsTemplateViewFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                if (function02 != null && (abstractC78835a = (AbstractC78835a) function02.invoke()) != null) {
                    return abstractC78835a;
                }
                AbstractC78835a defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0() { // from class: com.expedia.trips.template.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f55533d.getViewModelFactory();
            }
        });
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.expedia.trips.template.TripsTemplateViewFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.trips.template.TripsTemplateViewFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(TripsTemplateFragmentViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.trips.template.TripsTemplateViewFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.trips.template.TripsTemplateViewFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function03 = function0;
                if (function03 != null && (abstractC78835a = (AbstractC78835a) function03.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                AbstractC78835a defaultViewModelCreationExtras = interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? AbstractC78835a.a.f323498b : defaultViewModelCreationExtras;
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.trips.template.TripsTemplateViewFragment$special$$inlined$viewModels$default$5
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
                if (interfaceC4121o == null || (defaultViewModelProviderFactory = interfaceC4121o.getDefaultViewModelProviderFactory()) == null) {
                    defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                }
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "(owner as? HasDefaultVie…tViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void HandleDeeplinkStack(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1181333571);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1181333571, i15, -1, "com.expedia.trips.template.TripsTemplateViewFragment.HandleDeeplinkStack (TripsTemplateViewFragment.kt:163)");
            }
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(107312757);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new TripsTemplateViewFragment$HandleDeeplinkStack$1$1(this, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripsTemplateViewFragment.HandleDeeplinkStack$lambda$4(this.f55531d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleDeeplinkStack$lambda$4(TripsTemplateViewFragment tripsTemplateViewFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        tripsTemplateViewFragment.HandleDeeplinkStack(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void configureBackNavigation() {
        FragmentExtensionsKt.addNavigateUpOnBackPressedCallback(this, getViewModel().needToSkipTripHomeOnBackNavigation(), new Function0() { // from class: com.expedia.trips.template.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TripsTemplateViewFragment.configureBackNavigation$lambda$1(this.f55500d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureBackNavigation$lambda$1(TripsTemplateViewFragment tripsTemplateViewFragment) {
        tripsTemplateViewFragment.getViewModel().updateArgsIfRequired(C38792d.m115975a(tripsTemplateViewFragment));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TripsTemplateFragmentViewModel getViewModel() {
        return (TripsTemplateFragmentViewModel) this.viewModel.getValue();
    }

    private final void navigate(TripsAction action, boolean animateTransition) {
        TripsRouter router = getRouter();
        C33747p c33747pM115975a = C38792d.m115975a(this);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        router.navigate(action, c33747pM115975a, contextRequireContext, animateTransition);
    }

    public static /* synthetic */ void navigate$default(TripsTemplateViewFragment tripsTemplateViewFragment, TripsAction tripsAction, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        tripsTemplateViewFragment.navigate(tripsAction, z14);
    }

    public final void collectViewModelInputs$trips_release() {
        C84086k.m264625d(C4151y.m18797a(this), null, null, new TripsTemplateViewFragment$collectViewModelInputs$1(this, null), 3, null);
    }

    @NotNull
    public final DeviceInfoProvider getDeviceInfoProvider() {
        DeviceInfoProvider deviceInfoProvider = this.deviceInfoProvider;
        if (deviceInfoProvider != null) {
            return deviceInfoProvider;
        }
        Intrinsics.m123828w("deviceInfoProvider");
        return null;
    }

    @NotNull
    public final LocationProvider getLocationProvider() {
        LocationProvider locationProvider = this.locationProvider;
        if (locationProvider != null) {
            return locationProvider;
        }
        Intrinsics.m123828w("locationProvider");
        return null;
    }

    @NotNull
    public final TripsMultiPaneViewModel getParentViewModel() {
        return (TripsMultiPaneViewModel) this.parentViewModel.getValue();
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
    public final TnLEvaluator getTnlEvaluator() {
        TnLEvaluator tnLEvaluator = this.tnlEvaluator;
        if (tnLEvaluator != null) {
            return tnLEvaluator;
        }
        Intrinsics.m123828w("tnlEvaluator");
        return null;
    }

    public final TripsBottomNavigationBarVisibilityListener getTripsBottomNavigationBarVisibilityListener() {
        return this.tripsBottomNavigationBarVisibilityListener;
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.expedia.trips.template.Hilt_TripsTemplateViewFragment, androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof TripsBottomNavigationBarVisibilityListener) {
            this.tripsBottomNavigationBarVisibilityListener = (TripsBottomNavigationBarVisibilityListener) context;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        getViewModel().updateSaveStateHandle();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        TripsBottomNavigationBarVisibilityListener tripsBottomNavigationBarVisibilityListener = this.tripsBottomNavigationBarVisibilityListener;
        if (tripsBottomNavigationBarVisibilityListener != null) {
            tripsBottomNavigationBarVisibilityListener.showBottomNavigationBar(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        configureBackNavigation();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((ComposeView) view).setContent(C76975c.m241306c(892693410, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.trips.template.TripsTemplateViewFragment.onViewCreated.1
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
                    C3049b.m12472S(892693410, i14, -1, "com.expedia.trips.template.TripsTemplateViewFragment.onViewCreated.<anonymous> (TripsTemplateViewFragment.kt:91)");
                }
                TripsViewArgs tripsViewArgs = (TripsViewArgs) C77246a.m242495c(TripsTemplateViewFragment.this.getViewModel().getInputs(), null, null, null, interfaceC3048a, 0, 7).getValue();
                Object obj = (TripsTemplateViewState) C77246a.m242495c(TripsTemplateViewFragment.this.getViewModel().getLegacyTripState(), null, null, null, interfaceC3048a, 0, 7).getValue();
                if (tripsViewArgs != null) {
                    interfaceC3048a.mo12271u(484018826);
                    boolean zMo12268t = interfaceC3048a.mo12268t(tripsViewArgs) | interfaceC3048a.mo12268t(obj);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = C41063f.m123532s(tripsViewArgs, TripsScreenKt.getScreen(tripsViewArgs), obj);
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    final List list = (List) objMo12199O;
                    interfaceC3048a.mo12262r();
                    TripsTemplateViewFragment.this.HandleDeeplinkStack(interfaceC3048a, 0);
                    final TripsTemplateViewFragment tripsTemplateViewFragment = TripsTemplateViewFragment.this;
                    kotlin.Function0.m31514c(C76975c.m241308e(-1360086094, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.trips.template.TripsTemplateViewFragment.onViewCreated.1.1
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
                                C3049b.m12472S(-1360086094, i15, -1, "com.expedia.trips.template.TripsTemplateViewFragment.onViewCreated.<anonymous>.<anonymous> (TripsTemplateViewFragment.kt:104)");
                            }
                            TripsUI tripsUI = TripsUI.INSTANCE;
                            TnLEvaluator tnlEvaluator = tripsTemplateViewFragment.getTnlEvaluator();
                            TripsNavigator tripsNavigator = tripsTemplateViewFragment.getTripsNavigator();
                            boolean isInModalActivity = tripsTemplateViewFragment.getViewModel().getIsInModalActivity();
                            LocationProvider locationProvider = tripsTemplateViewFragment.getLocationProvider();
                            DeviceInfoProvider deviceInfoProvider = tripsTemplateViewFragment.getDeviceInfoProvider();
                            TripsQualtricsSurveyImpl tripsQualtricsSurveyImpl = tripsTemplateViewFragment.getTripsQualtricsSurveyImpl();
                            List<? extends Object> list2 = list;
                            final TripsTemplateViewFragment tripsTemplateViewFragment2 = tripsTemplateViewFragment;
                            tripsUI.TemplateProviders(list2, tnlEvaluator, tripsNavigator, locationProvider, deviceInfoProvider, isInModalActivity, tripsQualtricsSurveyImpl, null, C76975c.m241308e(-852977337, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.trips.template.TripsTemplateViewFragment.onViewCreated.1.1.1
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
                                        C3049b.m12472S(-852977337, i16, -1, "com.expedia.trips.template.TripsTemplateViewFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (TripsTemplateViewFragment.kt:113)");
                                    }
                                    InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a3.mo12231e(C66903q.m209713L());
                                    Unit unit = Unit.f159932a;
                                    interfaceC3048a3.mo12271u(-1063633780);
                                    boolean zMo12203Q = interfaceC3048a3.mo12203Q(interfaceC77835d) | interfaceC3048a3.mo12203Q(tripsTemplateViewFragment2);
                                    TripsTemplateViewFragment tripsTemplateViewFragment3 = tripsTemplateViewFragment2;
                                    Object objMo12199O2 = interfaceC3048a3.mo12199O();
                                    if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O2 = new TripsTemplateViewFragment$onViewCreated$1$1$1$1$1(interfaceC77835d, tripsTemplateViewFragment3, null);
                                        interfaceC3048a3.mo12187I(objMo12199O2);
                                    }
                                    interfaceC3048a3.mo12262r();
                                    C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048a3, 6);
                                    TripsTemplateViewKt.TripsTemplateView(interfaceC3048a3, 0);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a2, 54), interfaceC3048a2, 905969664, 128);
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
        }));
        view.post(new Runnable() { // from class: com.expedia.trips.template.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f55501d.collectViewModelInputs$trips_release();
            }
        });
    }

    public final void setDeviceInfoProvider(@NotNull DeviceInfoProvider deviceInfoProvider) {
        Intrinsics.checkNotNullParameter(deviceInfoProvider, "<set-?>");
        this.deviceInfoProvider = deviceInfoProvider;
    }

    public final void setLocationProvider(@NotNull LocationProvider locationProvider) {
        Intrinsics.checkNotNullParameter(locationProvider, "<set-?>");
        this.locationProvider = locationProvider;
    }

    public final void setRouter(@NotNull TripsRouter tripsRouter) {
        Intrinsics.checkNotNullParameter(tripsRouter, "<set-?>");
        this.router = tripsRouter;
    }

    public final void setTnlEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnlEvaluator = tnLEvaluator;
    }

    public final void setTripsBottomNavigationBarVisibilityListener(TripsBottomNavigationBarVisibilityListener tripsBottomNavigationBarVisibilityListener) {
        this.tripsBottomNavigationBarVisibilityListener = tripsBottomNavigationBarVisibilityListener;
    }

    public final void setTripsNavigator(@NotNull TripsNavigator tripsNavigator) {
        Intrinsics.checkNotNullParameter(tripsNavigator, "<set-?>");
        this.tripsNavigator = tripsNavigator;
    }

    public final void setTripsQualtricsSurveyImpl(@NotNull TripsQualtricsSurveyImpl tripsQualtricsSurveyImpl) {
        Intrinsics.checkNotNullParameter(tripsQualtricsSurveyImpl, "<set-?>");
        this.tripsQualtricsSurveyImpl = tripsQualtricsSurveyImpl;
    }

    public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public static /* synthetic */ void getTripsBottomNavigationBarVisibilityListener$annotations() {
    }

    public static /* synthetic */ void getViewModelFactory$annotations() {
    }

    public final void handleNavigationError() {
    }
}
