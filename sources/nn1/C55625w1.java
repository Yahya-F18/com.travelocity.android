package nn1;

import a03.C0083j;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import androidx.view.C4095g1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.checkout.common.ModuleUpdateFailureEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleUpdateSuccessEvent;
import du3.C23268a;
import ge.EgdsToast;
import hz2.C33416e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm1.C37256n;
import jm1.C37276t1;
import jm1.C37282v1;
import jm1.C37285w1;
import jm1.ServerSideSignalPayload;
import ke.UiBanner;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.UISignalPayloadSharedInput;
import md0.UISignalSummaryInput;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p539qh.LoyaltySaveYourWayBannerCardMutation;
import p692w4.AbstractC78835a;
import p692w4.C78837c;
import rz2.C66892f0;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import uz2.EGError;
import vj0.InterfaceC77835d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LoyaltySaveYourWayViewModel.kt */
@Metadata(m122959d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \\2\u00020\u0001:\u0001]B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J]\u0010#\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u00192\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\n0\u001c2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$JQ\u0010)\u001a\u00020\n2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00192\u0006\u0010(\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b)\u0010*J/\u00100\u001a\u00020/2\u0006\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\rH\u0002¢\u0006\u0004\b0\u00101J'\u00105\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u000102H\u0002¢\u0006\u0004\b5\u00106R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001c\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001f\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u001c\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010?R\"\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110A8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bI\u0010C\u001a\u0004\bJ\u0010ER\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\r0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR(\u0010V\u001a\b\u0012\u0004\u0012\u00020\r0O8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\u0010¨\u0006^"}, m122960d2 = {"Lnn1/w1;", "Landroidx/lifecycle/d1;", "Lvj0/d;", "signalProvider", "La03/j;", "sharedUIMutationViewModel", "<init>", "(Lvj0/d;La03/j;)V", "Lnn1/k1;", "loyaltySYWError", "", "u3", "(Lnn1/k1;)V", "", "financialId", "B3", "(Ljava/lang/String;)V", "Lnn1/t1;", "loyaltySaveYourWayUIState", "C3", "(Lnn1/t1;)V", "Lnn1/j1;", "loyaltySYWDataOnRadioOptionsUpdate", "Lmd0/u40;", "contextInput", "Lkotlin/Function0;", "responseError", "responseSuccess", "Lkotlin/Function1;", "", "saveYourWayRadioButtonTracking", "Lmd0/xx1;", "lineOfBusinessDomain", "Ltz2/u;", "telemetryProvider", "D3", "(Lnn1/j1;Lmd0/u40;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lmd0/xx1;Ltz2/u;)V", "Luz2/d$c;", "Lqh/b$b;", "it", "checkoutSessionId", "A3", "(Luz2/d$c;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lmd0/xx1;Ltz2/u;)V", "context", "sessionId", "isSaveApplied", "financialAdjustmentId", "Lqh/b;", "t3", "(Lmd0/u40;Ljava/lang/String;ZLjava/lang/String;)Lqh/b;", "", "Lqh/b$h;", "signals", "z3", "(Lvj0/d;Ljava/util/List;)V", "d", "Lvj0/d;", "getSignalProvider", "()Lvj0/d;", "e", "La03/j;", "Law3/e0;", PhoneLaunchActivity.TAG, "Law3/e0;", "_oneKeyLoyaltySaveYourWayState", "Law3/s0;", "g", "Law3/s0;", "x3", "()Law3/s0;", "oneKeyLoyaltySaveYourWayState", "h", "_loyaltySaveYourWayUIState", "i", "w3", "Law3/d0;", "j", "Law3/d0;", "_toastMessage", "Law3/i0;", "k", "Law3/i0;", "y3", "()Law3/i0;", "setToastMessage$checkout_productionRelease", "(Law3/i0;)V", "toastMessage", "l", "Ljava/lang/String;", "v3", "()Ljava/lang/String;", "setFinancialId$checkout_productionRelease", "m", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nn1.w1 */
/* loaded from: classes18.dex */
public final class C55625w1 extends AbstractC4086d1 {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: n */
    public static final int f220382n = 8;

    /* renamed from: o */
    @NotNull
    public static final C4095g1.c f220383o;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d signalProvider;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C0083j sharedUIMutationViewModel;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<LoyaltySYWError> _oneKeyLoyaltySaveYourWayState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<LoyaltySYWError> oneKeyLoyaltySaveYourWayState;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<LoyaltySaveYourWayUIState> _loyaltySaveYourWayUIState;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<LoyaltySaveYourWayUIState> loyaltySaveYourWayUIState;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<String> _toastMessage;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5605i0<String> toastMessage;

    /* renamed from: l, reason: from kotlin metadata */
    public String financialId;

    /* compiled from: LoyaltySaveYourWayViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lnn1/w1$a;", "", "<init>", "()V", "Landroidx/lifecycle/g1$c;", "Factory", "Landroidx/lifecycle/g1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/lifecycle/g1$c;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nn1.w1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C4095g1.c m173528a() {
            return C55625w1.f220383o;
        }

        public Companion() {
        }
    }

    /* compiled from: LoyaltySaveYourWayViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.loyalty.LoyaltySaveYourWayViewModel$handleSuccessMutationResponse$1", m123675f = "LoyaltySaveYourWayViewModel.kt", m123676l = {141}, m123677m = "invokeSuspend")
    /* renamed from: nn1.w1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f220393d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f220394e;

        /* renamed from: f */
        public final /* synthetic */ LoyaltySaveYourWayBannerCardMutation.LoyaltySaveYourWayBannerCardMutation f220395f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74589u f220396g;

        /* renamed from: h */
        public final /* synthetic */ String f220397h;

        /* renamed from: i */
        public final /* synthetic */ xx1 f220398i;

        /* renamed from: j */
        public final /* synthetic */ C55625w1 f220399j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0<Unit> function0, LoyaltySaveYourWayBannerCardMutation.LoyaltySaveYourWayBannerCardMutation loyaltySaveYourWayBannerCardMutation, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, C55625w1 c55625w1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f220394e = function0;
            this.f220395f = loyaltySaveYourWayBannerCardMutation;
            this.f220396g = interfaceC74589u;
            this.f220397h = str;
            this.f220398i = xx1Var;
            this.f220399j = c55625w1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f220394e, this.f220395f, this.f220396g, this.f220397h, this.f220398i, this.f220399j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            EgdsToast egdsToast;
            String text;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f220393d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f220394e.invoke();
                LoyaltySaveYourWayBannerCardMutation.EgdsToast egdsToast2 = this.f220395f.getEgdsToast();
                if (egdsToast2 != null && (egdsToast = egdsToast2.getEgdsToast()) != null && (text = egdsToast.getText()) != null) {
                    InterfaceC5595d0 interfaceC5595d0 = this.f220399j._toastMessage;
                    this.f220393d = 1;
                    if (interfaceC5595d0.emit(text, this) == objM68194g) {
                        return objM68194g;
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            C37256n.f143137a.m111428d(this.f220396g, new ModuleUpdateSuccessEvent("LOYALTY_SAVE_YOUR_WAY_MODULE", null, null, this.f220397h, this.f220398i, 0L, null, 102, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    static {
        C78837c c78837c = new C78837c();
        c78837c.m247559a(Reflection.m123839c(C55625w1.class), new Function1() { // from class: nn1.v1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C55625w1.m173514q3((AbstractC78835a) obj);
            }
        });
        f220383o = c78837c.m247560b();
    }

    public C55625w1(@NotNull InterfaceC77835d signalProvider, @NotNull C0083j sharedUIMutationViewModel) {
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(sharedUIMutationViewModel, "sharedUIMutationViewModel");
        this.signalProvider = signalProvider;
        this.sharedUIMutationViewModel = sharedUIMutationViewModel;
        InterfaceC5597e0<LoyaltySYWError> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._oneKeyLoyaltySaveYourWayState = interfaceC5597e0M25784a;
        this.oneKeyLoyaltySaveYourWayState = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<LoyaltySaveYourWayUIState> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this._loyaltySaveYourWayUIState = interfaceC5597e0M25784a2;
        this.loyaltySaveYourWayUIState = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5595d0<String> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._toastMessage = interfaceC5595d0M25715b;
        this.toastMessage = C5608k.m25676a(interfaceC5595d0M25715b);
    }

    /* renamed from: E3 */
    public static final Unit m173511E3(C55625w1 c55625w1, Function0 function0, LoyaltySYWDataOnRadioOptionsUpdate loyaltySYWDataOnRadioOptionsUpdate, InterfaceC74589u interfaceC74589u, xx1 xx1Var, Function0 function02, AbstractC76863d it) {
        List listM123527n;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC76863d.Error) {
            c55625w1.m173519C3(new LoyaltySaveYourWayUIState(Boolean.FALSE, null, 2, null));
            function0.invoke();
            c55625w1.m173522u3(new LoyaltySYWError(loyaltySYWDataOnRadioOptionsUpdate.getErrorText(), loyaltySYWDataOnRadioOptionsUpdate.getPleaseTryAgain()));
            C37256n c37256n = C37256n.f143137a;
            AbstractC76863d.Error error = (AbstractC76863d.Error) it;
            List<EGError> listM240754c = error.m240754c();
            if (listM240754c != null) {
                List<EGError> list = listM240754c;
                listM123527n = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it4 = list.iterator();
                while (it4.hasNext()) {
                    listM123527n.add(((EGError) it4.next()).getMessage());
                }
            } else {
                listM123527n = C41063f.m123527n();
            }
            List list2 = listM123527n;
            String message = error.getThrowable().getMessage();
            if (message == null) {
                message = "unknown_error";
            }
            C37256n.m111425c(c37256n, interfaceC74589u, new ModuleUpdateFailureEvent("LOYALTY_SAVE_YOUR_WAY_MODULE", null, null, loyaltySYWDataOnRadioOptionsUpdate.getCheckoutSessionId(), xx1Var, list2, message, null, 134, null), null, 4, null);
        } else if (!(it instanceof AbstractC76863d.Loading)) {
            if (!(it instanceof AbstractC76863d.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            c55625w1.m173517A3((AbstractC76863d.Success) it, function02, function0, loyaltySYWDataOnRadioOptionsUpdate.getCheckoutSessionId(), xx1Var, interfaceC74589u);
        }
        return Unit.f159932a;
    }

    /* renamed from: q3 */
    public static final C55625w1 m173514q3(AbstractC78835a initializer) {
        Intrinsics.checkNotNullParameter(initializer, "$this$initializer");
        return new C55625w1(C33416e.f126056a.m99023f(), C66892f0.m209686k());
    }

    /* renamed from: A3 */
    public final void m173517A3(AbstractC76863d.Success<LoyaltySaveYourWayBannerCardMutation.Data> it, Function0<Unit> responseSuccess, Function0<Unit> responseError, String checkoutSessionId, xx1 lineOfBusinessDomain, InterfaceC74589u telemetryProvider) {
        LoyaltySaveYourWayBannerCardMutation.ErrorBanner errorBanner;
        UiBanner uiBanner;
        LoyaltySaveYourWayBannerCardMutation.ErrorBanner errorBanner2;
        UiBanner uiBanner2;
        m173519C3(new LoyaltySaveYourWayUIState(Boolean.FALSE, null, 2, null));
        InterfaceC77835d interfaceC77835d = this.signalProvider;
        LoyaltySaveYourWayBannerCardMutation.LoyaltySaveYourWayBannerCardMutation loyaltySaveYourWayBannerCardMutation = it.mo240752a().getLoyaltySaveYourWayBannerCardMutation();
        m173527z3(interfaceC77835d, loyaltySaveYourWayBannerCardMutation != null ? loyaltySaveYourWayBannerCardMutation.m194368e() : null);
        LoyaltySaveYourWayBannerCardMutation.LoyaltySaveYourWayBannerCardMutation loyaltySaveYourWayBannerCardMutation2 = it.mo240752a().getLoyaltySaveYourWayBannerCardMutation();
        if (loyaltySaveYourWayBannerCardMutation2 != null && loyaltySaveYourWayBannerCardMutation2.getSuccess()) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(responseSuccess, loyaltySaveYourWayBannerCardMutation2, telemetryProvider, checkoutSessionId, lineOfBusinessDomain, this, null), 3, null);
            return;
        }
        responseError.invoke();
        LoyaltySaveYourWayBannerCardMutation.LoyaltySaveYourWayBannerCardMutation loyaltySaveYourWayBannerCardMutation3 = it.mo240752a().getLoyaltySaveYourWayBannerCardMutation();
        String heading = (loyaltySaveYourWayBannerCardMutation3 == null || (errorBanner2 = loyaltySaveYourWayBannerCardMutation3.getErrorBanner()) == null || (uiBanner2 = errorBanner2.getUiBanner()) == null) ? null : uiBanner2.getHeading();
        LoyaltySaveYourWayBannerCardMutation.LoyaltySaveYourWayBannerCardMutation loyaltySaveYourWayBannerCardMutation4 = it.mo240752a().getLoyaltySaveYourWayBannerCardMutation();
        m173522u3(new LoyaltySYWError(heading, (loyaltySaveYourWayBannerCardMutation4 == null || (errorBanner = loyaltySaveYourWayBannerCardMutation4.getErrorBanner()) == null || (uiBanner = errorBanner.getUiBanner()) == null) ? null : uiBanner.getMessage()));
        C37256n c37256n = C37256n.f143137a;
        List listM123527n = C41063f.m123527n();
        LoyaltySaveYourWayBannerCardMutation.LoyaltySaveYourWayBannerCardMutation loyaltySaveYourWayBannerCardMutation5 = it.mo240752a().getLoyaltySaveYourWayBannerCardMutation();
        C37256n.m111425c(c37256n, telemetryProvider, new ModuleUpdateFailureEvent("LOYALTY_SAVE_YOUR_WAY_MODULE", null, null, checkoutSessionId, lineOfBusinessDomain, listM123527n, "Mutation Response is " + (loyaltySaveYourWayBannerCardMutation5 != null ? Boolean.valueOf(loyaltySaveYourWayBannerCardMutation5.getSuccess()) : null), null, 134, null), null, 4, null);
    }

    /* renamed from: B3 */
    public final void m173518B3(String financialId) {
        this.financialId = financialId;
    }

    /* renamed from: C3 */
    public final void m173519C3(@NotNull LoyaltySaveYourWayUIState loyaltySaveYourWayUIState) {
        Intrinsics.checkNotNullParameter(loyaltySaveYourWayUIState, "loyaltySaveYourWayUIState");
        this._loyaltySaveYourWayUIState.setValue(loyaltySaveYourWayUIState);
    }

    /* renamed from: D3 */
    public final void m173520D3(@NotNull final LoyaltySYWDataOnRadioOptionsUpdate loyaltySYWDataOnRadioOptionsUpdate, @NotNull ContextInput contextInput, @NotNull final Function0<Unit> responseError, @NotNull final Function0<Unit> responseSuccess, @NotNull Function1<? super Boolean, Unit> saveYourWayRadioButtonTracking, @NotNull final xx1 lineOfBusinessDomain, @NotNull final InterfaceC74589u telemetryProvider) {
        Intrinsics.checkNotNullParameter(loyaltySYWDataOnRadioOptionsUpdate, "loyaltySYWDataOnRadioOptionsUpdate");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(responseError, "responseError");
        Intrinsics.checkNotNullParameter(responseSuccess, "responseSuccess");
        Intrinsics.checkNotNullParameter(saveYourWayRadioButtonTracking, "saveYourWayRadioButtonTracking");
        Intrinsics.checkNotNullParameter(lineOfBusinessDomain, "lineOfBusinessDomain");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        saveYourWayRadioButtonTracking.invoke(Boolean.valueOf(loyaltySYWDataOnRadioOptionsUpdate.getIsSaveApplied()));
        C0083j.m233s3(this.sharedUIMutationViewModel, m173521t3(contextInput, loyaltySYWDataOnRadioOptionsUpdate.getCheckoutSessionId(), loyaltySYWDataOnRadioOptionsUpdate.getIsSaveApplied(), loyaltySYWDataOnRadioOptionsUpdate.getFinancialAdjustmentId()), null, new Function1() { // from class: nn1.u1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C55625w1.m173511E3(this.f220347d, responseError, loyaltySYWDataOnRadioOptionsUpdate, telemetryProvider, lineOfBusinessDomain, responseSuccess, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: t3 */
    public final LoyaltySaveYourWayBannerCardMutation m173521t3(ContextInput context, String sessionId, boolean isSaveApplied, String financialAdjustmentId) {
        return new LoyaltySaveYourWayBannerCardMutation(context, sessionId, financialAdjustmentId, isSaveApplied);
    }

    /* renamed from: u3 */
    public final void m173522u3(LoyaltySYWError loyaltySYWError) {
        this._oneKeyLoyaltySaveYourWayState.setValue(loyaltySYWError);
    }

    /* renamed from: v3, reason: from getter */
    public final String getFinancialId() {
        return this.financialId;
    }

    @NotNull
    /* renamed from: w3 */
    public final InterfaceC5625s0<LoyaltySaveYourWayUIState> m173524w3() {
        return this.loyaltySaveYourWayUIState;
    }

    @NotNull
    /* renamed from: x3 */
    public final InterfaceC5625s0<LoyaltySYWError> m173525x3() {
        return this.oneKeyLoyaltySaveYourWayState;
    }

    @NotNull
    /* renamed from: y3 */
    public final InterfaceC5605i0<String> m173526y3() {
        return this.toastMessage;
    }

    /* renamed from: z3 */
    public final void m173527z3(InterfaceC77835d signalProvider, List<LoyaltySaveYourWayBannerCardMutation.UiSignal> signals) {
        if (signals != null) {
            for (LoyaltySaveYourWayBannerCardMutation.UiSignal uiSignal : signals) {
                String topic = uiSignal.getTopic();
                ArrayList arrayList = null;
                if (C41405k.m130398A(topic, "SIGNAL_TYPE_INVALID", true)) {
                    String signalUrn = uiSignal.getPayload().getSignalUrn();
                    AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                    List<LoyaltySaveYourWayBannerCardMutation.SignalDetail> listM194370b = uiSignal.getPayload().m194370b();
                    if (listM194370b != null) {
                        List<LoyaltySaveYourWayBannerCardMutation.SignalDetail> list = listM194370b;
                        arrayList = new ArrayList(C41064g.m123540y(list, 10));
                        for (LoyaltySaveYourWayBannerCardMutation.SignalDetail signalDetail : list) {
                            AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
                            arrayList.add(new UISignalSummaryInput(companion2.m146518b(signalDetail.getDescription()), signalDetail.getReasonUrn(), companion2.m146517a(), companion2.m146518b(signalDetail.getSummary())));
                        }
                    }
                    signalProvider.publish(new C37282v1(signalUrn, new UISignalPayloadSharedInput("LOYALTY_SAVE_YOUR_WAY_MODULE", companion.m146518b(arrayList), uiSignal.getPayload().getSignalUrn())));
                } else {
                    signalProvider.publish(new C37276t1("LOYALTY_SAVE_YOUR_WAY_MODULE", new ServerSideSignalPayload(C37285w1.m111468a(topic), null, 2, null)));
                }
            }
        }
    }
}
