package com.expedia.profile.account;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.core.app.C3731a;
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
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.account.user.IUserStateManager;
import com.expedia.profile.account.AccountFragment;
import com.expedia.profile.account.AccountNavigationAction;
import com.expedia.profile.fragment.SharedUIFragment;
import com.expedia.profile.profilecompleteness.ProfileCompletenessCardDismissManagerImpl;
import com.expedia.profile.utils.IntentLauncher;
import com.p063eg.clickstream.debugger.EventDebuggerSheetKt;
import com.p063eg.clickstream.debugger.EventValidator;
import du3.C23268a;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53493s2;
import kotlin.C53504v1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC88677m0;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import md0.ContextInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileCompletenessModuleContextInput;
import md0.UniversalProfileContextInput;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;
import p224f.InterfaceC26143a;
import p255g.C28657l;
import p274h0.C31127c;
import p274h0.C31129e;
import p274h0.C31131g;
import p274h0.C31132h;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yv1.C86190t;

/* compiled from: AccountFragment.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001b\u00109\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u00106\u001a\u0004\b<\u0010=R\"\u0010B\u001a\u0010\u0012\f\u0012\n A*\u0004\u0018\u00010@0@0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006D"}, m122960d2 = {"Lcom/expedia/profile/account/AccountFragment;", "Lcom/expedia/profile/fragment/SharedUIFragment;", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "requestPostNotificationsPermission", "(Landroid/app/Activity;)V", "Landroid/content/Context;", "context", "openPushNotificationsSettings", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onStart", "View", "(Landroidx/compose/runtime/a;I)V", "Landroidx/lifecycle/g1$c;", "viewModelProvider", "Landroidx/lifecycle/g1$c;", "getViewModelProvider", "()Landroidx/lifecycle/g1$c;", "setViewModelProvider", "(Landroidx/lifecycle/g1$c;)V", "getViewModelProvider$annotations", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "getUserStateManager", "()Lcom/expedia/account/user/IUserStateManager;", "setUserStateManager", "(Lcom/expedia/account/user/IUserStateManager;)V", "Lcom/eg/clickstream/debugger/EventValidator;", "eventValidator", "Lcom/eg/clickstream/debugger/EventValidator;", "getEventValidator", "()Lcom/eg/clickstream/debugger/EventValidator;", "setEventValidator", "(Lcom/eg/clickstream/debugger/EventValidator;)V", "Lcom/expedia/profile/profilecompleteness/ProfileCompletenessCardDismissManagerImpl;", "profileCompletenessCardDismissManager", "Lcom/expedia/profile/profilecompleteness/ProfileCompletenessCardDismissManagerImpl;", "getProfileCompletenessCardDismissManager", "()Lcom/expedia/profile/profilecompleteness/ProfileCompletenessCardDismissManagerImpl;", "setProfileCompletenessCardDismissManager", "(Lcom/expedia/profile/profilecompleteness/ProfileCompletenessCardDismissManagerImpl;)V", "Lcom/expedia/profile/account/AccountFragmentViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/profile/account/AccountFragmentViewModel;", "viewModel", "Lcom/expedia/profile/account/AccountFragmentSharedViewModel;", "accountFragmentSharedViewModel$delegate", "getAccountFragmentSharedViewModel", "()Lcom/expedia/profile/account/AccountFragmentSharedViewModel;", "accountFragmentSharedViewModel", "Lf/b;", "", "kotlin.jvm.PlatformType", "requestPostNotificationsPermissionLauncher", "Lf/b;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class AccountFragment extends SharedUIFragment {
    public static final int $stable = 8;

    /* renamed from: accountFragmentSharedViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy accountFragmentSharedViewModel;
    public EventValidator eventValidator;
    public ProfileCompletenessCardDismissManagerImpl profileCompletenessCardDismissManager;

    @NotNull
    private final AbstractC26144b<String> requestPostNotificationsPermissionLauncher;
    public IUserStateManager userStateManager;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelProvider;

    /* compiled from: AccountFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.profile.account.AccountFragment$View$1 */
    public static final class C174961 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ InterfaceC53426d3<InterfaceC88677m0> $refreshState;

        /* JADX WARN: Multi-variable type inference failed */
        public C174961(InterfaceC53426d3<? extends InterfaceC88677m0> interfaceC53426d3) {
            this.$refreshState = interfaceC53426d3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(AccountFragment accountFragment) {
            AccountFragmentViewModel.swipeRefresh$default(accountFragment.getViewModel(), false, 1, null);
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
                C3049b.m12472S(764457799, i14, -1, "com.expedia.profile.account.AccountFragment.View.<anonymous> (AccountFragment.kt:144)");
            }
            boolean zBooleanValue = ((Boolean) C53493s2.m167615b(AccountFragment.this.getViewModel().isRefreshing(), null, interfaceC3048a, 0, 1).getValue()).booleanValue();
            interfaceC3048a.mo12271u(-1433494118);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(AccountFragment.this);
            final AccountFragment accountFragment = AccountFragment.this;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.profile.account.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AccountFragment.C174961.invoke$lambda$1$lambda$0(accountFragment);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C31131g c31131gM92864a = C31132h.m92864a(zBooleanValue, (Function0) objMo12199O, 0.0f, 0.0f, interfaceC3048a, 0, 12);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM92833d = C31129e.m92833d(companion, c31131gM92864a, false, 2, null);
            AccountFragment accountFragment2 = AccountFragment.this;
            InterfaceC53426d3<InterfaceC88677m0> interfaceC53426d3 = this.$refreshState;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM92833d);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.mo12169B()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            ContextInput context = accountFragment2.getViewModel().getContext();
            UniversalProfileClientInfoInput universalProfileClientInfo = accountFragment2.getViewModel().getUniversalProfileClientInfo();
            UniversalProfileContextInput universalProfileContext = accountFragment2.getViewModel().getUniversalProfileContext();
            UniversalProfileCompletenessModuleContextInput profileCompletenessContext = accountFragment2.getViewModel().getProfileCompletenessContext();
            AccountFragmentViewModel viewModel = accountFragment2.getViewModel();
            ProfileCompletenessCardDismissManagerImpl profileCompletenessCardDismissManager = accountFragment2.getProfileCompletenessCardDismissManager();
            List listQ1 = CollectionsKt.m123352q1(accountFragment2.getViewModel().getDebugCards());
            InterfaceC88677m0 value = interfaceC53426d3.getValue();
            AccountFragmentViewModel viewModel2 = accountFragment2.getViewModel();
            interfaceC3048a.mo12271u(549152572);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(viewModel2);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new AccountFragment$View$1$1$1$1(viewModel2);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C86190t.m270570o(context, universalProfileClientInfo, universalProfileContext, accountFragment2.getViewModel().getAffiliatesClientContextInput(), accountFragment2.getViewModel().isAffiliateUser(), profileCompletenessContext, profileCompletenessCardDismissManager, viewModel, listQ1, C76975c.m241308e(1545749094, true, new AccountFragment$View$1$1$2(accountFragment2), interfaceC3048a, 54), value, null, null, (Function0) ((KFunction) objMo12199O2), interfaceC3048a, 805306368, 0, 6144);
            C31127c.m92818d(zBooleanValue, c31131gM92864a, c2024l.mo7508d(companion, companion2.m12810m()), 0L, 0L, false, interfaceC3048a, C31131g.f116626j << 3, 56);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: AccountFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.account.AccountFragment$onViewCreated$1", m123675f = "AccountFragment.kt", m123676l = {78}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.account.AccountFragment$onViewCreated$1 */
    public static final class C174981 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: AccountFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.profile.account.AccountFragment$onViewCreated$1$1", m123675f = "AccountFragment.kt", m123676l = {79}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.profile.account.AccountFragment$onViewCreated$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ AccountFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AccountFragment accountFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = accountFragment;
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
                    InterfaceC5625s0<AccountNavigationAction> navigationState = this.this$0.getViewModel().getNavigationState();
                    final AccountFragment accountFragment = this.this$0;
                    InterfaceC5606j<? super AccountNavigationAction> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.profile.account.AccountFragment.onViewCreated.1.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((AccountNavigationAction) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(AccountNavigationAction accountNavigationAction, Continuation<? super Unit> continuation) {
                            if (Intrinsics.m123810e(accountNavigationAction, AccountNavigationAction.SignIn.INSTANCE)) {
                                IUserStateManager userStateManager = accountFragment.getUserStateManager();
                                FragmentActivity fragmentActivityRequireActivity = accountFragment.requireActivity();
                                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                                userStateManager.signIn(fragmentActivityRequireActivity, null);
                            } else if (accountNavigationAction instanceof AccountNavigationAction.SignOut) {
                                AccountFragmentViewModel.swipeRefresh$default(accountFragment.getViewModel(), false, 1, null);
                            } else if (accountNavigationAction instanceof AccountNavigationAction.IntentAction) {
                                accountFragment.requireActivity().startActivity(((AccountNavigationAction.IntentAction) accountNavigationAction).getIntent());
                            } else if (accountNavigationAction instanceof AccountNavigationAction.ShowDialog) {
                                AccountNavigationAction.ShowDialog showDialog = (AccountNavigationAction.ShowDialog) accountNavigationAction;
                                showDialog.getDialog().show(accountFragment.getChildFragmentManager(), showDialog.getTag());
                            }
                            accountFragment.getViewModel().navigationConsumed();
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (navigationState.collect(interfaceC5606j, this) == objM68194g) {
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

        public C174981(Continuation<? super C174981> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountFragment.this.new C174981(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = AccountFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(AccountFragment.this, null);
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
            return ((C174981) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AccountFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.account.AccountFragment$onViewCreated$2", m123675f = "AccountFragment.kt", m123676l = {104}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.account.AccountFragment$onViewCreated$2 */
    public static final class C174992 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: AccountFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.profile.account.AccountFragment$onViewCreated$2$1", m123675f = "AccountFragment.kt", m123676l = {105}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.profile.account.AccountFragment$onViewCreated$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ AccountFragment this$0;

            /* compiled from: AccountFragment.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "shouldRequest", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.expedia.profile.account.AccountFragment$onViewCreated$2$1$1", m123675f = "AccountFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.profile.account.AccountFragment$onViewCreated$2$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C895431 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                /* synthetic */ boolean Z$0;
                int label;
                final /* synthetic */ AccountFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C895431(AccountFragment accountFragment, Continuation<? super C895431> continuation) {
                    super(2, continuation);
                    this.this$0 = accountFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C895431 c895431 = new C895431(this.this$0, continuation);
                    c895431.Z$0 = ((Boolean) obj).booleanValue();
                    return c895431;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                    return invoke(bool.booleanValue(), continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    if (this.Z$0) {
                        FragmentActivity activity = this.this$0.getActivity();
                        if (activity != null) {
                            this.this$0.requestPostNotificationsPermission(activity);
                        }
                        this.this$0.getViewModel().notificationsPermissionRequestConsumed();
                    }
                    return Unit.f159932a;
                }

                public final Object invoke(boolean z14, Continuation<? super Unit> continuation) {
                    return ((C895431) create(Boolean.valueOf(z14), continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AccountFragment accountFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = accountFragment;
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
                    InterfaceC5625s0<Boolean> shouldRequestPostNotificationsPermission = this.this$0.getViewModel().getShouldRequestPostNotificationsPermission();
                    C895431 c895431 = new C895431(this.this$0, null);
                    this.label = 1;
                    if (C5608k.m25696k(shouldRequestPostNotificationsPermission, c895431, this) == objM68194g) {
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

        public C174992(Continuation<? super C174992> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountFragment.this.new C174992(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = AccountFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(AccountFragment.this, null);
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
            return ((C174992) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AccountFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.account.AccountFragment$onViewCreated$3", m123675f = "AccountFragment.kt", m123676l = {117}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.account.AccountFragment$onViewCreated$3 */
    public static final class C175003 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: AccountFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.profile.account.AccountFragment$onViewCreated$3$1", m123675f = "AccountFragment.kt", m123676l = {118}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.profile.account.AccountFragment$onViewCreated$3$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ AccountFragment this$0;

            /* compiled from: AccountFragment.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "refresh", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.expedia.profile.account.AccountFragment$onViewCreated$3$1$1", m123675f = "AccountFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.profile.account.AccountFragment$onViewCreated$3$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C895441 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                /* synthetic */ boolean Z$0;
                int label;
                final /* synthetic */ AccountFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C895441(AccountFragment accountFragment, Continuation<? super C895441> continuation) {
                    super(2, continuation);
                    this.this$0 = accountFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C895441 c895441 = new C895441(this.this$0, continuation);
                    c895441.Z$0 = ((Boolean) obj).booleanValue();
                    return c895441;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                    return invoke(bool.booleanValue(), continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    AccountFragment accountFragment = this.this$0;
                    accountFragment.getViewModel().swipeRefresh(false);
                    accountFragment.getAccountFragmentSharedViewModel().consumed();
                    return Unit.f159932a;
                }

                public final Object invoke(boolean z14, Continuation<? super Unit> continuation) {
                    return ((C895441) create(Boolean.valueOf(z14), continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AccountFragment accountFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = accountFragment;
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
                    InterfaceC5604i interfaceC5604iM25652C = C5608k.m25652C(this.this$0.getAccountFragmentSharedViewModel().getRefreshStateFlow());
                    C895441 c895441 = new C895441(this.this$0, null);
                    this.label = 1;
                    if (C5608k.m25696k(interfaceC5604iM25652C, c895441, this) == objM68194g) {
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

        public C175003(Continuation<? super C175003> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountFragment.this.new C175003(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = AccountFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(AccountFragment.this, null);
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
            return ((C175003) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AccountFragment() {
        Function0 function0 = new Function0() { // from class: com.expedia.profile.account.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f54687d.getViewModelProvider();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.expedia.profile.account.AccountFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.profile.account.AccountFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(AccountFragmentViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.profile.account.AccountFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.profile.account.AccountFragment$special$$inlined$viewModels$default$4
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
        this.accountFragmentSharedViewModel = C4030r0.m18440b(this, Reflection.m123839c(AccountFragmentSharedViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.profile.account.AccountFragment$special$$inlined$activityViewModels$default$1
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
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.profile.account.AccountFragment$special$$inlined$activityViewModels$default$2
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
                AbstractC78835a defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0() { // from class: com.expedia.profile.account.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f54688d.getViewModelProvider();
            }
        });
        AbstractC26144b<String> abstractC26144bRegisterForActivityResult = registerForActivityResult(new C28657l(), new InterfaceC26143a() { // from class: com.expedia.profile.account.c
            @Override // p224f.InterfaceC26143a
            /* renamed from: a */
            public final void mo18211a(Object obj) {
                AccountFragment.requestPostNotificationsPermissionLauncher$lambda$2(this.f54689a, ((Boolean) obj).booleanValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC26144bRegisterForActivityResult, "registerForActivityResult(...)");
        this.requestPostNotificationsPermissionLauncher = abstractC26144bRegisterForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AccountFragmentSharedViewModel getAccountFragmentSharedViewModel() {
        return (AccountFragmentSharedViewModel) this.accountFragmentSharedViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AccountFragmentViewModel getViewModel() {
        return (AccountFragmentViewModel) this.viewModel.getValue();
    }

    private final void openPushNotificationsSettings(Context context) {
        IntentLauncher.INSTANCE.launchNotificationSettings(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestPostNotificationsPermission(Activity activity) {
        if (Build.VERSION.SDK_INT < 33) {
            openPushNotificationsSettings(activity);
        } else if (C3731a.m16212j(activity, "android.permission.POST_NOTIFICATIONS")) {
            this.requestPostNotificationsPermissionLauncher.m77483a("android.permission.POST_NOTIFICATIONS");
        } else {
            openPushNotificationsSettings(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPostNotificationsPermissionLauncher$lambda$2(AccountFragment accountFragment, boolean z14) {
        if (z14) {
            accountFragment.getViewModel().notificationsPermissionGranted();
        }
    }

    @Override // com.expedia.profile.fragment.SharedUIFragment
    public void View(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-966748802);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-966748802, i14, -1, "com.expedia.profile.account.AccountFragment.View (AccountFragment.kt:139)");
        }
        InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(getViewModel().getRefreshState(), C84060e1.m264496c(), interfaceC3048a, 0, 0);
        getUiWrapper().Display(C76975c.m241308e(764457799, true, new C174961(interfaceC53426d3M167615b), interfaceC3048a, 54), interfaceC3048a, 6);
        getViewModel().setTimeStamp(((InterfaceC88677m0) interfaceC53426d3M167615b.getValue()).getTimeStamp());
        final InterfaceC53426d3 interfaceC53426d3M167615b2 = C53493s2.m167615b(getViewModel().getClickStreamDebugState(), null, interfaceC3048a, 0, 1);
        getUiWrapper().Display(C76975c.m241308e(1429304140, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.account.AccountFragment.View.2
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
                    C3049b.m12472S(1429304140, i15, -1, "com.expedia.profile.account.AccountFragment.View.<anonymous> (AccountFragment.kt:175)");
                }
                C53504v1<EventValidator> c53504v1M167645d = EventDebuggerSheetKt.getLocalEventValidator().m167645d(AccountFragment.this.getEventValidator());
                final InterfaceC53426d3<Boolean> interfaceC53426d3 = interfaceC53426d3M167615b2;
                final AccountFragment accountFragment = AccountFragment.this;
                C53482q.m167585a(c53504v1M167645d, C76975c.m241308e(1504073740, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.account.AccountFragment.View.2.1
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
                            C3049b.m12472S(1504073740, i16, -1, "com.expedia.profile.account.AccountFragment.View.<anonymous>.<anonymous> (AccountFragment.kt:178)");
                        }
                        boolean zBooleanValue = interfaceC53426d3.getValue().booleanValue();
                        AccountFragmentViewModel viewModel = accountFragment.getViewModel();
                        interfaceC3048a3.mo12271u(549178629);
                        boolean zMo12203Q = interfaceC3048a3.mo12203Q(viewModel);
                        Object objMo12199O = interfaceC3048a3.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new AccountFragment$View$2$1$1$1(viewModel);
                            interfaceC3048a3.mo12187I(objMo12199O);
                        }
                        interfaceC3048a3.mo12262r();
                        EventDebuggerSheetKt.EventDebuggerSheet(zBooleanValue, (Function0) ((KFunction) objMo12199O), interfaceC3048a3, 0);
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
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @NotNull
    public final EventValidator getEventValidator() {
        EventValidator eventValidator = this.eventValidator;
        if (eventValidator != null) {
            return eventValidator;
        }
        Intrinsics.m123828w("eventValidator");
        return null;
    }

    @NotNull
    public final ProfileCompletenessCardDismissManagerImpl getProfileCompletenessCardDismissManager() {
        ProfileCompletenessCardDismissManagerImpl profileCompletenessCardDismissManagerImpl = this.profileCompletenessCardDismissManager;
        if (profileCompletenessCardDismissManagerImpl != null) {
            return profileCompletenessCardDismissManagerImpl;
        }
        Intrinsics.m123828w("profileCompletenessCardDismissManager");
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

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getViewModel().optionalRefreshOnResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        getViewModel().startPerformanceTracker();
        super.onStart();
    }

    @Override // com.expedia.profile.fragment.SharedUIFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C174981(null), 3, null);
        InterfaceC4149x viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner2), null, null, new C174992(null), 3, null);
        InterfaceC4149x viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner3), null, null, new C175003(null), 3, null);
    }

    public final void setEventValidator(@NotNull EventValidator eventValidator) {
        Intrinsics.checkNotNullParameter(eventValidator, "<set-?>");
        this.eventValidator = eventValidator;
    }

    public final void setProfileCompletenessCardDismissManager(@NotNull ProfileCompletenessCardDismissManagerImpl profileCompletenessCardDismissManagerImpl) {
        Intrinsics.checkNotNullParameter(profileCompletenessCardDismissManagerImpl, "<set-?>");
        this.profileCompletenessCardDismissManager = profileCompletenessCardDismissManagerImpl;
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
