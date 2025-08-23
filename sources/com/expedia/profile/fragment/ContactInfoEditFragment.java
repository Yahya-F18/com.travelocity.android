package com.expedia.profile.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC4126q;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import androidx.view.InterfaceC4149x;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.profile.C17494R;
import com.expedia.profile.common.SignInComponentActionHandlerImpl;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.profilebase.FormViewModel;
import com.expedia.profile.profilebase.ProfileBasePageViewModel;
import du3.C23268a;
import kotlin.C88680n0;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kw1.C42317q;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.UniversalProfileContextInput;
import md0.pw4;
import org.jetbrains.annotations.NotNull;
import p373k7.C38792d;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import rz2.C66903q;
import vj0.InterfaceC77835d;
import ws3.AbstractC80849q;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: ContactInfoEditFragment.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b1\u00102\u0012\u0004\b7\u0010\u0003\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001b\u0010=\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010:\u001a\u0004\b@\u0010A¨\u0006C"}, m122960d2 = {"Lcom/expedia/profile/fragment/ContactInfoEditFragment;", "Lcom/expedia/profile/fragment/SharedUIFragment;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "View", "(Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "getContextInputProvider", "()Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "setContextInputProvider", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "upContextProvider", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "getUpContextProvider", "()Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "setUpContextProvider", "(Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;)V", "Lcom/expedia/profile/common/SignInComponentActionHandlerImpl;", "signInActionHandler", "Lcom/expedia/profile/common/SignInComponentActionHandlerImpl;", "getSignInActionHandler", "()Lcom/expedia/profile/common/SignInComponentActionHandlerImpl;", "setSignInActionHandler", "(Lcom/expedia/profile/common/SignInComponentActionHandlerImpl;)V", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "getUserLoginStateChangeListener", "()Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "setUserLoginStateChangeListener", "(Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;)V", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "getUserStateManager", "()Lcom/expedia/account/user/IUserStateManager;", "setUserStateManager", "(Lcom/expedia/account/user/IUserStateManager;)V", "Landroidx/lifecycle/g1$c;", "viewModelProvider", "Landroidx/lifecycle/g1$c;", "getViewModelProvider", "()Landroidx/lifecycle/g1$c;", "setViewModelProvider", "(Landroidx/lifecycle/g1$c;)V", "getViewModelProvider$annotations", "Lcom/expedia/profile/profilebase/ProfileBasePageViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "getActivityViewModel", "()Lcom/expedia/profile/profilebase/ProfileBasePageViewModel;", "activityViewModel", "Lcom/expedia/profile/profilebase/FormViewModel;", "formViewModel$delegate", "getFormViewModel", "()Lcom/expedia/profile/profilebase/FormViewModel;", "formViewModel", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ContactInfoEditFragment extends SharedUIFragment {
    public static final int $stable = 8;

    /* renamed from: activityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy activityViewModel;
    public BexApiContextInputProvider contextInputProvider;

    /* renamed from: formViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy formViewModel;
    public SignInComponentActionHandlerImpl signInActionHandler;
    public UniversalProfileContextProvider upContextProvider;
    public UserLoginStateChangeListener userLoginStateChangeListener;
    public IUserStateManager userStateManager;
    public C4095g1.c viewModelProvider;

    /* compiled from: ContactInfoEditFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.fragment.ContactInfoEditFragment$onViewCreated$1", m123675f = "ContactInfoEditFragment.kt", m123676l = {66}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.fragment.ContactInfoEditFragment$onViewCreated$1 */
    public static final class C175821 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: ContactInfoEditFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.profile.fragment.ContactInfoEditFragment$onViewCreated$1$1", m123675f = "ContactInfoEditFragment.kt", m123676l = {67}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.profile.fragment.ContactInfoEditFragment$onViewCreated$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ContactInfoEditFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ContactInfoEditFragment contactInfoEditFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = contactInfoEditFragment;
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
                    InterfaceC5605i0<FormViewModel.Action> actionState = this.this$0.getFormViewModel().getActionState();
                    final ContactInfoEditFragment contactInfoEditFragment = this.this$0;
                    InterfaceC5606j<? super FormViewModel.Action> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.profile.fragment.ContactInfoEditFragment.onViewCreated.1.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((FormViewModel.Action) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(FormViewModel.Action action, Continuation<? super Unit> continuation) {
                            if (Intrinsics.m123810e(action, FormViewModel.Action.Back.INSTANCE)) {
                                Boxing.m123669a(C38792d.m115975a(contactInfoEditFragment).m100283f0());
                            } else if (action instanceof FormViewModel.Action.Save) {
                                FormViewModel.Action.Save save = (FormViewModel.Action.Save) action;
                                C38792d.m115975a(contactInfoEditFragment).m100284g0(save.getDestination(), false);
                                contactInfoEditFragment.getActivityViewModel().postToastMessage(save.getMessage());
                                contactInfoEditFragment.getActivityViewModel().refreshProfile();
                            } else if (action instanceof FormViewModel.Action.RefreshProfile) {
                                contactInfoEditFragment.getActivityViewModel().refreshProfile();
                            } else if (action instanceof FormViewModel.Action.NavByIntent) {
                                contactInfoEditFragment.startActivity(((FormViewModel.Action.NavByIntent) action).getIntent());
                            } else if (action instanceof FormViewModel.Action.ShowDialog) {
                                FormViewModel.Action.ShowDialog showDialog = (FormViewModel.Action.ShowDialog) action;
                                showDialog.getDialog().show(contactInfoEditFragment.getChildFragmentManager(), showDialog.getTag());
                            }
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (actionState.collect(interfaceC5606j, this) == objM68194g) {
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

        public C175821(Continuation<? super C175821> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContactInfoEditFragment.this.new C175821(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = ContactInfoEditFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ContactInfoEditFragment.this, null);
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
            return ((C175821) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ContactInfoEditFragment() {
        final Function0 function0 = null;
        this.activityViewModel = C4030r0.m18440b(this, Reflection.m123839c(ProfileBasePageViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.profile.fragment.ContactInfoEditFragment$special$$inlined$activityViewModels$default$1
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
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.profile.fragment.ContactInfoEditFragment$special$$inlined$activityViewModels$default$2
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
        }, new Function0() { // from class: com.expedia.profile.fragment.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f54721d.getViewModelProvider();
            }
        });
        Function0 function02 = new Function0() { // from class: com.expedia.profile.fragment.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f54722d.getViewModelProvider();
            }
        };
        final Function0<Fragment> function03 = new Function0<Fragment>() { // from class: com.expedia.profile.fragment.ContactInfoEditFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.profile.fragment.ContactInfoEditFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC4101i1 invoke() {
                return (InterfaceC4101i1) function03.invoke();
            }
        });
        this.formViewModel = C4030r0.m18440b(this, Reflection.m123839c(FormViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.profile.fragment.ContactInfoEditFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.profile.fragment.ContactInfoEditFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function04 = function0;
                if (function04 != null && (abstractC78835a = (AbstractC78835a) function04.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                AbstractC78835a defaultViewModelCreationExtras = interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? AbstractC78835a.a.f323498b : defaultViewModelCreationExtras;
            }
        }, function02);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit View$lambda$3$lambda$2(ContactInfoEditFragment contactInfoEditFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        IUserStateManager userStateManager = contactInfoEditFragment.getUserStateManager();
        FragmentActivity fragmentActivityRequireActivity = contactInfoEditFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        userStateManager.signIn(fragmentActivityRequireActivity, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit View$lambda$5$lambda$4(ContactInfoEditFragment contactInfoEditFragment) {
        contactInfoEditFragment.requireActivity().getOnBackPressedDispatcher().m4808l();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProfileBasePageViewModel getActivityViewModel() {
        return (ProfileBasePageViewModel) this.activityViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FormViewModel getFormViewModel() {
        return (FormViewModel) this.formViewModel.getValue();
    }

    @Override // com.expedia.profile.fragment.SharedUIFragment
    public void View(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(2112614913);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2112614913, i14, -1, "com.expedia.profile.fragment.ContactInfoEditFragment.View (ContactInfoEditFragment.kt:98)");
        }
        final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        final ContextInput contextInput = getContextInputProvider().getContextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        final AbstractC46506w0.Present presentM146518b = companion.m146518b(getUpContextProvider().getClientInfoInput());
        final UniversalProfileContextInput universalProfileContextInputM156402b = UniversalProfileContextInput.m156402b(getUpContextProvider().getContextInput(), null, null, null, null, null, null, null, null, companion.m146518b(pw4.f198012p), null, null, null, null, 7935, null);
        SignInComponentActionHandlerImpl signInActionHandler = getSignInActionHandler();
        interfaceC3048a.mo12271u(-1106646811);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.profile.fragment.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ContactInfoEditFragment.View$lambda$3$lambda$2(this.f54719d, (String) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        signInActionHandler.setSignInFlowLaunch((Function1) objMo12199O);
        SignInComponentActionHandlerImpl signInActionHandler2 = getSignInActionHandler();
        interfaceC3048a.mo12271u(-1106643090);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function0() { // from class: com.expedia.profile.fragment.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ContactInfoEditFragment.View$lambda$5$lambda$4(this.f54720d);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        signInActionHandler2.setBackCallback((Function0) objMo12199O2);
        AbstractC80849q<Boolean> userLoginStateChanged = getUserLoginStateChangeListener().getUserLoginStateChanged();
        interfaceC3048a.mo12271u(-1106638184);
        boolean zMo12203Q3 = interfaceC3048a.mo12203Q(interfaceC77835d);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new InterfaceC88517g() { // from class: com.expedia.profile.fragment.ContactInfoEditFragment$View$3$1
                @Override // zs3.InterfaceC88517g
                public final void accept(Boolean isUserAuthenticated) {
                    Intrinsics.checkNotNullParameter(isUserAuthenticated, "isUserAuthenticated");
                    if (isUserAuthenticated.booleanValue()) {
                        interfaceC77835d.publish(new C88680n0());
                    }
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        InterfaceC83962c interfaceC83962cSubscribe = userLoginStateChanged.subscribe((InterfaceC88517g<? super Boolean>) objMo12199O3);
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, new C83961b());
        getUiWrapper().Display(C76975c.m241308e(971243352, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.fragment.ContactInfoEditFragment.View.4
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
                    C3049b.m12472S(971243352, i15, -1, "com.expedia.profile.fragment.ContactInfoEditFragment.View.<anonymous> (ContactInfoEditFragment.kt:117)");
                }
                C42317q.m133287i(contextInput, presentM146518b, universalProfileContextInputM156402b, ContactInfoEditFragment.this.getSignInActionHandler(), null, null, ContactInfoEditFragment.this.getFormViewModel(), interfaceC3048a2, 0, 48);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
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
        getFormViewModel().setPopToDestination(C17494R.id.travelerInfoFragment);
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C175821(null), 3, null);
    }

    public final void setContextInputProvider(@NotNull BexApiContextInputProvider bexApiContextInputProvider) {
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "<set-?>");
        this.contextInputProvider = bexApiContextInputProvider;
    }

    public final void setSignInActionHandler(@NotNull SignInComponentActionHandlerImpl signInComponentActionHandlerImpl) {
        Intrinsics.checkNotNullParameter(signInComponentActionHandlerImpl, "<set-?>");
        this.signInActionHandler = signInComponentActionHandlerImpl;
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
