package com.expedia.profile.communicationpref;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.utils.NotificationManagerCompatProvider;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.profile.common.SignInComponentActionHandlerImpl;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.fragment.CommunicationPrefViewModel;
import com.expedia.profile.navigation.navigationgraph.NavGraphKt;
import com.expedia.profile.utils.Constants;
import com.expedia.profile.utils.IntentLauncher;
import com.expedia.profile.webview.WebviewBuilderSource;
import du3.C23268a;
import kotlin.AbstractC33737j0;
import kotlin.C33721b0;
import kotlin.C53512x1;
import kotlin.C88680n0;
import kotlin.InterfaceC53450i2;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p338j7.C36208j;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import vj0.InterfaceC77835d;
import ws3.AbstractC80849q;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: CommunicationPrefBaseActivity.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00100\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00107\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001b\u0010P\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\"\u0010R\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010W¨\u0006X"}, m122960d2 = {"Lcom/expedia/profile/communicationpref/CommunicationPrefBaseActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "Content", "(Landroidx/compose/runtime/a;I)V", "ProfileRootComponent", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "upContextProvider", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "getUpContextProvider", "()Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "setUpContextProvider", "(Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;)V", "Lcom/expedia/profile/communicationpref/CommunicationPrefActionHandlerImpl;", "actionHandler", "Lcom/expedia/profile/communicationpref/CommunicationPrefActionHandlerImpl;", "getActionHandler", "()Lcom/expedia/profile/communicationpref/CommunicationPrefActionHandlerImpl;", "setActionHandler", "(Lcom/expedia/profile/communicationpref/CommunicationPrefActionHandlerImpl;)V", "Lcom/expedia/profile/common/SignInComponentActionHandlerImpl;", "signInActionHandler", "Lcom/expedia/profile/common/SignInComponentActionHandlerImpl;", "getSignInActionHandler", "()Lcom/expedia/profile/common/SignInComponentActionHandlerImpl;", "setSignInActionHandler", "(Lcom/expedia/profile/common/SignInComponentActionHandlerImpl;)V", "Lcom/expedia/profile/communicationpref/ChannelFormActionHandler;", "channelFormActionHandler", "Lcom/expedia/profile/communicationpref/ChannelFormActionHandler;", "getChannelFormActionHandler", "()Lcom/expedia/profile/communicationpref/ChannelFormActionHandler;", "setChannelFormActionHandler", "(Lcom/expedia/profile/communicationpref/ChannelFormActionHandler;)V", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "getUserStateManager", "()Lcom/expedia/account/user/IUserStateManager;", "setUserStateManager", "(Lcom/expedia/account/user/IUserStateManager;)V", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "getUserLoginStateChangeListener", "()Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "setUserLoginStateChangeListener", "(Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;)V", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "webviewBuilderSource", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "getWebviewBuilderSource", "()Lcom/expedia/profile/webview/WebviewBuilderSource;", "setWebviewBuilderSource", "(Lcom/expedia/profile/webview/WebviewBuilderSource;)V", "Lvj0/d;", "signalProvider", "Lvj0/d;", "getSignalProvider", "()Lvj0/d;", "setSignalProvider", "(Lvj0/d;)V", "Li7/b0;", "navController", "Li7/b0;", "getNavController", "()Li7/b0;", "setNavController", "(Li7/b0;)V", "Lcom/expedia/profile/fragment/CommunicationPrefViewModel;", "communicationPrefViewModel$delegate", "Lkotlin/Lazy;", "getCommunicationPrefViewModel", "()Lcom/expedia/profile/fragment/CommunicationPrefViewModel;", "communicationPrefViewModel", "Lcom/expedia/bookings/androidcommon/utils/NotificationManagerCompatProvider;", "notificationManagerCompatProvider", "Lcom/expedia/bookings/androidcommon/utils/NotificationManagerCompatProvider;", "getNotificationManagerCompatProvider", "()Lcom/expedia/bookings/androidcommon/utils/NotificationManagerCompatProvider;", "setNotificationManagerCompatProvider", "(Lcom/expedia/bookings/androidcommon/utils/NotificationManagerCompatProvider;)V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class CommunicationPrefBaseActivity extends Hilt_CommunicationPrefBaseActivity {
    public static final int $stable = 8;
    public CommunicationPrefActionHandlerImpl actionHandler;
    public ChannelFormActionHandler channelFormActionHandler;

    /* renamed from: communicationPrefViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy communicationPrefViewModel;
    public C33721b0 navController;
    public NotificationManagerCompatProvider notificationManagerCompatProvider;
    public SignInComponentActionHandlerImpl signInActionHandler;
    public InterfaceC77835d signalProvider;
    public UniversalProfileContextProvider upContextProvider;
    public UserLoginStateChangeListener userLoginStateChangeListener;
    public IUserStateManager userStateManager;
    public WebviewBuilderSource webviewBuilderSource;

    /* compiled from: CommunicationPrefBaseActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.communicationpref.CommunicationPrefBaseActivity$onCreate$2", m123675f = "CommunicationPrefBaseActivity.kt", m123676l = {75}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.communicationpref.CommunicationPrefBaseActivity$onCreate$2 */
    public static final class C175462 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: CommunicationPrefBaseActivity.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.profile.communicationpref.CommunicationPrefBaseActivity$onCreate$2$1", m123675f = "CommunicationPrefBaseActivity.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.profile.communicationpref.CommunicationPrefBaseActivity$onCreate$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CommunicationPrefBaseActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(CommunicationPrefBaseActivity communicationPrefBaseActivity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = communicationPrefBaseActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.this$0.getCommunicationPrefViewModel().setNotificationsEnabled(this.this$0.getNotificationManagerCompatProvider().areNotificationsEnabled());
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C175462(Continuation<? super C175462> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommunicationPrefBaseActivity.this.new C175462(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                CommunicationPrefBaseActivity communicationPrefBaseActivity = CommunicationPrefBaseActivity.this;
                AbstractC4126q.b bVar = AbstractC4126q.b.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(communicationPrefBaseActivity, null);
                this.label = 1;
                if (C4124p0.m18742b(communicationPrefBaseActivity, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C175462) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CommunicationPrefBaseActivity() {
        final Function0 function0 = null;
        this.communicationPrefViewModel = new C4092f1(Reflection.m123839c(CommunicationPrefViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.profile.communicationpref.CommunicationPrefBaseActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.profile.communicationpref.CommunicationPrefBaseActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.profile.communicationpref.CommunicationPrefBaseActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Content(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-859176638);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-859176638, i15, -1, "com.expedia.profile.communicationpref.CommunicationPrefBaseActivity.Content (CommunicationPrefBaseActivity.kt:83)");
            }
            setNavController(C36208j.m108295e(new AbstractC33737j0[0], interfaceC3048aMo12172C, 0));
            interfaceC3048aMo12172C.mo12271u(-950632789);
            CommunicationPrefDataHandler communicationPrefDataHandler = getActionHandler().getCommunicationPrefDataHandler();
            interfaceC3048aMo12172C.mo12271u(-202941163);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.profile.communicationpref.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CommunicationPrefBaseActivity.Content$lambda$8$lambda$1$lambda$0(this.f54702d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            communicationPrefDataHandler.setBackCallback((Function0) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(-202936605);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.profile.communicationpref.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CommunicationPrefBaseActivity.Content$lambda$8$lambda$3$lambda$2(this.f54705d, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            communicationPrefDataHandler.setNavigateRoute((Function1) objMo12199O2);
            interfaceC3048aMo12172C.mo12271u(-202933570);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.profile.communicationpref.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CommunicationPrefBaseActivity.Content$lambda$8$lambda$5$lambda$4(this.f54706d, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            communicationPrefDataHandler.setShowSnackBar((Function1) objMo12199O3);
            interfaceC3048aMo12172C.mo12271u(-202928360);
            boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function0() { // from class: com.expedia.profile.communicationpref.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CommunicationPrefBaseActivity.Content$lambda$8$lambda$7$lambda$6(this.f54707d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            communicationPrefDataHandler.setShowNotificationSettings((Function0) objMo12199O4);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-950613839);
            CommunicationPrefDataHandler communicationPrefDataHandler2 = getChannelFormActionHandler().getCommunicationPrefDataHandler();
            interfaceC3048aMo12172C.mo12271u(-202921821);
            boolean zMo12203Q5 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new Function1() { // from class: com.expedia.profile.communicationpref.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CommunicationPrefBaseActivity.Content$lambda$15$lambda$10$lambda$9(this.f54708d, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            communicationPrefDataHandler2.setNavigateRoute((Function1) objMo12199O5);
            interfaceC3048aMo12172C.mo12271u(-202918850);
            boolean zMo12203Q6 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q6 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O6 = new Function0() { // from class: com.expedia.profile.communicationpref.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CommunicationPrefBaseActivity.Content$lambda$15$lambda$12$lambda$11(this.f54709d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            communicationPrefDataHandler2.setBackCallback((Function0) objMo12199O6);
            interfaceC3048aMo12172C.mo12271u(-202915733);
            boolean zMo12203Q7 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q7 || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O7 = new Function1() { // from class: com.expedia.profile.communicationpref.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CommunicationPrefBaseActivity.Content$lambda$15$lambda$14$lambda$13(this.f54710d, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            }
            interfaceC3048aMo12172C.mo12262r();
            communicationPrefDataHandler2.setOpenUrlInWebView((Function1) objMo12199O7);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-950596936);
            SignInComponentActionHandlerImpl signInActionHandler = getSignInActionHandler();
            interfaceC3048aMo12172C.mo12271u(-202906027);
            boolean zMo12203Q8 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O8 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q8 || objMo12199O8 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O8 = new Function0() { // from class: com.expedia.profile.communicationpref.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CommunicationPrefBaseActivity.Content$lambda$20$lambda$17$lambda$16(this.f54711d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O8);
            }
            interfaceC3048aMo12172C.mo12262r();
            signInActionHandler.setBackCallback((Function0) objMo12199O8);
            interfaceC3048aMo12172C.mo12271u(-202901341);
            boolean zMo12203Q9 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O9 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q9 || objMo12199O9 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O9 = new Function1() { // from class: com.expedia.profile.communicationpref.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CommunicationPrefBaseActivity.Content$lambda$20$lambda$19$lambda$18(this.f54712d, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O9);
            }
            interfaceC3048aMo12172C.mo12262r();
            signInActionHandler.setSignInFlowLaunch((Function1) objMo12199O9);
            interfaceC3048aMo12172C.mo12262r();
            AbstractC80849q<Boolean> userLoginStateChanged = getUserLoginStateChangeListener().getUserLoginStateChanged();
            interfaceC3048aMo12172C.mo12271u(-950584932);
            boolean zMo12203Q10 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O10 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q10 || objMo12199O10 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O10 = new InterfaceC88517g() { // from class: com.expedia.profile.communicationpref.CommunicationPrefBaseActivity$Content$4$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean isUserAuthenticated) {
                        Intrinsics.checkNotNullParameter(isUserAuthenticated, "isUserAuthenticated");
                        if (isUserAuthenticated.booleanValue()) {
                            this.this$0.getSignalProvider().publish(new C88680n0());
                        }
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O10);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC83962c interfaceC83962cSubscribe = userLoginStateChanged.subscribe((InterfaceC88517g<? super Boolean>) objMo12199O10);
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, new C83961b());
            ProfileRootComponent(interfaceC3048aMo12172C, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.profile.communicationpref.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CommunicationPrefBaseActivity.Content$lambda$22(this.f54713d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$15$lambda$10$lambda$9(CommunicationPrefBaseActivity communicationPrefBaseActivity, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        NavGraphKt.navigateToRoute(communicationPrefBaseActivity.getNavController(), it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$15$lambda$12$lambda$11(CommunicationPrefBaseActivity communicationPrefBaseActivity) {
        communicationPrefBaseActivity.getNavController().m100283f0();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$15$lambda$14$lambda$13(CommunicationPrefBaseActivity communicationPrefBaseActivity, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        communicationPrefBaseActivity.startActivity(WebviewBuilderSource.DefaultImpls.provide$default(communicationPrefBaseActivity.getWebviewBuilderSource(), it, false, false, Constants.PROFILE_TOOLBAR_HIDE_JS, null, 22, null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$20$lambda$17$lambda$16(CommunicationPrefBaseActivity communicationPrefBaseActivity) {
        if (!communicationPrefBaseActivity.getNavController().m100283f0()) {
            communicationPrefBaseActivity.finish();
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$20$lambda$19$lambda$18(CommunicationPrefBaseActivity communicationPrefBaseActivity, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        communicationPrefBaseActivity.getUserStateManager().signIn(communicationPrefBaseActivity, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$22(CommunicationPrefBaseActivity communicationPrefBaseActivity, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        communicationPrefBaseActivity.Content(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$8$lambda$1$lambda$0(CommunicationPrefBaseActivity communicationPrefBaseActivity) {
        if (!communicationPrefBaseActivity.getNavController().m100283f0()) {
            communicationPrefBaseActivity.finish();
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$8$lambda$3$lambda$2(CommunicationPrefBaseActivity communicationPrefBaseActivity, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        NavGraphKt.navigateToRoute(communicationPrefBaseActivity.getNavController(), it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$8$lambda$5$lambda$4(CommunicationPrefBaseActivity communicationPrefBaseActivity, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        communicationPrefBaseActivity.getNavController().m100283f0();
        communicationPrefBaseActivity.getCommunicationPrefViewModel().updateToastState(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$8$lambda$7$lambda$6(CommunicationPrefBaseActivity communicationPrefBaseActivity) {
        IntentLauncher intentLauncher = IntentLauncher.INSTANCE;
        Context baseContext = communicationPrefBaseActivity.getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        intentLauncher.launchNotificationSettings(baseContext);
        return Unit.f159932a;
    }

    private final void ProfileRootComponent(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1754844599);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1754844599, i15, -1, "com.expedia.profile.communicationpref.CommunicationPrefBaseActivity.ProfileRootComponent (CommunicationPrefBaseActivity.kt:143)");
            }
            NavGraphKt.ProfileNavGraph(getNavController(), getActionHandler(), getUpContextProvider(), getChannelFormActionHandler(), getCommunicationPrefViewModel(), getSignInActionHandler(), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.profile.communicationpref.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CommunicationPrefBaseActivity.ProfileRootComponent$lambda$23(this.f54703d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileRootComponent$lambda$23(CommunicationPrefBaseActivity communicationPrefBaseActivity, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        communicationPrefBaseActivity.ProfileRootComponent(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CommunicationPrefViewModel getCommunicationPrefViewModel() {
        return (CommunicationPrefViewModel) this.communicationPrefViewModel.getValue();
    }

    @NotNull
    public final CommunicationPrefActionHandlerImpl getActionHandler() {
        CommunicationPrefActionHandlerImpl communicationPrefActionHandlerImpl = this.actionHandler;
        if (communicationPrefActionHandlerImpl != null) {
            return communicationPrefActionHandlerImpl;
        }
        Intrinsics.m123828w("actionHandler");
        return null;
    }

    @NotNull
    public final ChannelFormActionHandler getChannelFormActionHandler() {
        ChannelFormActionHandler channelFormActionHandler = this.channelFormActionHandler;
        if (channelFormActionHandler != null) {
            return channelFormActionHandler;
        }
        Intrinsics.m123828w("channelFormActionHandler");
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
    public final NotificationManagerCompatProvider getNotificationManagerCompatProvider() {
        NotificationManagerCompatProvider notificationManagerCompatProvider = this.notificationManagerCompatProvider;
        if (notificationManagerCompatProvider != null) {
            return notificationManagerCompatProvider;
        }
        Intrinsics.m123828w("notificationManagerCompatProvider");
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
    public final WebviewBuilderSource getWebviewBuilderSource() {
        WebviewBuilderSource webviewBuilderSource = this.webviewBuilderSource;
        if (webviewBuilderSource != null) {
            return webviewBuilderSource;
        }
        Intrinsics.m123828w("webviewBuilderSource");
        return null;
    }

    @Override // com.expedia.profile.communicationpref.Hilt_CommunicationPrefBaseActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C21021e.m61612b(this, null, C76975c.m241306c(-1340334375, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.communicationpref.CommunicationPrefBaseActivity.onCreate.1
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
                    C3049b.m12472S(-1340334375, i14, -1, "com.expedia.profile.communicationpref.CommunicationPrefBaseActivity.onCreate.<anonymous> (CommunicationPrefBaseActivity.kt:68)");
                }
                final CommunicationPrefBaseActivity communicationPrefBaseActivity = CommunicationPrefBaseActivity.this;
                kotlin.Function0.m31514c(C76975c.m241308e(-1582172988, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.communicationpref.CommunicationPrefBaseActivity.onCreate.1.1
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
                            C3049b.m12472S(-1582172988, i15, -1, "com.expedia.profile.communicationpref.CommunicationPrefBaseActivity.onCreate.<anonymous>.<anonymous> (CommunicationPrefBaseActivity.kt:69)");
                        }
                        communicationPrefBaseActivity.Content(interfaceC3048a2, 0);
                        BottomToastKt.BottomToast(communicationPrefBaseActivity.getCommunicationPrefViewModel().getToastState(), interfaceC3048a2, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C175462(null), 3, null);
    }

    public final void setActionHandler(@NotNull CommunicationPrefActionHandlerImpl communicationPrefActionHandlerImpl) {
        Intrinsics.checkNotNullParameter(communicationPrefActionHandlerImpl, "<set-?>");
        this.actionHandler = communicationPrefActionHandlerImpl;
    }

    public final void setChannelFormActionHandler(@NotNull ChannelFormActionHandler channelFormActionHandler) {
        Intrinsics.checkNotNullParameter(channelFormActionHandler, "<set-?>");
        this.channelFormActionHandler = channelFormActionHandler;
    }

    public final void setNavController(@NotNull C33721b0 c33721b0) {
        Intrinsics.checkNotNullParameter(c33721b0, "<set-?>");
        this.navController = c33721b0;
    }

    public final void setNotificationManagerCompatProvider(@NotNull NotificationManagerCompatProvider notificationManagerCompatProvider) {
        Intrinsics.checkNotNullParameter(notificationManagerCompatProvider, "<set-?>");
        this.notificationManagerCompatProvider = notificationManagerCompatProvider;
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

    public final void setWebviewBuilderSource(@NotNull WebviewBuilderSource webviewBuilderSource) {
        Intrinsics.checkNotNullParameter(webviewBuilderSource, "<set-?>");
        this.webviewBuilderSource = webviewBuilderSource;
    }
}
