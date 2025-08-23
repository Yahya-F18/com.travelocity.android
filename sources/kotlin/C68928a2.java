package kotlin;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.NotificationOptionalContextInput;
import md0.af2;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import sn1.C69418j;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yk0.C85666f;
import yk0.C85668h;
import ym1.ErrorScreenIdentifiers;

/* compiled from: RedirectToClassicCheckoutMessage.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a;\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "checkoutSessionId", "Lkotlin/Function1;", "", "navigateToWebView", "legacyUrl", "e", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sk0.a2 */
/* loaded from: classes17.dex */
public final class C68928a2 {

    /* compiled from: RedirectToClassicCheckoutMessage.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.view.RedirectToClassicCheckoutMessageKt$RedirectToClassicCheckoutMessage$onPrimaryLinkClick$1$1$1$1", m123675f = "RedirectToClassicCheckoutMessage.kt", m123676l = {36}, m123677m = "invokeSuspend")
    /* renamed from: sk0.a2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f276364d;

        /* renamed from: e */
        public final /* synthetic */ C85666f f276365e;

        /* renamed from: f */
        public final /* synthetic */ String f276366f;

        /* renamed from: g */
        public final /* synthetic */ String f276367g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C85666f c85666f, String str, String str2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f276365e = c85666f;
            this.f276366f = str;
            this.f276367g = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f276365e, this.f276366f, this.f276367g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f276364d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f c85666f = this.f276365e;
                Log.Level level = Log.Level.INFO;
                CheckoutLoggingEvent.RedirectToClassicCheckoutEvent redirectToClassicCheckoutEvent = new CheckoutLoggingEvent.RedirectToClassicCheckoutEvent(true, false, this.f276366f, Constants.LODGING_LOB_SURVEY, null, this.f276367g, 16, null);
                this.f276364d = 1;
                if (c85666f.m269095e(level, redirectToClassicCheckoutEvent, this) == objM68194g) {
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: e */
    public static final void m215633e(@NotNull final Modifier modifier, @NotNull final String checkoutSessionId, @NotNull final Function1<? super String, Unit> navigateToWebView, @NotNull final String legacyUrl, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(navigateToWebView, "navigateToWebView");
        Intrinsics.checkNotNullParameter(legacyUrl, "legacyUrl");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1003227240);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(checkoutSessionId) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navigateToWebView) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(legacyUrl) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1003227240, i15, -1, "com.eg.checkout.presentation.checkoutScreen.view.RedirectToClassicCheckoutMessage (RedirectToClassicCheckoutMessage.kt:28)");
            }
            final C85666f c85666f = (C85666f) interfaceC3048aMo12172C.mo12231e(C85668h.m269101f());
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(1927026879);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: sk0.w1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68928a2.m215634f(coroutineScope, navigateToWebView, c85666f, checkoutSessionId, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            af2 af2Var = af2.f187801n;
            zl2 zl2Var = zl2.f207712h;
            xx1 xx1Var = xx1.f206408l;
            AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
            AbstractC46506w0.Present presentM146518b = companion2.m146518b("page.Hotels.Checkout.Payment");
            AbstractC46506w0 abstractC46506w0M146518b = legacyUrl.length() > 0 ? companion2.m146518b(new NotificationOptionalContextInput(null, null, null, null, null, null, null, companion2.m146518b(legacyUrl), null, null, null, null, null, 8063, null)) : companion2.m146517a();
            float fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
            ErrorScreenIdentifiers errorScreenIdentifiers = new ErrorScreenIdentifiers(null, null, null, null, 15, null);
            interfaceC3048aMo12172C.mo12271u(1927052000);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: sk0.x1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68928a2.m215635g((String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function1 function12 = (Function1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1927079680);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: sk0.y1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68928a2.m215636h((ErrorScreenIdentifiers) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = i15 << 9;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C69418j.m216792b(null, af2Var, xx1Var, zl2Var, abstractC46506w0M146518b, presentM146518b, null, null, null, false, null, null, null, modifier, checkoutSessionId, function1, function12, "Booking Form", null, fM48461s5, null, null, (Function1) objMo12199O4, errorScreenIdentifiers, null, interfaceC3048a2, 3504, (i16 & 7168) | 114819072 | (i16 & 57344), (ErrorScreenIdentifiers.f353588e << 9) | 25014, 8129);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sk0.z1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68928a2.m215637i(modifier, checkoutSessionId, navigateToWebView, legacyUrl, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m215634f(InterfaceC84103o0 interfaceC84103o0, Function1 function1, C85666f c85666f, String str, String str2) {
        if (str2 != null) {
            C84086k.m264625d(interfaceC84103o0, null, null, new a(c85666f, str, str2, null), 3, null);
            function1.invoke(str2);
        }
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m215635g(String str) {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m215636h(ErrorScreenIdentifiers it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m215637i(Modifier modifier, String str, Function1 function1, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m215633e(modifier, str, function1, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
