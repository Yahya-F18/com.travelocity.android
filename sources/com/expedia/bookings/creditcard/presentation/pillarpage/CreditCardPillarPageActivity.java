package com.expedia.bookings.creditcard.presentation.pillarpage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.C1525t;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import androidx.view.result.ActivityResult;
import aw3.C5608k;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageEvent;
import com.expedia.bookings.creditcard.utils.OKCCApplicationRouter;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.creditcard.application.presentation.CreditCardApplicationActivity;
import com.expedia.creditcard.pillarpage.CreditCardPillarPageScreenKt;
import com.expedia.creditcard.utils.CreditCardInternalLinkRouter;
import du3.C23268a;
import hu1.C33052b;
import hz2.C33416e;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import md0.la0;
import md0.pa0;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;
import p224f.InterfaceC26143a;
import p255g.C28658m;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import vj0.InterfaceC77835d;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: CreditCardPillarPageActivity.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0014\u0010\u0013J!\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001b\u0010\u0003R\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R.\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b2\u00103\u0012\u0004\b8\u0010\u0003\u001a\u0004\b4\u00105\"\u0004\b6\u00107R!\u0010>\u001a\u0002098FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b:\u0010,\u0012\u0004\b=\u0010\u0003\u001a\u0004\b;\u0010<¨\u0006@"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/pillarpage/CreditCardPillarPageActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", CreditCardApplicationActivity.LANDING_URL, "Content", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "registerForActivityResult", "Lxv3/b2;", "subscribeToEvents", "()Lxv3/b2;", "link", "handleInternalLink", "(Ljava/lang/String;)V", "handleIneligibleBannerInternalLink", "url", "Lmd0/pa0;", CreditCardApplicationActivity.CREDIT_CARD_TYPE, "goToApplicationForm", "(Ljava/lang/String;Lmd0/pa0;)V", "refreshPillarPage", "trackPageLoad", "Lcom/expedia/creditcard/utils/CreditCardInternalLinkRouter;", "internalLinkRouter", "Lcom/expedia/creditcard/utils/CreditCardInternalLinkRouter;", "getInternalLinkRouter", "()Lcom/expedia/creditcard/utils/CreditCardInternalLinkRouter;", "setInternalLinkRouter", "(Lcom/expedia/creditcard/utils/CreditCardInternalLinkRouter;)V", "Lcom/expedia/bookings/creditcard/utils/OKCCApplicationRouter;", "applicationRouter", "Lcom/expedia/bookings/creditcard/utils/OKCCApplicationRouter;", "getApplicationRouter", "()Lcom/expedia/bookings/creditcard/utils/OKCCApplicationRouter;", "setApplicationRouter", "(Lcom/expedia/bookings/creditcard/utils/OKCCApplicationRouter;)V", "Lcom/expedia/bookings/creditcard/presentation/pillarpage/CreditCardPillarPageViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/bookings/creditcard/presentation/pillarpage/CreditCardPillarPageViewModel;", "viewModel", "Lf/b;", "Landroid/content/Intent;", "resultLauncher", "Lf/b;", "getResultLauncher", "()Lf/b;", "setResultLauncher", "(Lf/b;)V", "getResultLauncher$annotations", "Lvj0/d;", "sharedUiSignalProvider$delegate", "getSharedUiSignalProvider", "()Lvj0/d;", "getSharedUiSignalProvider$annotations", "sharedUiSignalProvider", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class CreditCardPillarPageActivity extends Hilt_CreditCardPillarPageActivity {

    @NotNull
    public static final String DEEPLINK_URL_KEY = "deeplinkUrl";
    public OKCCApplicationRouter applicationRouter;
    public CreditCardInternalLinkRouter internalLinkRouter;
    public AbstractC26144b<Intent> resultLauncher;

    /* renamed from: sharedUiSignalProvider$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sharedUiSignalProvider = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.creditcard.presentation.pillarpage.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CreditCardPillarPageActivity.sharedUiSignalProvider_delegate$lambda$0();
        }
    });

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: CreditCardPillarPageActivity.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/pillarpage/CreditCardPillarPageActivity$Companion;", "", "<init>", "()V", "DEEPLINK_URL_KEY", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "deepLinkUrl", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, String str, int i14, Object obj) {
            if ((i14 & 2) != 0) {
                str = null;
            }
            return companion.createIntent(context, str);
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, String deepLinkUrl) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) CreditCardPillarPageActivity.class);
            intent.setFlags(603979776);
            intent.putExtra("deeplinkUrl", deepLinkUrl);
            return intent;
        }

        private Companion() {
        }
    }

    /* compiled from: CreditCardPillarPageActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageActivity$subscribeToEvents$1", m123675f = "CreditCardPillarPageActivity.kt", m123676l = {81}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageActivity$subscribeToEvents$1 */
    public static final class C107521 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: CreditCardPillarPageActivity.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageActivity$subscribeToEvents$1$1", m123675f = "CreditCardPillarPageActivity.kt", m123676l = {82}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageActivity$subscribeToEvents$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CreditCardPillarPageActivity this$0;

            /* compiled from: CreditCardPillarPageActivity.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", "Lcom/expedia/bookings/creditcard/presentation/pillarpage/CreditCardPillarPageEvent;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageActivity$subscribeToEvents$1$1$1", m123675f = "CreditCardPillarPageActivity.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageActivity$subscribeToEvents$1$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C893911 extends SuspendLambda implements Function2<CreditCardPillarPageEvent, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ CreditCardPillarPageActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C893911(CreditCardPillarPageActivity creditCardPillarPageActivity, Continuation<? super C893911> continuation) {
                    super(2, continuation);
                    this.this$0 = creditCardPillarPageActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C893911 c893911 = new C893911(this.this$0, continuation);
                    c893911.L$0 = obj;
                    return c893911;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CreditCardPillarPageEvent creditCardPillarPageEvent, Continuation<? super Unit> continuation) {
                    return ((C893911) create(creditCardPillarPageEvent, continuation)).invokeSuspend(Unit.f159932a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    CreditCardPillarPageEvent creditCardPillarPageEvent = (CreditCardPillarPageEvent) this.L$0;
                    if (!(creditCardPillarPageEvent instanceof CreditCardPillarPageEvent.NavigateToWebViewApplication)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    CreditCardPillarPageEvent.NavigateToWebViewApplication navigateToWebViewApplication = (CreditCardPillarPageEvent.NavigateToWebViewApplication) creditCardPillarPageEvent;
                    this.this$0.goToApplicationForm(navigateToWebViewApplication.getLandingUrl(), navigateToWebViewApplication.getCreditCardType());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(CreditCardPillarPageActivity creditCardPillarPageActivity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = creditCardPillarPageActivity;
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
                    InterfaceC5605i0<CreditCardPillarPageEvent> events = this.this$0.getViewModel().getEvents();
                    C893911 c893911 = new C893911(this.this$0, null);
                    this.label = 1;
                    if (C5608k.m25696k(events, c893911, this) == objM68194g) {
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

        public C107521(Continuation<? super C107521> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CreditCardPillarPageActivity.this.new C107521(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                CreditCardPillarPageActivity creditCardPillarPageActivity = CreditCardPillarPageActivity.this;
                AbstractC4126q.b bVar = AbstractC4126q.b.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(creditCardPillarPageActivity, null);
                this.label = 1;
                if (C4124p0.m18742b(creditCardPillarPageActivity, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C107521) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CreditCardPillarPageActivity() {
        final Function0 function0 = null;
        this.viewModel = new C4092f1(Reflection.m123839c(CreditCardPillarPageViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageActivity$special$$inlined$viewModels$default$3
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
    public static final Unit Content$lambda$6(CreditCardPillarPageActivity creditCardPillarPageActivity, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        creditCardPillarPageActivity.Content(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, String str) {
        return INSTANCE.createIntent(context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CreditCardPillarPageViewModel getViewModel() {
        return (CreditCardPillarPageViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerForActivityResult$lambda$7(CreditCardPillarPageActivity creditCardPillarPageActivity, ActivityResult activityResult) {
        int iM4785b = activityResult.m4785b();
        if (iM4785b == -1 || iM4785b == 0) {
            creditCardPillarPageActivity.refreshPillarPage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC77835d sharedUiSignalProvider_delegate$lambda$0() {
        return C33416e.f126056a.m99023f();
    }

    public final void Content(String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(621347625);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(621347625, i15, -1, "com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageActivity.Content (CreditCardPillarPageActivity.kt:58)");
            }
            C1525t onBackPressedDispatcher = getOnBackPressedDispatcher();
            interfaceC3048aMo12172C.mo12271u(-1533555973);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(onBackPressedDispatcher);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new CreditCardPillarPageActivity$Content$1$1(onBackPressedDispatcher);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Function0 function0 = (Function0) ((KFunction) objMo12199O);
            CreditCardPillarPageViewModel viewModel = getViewModel();
            interfaceC3048aMo12172C.mo12271u(-1533553750);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new CreditCardPillarPageActivity$Content$2$1(viewModel);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Function2 function2 = (Function2) ((KFunction) objMo12199O2);
            interfaceC3048aMo12172C.mo12271u(-1533551895);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new CreditCardPillarPageActivity$Content$3$1(this);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Function1 function1 = (Function1) ((KFunction) objMo12199O3);
            interfaceC3048aMo12172C.mo12271u(-1533549543);
            boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new CreditCardPillarPageActivity$Content$4$1(this);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Function1 function12 = (Function1) ((KFunction) objMo12199O4);
            CreditCardPillarPageViewModel viewModel2 = getViewModel();
            interfaceC3048aMo12172C.mo12271u(-1533546801);
            boolean zMo12203Q5 = interfaceC3048aMo12172C.mo12203Q(viewModel2);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new CreditCardPillarPageActivity$Content$5$1(viewModel2);
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            str2 = str;
            CreditCardPillarPageScreenKt.CreditCardPillarPageScreen(null, str2, function0, function2, function1, function12, (Function0) ((KFunction) objMo12199O5), interfaceC3048aMo12172C, (i15 << 3) & 112, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.creditcard.presentation.pillarpage.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CreditCardPillarPageActivity.Content$lambda$6(this.f48224d, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final OKCCApplicationRouter getApplicationRouter() {
        OKCCApplicationRouter oKCCApplicationRouter = this.applicationRouter;
        if (oKCCApplicationRouter != null) {
            return oKCCApplicationRouter;
        }
        Intrinsics.m123828w("applicationRouter");
        return null;
    }

    @NotNull
    public final CreditCardInternalLinkRouter getInternalLinkRouter() {
        CreditCardInternalLinkRouter creditCardInternalLinkRouter = this.internalLinkRouter;
        if (creditCardInternalLinkRouter != null) {
            return creditCardInternalLinkRouter;
        }
        Intrinsics.m123828w("internalLinkRouter");
        return null;
    }

    @NotNull
    public final AbstractC26144b<Intent> getResultLauncher() {
        AbstractC26144b<Intent> abstractC26144b = this.resultLauncher;
        if (abstractC26144b != null) {
            return abstractC26144b;
        }
        Intrinsics.m123828w("resultLauncher");
        return null;
    }

    @NotNull
    public final InterfaceC77835d getSharedUiSignalProvider() {
        return (InterfaceC77835d) this.sharedUiSignalProvider.getValue();
    }

    public final void goToApplicationForm(@NotNull String url, pa0 creditCardType) {
        Intrinsics.checkNotNullParameter(url, "url");
        OKCCApplicationRouter.routeToApplication$default(getApplicationRouter(), this, url, creditCardType, la0.f194910g, getResultLauncher(), false, 32, null);
    }

    public final void handleIneligibleBannerInternalLink(@NotNull String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        getInternalLinkRouter().route(link, this, CreditCardInternalLinkRouter.RouteMode.AUTO);
    }

    public final void handleInternalLink(@NotNull String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        getInternalLinkRouter().route(link, this, CreditCardInternalLinkRouter.RouteMode.WEBVIEW);
    }

    @Override // com.expedia.bookings.creditcard.presentation.pillarpage.Hilt_CreditCardPillarPageActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle extras = getIntent().getExtras();
        final String string = extras != null ? extras.getString("deeplinkUrl") : null;
        trackPageLoad();
        registerForActivityResult();
        subscribeToEvents();
        AppThemeKt.setAppContent$default(this, null, C76975c.m241306c(285870440, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageActivity.onCreate.1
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
                    C3049b.m12472S(285870440, i14, -1, "com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageActivity.onCreate.<anonymous> (CreditCardPillarPageActivity.kt:53)");
                }
                CreditCardPillarPageActivity.this.Content(string, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    public final void refreshPillarPage() {
        getSharedUiSignalProvider().publish(C33052b.f124587a);
    }

    public final void registerForActivityResult() {
        setResultLauncher(registerForActivityResult(new C28658m(), new InterfaceC26143a() { // from class: com.expedia.bookings.creditcard.presentation.pillarpage.b
            @Override // p224f.InterfaceC26143a
            /* renamed from: a */
            public final void mo18211a(Object obj) {
                CreditCardPillarPageActivity.registerForActivityResult$lambda$7(this.f48227a, (ActivityResult) obj);
            }
        }));
    }

    public final void setApplicationRouter(@NotNull OKCCApplicationRouter oKCCApplicationRouter) {
        Intrinsics.checkNotNullParameter(oKCCApplicationRouter, "<set-?>");
        this.applicationRouter = oKCCApplicationRouter;
    }

    public final void setInternalLinkRouter(@NotNull CreditCardInternalLinkRouter creditCardInternalLinkRouter) {
        Intrinsics.checkNotNullParameter(creditCardInternalLinkRouter, "<set-?>");
        this.internalLinkRouter = creditCardInternalLinkRouter;
    }

    public final void setResultLauncher(@NotNull AbstractC26144b<Intent> abstractC26144b) {
        Intrinsics.checkNotNullParameter(abstractC26144b, "<set-?>");
        this.resultLauncher = abstractC26144b;
    }

    @NotNull
    public final InterfaceC84046b2 subscribeToEvents() {
        return C84086k.m264625d(C4151y.m18797a(this), null, null, new C107521(null), 3, null);
    }

    public final void trackPageLoad() {
        getViewModel().trackPageLoad();
    }

    public static /* synthetic */ void getResultLauncher$annotations() {
    }

    public static /* synthetic */ void getSharedUiSignalProvider$annotations() {
    }
}
