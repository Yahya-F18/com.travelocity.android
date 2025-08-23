package vn1;

import android.content.res.Resources;
import androidx.compose.foundation.relocation.C2308d;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.apollographql.apollo.exception.ApolloNetworkException;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21575f;
import db3.C21585p;
import du3.C23268a;
import java.util.Locale;
import java.util.Map;
import jm1.C37252m;
import jm1.C37276t1;
import jm1.C37278u0;
import jm1.C37281v0;
import jm1.C37290y0;
import jm1.C37293z0;
import jm1.EnumC37216d;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.NotificationInModuleMessageInput;
import md0.NotificationOptionalContextInput;
import md0.af2;
import md0.sf2;
import md0.ue2;
import md0.ve2;
import md0.xx1;
import md0.zl2;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p658v0.C76975c;
import p740xh.MessageModuleData;
import ru.InsurtechSignal;
import sn1.C69418j;
import un1.C76094b;
import un1.CheckoutValidationState;
import un1.ModuleValidationState;
import vj0.InterfaceC77835d;
import vn1.AbstractC78084e;
import vn1.C78097n;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;
import ym1.ErrorScreenIdentifiers;

/* compiled from: ErrorMessageComponent.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aA\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a;\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001aS\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a+\u0010\u001a\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001e²\u0006\u000e\u0010\u001d\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "checkoutSessionId", "", "isMultipleErrorHandlingEnabled", "Lkotlin/Function1;", "Lym1/a;", "", "navigateToError", "n", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "errorCount", "scrollToModuleName", "k", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;IZLjava/lang/String;Landroidx/compose/runtime/a;II)V", "errorToken", "Ljm1/d;", "signalType", "Lmd0/te2;", "inModuleMessageInput", "g", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljm1/d;Lkotlin/jvm/functions/Function1;Lmd0/te2;Landroidx/compose/runtime/a;II)V", "Lxh/v;", "data", "i", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lxh/v;Landroidx/compose/runtime/a;II)V", "Lvn1/e;", "errorBannerType", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vn1.n */
/* loaded from: classes18.dex */
public final class C78097n {

    /* compiled from: ErrorMessageComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vn1.n$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f319948d;

        /* renamed from: e */
        public final /* synthetic */ String f319949e;

        /* renamed from: f */
        public final /* synthetic */ NotificationInModuleMessageInput f319950f;

        /* renamed from: g */
        public final /* synthetic */ String f319951g;

        /* renamed from: h */
        public final /* synthetic */ EnumC37216d f319952h;

        /* renamed from: i */
        public final /* synthetic */ Function1<ErrorScreenIdentifiers, Unit> f319953i;

        /* compiled from: ErrorMessageComponent.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.messageModule.components.ErrorMessageComponentKt$CheckoutErrorTokenErrorMessage$1$3$1", m123675f = "ErrorMessageComponent.kt", m123676l = {360}, m123677m = "invokeSuspend")
        /* renamed from: vn1.n$a$a, reason: collision with other inner class name */
        public static final class C90254a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f319954d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC2306b f319955e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90254a(InterfaceC2306b interfaceC2306b, Continuation<? super C90254a> continuation) {
                super(2, continuation);
                this.f319955e = interfaceC2306b;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90254a(this.f319955e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f319954d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC2306b interfaceC2306b = this.f319955e;
                    this.f319954d = 1;
                    if (InterfaceC2306b.m8646b(interfaceC2306b, null, this, 1, null) == objM68194g) {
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
                return ((C90254a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, String str, NotificationInModuleMessageInput notificationInModuleMessageInput, String str2, EnumC37216d enumC37216d, Function1<? super ErrorScreenIdentifiers, Unit> function1) {
            this.f319948d = modifier;
            this.f319949e = str;
            this.f319950f = notificationInModuleMessageInput;
            this.f319951g = str2;
            this.f319952h = enumC37216d;
            this.f319953i = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m245382i(String str) {
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m245383k(String str) {
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m245384h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(272878200, i14, -1, "com.eg.shareduicomponents.checkout.messageModule.components.CheckoutErrorTokenErrorMessage.<anonymous> (ErrorMessageComponent.kt:331)");
            }
            InterfaceC2306b interfaceC2306bM8649a = C2308d.m8649a();
            Modifier modifierM15206a = C3519q2.m15206a(C2308d.m8650b(this.f319948d, interfaceC2306bM8649a), "errorTokenMessageComponent");
            zl2 zl2Var = zl2.f207712h;
            af2 af2Var = af2.f187796i;
            xx1 xx1Var = xx1.f206408l;
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0.Present presentM146518b = companion.m146518b(new NotificationOptionalContextInput(null, null, companion.m146519c(this.f319949e), companion.m146519c(this.f319950f), null, null, null, null, null, null, null, null, null, 8179, null));
            AbstractC46506w0.Present presentM146518b2 = companion.m146518b("page.Hotels.Checkout.Payment");
            float fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
            NotificationInModuleMessageInput notificationInModuleMessageInput = this.f319950f;
            String strValueOf = String.valueOf(notificationInModuleMessageInput != null ? notificationInModuleMessageInput.m158545a() : null);
            NotificationInModuleMessageInput notificationInModuleMessageInput2 = this.f319950f;
            String strValueOf2 = String.valueOf(notificationInModuleMessageInput2 != null ? notificationInModuleMessageInput2.getName() : null);
            ErrorScreenIdentifiers errorScreenIdentifiers = new ErrorScreenIdentifiers(this.f319949e, null, null, null, 14, null);
            String str = this.f319951g;
            interfaceC3048a.mo12271u(783941900);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: vn1.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C78097n.a.m245382i((String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(783940716);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function1() { // from class: vn1.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C78097n.a.m245383k((String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C69418j.m216792b(null, af2Var, xx1Var, zl2Var, presentM146518b, presentM146518b2, null, null, null, false, null, null, null, modifierM15206a, str, function1, (Function1) objMo12199O2, "Booking Form", this.f319952h, fM48461s5, strValueOf, strValueOf2, this.f319953i, errorScreenIdentifiers, null, interfaceC3048a, 3504, 14352384, 24576, 8129);
            Unit unit = Unit.f159932a;
            interfaceC3048a.mo12271u(783976821);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC2306bM8649a);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new C90254a(interfaceC2306bM8649a, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m245384h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ErrorMessageComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.messageModule.components.ErrorMessageComponentKt$CheckoutGenericErrorMessage$1$1", m123675f = "ErrorMessageComponent.kt", m123676l = {386}, m123677m = "invokeSuspend")
    /* renamed from: vn1.n$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f319956d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2306b f319957e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC2306b interfaceC2306b, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f319957e = interfaceC2306b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f319957e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f319956d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC2306b interfaceC2306b = this.f319957e;
                this.f319956d = 1;
                if (InterfaceC2306b.m8646b(interfaceC2306b, null, this, 1, null) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ErrorMessageComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.messageModule.components.ErrorMessageComponentKt$CheckoutValidationErrorMessage$3$1", m123675f = "ErrorMessageComponent.kt", m123676l = {313}, m123677m = "invokeSuspend")
    /* renamed from: vn1.n$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f319958d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2306b f319959e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC2306b interfaceC2306b, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f319959e = interfaceC2306b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f319959e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f319958d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC2306b interfaceC2306b = this.f319959e;
                this.f319958d = 1;
                if (InterfaceC2306b.m8646b(interfaceC2306b, null, this, 1, null) == objM68194g) {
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ErrorMessageComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.messageModule.components.ErrorMessageComponentKt$ErrorMessageComponent$2$1", m123675f = "ErrorMessageComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: vn1.n$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f319960d;

        /* renamed from: e */
        public /* synthetic */ Object f319961e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f319962f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<AbstractC78084e> f319963g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC77835d interfaceC77835d, InterfaceC53449i1<AbstractC78084e> interfaceC53449i1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f319962f = interfaceC77835d;
            this.f319963g = interfaceC53449i1;
        }

        /* renamed from: C */
        public static final Unit m245385C(InterfaceC53449i1 interfaceC53449i1, C37290y0 c37290y0) {
            if (C78097n.m245375p(interfaceC53449i1) instanceof AbstractC78084e.ValidationError) {
                AbstractC78084e abstractC78084eM245375p = C78097n.m245375p(interfaceC53449i1);
                Intrinsics.m123813h(abstractC78084eM245375p, "null cannot be cast to non-null type com.eg.shareduicomponents.checkout.messageModule.components.ErrorBannerType.ValidationError");
                CheckoutValidationState validationState = ((AbstractC78084e.ValidationError) abstractC78084eM245375p).getValidationState();
                Integer errorCount = c37290y0.getPayload().getErrorCount();
                C78097n.m245376q(interfaceC53449i1, new AbstractC78084e.ValidationError(C76094b.m238218a(validationState, new ModuleValidationState(errorCount != null ? errorCount.intValue() : 0, c37290y0.getModuleName()))));
            }
            return Unit.f159932a;
        }

        /* renamed from: D */
        public static final Unit m245386D(InterfaceC53449i1 interfaceC53449i1, C37252m c37252m) {
            if (C78097n.m245375p(interfaceC53449i1) instanceof AbstractC78084e.BackEndError) {
                AbstractC78084e abstractC78084eM245375p = C78097n.m245375p(interfaceC53449i1);
                AbstractC78084e.BackEndError backEndError = abstractC78084eM245375p instanceof AbstractC78084e.BackEndError ? (AbstractC78084e.BackEndError) abstractC78084eM245375p : null;
                if ((backEndError != null ? backEndError.getInModuleMessageInput() : null) != null) {
                    C78097n.m245376q(interfaceC53449i1, AbstractC78084e.c.f319889a);
                }
            }
            return Unit.f159932a;
        }

        /* renamed from: E */
        public static final Unit m245387E(InterfaceC53449i1 interfaceC53449i1, C37293z0 c37293z0) {
            if (Intrinsics.m123810e(c37293z0.getModuleName(), "checkout")) {
                C78097n.m245376q(interfaceC53449i1, new AbstractC78084e.ValidationError(null, 1, null));
            }
            return Unit.f159932a;
        }

        /* renamed from: F */
        public static final Unit m245388F(InterfaceC53449i1 interfaceC53449i1, C37276t1 c37276t1) {
            Object obj;
            EnumC37216d signal = c37276t1.getPayload().getSignal();
            EnumC37216d enumC37216d = EnumC37216d.f143033s;
            if (signal == enumC37216d) {
                Object additionalData = c37276t1.getPayload().getAdditionalData();
                Map map = additionalData instanceof Map ? (Map) additionalData : null;
                String moduleName = c37276t1.getModuleName();
                ve2 ve2VarM161138a = ve2.INSTANCE.m161138a(moduleName);
                Object obj2 = map != null ? map.get("optionalModuleMessage") : null;
                String str = obj2 instanceof String ? (String) obj2 : null;
                ue2 ue2VarM159122a = str != null ? ue2.INSTANCE.m159122a(str) : null;
                if (Intrinsics.m123810e(moduleName, "insurance")) {
                    Object obj3 = map != null ? map.get("domainInfoList") : null;
                    InsurtechSignal.DomainInfoList domainInfoList = obj3 instanceof InsurtechSignal.DomainInfoList ? (InsurtechSignal.DomainInfoList) obj3 : null;
                    if (domainInfoList != null) {
                        C78097n.m245376q(interfaceC53449i1, new AbstractC78084e.BackEndError(domainInfoList.getInsurtechDomainInfo().getRefId(), enumC37216d, null, 4, null));
                    }
                } else if (Intrinsics.m123810e(moduleName, "LOYALTY_BURN_MODULE")) {
                    C78097n.m245376q(interfaceC53449i1, new AbstractC78084e.BackEndError(null, enumC37216d, ue2VarM159122a != null ? new NotificationInModuleMessageInput(AbstractC46506w0.INSTANCE.m146518b(ve2VarM161138a), ue2VarM159122a) : null));
                }
            } else if (Intrinsics.m123810e(c37276t1.getModuleName(), "coupon_module")) {
                EnumC37216d signal2 = c37276t1.getPayload().getSignal();
                EnumC37216d enumC37216d2 = EnumC37216d.f143036v;
                if (signal2 == enumC37216d2) {
                    Object additionalData2 = c37276t1.getPayload().getAdditionalData();
                    Map map2 = additionalData2 instanceof Map ? (Map) additionalData2 : null;
                    String moduleName2 = c37276t1.getModuleName();
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String upperCase = moduleName2.toUpperCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    ve2 ve2VarM161138a2 = ve2.INSTANCE.m161138a(upperCase);
                    Object obj4 = map2 != null ? map2.get("optionalModuleMessage") : null;
                    String str2 = obj4 instanceof String ? (String) obj4 : null;
                    ue2 ue2VarM159122a2 = str2 != null ? ue2.INSTANCE.m159122a(str2) : null;
                    C78097n.m245376q(interfaceC53449i1, new AbstractC78084e.BackEndError(null, enumC37216d2, ue2VarM159122a2 != null ? new NotificationInModuleMessageInput(AbstractC46506w0.INSTANCE.m146518b(ve2VarM161138a2), ue2VarM159122a2) : null));
                } else {
                    Object additionalData3 = c37276t1.getPayload().getAdditionalData();
                    Map map3 = additionalData3 instanceof Map ? (Map) additionalData3 : null;
                    if (map3 != null && (obj = map3.get("errorToken")) != null) {
                        C78097n.m245376q(interfaceC53449i1, new AbstractC78084e.BackEndError(obj.toString(), c37276t1.getPayload().getSignal(), null, 4, null));
                    }
                }
            } else if (c37276t1.getPayload().getSignal() == EnumC37216d.f143038x) {
                C78097n.m245376q(interfaceC53449i1, new AbstractC78084e.BackEndError(null, EnumC37216d.f143036v, new NotificationInModuleMessageInput(AbstractC46506w0.INSTANCE.m146518b(ve2.f204704j), ue2.f202169B)));
            }
            return Unit.f159932a;
        }

        /* renamed from: H */
        public static final Unit m245389H(InterfaceC53449i1 interfaceC53449i1, C37281v0 c37281v0) {
            if (!(c37281v0.getPayload().getThrowable() instanceof ApolloNetworkException)) {
                String moduleName = c37281v0.getModuleName();
                if (Intrinsics.m123810e(moduleName, "payment")) {
                    C78097n.m245376q(interfaceC53449i1, new AbstractC78084e.GenericError(null));
                } else if (Intrinsics.m123810e(moduleName, "gift_card_module")) {
                    C78097n.m245376q(interfaceC53449i1, new AbstractC78084e.GenericError(new MessageModuleData(sf2.f200757q, null, C41062e.m123518e(new MessageModuleData.Body(C41062e.m123518e(new MessageModuleData.Item1("Something went wrong")))), null, null, null)));
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f319962f, this.f319963g, continuation);
            dVar.f319961e = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f319960d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f319961e;
            InterfaceC77835d interfaceC77835d = this.f319962f;
            final InterfaceC53449i1<AbstractC78084e> interfaceC53449i1 = this.f319963g;
            Function1 function1 = new Function1() { // from class: vn1.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C78097n.d.m245388F(interfaceC53449i1, (C37276t1) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C37276t1.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            InterfaceC77835d interfaceC77835d2 = this.f319962f;
            final InterfaceC53449i1<AbstractC78084e> interfaceC53449i12 = this.f319963g;
            Function1 function12 = new Function1() { // from class: vn1.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C78097n.d.m245389H(interfaceC53449i12, (C37281v0) obj2);
                }
            };
            interfaceC77835d2.subscribe(Reflection.m123839c(C37281v0.class), interfaceC84103o0, C84060e1.m264496c(), null, function12);
            InterfaceC77835d interfaceC77835d3 = this.f319962f;
            final InterfaceC53449i1<AbstractC78084e> interfaceC53449i13 = this.f319963g;
            Function1 function13 = new Function1() { // from class: vn1.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C78097n.d.m245385C(interfaceC53449i13, (C37290y0) obj2);
                }
            };
            interfaceC77835d3.subscribe(Reflection.m123839c(C37290y0.class), interfaceC84103o0, C84060e1.m264496c(), null, function13);
            InterfaceC77835d interfaceC77835d4 = this.f319962f;
            final InterfaceC53449i1<AbstractC78084e> interfaceC53449i14 = this.f319963g;
            Function1 function14 = new Function1() { // from class: vn1.r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C78097n.d.m245386D(interfaceC53449i14, (C37252m) obj2);
                }
            };
            interfaceC77835d4.subscribe(Reflection.m123839c(C37252m.class), interfaceC84103o0, C84060e1.m264496c(), null, function14);
            InterfaceC77835d interfaceC77835d5 = this.f319962f;
            final InterfaceC53449i1<AbstractC78084e> interfaceC53449i15 = this.f319963g;
            Function1 function15 = new Function1() { // from class: vn1.s
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C78097n.d.m245387E(interfaceC53449i15, (C37293z0) obj2);
                }
            };
            interfaceC77835d5.subscribe(Reflection.m123839c(C37293z0.class), interfaceC84103o0, C84060e1.m264496c(), null, function15);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: g */
    public static final void m245366g(Modifier modifier, final String str, final String str2, final EnumC37216d enumC37216d, final Function1<? super ErrorScreenIdentifiers, Unit> function1, final NotificationInModuleMessageInput notificationInModuleMessageInput, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        String str3;
        String str4;
        EnumC37216d enumC37216d2;
        Function1<? super ErrorScreenIdentifiers, Unit> function12;
        NotificationInModuleMessageInput notificationInModuleMessageInput2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-870591048);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
            str3 = str;
        } else {
            str3 = str;
            if ((i14 & 48) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(str3) ? 32 : 16;
            }
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
            str4 = str2;
        } else {
            str4 = str2;
            if ((i14 & 384) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(str4) ? 256 : 128;
            }
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
            enumC37216d2 = enumC37216d;
        } else {
            enumC37216d2 = enumC37216d;
            if ((i14 & 3072) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(enumC37216d2) ? 2048 : 1024;
            }
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
            function12 = function1;
        } else {
            function12 = function1;
            if ((i14 & 24576) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12203Q(function12) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
            }
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
            notificationInModuleMessageInput2 = notificationInModuleMessageInput;
        } else {
            notificationInModuleMessageInput2 = notificationInModuleMessageInput;
            if ((i14 & 196608) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12203Q(notificationInModuleMessageInput2) ? 131072 : 65536;
            }
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-870591048, i16, -1, "com.eg.shareduicomponents.checkout.messageModule.components.CheckoutErrorTokenErrorMessage (ErrorMessageComponent.kt:327)");
            }
            C53482q.m167585a(C21585p.m63423d().m167645d(C21575f.m63406e(interfaceC3048aMo12172C, 0)), C76975c.m241308e(272878200, true, new a(modifier2, str4, notificationInModuleMessageInput2, str3, enumC37216d2, function12), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Modifier modifier3 = modifier;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vn1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78097n.m245367h(modifier3, str, str2, enumC37216d, function1, notificationInModuleMessageInput, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m245367h(Modifier modifier, String str, String str2, EnumC37216d enumC37216d, Function1 function1, NotificationInModuleMessageInput notificationInModuleMessageInput, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m245366g(modifier, str, str2, enumC37216d, function1, notificationInModuleMessageInput, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m245368i(androidx.compose.p019ui.Modifier r18, final java.lang.String r19, final p740xh.MessageModuleData r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vn1.C78097n.m245368i(androidx.compose.ui.Modifier, java.lang.String, xh.v, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m245369j(Modifier modifier, String str, MessageModuleData messageModuleData, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m245368i(modifier, str, messageModuleData, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00fa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016e  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m245370k(androidx.compose.p019ui.Modifier r16, final java.lang.String r17, final int r18, final boolean r19, final java.lang.String r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vn1.C78097n.m245370k(androidx.compose.ui.Modifier, java.lang.String, int, boolean, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m245371l(String str, InterfaceC77835d interfaceC77835d) {
        if (str != null) {
            interfaceC77835d.publish(new C37278u0(str, null, 2, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m245372m(Modifier modifier, String str, int i14, boolean z14, String str2, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m245370k(modifier, str, i14, z14, str2, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01d8  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m245373n(androidx.compose.p019ui.Modifier r14, @org.jetbrains.annotations.NotNull final java.lang.String r15, boolean r16, kotlin.jvm.functions.Function1<? super ym1.ErrorScreenIdentifiers, kotlin.Unit> r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vn1.C78097n.m245373n(androidx.compose.ui.Modifier, java.lang.String, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m245374o(ErrorScreenIdentifiers it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final AbstractC78084e m245375p(InterfaceC53449i1<AbstractC78084e> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: q */
    public static final void m245376q(InterfaceC53449i1<AbstractC78084e> interfaceC53449i1, AbstractC78084e abstractC78084e) {
        interfaceC53449i1.setValue(abstractC78084e);
    }

    /* renamed from: r */
    public static final Unit m245377r(Modifier modifier, String str, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m245373n(modifier, str, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
