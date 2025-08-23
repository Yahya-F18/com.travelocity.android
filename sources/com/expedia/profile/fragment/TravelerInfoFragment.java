package com.expedia.profile.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC4126q;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4149x;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.profile.common.SignInComponentActionHandlerImpl;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.profilebase.ProfileBasePageViewModel;
import com.expedia.profile.profilebase.TravelerInfoActionHandlerImpl;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p373k7.C38792d;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import uw1.C76733r;
import vj0.InterfaceC77835d;

/* compiled from: TravelerInfoFragment.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\r\u0010\u0006R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R(\u0010@\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b@\u0010A\u0012\u0004\bF\u0010\u0003\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001b\u0010L\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K¨\u0006M"}, m122960d2 = {"Lcom/expedia/profile/fragment/TravelerInfoFragment;", "Lcom/expedia/profile/fragment/SharedUIFragment;", "<init>", "()V", "", "collectEvents", "(Landroidx/compose/runtime/a;I)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "View", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "getContextInputProvider", "()Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "setContextInputProvider", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "upContextProvider", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "getUpContextProvider", "()Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "setUpContextProvider", "(Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;)V", "Lcom/expedia/profile/profilebase/TravelerInfoActionHandlerImpl;", "actionHandler", "Lcom/expedia/profile/profilebase/TravelerInfoActionHandlerImpl;", "getActionHandler", "()Lcom/expedia/profile/profilebase/TravelerInfoActionHandlerImpl;", "setActionHandler", "(Lcom/expedia/profile/profilebase/TravelerInfoActionHandlerImpl;)V", "Lcom/expedia/profile/common/SignInComponentActionHandlerImpl;", "signInActionHandler", "Lcom/expedia/profile/common/SignInComponentActionHandlerImpl;", "getSignInActionHandler", "()Lcom/expedia/profile/common/SignInComponentActionHandlerImpl;", "setSignInActionHandler", "(Lcom/expedia/profile/common/SignInComponentActionHandlerImpl;)V", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "getUserLoginStateChangeListener", "()Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "setUserLoginStateChangeListener", "(Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;)V", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "getUserStateManager", "()Lcom/expedia/account/user/IUserStateManager;", "setUserStateManager", "(Lcom/expedia/account/user/IUserStateManager;)V", "Lvj0/d;", "signalProvider", "Lvj0/d;", "getSignalProvider", "()Lvj0/d;", "setSignalProvider", "(Lvj0/d;)V", "Landroidx/lifecycle/g1$c;", "viewModelProvider", "Landroidx/lifecycle/g1$c;", "getViewModelProvider", "()Landroidx/lifecycle/g1$c;", "setViewModelProvider", "(Landroidx/lifecycle/g1$c;)V", "getViewModelProvider$annotations", "Lcom/expedia/profile/profilebase/ProfileBasePageViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/profile/profilebase/ProfileBasePageViewModel;", "viewModel", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TravelerInfoFragment extends SharedUIFragment {
    public static final int $stable = 8;
    public TravelerInfoActionHandlerImpl actionHandler;
    public BexApiContextInputProvider contextInputProvider;
    public SignInComponentActionHandlerImpl signInActionHandler;
    public InterfaceC77835d signalProvider;
    public UniversalProfileContextProvider upContextProvider;
    public UserLoginStateChangeListener userLoginStateChangeListener;
    public IUserStateManager userStateManager;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelProvider;

    public TravelerInfoFragment() {
        final Function0 function0 = null;
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(ProfileBasePageViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.profile.fragment.TravelerInfoFragment$special$$inlined$activityViewModels$default$1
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
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.profile.fragment.TravelerInfoFragment$special$$inlined$activityViewModels$default$2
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
        }, new Function0() { // from class: com.expedia.profile.fragment.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f54739d.getViewModelProvider();
            }
        });
    }

    private final void collectEvents(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(761366035);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(761366035, i15, -1, "com.expedia.profile.fragment.TravelerInfoFragment.collectEvents (TravelerInfoFragment.kt:89)");
            }
            AbstractC4126q lifecycle = ((InterfaceC4149x) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(736417071);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this) | interfaceC3048aMo12172C.mo12203Q(lifecycle);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new TravelerInfoFragment$collectEvents$1$1(this, lifecycle, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12271u(736429426);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this) | interfaceC3048aMo12172C.mo12203Q(lifecycle);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new TravelerInfoFragment$collectEvents$2$1(this, lifecycle, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12271u(736442762);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(this) | interfaceC3048aMo12172C.mo12203Q(lifecycle);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new TravelerInfoFragment$collectEvents$3$1(this, lifecycle, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.profile.fragment.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TravelerInfoFragment.collectEvents$lambda$7(this.f54737d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit collectEvents$lambda$7(TravelerInfoFragment travelerInfoFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        travelerInfoFragment.collectEvents(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProfileBasePageViewModel getViewModel() {
        return (ProfileBasePageViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(TravelerInfoFragment travelerInfoFragment) {
        travelerInfoFragment.requireActivity().getOnBackPressedDispatcher().m4808l();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(TravelerInfoFragment travelerInfoFragment) {
        travelerInfoFragment.requireActivity().getOnBackPressedDispatcher().m4808l();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$3(TravelerInfoFragment travelerInfoFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        IUserStateManager userStateManager = travelerInfoFragment.getUserStateManager();
        FragmentActivity fragmentActivityRequireActivity = travelerInfoFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        userStateManager.signIn(fragmentActivityRequireActivity, null);
        return Unit.f159932a;
    }

    @Override // com.expedia.profile.fragment.SharedUIFragment
    public void View(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-377401579);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-377401579, i14, -1, "com.expedia.profile.fragment.TravelerInfoFragment.View (TravelerInfoFragment.kt:74)");
        }
        getUiWrapper().Display(C76975c.m241308e(1317530028, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.fragment.TravelerInfoFragment.View.1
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
                    C3049b.m12472S(1317530028, i15, -1, "com.expedia.profile.fragment.TravelerInfoFragment.View.<anonymous> (TravelerInfoFragment.kt:76)");
                }
                C76733r.m240419u(TravelerInfoFragment.this.getContextInputProvider().getContextInput(), TravelerInfoFragment.this.getUpContextProvider().getContextInput(), TravelerInfoFragment.this.getUpContextProvider().getClientInfoInput(), TravelerInfoFragment.this.getActionHandler(), TravelerInfoFragment.this.getSignInActionHandler(), null, null, interfaceC3048a2, 0, 96);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, 6);
        collectEvents(interfaceC3048a, i14 & 14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @NotNull
    public final TravelerInfoActionHandlerImpl getActionHandler() {
        TravelerInfoActionHandlerImpl travelerInfoActionHandlerImpl = this.actionHandler;
        if (travelerInfoActionHandlerImpl != null) {
            return travelerInfoActionHandlerImpl;
        }
        Intrinsics.m123828w("actionHandler");
        return null;
    }

    @NotNull
    public final BexApiContextInputProvider getContextInputProvider() {
        BexApiContextInputProvider bexApiContextInputProvider = this.contextInputProvider;
        if (bexApiContextInputProvider != null) {
            return bexApiContextInputProvider;
        }
        Intrinsics.m123828w("contextInputProvider");
        return null;
    }

    @NotNull
    public final SignInComponentActionHandlerImpl getSignInActionHandler() {
        SignInComponentActionHandlerImpl signInComponentActionHandlerImpl = this.signInActionHandler;
        if (signInComponentActionHandlerImpl != null) {
            return signInComponentActionHandlerImpl;
        }
        Intrinsics.m123828w("signInActionHandler");
        return null;
    }

    @NotNull
    public final InterfaceC77835d getSignalProvider() {
        InterfaceC77835d interfaceC77835d = this.signalProvider;
        if (interfaceC77835d != null) {
            return interfaceC77835d;
        }
        Intrinsics.m123828w("signalProvider");
        return null;
    }

    @NotNull
    public final UniversalProfileContextProvider getUpContextProvider() {
        UniversalProfileContextProvider universalProfileContextProvider = this.upContextProvider;
        if (universalProfileContextProvider != null) {
            return universalProfileContextProvider;
        }
        Intrinsics.m123828w("upContextProvider");
        return null;
    }

    @NotNull
    public final UserLoginStateChangeListener getUserLoginStateChangeListener() {
        UserLoginStateChangeListener userLoginStateChangeListener = this.userLoginStateChangeListener;
        if (userLoginStateChangeListener != null) {
            return userLoginStateChangeListener;
        }
        Intrinsics.m123828w("userLoginStateChangeListener");
        return null;
    }

    @NotNull
    public final IUserStateManager getUserStateManager() {
        IUserStateManager iUserStateManager = this.userStateManager;
        if (iUserStateManager != null) {
            return iUserStateManager;
        }
        Intrinsics.m123828w("userStateManager");
        return null;
    }

    @NotNull
    public final C4095g1.c getViewModelProvider() {
        C4095g1.c cVar = this.viewModelProvider;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("viewModelProvider");
        return null;
    }

    @Override // com.expedia.profile.fragment.SharedUIFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getActionHandler().setNavController(C38792d.m115975a(this));
        getActionHandler().setBackCallback(new Function0() { // from class: com.expedia.profile.fragment.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TravelerInfoFragment.onViewCreated$lambda$1(this.f54740d);
            }
        });
        getSignInActionHandler().setBackCallback(new Function0() { // from class: com.expedia.profile.fragment.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TravelerInfoFragment.onViewCreated$lambda$2(this.f54741d);
            }
        });
        getSignInActionHandler().setSignInFlowLaunch(new Function1() { // from class: com.expedia.profile.fragment.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TravelerInfoFragment.onViewCreated$lambda$3(this.f54742d, (String) obj);
            }
        });
    }

    public final void setActionHandler(@NotNull TravelerInfoActionHandlerImpl travelerInfoActionHandlerImpl) {
        Intrinsics.checkNotNullParameter(travelerInfoActionHandlerImpl, "<set-?>");
        this.actionHandler = travelerInfoActionHandlerImpl;
    }

    public final void setContextInputProvider(@NotNull BexApiContextInputProvider bexApiContextInputProvider) {
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "<set-?>");
        this.contextInputProvider = bexApiContextInputProvider;
    }

    public final void setSignInActionHandler(@NotNull SignInComponentActionHandlerImpl signInComponentActionHandlerImpl) {
        Intrinsics.checkNotNullParameter(signInComponentActionHandlerImpl, "<set-?>");
        this.signInActionHandler = signInComponentActionHandlerImpl;
    }

    public final void setSignalProvider(@NotNull InterfaceC77835d interfaceC77835d) {
        Intrinsics.checkNotNullParameter(interfaceC77835d, "<set-?>");
        this.signalProvider = interfaceC77835d;
    }

    public final void setUpContextProvider(@NotNull UniversalProfileContextProvider universalProfileContextProvider) {
        Intrinsics.checkNotNullParameter(universalProfileContextProvider, "<set-?>");
        this.upContextProvider = universalProfileContextProvider;
    }

    public final void setUserLoginStateChangeListener(@NotNull UserLoginStateChangeListener userLoginStateChangeListener) {
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "<set-?>");
        this.userLoginStateChangeListener = userLoginStateChangeListener;
    }

    public final void setUserStateManager(@NotNull IUserStateManager iUserStateManager) {
        Intrinsics.checkNotNullParameter(iUserStateManager, "<set-?>");
        this.userStateManager = iUserStateManager;
    }

    public final void setViewModelProvider(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelProvider = cVar;
    }

    public static /* synthetic */ void getViewModelProvider$annotations() {
    }
}
