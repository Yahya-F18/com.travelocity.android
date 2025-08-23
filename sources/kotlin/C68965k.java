package kotlin;

import android.content.res.Resources;
import androidx.compose.foundation.relocation.C2308d;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import jm1.C37278u0;
import jm1.EnumC37216d;
import kotlin.C53512x1;
import kotlin.C68965k;
import kotlin.C90423g0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.NotificationInModuleMessageInput;
import md0.NotificationOptionalContextInput;
import md0.af2;
import md0.xx1;
import md0.zl2;
import p740xh.MessageModuleData;
import sn1.C69418j;
import tk0.CheckoutScreenState;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;
import ym1.ErrorScreenIdentifiers;

/* compiled from: CheckoutErrorMessages.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001aG\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\b\f\u0010\r\u001a7\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a_\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001aC\u0010\u001e\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "checkoutSessionId", "Ltk0/t;", "uiState", "", "isMultipleErrorHandlingEnabled", "Lkotlin/Function1;", "Lym1/a;", "", "navigateToError", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ltk0/t;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lxh/v;", "data", "reasonUrn", "j", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lxh/v;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "errorToken", "Ljm1/d;", "signalType", "Lmd0/te2;", "inModuleMessageInput", "h", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljm1/d;Lkotlin/jvm/functions/Function1;Lmd0/te2;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "", "errorCount", "withScroll", "scrollToModuleName", "l", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ZIZLjava/lang/String;Landroidx/compose/runtime/a;II)V", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sk0.k */
/* loaded from: classes17.dex */
public final class C68965k {

    /* compiled from: CheckoutErrorMessages.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sk0.k$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f276619d;

        /* renamed from: e */
        public final /* synthetic */ String f276620e;

        /* renamed from: f */
        public final /* synthetic */ NotificationInModuleMessageInput f276621f;

        /* renamed from: g */
        public final /* synthetic */ String f276622g;

        /* renamed from: h */
        public final /* synthetic */ EnumC37216d f276623h;

        /* renamed from: i */
        public final /* synthetic */ Function1<ErrorScreenIdentifiers, Unit> f276624i;

        /* renamed from: j */
        public final /* synthetic */ String f276625j;

        /* compiled from: CheckoutErrorMessages.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.view.CheckoutErrorMessagesKt$CheckoutErrorTokenErrorMessage$1$3$1", m123675f = "CheckoutErrorMessages.kt", m123676l = {156}, m123677m = "invokeSuspend")
        /* renamed from: sk0.k$a$a, reason: collision with other inner class name */
        public static final class C90133a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f276626d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC2306b f276627e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90133a(InterfaceC2306b interfaceC2306b, Continuation<? super C90133a> continuation) {
                super(2, continuation);
                this.f276627e = interfaceC2306b;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90133a(this.f276627e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f276626d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC2306b interfaceC2306b = this.f276627e;
                    this.f276626d = 1;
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
                return ((C90133a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, String str, NotificationInModuleMessageInput notificationInModuleMessageInput, String str2, EnumC37216d enumC37216d, Function1<? super ErrorScreenIdentifiers, Unit> function1, String str3) {
            this.f276619d = modifier;
            this.f276620e = str;
            this.f276621f = notificationInModuleMessageInput;
            this.f276622g = str2;
            this.f276623h = enumC37216d;
            this.f276624i = function1;
            this.f276625j = str3;
        }

        /* renamed from: i */
        public static final Unit m215815i(String str) {
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m215816k(String str) {
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m215817h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-259465624, i14, -1, "com.eg.checkout.presentation.checkoutScreen.view.CheckoutErrorTokenErrorMessage.<anonymous> (CheckoutErrorMessages.kt:127)");
            }
            InterfaceC2306b interfaceC2306bM8649a = C2308d.m8649a();
            Modifier modifierM15206a = C3519q2.m15206a(C2308d.m8650b(this.f276619d, interfaceC2306bM8649a), "errorTokenMessageComponent");
            zl2 zl2Var = zl2.f207712h;
            af2 af2Var = af2.f187796i;
            xx1 xx1Var = xx1.f206408l;
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0.Present presentM146518b = companion.m146518b(new NotificationOptionalContextInput(null, null, companion.m146519c(this.f276620e), companion.m146519c(this.f276621f), null, null, null, null, null, null, null, null, null, 8179, null));
            AbstractC46506w0.Present presentM146518b2 = companion.m146518b("page.Hotels.Checkout.Payment");
            float fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
            NotificationInModuleMessageInput notificationInModuleMessageInput = this.f276621f;
            String strValueOf = String.valueOf(notificationInModuleMessageInput != null ? notificationInModuleMessageInput.m158545a() : null);
            NotificationInModuleMessageInput notificationInModuleMessageInput2 = this.f276621f;
            String strValueOf2 = String.valueOf(notificationInModuleMessageInput2 != null ? notificationInModuleMessageInput2.getName() : null);
            ErrorScreenIdentifiers errorScreenIdentifiers = new ErrorScreenIdentifiers(this.f276620e, null, null, null, 14, null);
            String str = this.f276622g;
            interfaceC3048a.mo12271u(-199883825);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: sk0.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68965k.a.m215815i((String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-199885009);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function1() { // from class: sk0.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68965k.a.m215816k((String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C69418j.m216792b(null, af2Var, xx1Var, zl2Var, presentM146518b, presentM146518b2, null, null, null, false, null, null, null, modifierM15206a, str, function1, (Function1) objMo12199O2, "Booking Form", this.f276623h, fM48461s5, strValueOf, strValueOf2, this.f276624i, errorScreenIdentifiers, this.f276625j, interfaceC3048a, 3504, 14352384, ErrorScreenIdentifiers.f353588e << 9, 8129);
            Unit unit = Unit.f159932a;
            interfaceC3048a.mo12271u(-199848520);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC2306bM8649a);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new C90133a(interfaceC2306bM8649a, null);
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
            m215817h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CheckoutErrorMessages.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.view.CheckoutErrorMessagesKt$CheckoutGenericErrorMessage$1$1", m123675f = "CheckoutErrorMessages.kt", m123676l = {109}, m123677m = "invokeSuspend")
    /* renamed from: sk0.k$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f276628d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2306b f276629e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC2306b interfaceC2306b, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f276629e = interfaceC2306b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f276629e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f276628d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC2306b interfaceC2306b = this.f276629e;
                this.f276628d = 1;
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

    /* compiled from: CheckoutErrorMessages.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.view.CheckoutErrorMessagesKt$CheckoutValidationErrorMessage$3$1", m123675f = "CheckoutErrorMessages.kt", m123676l = {214}, m123677m = "invokeSuspend")
    /* renamed from: sk0.k$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f276630d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2306b f276631e;

        /* renamed from: f */
        public final /* synthetic */ C3143y f276632f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC2306b interfaceC2306b, C3143y c3143y, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f276631e = interfaceC2306b;
            this.f276632f = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f276631e, this.f276632f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f276630d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC2306b interfaceC2306b = this.f276631e;
                this.f276630d = 1;
                if (InterfaceC2306b.m8646b(interfaceC2306b, null, this, 1, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f276632f.m13095g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215804f(androidx.compose.p019ui.Modifier r13, @org.jetbrains.annotations.NotNull final java.lang.String r14, @org.jetbrains.annotations.NotNull final tk0.CheckoutScreenState r15, boolean r16, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ym1.ErrorScreenIdentifiers, kotlin.Unit> r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C68965k.m215804f(androidx.compose.ui.Modifier, java.lang.String, tk0.t, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m215805g(Modifier modifier, String str, CheckoutScreenState checkoutScreenState, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m215804f(modifier, str, checkoutScreenState, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215806h(androidx.compose.p019ui.Modifier r17, final java.lang.String r18, final java.lang.String r19, final jm1.EnumC37216d r20, final kotlin.jvm.functions.Function1<? super ym1.ErrorScreenIdentifiers, kotlin.Unit> r21, final md0.NotificationInModuleMessageInput r22, java.lang.String r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C68965k.m215806h(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, jm1.d, kotlin.jvm.functions.Function1, md0.te2, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m215807i(Modifier modifier, String str, String str2, EnumC37216d enumC37216d, Function1 function1, NotificationInModuleMessageInput notificationInModuleMessageInput, String str3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m215806h(modifier, str, str2, enumC37216d, function1, notificationInModuleMessageInput, str3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215808j(androidx.compose.p019ui.Modifier r16, final java.lang.String r17, final p740xh.MessageModuleData r18, java.lang.String r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C68965k.m215808j(androidx.compose.ui.Modifier, java.lang.String, xh.v, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m215809k(Modifier modifier, String str, MessageModuleData messageModuleData, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m215808j(modifier, str, messageModuleData, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0132 A[ADDED_TO_REGION] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215810l(androidx.compose.p019ui.Modifier r16, final java.lang.String r17, final boolean r18, int r19, final boolean r20, final java.lang.String r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C68965k.m215810l(androidx.compose.ui.Modifier, java.lang.String, boolean, int, boolean, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m215811m(String str, InterfaceC77835d interfaceC77835d) {
        if (str != null) {
            interfaceC77835d.publish(new C37278u0(str, null, 2, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m215812n(Modifier modifier, String str, boolean z14, int i14, boolean z15, String str2, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m215810l(modifier, str, z14, i14, z15, str2, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
