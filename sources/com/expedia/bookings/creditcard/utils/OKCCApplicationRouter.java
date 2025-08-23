package com.expedia.bookings.creditcard.utils;

import android.content.Context;
import android.content.Intent;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.creditcard.presentation.application.webview.CreditCardApplicationWebViewActivity;
import com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageActivity;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.expedia.creditcard.application.data.model.CreditCardNavigationType;
import com.expedia.creditcard.application.presentation.CreditCardApplicationActivity;
import du3.C23268a;
import fw3.C28469j;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.la0;
import md0.pa0;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: OKCCApplicationRouter.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J;\u0010\u001a\u001a\n \u0019*\u0004\u0018\u00010\u00160\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u0018JM\u0010 \u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\u00020\u001f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0\"H\u0007¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00103\u001a\u00020.8FX\u0087\u0004¢\u0006\f\u0012\u0004\b1\u00102\u001a\u0004\b/\u00100¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/utils/OKCCApplicationRouter;", "", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/expedia/bookings/creditcard/utils/NavigationTypeEvaluator;", "navigationTypeEvaluator", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lkotlin/coroutines/CoroutineContext;Lcom/expedia/bookings/creditcard/utils/NavigationTypeEvaluator;)V", "Landroid/content/Context;", "context", "", "url", "Lmd0/pa0;", CreditCardApplicationActivity.CREDIT_CARD_TYPE, "Lmd0/la0;", CreditCardApplicationActivity.SOURCE_PAGE, "Landroid/content/Intent;", "navigateToNativeApplication", "(Landroid/content/Context;Ljava/lang/String;Lmd0/pa0;Lmd0/la0;)Landroid/content/Intent;", "kotlin.jvm.PlatformType", "navigateToWebView", "Lf/b;", "resultLauncher", "", "addPillarPageToStack", "", "routeToApplication", "(Landroid/content/Context;Ljava/lang/String;Lmd0/pa0;Lmd0/la0;Lf/b;Z)V", "Lkotlin/Function0;", "onLoggedIn", "subscribeToLoggedInEvent", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "Lkotlin/coroutines/CoroutineContext;", "Lcom/expedia/bookings/creditcard/utils/NavigationTypeEvaluator;", "Lxv3/b2;", "loginStateJob", "Lxv3/b2;", "Lcom/expedia/bookings/creditcard/presentation/pillarpage/CreditCardPillarPageActivity$Companion;", "getPillarPageActivityIntentBuilder", "()Lcom/expedia/bookings/creditcard/presentation/pillarpage/CreditCardPillarPageActivity$Companion;", "getPillarPageActivityIntentBuilder$annotations", "()V", "pillarPageActivityIntentBuilder", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class OKCCApplicationRouter {
    public static final int $stable = 8;

    @NotNull
    private final CoroutineContext coroutineContext;
    private InterfaceC84046b2 loginStateJob;

    @NotNull
    private final NavigationTypeEvaluator navigationTypeEvaluator;

    @NotNull
    private final SignInLauncher signInLauncher;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    @NotNull
    private final UserState userState;

    /* compiled from: OKCCApplicationRouter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CreditCardNavigationType.values().length];
            try {
                iArr[CreditCardNavigationType.NATIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CreditCardNavigationType.WEBVIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: OKCCApplicationRouter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.creditcard.utils.OKCCApplicationRouter$subscribeToLoggedInEvent$1", m123675f = "OKCCApplicationRouter.kt", m123676l = {97}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.creditcard.utils.OKCCApplicationRouter$subscribeToLoggedInEvent$1 */
    public static final class C107591 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onLoggedIn;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C107591(Function0<Unit> function0, Continuation<? super C107591> continuation) {
            super(2, continuation);
            this.$onLoggedIn = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OKCCApplicationRouter.this.new C107591(this.$onLoggedIn, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C28469j.m84800b(OKCCApplicationRouter.this.userLoginStateChangeListener.getUserLoginStateChanged()));
                final Function0<Unit> function0 = this.$onLoggedIn;
                final OKCCApplicationRouter oKCCApplicationRouter = OKCCApplicationRouter.this;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.creditcard.utils.OKCCApplicationRouter.subscribeToLoggedInEvent.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                        if (z14) {
                            function0.invoke();
                            InterfaceC84046b2 interfaceC84046b2 = oKCCApplicationRouter.loginStateJob;
                            if (interfaceC84046b2 != null) {
                                InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
                            }
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604iM25707t.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C107591) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public OKCCApplicationRouter(@NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull UserState userState, @NotNull SignInLauncher signInLauncher, @BexDispatcher(BexDispatchers.DEFAULT) @NotNull CoroutineContext coroutineContext, @NotNull NavigationTypeEvaluator navigationTypeEvaluator) {
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(navigationTypeEvaluator, "navigationTypeEvaluator");
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.userState = userState;
        this.signInLauncher = signInLauncher;
        this.coroutineContext = coroutineContext;
        this.navigationTypeEvaluator = navigationTypeEvaluator;
    }

    private final Intent navigateToNativeApplication(Context context, String url, pa0 creditCardType, la0 sourcePage) {
        return CreditCardApplicationActivity.INSTANCE.createIntent(context, url, creditCardType, sourcePage);
    }

    private final Intent navigateToWebView(Context context, String url, pa0 creditCardType, la0 sourcePage) {
        return new CreditCardApplicationWebViewActivity.IntentBuilder(context, url, sourcePage, creditCardType).getIntent();
    }

    public static /* synthetic */ Intent navigateToWebView$default(OKCCApplicationRouter oKCCApplicationRouter, Context context, String str, pa0 pa0Var, la0 la0Var, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            pa0Var = null;
        }
        return oKCCApplicationRouter.navigateToWebView(context, str, pa0Var, la0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void routeToApplication$default(OKCCApplicationRouter oKCCApplicationRouter, Context context, String str, pa0 pa0Var, la0 la0Var, AbstractC26144b abstractC26144b, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            pa0Var = null;
        }
        if ((i14 & 16) != 0) {
            abstractC26144b = null;
        }
        if ((i14 & 32) != 0) {
            z14 = false;
        }
        oKCCApplicationRouter.routeToApplication(context, str, pa0Var, la0Var, abstractC26144b, z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit routeToApplication$lambda$0(OKCCApplicationRouter oKCCApplicationRouter, Context context, String str, pa0 pa0Var, la0 la0Var, AbstractC26144b abstractC26144b) {
        Intent intentNavigateToNativeApplication;
        int i14 = WhenMappings.$EnumSwitchMapping$0[oKCCApplicationRouter.navigationTypeEvaluator.getNavigationType().ordinal()];
        if (i14 == 1) {
            intentNavigateToNativeApplication = oKCCApplicationRouter.navigateToNativeApplication(context, str, pa0Var, la0Var);
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            intentNavigateToNativeApplication = oKCCApplicationRouter.navigateToWebView(context, str, pa0Var, la0Var);
        }
        if (abstractC26144b != null) {
            abstractC26144b.m77483a(intentNavigateToNativeApplication);
        } else {
            context.startActivity(intentNavigateToNativeApplication);
        }
        return Unit.f159932a;
    }

    @NotNull
    public final CreditCardPillarPageActivity.Companion getPillarPageActivityIntentBuilder() {
        return CreditCardPillarPageActivity.Companion;
    }

    public final void routeToApplication(@NotNull final Context context, @NotNull final String url, final pa0 creditCardType, @NotNull final la0 sourcePage, final AbstractC26144b<Intent> resultLauncher, boolean addPillarPageToStack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        if (addPillarPageToStack) {
            context.startActivity(getPillarPageActivityIntentBuilder().createIntent(context, url));
        }
        if (!this.userState.isUserAuthenticated()) {
            this.signInLauncher.goToSignIn(context, new SignInOptions(false, false, null, false, null, null, 54, null));
        }
        subscribeToLoggedInEvent(new Function0() { // from class: com.expedia.bookings.creditcard.utils.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OKCCApplicationRouter.routeToApplication$lambda$0(this.f48229d, context, url, creditCardType, sourcePage, resultLauncher);
            }
        });
    }

    public final void subscribeToLoggedInEvent(@NotNull Function0<Unit> onLoggedIn) {
        Intrinsics.checkNotNullParameter(onLoggedIn, "onLoggedIn");
        if (this.userState.isUserAuthenticated()) {
            onLoggedIn.invoke();
        } else {
            this.loginStateJob = C84086k.m264625d(C84107p0.m264714a(this.coroutineContext), null, null, new C107591(onLoggedIn, null), 3, null);
        }
    }

    public static /* synthetic */ void getPillarPageActivityIntentBuilder$annotations() {
    }
}
